package com.henry.common.utils.iban;

/**
 * IBAN 结构校验。
 * 按 ISO 13616 的字符结构和 ISO 7064 MOD-97-10 计算校验位，不登记各国长度。
 * 不解析 BIC，不访问网络。不加新依赖，不使用 Android API。类不能实例化。
 */
public class IbanUtil {

    private static final int MIN_LENGTH = 15;
    private static final int MAX_LENGTH = 34;

    private IbanUtil() {
    }

    /**
     * 判断文本是不是结构合法且校验位正确的 IBAN。
     * 不 trim。开头或结尾是空格、制表符或其他 {@link Character#isWhitespace(char)} 空白时返回 false。
     * 只忽略中间的空格 {@code U+0020}。制表符、换行、不间断空格 U+00A0 都不是分隔符。
     * 去掉中间空格后转成大写再校验：长度必须是 15 到 34，前 2 位是 {@code A-Z}，接着 2 位是 {@code 0-9}，其余是 {@code A-Z} 或 {@code 0-9}。
     * 校验时把前 4 个字符移到末尾，{@code A=10} 到 {@code Z=35}，按 ISO 7064 MOD-97-10 逐位取模，余数为 1 才算合法。
     * null、空串、只含空白、非法字符、长度不对或校验失败时返回 false，不抛异常。
     * 大小写不敏感。不解析 BIC，不访问网络。
     *
     * @param text 待校验的文本，允许为 null
     * @return 合法 IBAN 时返回 true
     */
    public static boolean isValid(String text) {
        return canonical(text) != null;
    }

    /**
     * 把合法 IBAN 规范成去掉空格的大写形式。
     * 仅当 {@link #isValid(String)} 为 true 时返回该形式。
     * 否则抛出 {@link IllegalArgumentException}，不返回残缺结果。
     * 不改变 {@link #isValid(String)}：非法文本仍然返回 false，不抛异常。
     *
     * @param text IBAN 文本，必须能通过 {@link #isValid(String)}
     * @return 去掉空格后的大写 IBAN
     */
    public static String normalize(String text) {
        String canonical = canonical(text);
        if (canonical == null) {
            throw new IllegalArgumentException("iban is invalid");
        }
        return canonical;
    }

    private static String canonical(String text) {
        String compact = compact(text);
        if (compact == null || mod97(compact) != 1) {
            return null;
        }
        return compact;
    }

    private static String compact(String text) {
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
        if (compactLength < MIN_LENGTH || compactLength > MAX_LENGTH) {
            return null;
        }
        if (builder.charAt(0) < 'A' || builder.charAt(0) > 'Z'
                || builder.charAt(1) < 'A' || builder.charAt(1) > 'Z') {
            return null;
        }
        if (builder.charAt(2) < '0' || builder.charAt(2) > '9'
                || builder.charAt(3) < '0' || builder.charAt(3) > '9') {
            return null;
        }
        return builder.toString();
    }

    private static int mod97(String iban) {
        int remainder = absorb(iban, 4, iban.length(), 0);
        return absorb(iban, 0, 4, remainder);
    }

    private static int absorb(String iban, int from, int to, int remainder) {
        for (int i = from; i < to; i++) {
            char current = iban.charAt(i);
            if (current >= '0' && current <= '9') {
                remainder = (remainder * 10 + (current - '0')) % 97;
            } else {
                int value = current - 'A' + 10;
                remainder = (remainder * 10 + value / 10) % 97;
                remainder = (remainder * 10 + value % 10) % 97;
            }
        }
        return remainder;
    }
}
