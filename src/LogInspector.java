import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogInspector {
    // 0-255 arasi tek bir IPv4 bolumu
    private static final String OCTET = "(?:25[0-5]|2[0-4]\\d|1?\\d?\\d)";

    // Satirin herhangi bir yerindeki IPv4 adresi (orn. src=10.0.0.5:22)
    private static final Pattern IPV4 = Pattern.compile(
            "(?<![\\d.])(?:" + OCTET + "\\.){3}" + OCTET + "(?!\\.?\\d)");

    // "failed", "denied" kelimeleri veya tek basina duran 401 kodu
    private static final Pattern FAILURE = Pattern.compile(
            "\\b(?:failed|denied)\\b|(?<=\\s)401(?=\\s|$)",
            Pattern.CASE_INSENSITIVE);

    private final Map<String, Integer> eventsPerIp = new HashMap<>();
    private final Map<String, Integer> failuresPerIp = new HashMap<>();
    private int totalLines;
    private int failedLines;

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: java LogInspector <path-to-log-file>");
            System.exit(1);
        }

        LogInspector inspector = new LogInspector();
        try {
            inspector.analyze(Path.of(args[0]));
        } catch (IOException e) {
            System.err.println("Error reading log file: " + e);
            System.exit(1);
        }
        inspector.printReport();
    }

    private void analyze(Path file) throws IOException {
        // ISO_8859_1 her bayti kabul eder, bozuk karakterler programi durdurmaz
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.ISO_8859_1)) {
            String line;
            while ((line = reader.readLine()) != null) {
                processLine(line);
            }
        }
    }

    private void processLine(String line) {
        totalLines++;
        boolean failed = FAILURE.matcher(line).find();
        if (failed) {
            failedLines++;
        }

        Matcher matcher = IPV4.matcher(line);
        while (matcher.find()) {
            String ip = matcher.group();
            eventsPerIp.merge(ip, 1, Integer::sum);
            if (failed) {
                failuresPerIp.merge(ip, 1, Integer::sum);
            }
        }
    }

    private void printReport() {
        System.out.println("=== NetLog Inspector Summary ===");
        System.out.println("Total lines scanned : " + totalLines);
        System.out.println("Suspicious events   : " + failedLines);
        System.out.println("Unique IPs detected : " + eventsPerIp.size());

        // En cok basarisiz olaya sahip IP en ustte
        eventsPerIp.keySet().stream()
                .sorted((a, b) -> {
                    int byFailures = failuresPerIp.getOrDefault(b, 0) - failuresPerIp.getOrDefault(a, 0);
                    return byFailures != 0 ? byFailures : a.compareTo(b);
                })
                .forEach(ip -> System.out.println(" - " + ip + " -> " + eventsPerIp.get(ip)
                        + " events, " + failuresPerIp.getOrDefault(ip, 0) + " failed"));
    }
}
 
