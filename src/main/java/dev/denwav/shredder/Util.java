package dev.denwav.shredder;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

class Util {

    static MessageDigest sha256Digest = getSha256Digest();
    private static MessageDigest getSha256Digest() {
        try {
            return MessageDigest.getInstance("SHA-256");
        } catch (final NoSuchAlgorithmException e) {
            throw new RuntimeException("Could not create hashing instance", e);
        }
    }

    static byte[] fromHex(final String s) {
        if (s.length() % 2 != 0) {
            throw new IllegalArgumentException("Length of hex " + s + " must be divisible by two");
        }
        try {
            final byte[] bytes = new byte[s.length() / 2];
            for (int i = 0; i < bytes.length; i++) {
                final char left = s.charAt(i * 2);
                final char right = s.charAt(i * 2 + 1);
                final byte b = (byte) ((getHexValue(left) << 4) | (getHexValue(right) & 0xF));
                bytes[i] = b;
            }
            return bytes;
        } catch (final Exception e) {
            throw new IllegalArgumentException("Cannot convert non-hex string: " + s);
        }
    }

    private static int getHexValue(final char c) {
        final int i = Character.digit(c, 16);
        if (i < 0) {
            throw new IllegalArgumentException("Invalid hex char: " + c);
        }
        return i;
    }
}
