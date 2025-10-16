package Grandsun.Dashboard.Config.Crypto;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Base64;

public class AESCryptor {

    private static final String HashKey = "Q @DHB!##VCV$%";

    // LOGIN KEY 생성할 때 사용
    private static String addDatePattern(String data) {
        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        return data + ";#" + dateTime.format(formatter);
    }

    public static String EncryptKey(String data) {
        String source = addDatePattern(data);
        return Encrypt(source);
    }

    public static String Encrypt(String key, String data)
    {
        String encData = null;
        byte[][] keys = GetHashKeys(key);

        try
        {
            encData = EncryptStringToBytesAes(data, keys[0], keys[1]);
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return encData;
    }

    public static String Encrypt(String data)
    {
        return Encrypt(HashKey, data);
    }

    public static String Decrypt(String key, String data)
    {
        String decData = "";
        byte[][] keys = GetHashKeys(key);

        try
        {
            decData = DecryptStringFromBytesAes(data, keys[0], keys[1]);
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return decData;
    }

    public static String Decrypt(String data)
    {
        return Decrypt(HashKey, data);
    }

    public static byte[][] GetHashKeys(String key)
    {
        byte[][] result = new byte[2][];
        try {
            MessageDigest sha2 = MessageDigest.getInstance("SHA-256");
            byte[] rawKey = key.getBytes(StandardCharsets.UTF_8);
            byte[] rawIV = key.getBytes(StandardCharsets.UTF_8);
            byte[] hashKey = sha2.digest(rawKey);
            byte[] hashIV = sha2.digest(rawIV);
            hashIV = Arrays.copyOf(hashIV, 16);
            result[0] = hashKey;
            result[1] = hashIV;
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return result;
    }

    private static String EncryptStringToBytesAes(String plainText, byte[] key, byte[] IV)
    {
        if (plainText == null || plainText.length() <= 0)
            throw new IllegalArgumentException("plainText");
        if (key == null || key.length <= 0)
            throw new IllegalArgumentException("key");
        if (IV == null || IV.length <= 0)
            throw new IllegalArgumentException("IV");

        byte[] encrypted = null;
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
//            Cipher cipher = Cipher.getInstance("AES");

            SecretKeySpec secretKeySpec = new SecretKeySpec(key, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(IV);
            cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec, ivParameterSpec);
            encrypted = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));

        } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
            e.printStackTrace();
        } catch (InvalidKeyException | InvalidAlgorithmParameterException |
                 IllegalBlockSizeException | BadPaddingException e) {
            throw new RuntimeException(e);
        }
        return Base64.getEncoder().encodeToString(encrypted);
    }

    private static String DecryptStringFromBytesAes(String cipherTextString, byte[] key, byte[] IV)
    {
        byte[] cipherText = Base64.getDecoder().decode(cipherTextString.replace(" ", "+"));
        if (cipherText == null || cipherText.length <= 0)
            throw new IllegalArgumentException("plainText");
        if (key == null || key.length <= 0)
            throw new IllegalArgumentException("key");
        if (IV == null || IV.length <= 0)
            throw new IllegalArgumentException("IV");

        String plainText = null;
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
//            Cipher cipher = Cipher.getInstance("AES");

            SecretKeySpec secretKeySpec = new SecretKeySpec(key, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(IV);
            cipher.init(Cipher.DECRYPT_MODE, secretKeySpec, ivParameterSpec);
            plainText = new String(cipher.doFinal(cipherText), "UTF-8");

        } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
            e.printStackTrace();
        } catch (InvalidKeyException | InvalidAlgorithmParameterException |
                 IllegalBlockSizeException | BadPaddingException | UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }

        return plainText;
    }

//    public static String base64Encoder(String value)
//    {
//        byte[] byteKey = value.getBytes(StandardCharsets.UTF_8);
//        return Base64.getEncoder().encodeToString(byteKey);
//    }
}
