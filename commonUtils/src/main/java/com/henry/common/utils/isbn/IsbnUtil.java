package com.henry.common.utils.isbn;

/**
 * ISBN-10 与 ISBN-13 校验，以及 ISBN-10 与 978 前缀 ISBN-13 的互相转换。
 * 979 前缀的 ISBN-13 不能转成 ISBN-10。
 * 允许去掉连字符和内部空格后再判断，不 trim 首尾空格，也不折叠其他空白。
 * 不使用 Android API。类不能实例化。
 */
public class IsbnUtil {

    private IsbnUtil() {
    }

    /**
     * 判断文本是不是合法的 ISBN-10 或 ISBN-13。
     * 允许内嵌的 {@code -} 和空格。不 trim 首尾：以空格开头或结尾时返回 false。
     * 去掉全部 {@code -} 和其余空格后再校验。制表符、换行和其他空白不是分隔符。
     * null、空串、去掉分隔符后长度不是 10 或 13、含非法字符时返回 false，不抛异常。
     * ISBN-10 的前 9 位是数字，最后一位是数字或 {@code X}/{@code x}（值为 10），权重 10 到 1，和为 11 的倍数。
     * ISBN-13 必须是 13 位数字，前缀是 {@code 978} 或 {@code 979}，权重从左起交替为 1 和 3，和为 10 的倍数。
     * 不接受 9 位无校验本、前缀不是 978/979 的号码，以及错误校验位。
     *
     * @param text 待校验的文本，允许为 null
     * @return 合法 ISBN-10 或 ISBN-13 时返回 true
     */
    public static boolean isValid(String text) {
        return canonical(text) != null;
    }

    /**
     * 按与 {@link #isValid(String)} 相同的规则识别 ISBN，并返回 13 位数字。
     * 已经是合法 ISBN-13 时，返回去掉分隔符的 13 位数字，不加连字符。
     * 合法 ISBN-10 转成 {@code 978} 加上前 9 位数字，再加新的 ISBN-13 校验位。
     * 非法输入抛出 {@link IllegalArgumentException}。不改变 {@link #isValid(String)} 的规则。
     *
     * @param text 待转换的文本，必须是合法 ISBN
     * @return 13 位数字，不含连字符或空格
     */
    public static String toIsbn13(String text) {
        String canonical = canonical(text);
        if (canonical == null) {
            throw new IllegalArgumentException("isbn is invalid");
        }
        if (canonical.length() == 13) {
            return canonical;
        }
        String body = "978" + canonical.substring(0, 9);
        int sum = 0;
        for (int i = 0; i < body.length(); i++) {
            int weight = (i % 2 == 0) ? 1 : 3;
            sum += (body.charAt(i) - '0') * weight;
        }
        int check = (10 - (sum % 10)) % 10;
        return body + (char) ('0' + check);
    }

    /**
     * 按与 {@link #isValid(String)} 相同的规则识别 ISBN，并返回 10 位 ISBN-10。
     * 已经是合法 ISBN-10 时，返回去掉分隔符的 10 位文本，校验位 {@code x} 会写成大写 {@code X}。
     * 合法且前缀为 {@code 978} 的 ISBN-13，去掉 {@code 978} 后用前 9 位重算 ISBN-10 校验位。
     * 前缀为 {@code 979} 的合法 ISBN-13 不能转换，抛出 {@link IllegalArgumentException}。
     * 其他非法输入同样抛出 {@link IllegalArgumentException}，不返回残缺号码。
     * 不改变 {@link #isValid(String)} 和 {@link #toIsbn13(String)}。
     *
     * @param text 待转换的文本，必须是可转换的合法 ISBN
     * @return 10 位 ISBN-10，不含连字符或空格；校验位为 10 时用大写 {@code X}
     */
    public static String toIsbn10(String text) {
        String canonical = canonical(text);
        if (canonical == null) {
            throw new IllegalArgumentException("isbn is invalid");
        }
        String body9;
        if (canonical.length() == 10) {
            body9 = canonical.substring(0, 9);
        } else if (canonical.charAt(2) == '8') {
            body9 = canonical.substring(3, 12);
        } else {
            throw new IllegalArgumentException("isbn cannot be converted to isbn-10");
        }
        return body9 + isbn10Check(body9);
    }

    private static char isbn10Check(String body9) {
        int sum = 0;
        for (int i = 0; i < 9; i++) {
            sum += (body9.charAt(i) - '0') * (10 - i);
        }
        int check = (11 - (sum % 11)) % 11;
        if (check == 10) {
            return 'X';
        }
        return (char) ('0' + check);
    }

    private static String canonical(String text) {
        if (text == null || text.length() == 0) {
            return null;
        }
        if (text.charAt(0) == ' ' || text.charAt(text.length() - 1) == ' ') {
            return null;
        }
        StringBuilder builder = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if (current == '-' || current == ' ') {
                continue;
            }
            builder.append(current);
        }
        String body = builder.toString();
        if (body.length() == 10 && isValidIsbn10(body)) {
            return body;
        }
        if (body.length() == 13 && isValidIsbn13(body)) {
            return body;
        }
        return null;
    }

    private static boolean isValidIsbn10(String text) {
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            int value = isbn10Value(text.charAt(i), i == 9);
            if (value < 0) {
                return false;
            }
            sum += value * (10 - i);
        }
        return sum % 11 == 0;
    }

    private static int isbn10Value(char current, boolean allowX) {
        if (current >= '0' && current <= '9') {
            return current - '0';
        }
        if (allowX && (current == 'X' || current == 'x')) {
            return 10;
        }
        return -1;
    }

    private static boolean isValidIsbn13(String text) {
        if (text.charAt(0) != '9' || text.charAt(1) != '7'
                || (text.charAt(2) != '8' && text.charAt(2) != '9')) {
            return false;
        }
        int sum = 0;
        for (int i = 0; i < 13; i++) {
            char current = text.charAt(i);
            if (current < '0' || current > '9') {
                return false;
            }
            int weight = (i % 2 == 0) ? 1 : 3;
            sum += (current - '0') * weight;
        }
        return sum % 10 == 0;
    }
}
