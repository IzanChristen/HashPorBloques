import java.io.FileInputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Scanner;

public class HashPorBloques {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Nombre de archivo: ");
            String filename = scanner.nextLine();

            System.out.print("Hash esperado: ");
            String expectedHash = scanner.nextLine().trim().toLowerCase();

            MessageDigest md = MessageDigest.getInstance("SHA-256");

            try (InputStream is = new FileInputStream(filename)) {
                byte[] buffer = new byte[4096];
                int n;
                while ((n = is.read(buffer)) > 0) {
                    md.update(buffer, 0, n);
                }
            }

            byte[] hashBytes = md.digest();
            String fileHash = toHex(hashBytes);

            System.out.println("Hash calculado: " + fileHash);
            System.out.println("Hash esperado:  " + expectedHash);

            if (MessageDigest.isEqual(fileHash.getBytes(), expectedHash.getBytes())) {
                System.out.println("El archivo coincide con el hash esperado.");
            } else {
                System.out.println("El archivo no coincide con el hash esperado.");
            }

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
    private static String toHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}
