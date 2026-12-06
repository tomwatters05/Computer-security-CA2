import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

public class AES {
    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";
    private static final int KEY_SIZE = 128;   // bits
    private static final int IV_SIZE = 16;     // bytes

    public static SecretKey generateKey() throws NoSuchAlgorithmException {
        KeyGenerator gen = KeyGenerator.getInstance(ALGORITHM);
        gen.init(KEY_SIZE);
        return gen.generateKey();
    }

    public static String keyToString(SecretKey key) {
        return Base64.getEncoder().encodeToString(key.getEncoded());
    }

    public static SecretKey stringToKey(String keyText) {
        byte[] bytes = Base64.getDecoder().decode(keyText.trim()); // throws IllegalArgumentException if not valid Base64
        if (bytes.length != KEY_SIZE / 8) {
            throw new IllegalArgumentException("Key is the wrong length.");
        }
        return new SecretKeySpec(bytes, ALGORITHM);
    }

    public static void encryptFile(Path input, Path output, SecretKey key)
            throws IOException, GeneralSecurityException {

        byte[] fileData = Files.readAllBytes(input);

        byte[] iv = new byte[IV_SIZE];
        new SecureRandom().nextBytes(iv);

        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(iv));
        byte[] encrypted = cipher.doFinal(fileData);

        // write IV first, then ciphertext
        byte[] combined = new byte[IV_SIZE + encrypted.length];
        System.arraycopy(iv, 0, combined, 0, IV_SIZE);
        System.arraycopy(encrypted, 0, combined, IV_SIZE, encrypted.length);
        Files.write(output, combined);
    }

    public static void decryptFile(Path input, Path output, SecretKey key)
            throws IOException, GeneralSecurityException {
        byte[] fileData = Files.readAllBytes(input);
    }
}