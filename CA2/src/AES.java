import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

public class AES {
    private static final String algorithm = "AES";
    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";
    private static final int keySize = 128;   // bits
    private static final int IVsize = 16;     // bytes


    public static SecretKey generateKey() throws NoSuchAlgorithmException {
        KeyGenerator gen = KeyGenerator.getInstance(algorithm);
        gen.init(keySize);
        return gen.generateKey();
    }


    public static String keyToString(SecretKey key) {
        return Base64.getEncoder().encodeToString(key.getEncoded());
    }


    public static SecretKey stringToKey(String keyText) {
        byte[] bytes = Base64.getDecoder().decode(keyText.trim());
        if (bytes.length != keySize / 8) {
            throw new IllegalArgumentException("Key is the wrong length.");
        }
        return new SecretKeySpec(bytes, algorithm);
    }


    public static void encrypt(String inputFile, String outputFile, SecretKey key)
            throws IOException, GeneralSecurityException {

        byte[] fileData;
        try (FileInputStream in = new FileInputStream(inputFile)) {
            fileData = in.readAllBytes();
        }

        byte[] iv = new byte[IVsize];
        new SecureRandom().nextBytes(iv);

        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(iv));
        byte[] encrypted = cipher.doFinal(fileData);

        // File layout: [16 byte IV][encrypted data]
        try (FileOutputStream out = new FileOutputStream(outputFile)) {
            out.write(iv);
            out.write(encrypted);
        }
    }

    public static void decrypt(String inputFile, String outputFile, SecretKey key)
            throws IOException, GeneralSecurityException {

        byte[] fileData;
        try (FileInputStream in = new FileInputStream(inputFile)) {
            fileData = in.readAllBytes();
        }

        if (fileData.length <= IVsize) {
            throw new IllegalArgumentException("File is too short to be a valid encrypted file.");
        }

        byte[] iv = Arrays.copyOfRange(fileData, 0, IVsize);
        byte[] cipherText = Arrays.copyOfRange(fileData, IVsize, fileData.length);

        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.DECRYPT_MODE, key, new IvParameterSpec(iv));
        byte[] decrypted = cipher.doFinal(cipherText);

        try (FileOutputStream out = new FileOutputStream(outputFile)) {
            out.write(decrypted);
        }
    }
}