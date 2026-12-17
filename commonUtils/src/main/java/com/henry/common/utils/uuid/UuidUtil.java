package com.henry.common.utils.uuid;

import java.util.UUID;
import java.util.regex.Pattern;

/**
 * 标准 UUID 文本。
 * 已发布的 1.0.6 没有这个类。不使用 Android API。
 */
public class UuidUtil {

    private static final Pattern UUID_TEXT = Pattern.compile(
            "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");

    private UuidUtil() {
    }

    /**
     * 生成随机 UUID 的标准文本。
     * 固定为 36 个字符，小写十六进制，连字符位置是 8-4-4-4-12。
     *
     * @return 标准 UUID 文本
     */
    public static String random() {
        return UUID.randomUUID().toString();
    }

    /**
     * 判断文本是不是标准 UUID。
     * 必须带连字符，分段长度是 8-4-4-4-12，十六进制不区分大小写。
     * text 为 null、空串、缺少连字符或长度不对时返回 false，不抛异常。
     *
     * @param text 允许为 null
     * @return 符合标准格式时返回 true
     */
    public static boolean isValid(String text) {
        return text != null && UUID_TEXT.matcher(text).matches();
    }

    /**
     * 判断文本是不是全 0 的标准 UUID。
     * 必须先通过 {@link #isValid(String)}：带连字符，分段 8-4-4-4-12。
     * 十六进制位全部是 {@code 0} 时返回 true，大小写不敏感，但全 0 没有字母。
     * null、空串、缺少连字符或任一非 0 十六进制位返回 false，不抛异常。
     * 不修改 {@link #isValid(String)}。无连字符的 32 个 0 仍然返回 false。
     *
     * @param text 允许为 null
     * @return 标准全 0 UUID 时返回 true
     */
    public static boolean isNil(String text) {
        if (!isValid(text)) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if (current != '-' && current != '0') {
                return false;
            }
        }
        return true;
    }

    /**
     * 把 UUID 文本规范成与 {@link #random()} 相同的形式：36 个字符、小写十六进制、连字符位置是 8-4-4-4-12。
     * 接受两种输入：{@link #isValid(String)} 接受的带连字符形式（大小写不敏感），
     * 以及恰好 32 位十六进制且没有任何连字符的文本（大小写不敏感）。
     * null、空串、只含空白、长度或字符不合法、连字符位置不对时抛出 {@link IllegalArgumentException}。
     * 不 trim。不改写连字符位置错误的文本。
     * 不修改 {@link #isValid(String)}：无连字符的 32 位文本仍然不是合法 UUID。
     * 本方法成功返回的文本可以通过 {@link #isValid(String)}。
     *
     * @param text 待规范的 UUID 文本，不能为 null
     * @return 小写、带连字符的标准 UUID 文本
     */
    public static String normalize(String text) {
        if (isValid(text)) {
            return toLowerHex(text);
        }
        if (text != null && text.length() == 32 && isHex(text)) {
            return toLowerHex(text.substring(0, 8))
                    + "-"
                    + toLowerHex(text.substring(8, 12))
                    + "-"
                    + toLowerHex(text.substring(12, 16))
                    + "-"
                    + toLowerHex(text.substring(16, 20))
                    + "-"
                    + toLowerHex(text.substring(20, 32));
        }
        throw new IllegalArgumentException("uuid is invalid");
    }

    /**
     * 把 UUID 文本收成 32 位小写十六进制，不含连字符。
     * 接受的输入与 {@link #normalize(String)} 相同：{@link #isValid(String)} 接受的带连字符形式（大小写不敏感），
     * 以及恰好 32 位十六进制且没有任何连字符的文本（大小写不敏感）。
     * null、空串、只含空白、长度或字符不合法、连字符位置不对时抛出 {@link IllegalArgumentException}。不 trim。
     * 不修改 {@link #isValid(String)}：无连字符的 32 位文本仍然不是合法 UUID。不修改 {@link #normalize(String)}。
     *
     * @param text 待转换的 UUID 文本，不能为 null
     * @return 32 位小写十六进制
     */
    public static String toCompact(String text) {
        String normalized = normalize(text);
        return normalized.substring(0, 8)
                + normalized.substring(9, 13)
                + normalized.substring(14, 18)
                + normalized.substring(19, 23)
                + normalized.substring(24, 36);
    }

    /**
     * 返回 UUID 第三组的高 4 位，也就是版本半字节。
     * 标准文本 {@code xxxxxxxx-xxxx-Mxxx-xxxx-xxxxxxxxxxxx} 里的 {@code M} 转成 0 到 15。
     * 接受的输入与 {@link #normalize(String)} 相同：{@link #isValid(String)} 接受的带连字符形式，
     * 以及恰好 32 位十六进制且没有连字符的文本。大小写不敏感。
     * 全 0 的 nil UUID 返回 0。版本半字节是 {@code f} 时返回 15。本方法不检查 variant，也不限制版本必须是 1 到 5。
     * null、空串、只含空白、长度或字符不合法、连字符位置不对时抛出 {@link IllegalArgumentException}。不 trim。
     * 不修改 {@link #isValid(String)}：无连字符的 32 位文本仍然不是合法 UUID。也不修改 {@link #normalize(String)} 和 {@link #toCompact(String)}。
     *
     * @param text 待读取的 UUID 文本，不能为 null
     * @return 0 到 15 的版本半字节
     */
    public static int version(String text) {
        String normalized = normalize(text);
        char digit = normalized.charAt(14);
        if (digit >= '0' && digit <= '9') {
            return digit - '0';
        }
        return digit - 'a' + 10;
    }

    /**
     * 返回 UUID 的变体。
     * 标准文本第四组的高半字节：高位是 0 时返回 0，高两位是 {@code 10} 时返回 2，
     * 高三位是 {@code 110} 时返回 6，高三位是 {@code 111} 时返回 7。
     * 接受的输入与 {@link #version(String)} 相同。全 0 的 nil UUID 返回 0。
     * null、空串或格式不合法时抛出 {@link IllegalArgumentException}。不 trim。
     * 不修改 {@link #version(String)} 和 {@link #isNil(String)}。
     *
     * @param text 待读取的 UUID 文本，不能为 null
     * @return 0、2、6 或 7
     */
    public static int variant(String text) {
        String normalized = normalize(text);
        char digit = normalized.charAt(19);
        int nibble = digit <= '9' ? digit - '0' : digit - 'a' + 10;
        if ((nibble & 0x8) == 0) {
            return 0;
        }
        if ((nibble & 0xC) == 0x8) {
            return 2;
        }
        if ((nibble & 0xE) == 0xC) {
            return 6;
        }
        return 7;
    }

    private static boolean isHex(String text) {
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            boolean digit = current >= '0' && current <= '9';
            boolean lower = current >= 'a' && current <= 'f';
            boolean upper = current >= 'A' && current <= 'F';
            if (!digit && !lower && !upper) {
                return false;
            }
        }
        return true;
    }

    private static String toLowerHex(String text) {
        StringBuilder builder = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if (current >= 'A' && current <= 'Z') {
                current = (char) (current + ('a' - 'A'));
            }
            builder.append(current);
        }
        return builder.toString();
    }
}
