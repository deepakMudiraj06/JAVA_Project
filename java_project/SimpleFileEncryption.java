import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Scanner;

public class SimpleFileEncryption {

    private static SecretKeySpec getKey(String password) throws Exception {
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        byte[] key = sha.digest(password.getBytes("UTF-8"));
        return new SecretKeySpec(Arrays.copyOf(key, 16), "AES");
    }

    public static void encrypt(String filePath, String password) {
        try {
            File inputFile = new File(filePath);
            File outputFile = new File("encrypted_" + inputFile.getName());

            SecretKeySpec key = getKey(password);
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, key);

            FileInputStream fis = new FileInputStream(inputFile);
            FileOutputStream fos = new FileOutputStream(outputFile);

            byte[] buffer = new byte[1024];
            int read;

            while ((read = fis.read(buffer)) != -1) {
                byte[] out = cipher.update(buffer, 0, read);
                if (out != null) fos.write(out);
            }

            byte[] finalBytes = cipher.doFinal();
            if (finalBytes != null) fos.write(finalBytes);

            fis.close();
            fos.close();

            System.out.println("✅ File Encrypted: " + outputFile.getName());

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    public static void decrypt(String filePath, String password) {
        try {
            File inputFile = new File(filePath);
            File outputFile = new File("decrypted_" + inputFile.getName());

            SecretKeySpec key = getKey(password);
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, key);

            FileInputStream fis = new FileInputStream(inputFile);
            FileOutputStream fos = new FileOutputStream(outputFile);

            byte[] buffer = new byte[1024];
            int read;

            while ((read = fis.read(buffer)) != -1) {
                byte[] out = cipher.update(buffer, 0, read);
                if (out != null) fos.write(out);
            }

            byte[] finalBytes = cipher.doFinal();
            if (finalBytes != null) fos.write(finalBytes);

            fis.close();
            fos.close();

            System.out.println("✅ File Decrypted: " + outputFile.getName());

        } catch (Exception e) {
            System.out.println("❌ Error: Wrong password or file!");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== File Encryption System =====");
        System.out.println("1. Encrypt File");
        System.out.println("2. Decrypt File");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter file path: ");
        String filePath = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (choice == 1) {
            encrypt(filePath, password);
        } else if (choice == 2) {
            decrypt(filePath, password);
        } else {
            System.out.println("❌ Invalid choice!");
        }

        sc.close();
    }
}