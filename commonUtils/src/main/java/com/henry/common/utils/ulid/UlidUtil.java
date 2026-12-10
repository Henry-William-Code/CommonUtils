package com.henry.common.utils.ulid;

import java.security.SecureRandom;

/**
 * ULID 文本。26 位 Crockford Base32，前 10 位是 48 位毫秒时间，后 16 位是随机数。
 * 不是 UUID，也不计算校验位。已发布的 1.0.11 没有这个类。
 */
public class UlidUtil {

    private static final char[] ALPHABET = "0123456789ABCDEFGHJKMNPQRSTVWXYZ".toCharArray();
    private static final int[] DECODE = new int[128];
    private static final SecureRandom RANDOM = new SecureRandom();

    static {
        for (int i = 0; i < DECODE.length; i++) {
            DECODE[i] = -1;
        }
        for (int i = 0; i < ALPHABET.length; i++) {
            DECODE[ALPHABET[i]] = i;
            if (ALPHABET[i] >= 'A' && ALPHABET[i] <= 'Z') {
                DECODE[ALPHABET[i] + ('a' - 'A')] = i;
            }
        }
    }

    private UlidUtil() {
    }

    /**
     * 生成一个 ULID。
     * 时间取 {@link System#currentTimeMillis()} 的低 48 位，随机部分是 80 位。
     * 结果固定 26 个大写 Crockford Base32 字符，不含连字符。
     * 字母表没有 {@code I}、{@code L}、{@code O}、{@code U}。返回值可以通过 {@link #isValid(String)}。
     *
     * @return 新的 ULID 文本
     */
    public static String random() {
        byte[] data = new byte[16];
        long time = System.currentTimeMillis() & 0xffffffffffffL;
        data[0] = (byte) (time >>> 40);
        data[1] = (byte) (time >>> 32);
        data[2] = (byte) (time >>> 24);
        data[3] = (byte) (time >>> 16);
        data[4] = (byte) (time >>> 8);
        data[5] = (byte) time;
        byte[] entropy = new byte[10];
        RANDOM.nextBytes(entropy);
        System.arraycopy(entropy, 0, data, 6, entropy.length);
        return encode(data);
    }

    /**
     * 判断文本是不是规范 ULID。
     * 必须恰好 26 个字符，只用 Crockford 字母表，大小写不敏感。
     * 不接受 {@code I}、{@code L}、{@code O}、{@code U} 及其小写，也不把它们当成 1 或 0。
     * 第一位对应 48 位时间的高位，只能是 {@code 0-7}。不带连字符，不 trim。
     * null、空串、长度不对、非法字符或第一位超出 {@code 0-7} 时返回 false，不抛异常。
     *
     * @param text 允许为 null
     * @return 规范 ULID 时返回 true
     */
    public static boolean isValid(String text) {
        if (text == null || text.length() != 26) {
            return false;
        }
        int first = decode(text.charAt(0));
        if (first < 0 || first > 7) {
            return false;
        }
        for (int i = 1; i < text.length(); i++) {
            if (decode(text.charAt(i)) < 0) {
                return false;
            }
        }
        return true;
    }

    private static String encode(byte[] data) {
        char[] out = new char[26];
        int buffer = 0;
        int bits = 2;
        int index = 0;
        for (int i = 0; i < data.length; i++) {
            buffer = (buffer << 8) | (data[i] & 0xff);
            bits += 8;
            while (bits >= 5) {
                bits -= 5;
                out[index++] = ALPHABET[(buffer >>> bits) & 31];
                buffer &= (1 << bits) - 1;
            }
        }
        return new String(out);
    }

    private static int decode(char current) {
        if (current >= DECODE.length) {
            return -1;
        }
        return DECODE[current];
    }
}
