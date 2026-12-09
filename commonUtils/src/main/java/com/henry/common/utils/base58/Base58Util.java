package com.henry.common.utils.base58;

import com.henry.common.utils.string.StringUtil;

/**
 * Bitcoin Base58。字母表去掉了 {@code 0}、{@code O}、{@code I} 和 {@code l}。
 * 不是 Base58Check，不算校验和。也不是 Base32 或 Base64。
 * 已发布的 1.0.11 没有这个类。不使用 Android API。
 */
public class Base58Util {

    private static final char[] ALPHABET = "123456789ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz"
            .toCharArray();
    private static final int[] DECODE = new int[128];

    static {
        for (int i = 0; i < DECODE.length; i++) {
            DECODE[i] = -1;
        }
        for (int i = 0; i < ALPHABET.length; i++) {
            DECODE[ALPHABET[i]] = i;
        }
    }

    private Base58Util() {
    }

    /**
     * 把字节编成 Base58。
     * data 为 null 或长度为 0 时返回空串。
     * 每个前导 0 字节写成一个 {@code 1}。其余字节按无符号大整数转成字母表。
     * 不附加 4 字节校验和。对任意非 null 的 data，{@code decode(encode(data))} 的内容与 data 相同。
     *
     * @param data 原始字节，允许为 null
     * @return Base58 文本；没有内容时返回空串
     */
    public static String encode(byte[] data) {
        if (data == null || data.length == 0) {
            return "";
        }
        int zeros = 0;
        while (zeros < data.length && data[zeros] == 0) {
            zeros++;
        }
        byte[] copy = new byte[data.length];
        System.arraycopy(data, 0, copy, 0, data.length);
        char[] encoded = new char[data.length * 2];
        int length = 0;
        int start = zeros;
        while (start < copy.length) {
            int remainder = 0;
            for (int i = start; i < copy.length; i++) {
                int accumulator = (remainder << 8) | (copy[i] & 0xff);
                copy[i] = (byte) (accumulator / 58);
                remainder = accumulator % 58;
            }
            encoded[length++] = ALPHABET[remainder];
            while (start < copy.length && copy[start] == 0) {
                start++;
            }
        }
        char[] out = new char[zeros + length];
        for (int i = 0; i < zeros; i++) {
            out[i] = '1';
        }
        for (int i = 0; i < length; i++) {
            out[zeros + i] = encoded[length - 1 - i];
        }
        return new String(out);
    }

    /**
     * 把 Base58 解回字节。
     * text 为 null、空串或只含空白时返回长度为 0 的新数组。空白规则与 {@link StringUtil#isBlank(String)} 相同。
     * 前导 {@code 1} 还原成前导 0 字节。
     * 不 trim 非空白文本。出现空格、{@code 0}、{@code O}、{@code I}、{@code l} 或其他字母表外字符时抛出 {@link IllegalArgumentException}，不返回截断结果。
     * 不校验 Base58Check 的校验和。
     *
     * @param text Base58 文本，允许为 null
     * @return 解码后的新数组
     */
    public static byte[] decode(String text) {
        if (StringUtil.isBlank(text)) {
            return new byte[0];
        }
        int zeros = 0;
        while (zeros < text.length() && text.charAt(zeros) == '1') {
            zeros++;
        }
        byte[] copy = new byte[text.length()];
        int length = 0;
        for (int i = zeros; i < text.length(); i++) {
            char current = text.charAt(i);
            int value = current < DECODE.length ? DECODE[current] : -1;
            if (value < 0) {
                throw new IllegalArgumentException("base58 is invalid");
            }
            int carry = value;
            for (int j = 0; j < length; j++) {
                carry += (copy[j] & 0xff) * 58;
                copy[j] = (byte) carry;
                carry >>= 8;
            }
            while (carry > 0) {
                copy[length++] = (byte) carry;
                carry >>= 8;
            }
        }
        byte[] out = new byte[zeros + length];
        for (int i = 0; i < length; i++) {
            out[zeros + i] = copy[length - 1 - i];
        }
        return out;
    }
}
