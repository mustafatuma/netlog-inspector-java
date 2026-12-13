public class PortRehberi {
    public static void main(String[] args) {
        int[] portlar = {21, 22, 23, 25, 53, 80, 443, 445, 3389};
        String[] servisler = {"FTP", "SSH", "Telnet", "SMTP", "DNS",
                              "HTTP", "HTTPS", "SMB", "RDP"};

        for (String arg : args) {
            int aranan = Integer.parseInt(arg);
            String sonuc = "Bilinmiyor";

            for (int i = 0; i < portlar.length; i++) {
                if (portlar[i] == aranan) {
                    sonuc = servisler[i];
                }
            }

            System.out.println(aranan + " -> " + sonuc);
        }
    }
}
