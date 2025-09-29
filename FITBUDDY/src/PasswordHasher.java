import java.io.Console;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class PasswordHasher {

    public static void main(String[] args) {
        System.out.println("=== Password Hash Generator ===");
        System.out.println("Welcome to Secure Password Hasher!");
        System.out.println();

        PasswordHasher hasher = new PasswordHasher();

        try {
            // Get password from user
            String password = hasher.getPasswordFromUser();

            // Generate hash
            String hashedPassword = hasher.generateHash(password, "SHA-256");

            // Clear console for security (optional)
            System.out.println("\nProcessing...");
            Thread.sleep(1000); // Small delay for better UX

            // Success message
            System.out.println("✓ Password successfully converted to hash!");
            System.out.println("Your hashed password: " + hashedPassword);
            System.out.println("\n--- Operation Completed Successfully ---");

        } catch (NoSuchAlgorithmException e) {
            System.err.println("✗ Error: Hashing algorithm not supported!");
        } catch (InterruptedException e) {
            System.err.println("✗ Error: Process interrupted!");
        } catch (Exception e) {
            System.err.println("✗ Error: " + e.getMessage());
        }

        System.out.println("Thank you for using Password Hasher!");
    }

    /**
     * Gets password from user with hidden input
     */
    private String getPasswordFromUser() {
        Console console = System.console();

        if (console != null) {
            // Use Console for hidden password input
            System.out.print("Please enter your password: ");
            char[] passwordChars = console.readPassword();
            String password = new String(passwordChars);

            // Clear the char array for security
            java.util.Arrays.fill(passwordChars, ' ');

            return password;
        } else {
            // Fallback to Scanner
            System.out.println("⚠ Warning: Password will be visible in IDE environment");
            Scanner scanner = new Scanner(System.in);
            System.out.print("Please enter your password: ");
            return scanner.nextLine();
        }
    }

    /**
     * Generates SHA-256 hash using MessageDigest
     */
    private String generateHash(String password, String algorithm) throws NoSuchAlgorithmException {
        // Create MessageDigest instance
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);

        // Convert password to bytes and generate hash
        byte[] hashBytes = messageDigest.digest(password.getBytes());

        // Convert to hexadecimal string
        StringBuilder hexString = new StringBuilder();
        for (byte b : hashBytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }

        return hexString.toString();
    }
}