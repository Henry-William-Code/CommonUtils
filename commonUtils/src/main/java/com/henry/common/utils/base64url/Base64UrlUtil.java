package com.henry.common.utils.base64url;

/**
 * RFC 4648 的 URL 安全 Base64。字母表是 {@code A-Z a-z 0-9 - _}，编码带 {@code =} 填充。
 * 与 {@code Base64Util} 的标准字母表不同。已发布的 1.0.14 没有这个类。
 * 不使用 {@code java.util.Base64}，因为 minSdk 23 没有这个类。不使用 Android API。
 */
public class Base64UrlUtil {

    private static final char[] ALPHABET =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray();

    private Base64UrlUtil() {
    }

    /**
     * 把字节编成 URL 安全 Base64，并补上 {@code =}。
     * data 为 null 或空数组时返回空串。{@code encode("Man")} 对应 {@code TWFu}。
     * {@code encode(new byte[] {(byte) 0xfb, (byte) 0xff})} 是 {@code -_8=}。
     * 不修改 data。
     *
     * @param data 原始字节，允许为 null
     * @return 编码文本
     */
    public static String encode(byte[] data) {
        if (data == null || data.length == 0) {
            return "";
        }
        StringBuilder out = new StringBuilder(((data.length + 2) / 3) * 4);
        int i = 0;
        while (i + 2 < data.length) {
            int block = ((data[i] & 0xFF) << 16) | ((data[i + 1] & 0xFF) << 8) | (data[i + 2] & 0xFF);
            out.append(ALPHABET[(block >>> 18) & 63]);
            out.append(ALPHABET[(block >>> 12) & 63]);
            out.append(ALPHABET[(block >>> 6) & 63]);
            out.append(ALPHABET[block & 63]);
            i += 3;
        }
        int remain = data.length - i;
        if (remain == 1) {
            int block = (data[i] & 0xFF) << 16;
            out.append(ALPHABET[(block >>> 18) & 63]);
            out.append(ALPHABET[(block >>> 12) & 63]);
            out.append('=');
            out.append('=');
        } else if (remain == 2) {
            int block = ((data[i] & 0xFF) << 16) | ((data[i + 1] & 0xFF) << 8);
            out.append(ALPHABET[(block >>> 18) & 63]);
            out.append(ALPHABET[(block >>> 12) & 63]);
            out.append(ALPHABET[(block >>> 6) & 63]);
            out.append('=');
        }
        return out.toString();
    }

    /**
     * 把 URL 安全 Base64 解码成字节。
     * 接受带填充或不带填充的文本。空串返回空数组。
     * text 为 null、含标准 Base64 的 {@code +} 或 {@code /}、含空白、长度不合法，或填充位置不对时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #encode(byte[])}。
     *
     * @param text 编码文本，不能为 null
     * @return 解码后的字节
     */
    public static byte[] decode(String text) {
        if (text == null) {
            throw new IllegalArgumentException("text is null");
        }
        if (text.length() == 0) {
            return new byte[0];
        }
        int length = text.length();
        int pad = 0;
        if (text.charAt(length - 1) == '=') {
            pad++;
            if (length >= 2 && text.charAt(length - 2) == '=') {
                pad++;
            }
        }
        int dataLength = length - pad;
        if (pad > 0 && length % 4 != 0) {
            throw new IllegalArgumentException("base64url is invalid");
        }
        if (dataLength % 4 == 1) {
            throw new IllegalArgumentException("base64url is invalid");
        }
        int outLength = (dataLength * 6) / 8;
        byte[] out = new byte[outLength];
        int outIndex = 0;
        int buffer = 0;
        int bits = 0;
        for (int i = 0; i < dataLength; i++) {
            int value = decodeChar(text.charAt(i));
            buffer = (buffer << 6) | value;
            bits += 6;
            if (bits >= 8) {
                bits -= 8;
                out[outIndex] = (byte) ((buffer >>> bits) & 0xFF);
                outIndex++;
            }
        }
        if (pad == 1 && dataLength % 4 != 3) {
            throw new IllegalArgumentException("base64url is invalid");
        }
        if (pad == 2 && dataLength % 4 != 2) {
            throw new IllegalArgumentException("base64url is invalid");
        }
        if (bits > 0 && (buffer & ((1 << bits) - 1)) != 0) {
            throw new IllegalArgumentException("base64url is invalid");
        }
        return out;
    }

    private static int decodeChar(char current) {
        if (current >= 'A' && current <= 'Z') {
            return current - 'A';
        }
        if (current >= 'a' && current <= 'z') {
            return current - 'a' + 26;
        }
        if (current >= '0' && current <= '9') {
            return current - '0' + 52;
        }
        if (current == '-') {
            return 62;
        }
        if (current == '_') {
            return 63;
        }
        throw new IllegalArgumentException("base64url is invalid");
    }
}
