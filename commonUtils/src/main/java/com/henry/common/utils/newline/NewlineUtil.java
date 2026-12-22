package com.henry.common.utils.newline;

/**
 * 统一换行符。只处理 CR 和 LF，不改其他字符。
 * 已发布的 1.0.13 没有这个类。不使用 Android API。
 */
public class NewlineUtil {

    private NewlineUtil() {
    }

    /**
     * 把 CR 和 CRLF 收成 LF。
     * {@code toLf("a\r\nb")} 是 {@code a\nb}，单独的 CR 也变成 LF。
     * 文本里没有 CR 时返回原字符串。null 返回 null。不 trim。
     *
     * @param text 原文，允许为 null
     * @return LF 换行的文本；text 为 null 时返回 null
     */
    public static String toLf(String text) {
        if (text == null || text.indexOf('\r') < 0) {
            return text;
        }
        StringBuilder out = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if (current == '\r') {
                out.append('\n');
                if (i + 1 < text.length() && text.charAt(i + 1) == '\n') {
                    i++;
                }
            } else {
                out.append(current);
            }
        }
        return out.toString();
    }

    /**
     * 把 CR、LF 和 CRLF 收成 CRLF。
     * 已经是 CRLF 的一段保持一对，不会变成 CR CR LF。
     * {@code toCrlf("a\nb")} 是 {@code a\r\nb}。没有 CR 或 LF 时返回原字符串。
     * null 返回 null。不 trim。不修改 {@link #toLf(String)}。
     *
     * @param text 原文，允许为 null
     * @return CRLF 换行的文本；text 为 null 时返回 null
     */
    public static String toCrlf(String text) {
        if (text == null) {
            return null;
        }
        boolean canonical = true;
        StringBuilder out = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if (current == '\r') {
                out.append('\r');
                out.append('\n');
                if (i + 1 < text.length() && text.charAt(i + 1) == '\n') {
                    i++;
                } else {
                    canonical = false;
                }
            } else if (current == '\n') {
                out.append('\r');
                out.append('\n');
                canonical = false;
            } else {
                out.append(current);
            }
        }
        if (canonical) {
            return text;
        }
        return out.toString();
    }
}
