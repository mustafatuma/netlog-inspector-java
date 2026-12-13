import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class LogInspector {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java LogInspector <path-to-log-file>");
            return;
        }

        String filePath = args[0];
        Map<String, Integer> ipCounts = new HashMap<>();
        int totalLines = 0;
        int failedAttempts = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                totalLines++;
                if (line.contains("FAILED") || line.contains("DENIED") || line.contains("401")) {
                    failedAttempts++;
                }
                String[] tokens = line.split("\\s+");
                for (String token : tokens) {
                    if (token.matches("\\b(?:\\d{1,3}\\.){3}\\d{1,3}\\b")) {
                        ipCounts.put(token, ipCounts.getOrDefault(token, 0) + 1);
                    }
                }
            }
            System.out.println("=== NetLog Inspector Summary ===");
            System.out.println("Total lines scanned : " + totalLines);
            System.out.println("Suspicious events   : " + failedAttempts);
            System.out.println("Unique IPs detected : " + ipCounts.size());
            ipCounts.forEach((ip, count) -> System.out.println(" - " + ip + " -> " + count + " events"));
        } catch (IOException e) {
            System.err.println("Error reading log file: " + e.getMessage());
        }
    }
}
