package com.henry.common.utils.bic;

/**
 * SWIFT BIC 结构校验。
 * 按 ISO 9362 的 8 位或 11 位字符布局检查，并采用 SWIFT 对地点码的限制：地点码第一位不能是 {@code 0} 或 {@code 1}。
 * 不对照 SWIFT 名册，不把国家码查成 ISO 3166，也不解析 IBAN。不加新依赖，不使用 Android API。类不能实例化。
 */
public class BicUtil {

    private BicUtil() {
    }

    /**
     * 判断文本是不是结构合法的 SWIFT BIC。
     * 不 trim。开头或结尾是空格、制表符或其他 {@link Character#isWhitespace(char)} 空白时返回 false。
     * 只忽略中间的空格 {@code U+0020}。制表符、换行、不间断空格 U+00A0 都不是分隔符。
     * 去掉中间空格后转成大写，长度必须是 8 或 11。
     * 前 4 位是机构码 {@code A-Z}，接着 2 位是国家码 {@code A-Z}，再 2 位是地点码。
     * 地点码是字母或数字，但第一位不能是 {@code 0} 或 {@code 1}。第二位是 {@code 0}（测试 BIC）或 {@code 1}（未连接 SWIFT）仍然合法。
     * 11 位时末 3 位是分行码，字母或数字均可，{@code XXX} 不会被单独拒绝，也不会在 8 位时自动补上。
     * 国家码只检查是两个字母，不查 ISO 3166 代码表。
     * null、空串、只含空白、非法字符或结构不对时返回 false，不抛异常。大小写不敏感。
     *
     * @param text 待校验的文本，允许为 null
     * @return 结构合法的 BIC 时返回 true
     */
    public static boolean isValid(String text) {
        return canonical(text) != null;
    }

    /**
     * 把合法 BIC 规范成去掉空格的大写形式。
     * 仅当 {@link #isValid(String)} 为 true 时返回该形式。8 位保持 8 位，不补 {@code XXX}。
     * 否则抛出 {@link IllegalArgumentException}，不返回残缺结果。
     * 不改变 {@link #isValid(String)}：非法文本仍然返回 false，不抛异常。
     *
     * @param text BIC 文本，必须能通过 {@link #isValid(String)}
     * @return 去掉空格后的大写 BIC
     */
    public static String normalize(String text) {
        String canonical = canonical(text);
        if (canonical == null) {
            throw new IllegalArgumentException("bic is invalid");
        }
        return canonical;
    }

    private static String canonical(String text) {
        if (text == null || text.length() == 0) {
            return null;
        }
        int length = text.length();
        if (Character.isWhitespace(text.charAt(0)) || Character.isWhitespace(text.charAt(length - 1))) {
            return null;
        }
        StringBuilder builder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            char current = text.charAt(i);
            if (current == ' ') {
                continue;
            }
            if (current >= 'a' && current <= 'z') {
                builder.append((char) (current - 'a' + 'A'));
                continue;
            }
            if ((current >= 'A' && current <= 'Z') || (current >= '0' && current <= '9')) {
                builder.append(current);
                continue;
            }
            return null;
        }
        int compactLength = builder.length();
        if (compactLength != 8 && compactLength != 11) {
            return null;
        }
        for (int i = 0; i < 6; i++) {
            char current = builder.charAt(i);
            if (current < 'A' || current > 'Z') {
                return null;
            }
        }
        char locationFirst = builder.charAt(6);
        char locationSecond = builder.charAt(7);
        if (!isAlphanumeric(locationFirst) || !isAlphanumeric(locationSecond)) {
            return null;
        }
        if (locationFirst == '0' || locationFirst == '1') {
            return null;
        }
        for (int i = 8; i < compactLength; i++) {
            if (!isAlphanumeric(builder.charAt(i))) {
                return null;
            }
        }
        return builder.toString();
    }

    private static boolean isAlphanumeric(char current) {
        return (current >= 'A' && current <= 'Z') || (current >= '0' && current <= '9');
    }
}
