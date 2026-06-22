package mobilehacking.kr.minishop;

import android.util.Base64;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class CryptoUtil {

    private static final byte[] XOR_KEY = {0x4D, 0x48, 0x4B, 0x52};
    private static final byte[] ENCRYPTED_VIP = {
            0x1B, 0x01, 0x1B, 0x7F, 0x1E, 0x00, 0x04, 0x02,
            0x60, 0x7A, 0x7B, 0x61, 0x7D
    };

    public static String encode(String input) {
        return Base64.encodeToString(input.getBytes(), Base64.NO_WRAP);
    }

    public static String decode(String input) {
        return new String(Base64.decode(input, Base64.NO_WRAP));
    }

    public static String decrypt(byte[] data) {
        byte[] result = new byte[data.length];
        for (int i = 0; i < data.length; i++) {
            result[i] = (byte) (data[i] ^ XOR_KEY[i % XOR_KEY.length]);
        }
        return new String(result);
    }

    public static boolean validateVipCoupon(String input) {
        return input.equals(decrypt(ENCRYPTED_VIP));
    }

    public static String md5(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("MD5");
            byte[] hash = digest.digest(input.getBytes());
            StringBuilder builder = new StringBuilder();
            for (byte value : hash) {
                builder.append(String.format("%02x", value));
            }
            return builder.toString();
        } catch (NoSuchAlgorithmException e) {
            return "";
        }
    }
}
