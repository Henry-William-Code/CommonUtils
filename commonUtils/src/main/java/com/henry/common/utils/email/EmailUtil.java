package com.henry.common.utils.email;

/**
 * 实用的邮箱格式判断。不是完整的 RFC 5322。
 * 不识别显示名、引号局部、尖括号、注释和 IP 字面量域名，也不把国际化域名当邮箱。
 * 不使用 Android API。类不能实例化。
 */
public class EmailUtil {

    private EmailUtil() {
    }

    /**
     * 判断文本是不是本类接受的邮箱。
     * 必须恰好有一个 {@code @}，且 {@code @} 两侧都非空。
     * local 只允许 ASCII 字母、数字和 {@code . _ % + -}。
     * domain 只允许 ASCII 字母、数字和 {@code . -}，并且至少含一个点。
     * local 和 domain 都不能以点开头或结尾，也不能出现连续点。
     * 连字符可以出现在标签首尾；本方法只限制点的位置。
     * 不含空白、回车或换行。不 trim。null 和空串返回 false。
     * 不支持显示名（{@code Name <a@b.com>}）、引号局部（{@code "a"@b.com}）、
     * 尖括号、注释（{@code a(b)@c.com}）和 IP 字面量域名（{@code a@[127.0.0.1]}）。
     * 不抛异常。
     *
     * @param text 待判断的文本，允许为 null
     * @return 符合上述规则时返回 true
     */
    public static boolean isValid(String text) {
        if (text == null || text.length() == 0) {
            return false;
        }
        int at = text.indexOf('@');
        if (at <= 0 || at != text.lastIndexOf('@') || at == text.length() - 1) {
            return false;
        }
        return isLocal(text.substring(0, at)) && isDomain(text.substring(at + 1));
    }

    /**
     * 返回邮箱里 {@code @} 之后的域名。
     * 仅当 {@link #isValid(String)} 为 true 时返回 {@code @} 右侧的原文，保留大小写。
     * 否则返回空串。不抛异常，也不 trim。
     *
     * @param email 待解析的文本，允许为 null
     * @return 合法邮箱的域名；不合法时返回空串
     */
    public static String domain(String email) {
        if (!isValid(email)) {
            return "";
        }
        return email.substring(email.indexOf('@') + 1);
    }

    /**
     * 返回邮箱里 {@code @} 之前的 local 部分。
     * 仅当 {@link #isValid(String)} 为 true 时返回 {@code @} 左侧的原文，保留大小写。
     * 否则返回空串。不抛异常，也不 trim。
     * 不修改 {@link #isValid(String)} 和 {@link #domain(String)}。
     *
     * @param email 待解析的文本，允许为 null
     * @return 合法邮箱的 local 部分；不合法时返回空串
     */
    public static String local(String email) {
        if (!isValid(email)) {
            return "";
        }
        return email.substring(0, email.indexOf('@'));
    }

    /**
     * 把合法邮箱的域名转成小写，local 部分保持原样。
     * 只把域名里的 {@code A-Z} 看成小写，不处理 Unicode 大小写。
     * {@link #isValid(String)} 为 false 时返回空串，不抛异常，也不 trim。
     * 域名本来没有大写字母时返回原字符串。
     * 不修改 {@link #isValid(String)}、{@link #domain(String)} 和 {@link #local(String)}。
     *
     * @param email 待规范化的文本，允许为 null
     * @return 域名小写后的邮箱；不合法时返回空串
     */
    public static String normalize(String email) {
        if (!isValid(email)) {
            return "";
        }
        int at = email.indexOf('@');
        for (int i = at + 1; i < email.length(); i++) {
            char current = email.charAt(i);
            if (current >= 'A' && current <= 'Z') {
                StringBuilder out = new StringBuilder(email.length());
                out.append(email, 0, i);
                out.append((char) (current + ('a' - 'A')));
                for (int j = i + 1; j < email.length(); j++) {
                    char next = email.charAt(j);
                    if (next >= 'A' && next <= 'Z') {
                        next = (char) (next + ('a' - 'A'));
                    }
                    out.append(next);
                }
                return out.toString();
            }
        }
        return email;
    }

    private static boolean isLocal(String local) {
        if (hasEdgeOrDoubleDot(local)) {
            return false;
        }
        for (int i = 0; i < local.length(); i++) {
            if (!isLocalChar(local.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean isDomain(String domain) {
        if (domain.indexOf('.') < 0 || hasEdgeOrDoubleDot(domain)) {
            return false;
        }
        for (int i = 0; i < domain.length(); i++) {
            if (!isDomainChar(domain.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean hasEdgeOrDoubleDot(String text) {
        if (text.length() == 0) {
            return true;
        }
        if (text.charAt(0) == '.' || text.charAt(text.length() - 1) == '.') {
            return true;
        }
        boolean previousDot = false;
        for (int i = 0; i < text.length(); i++) {
            boolean dot = text.charAt(i) == '.';
            if (dot && previousDot) {
                return true;
            }
            previousDot = dot;
        }
        return false;
    }

    private static boolean isLocalChar(char current) {
        return isAsciiLetterOrDigit(current)
                || current == '.'
                || current == '_'
                || current == '%'
                || current == '+'
                || current == '-';
    }

    private static boolean isDomainChar(char current) {
        return isAsciiLetterOrDigit(current) || current == '.' || current == '-';
    }

    private static boolean isAsciiLetterOrDigit(char current) {
        return (current >= 'A' && current <= 'Z')
                || (current >= 'a' && current <= 'z')
                || (current >= '0' && current <= '9');
    }
}
