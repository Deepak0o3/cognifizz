import java.io.*;
import java.util.Scanner;
public class FileEncryptionDecryption {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Choose mode (encrypt/decrypt): ");
        String mode = scanner.nextLine().trim().toLowerCase();

        System.out.print("Enter input file path: ");
        String inputPath = scanner.nextLine();
        System.out.print("Enter output file path: ");
        String outputPath = scanner.nextLine();
        System.out.print("Enter numeric key (e.g., 3): ");
        int key = scanner.nextInt();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(inputPath));
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath));

            String line;
            while ((line = reader.readLine()) != null) {
                String transformed = (mode.equals("encrypt")) ?
                        encrypt(line, key) : decrypt(line, key);
                writer.write(transformed);
                writer.newLine();
            }

            reader.close();
            writer.close();
            System.out.println("Operation completed successfully.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
    public static String encrypt(String text, int key) {
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            result.append((char)(ch + key));
        }
        return result.toString();
    }
    public static String decrypt(String text, int key) {
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            result.append((char)(ch - key));
        }
        return result.toString();
    }
}