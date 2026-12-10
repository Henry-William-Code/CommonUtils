package com.henry.common.utils.e164;

/**
 * E.164 电话号码的基础文本校验。
 * 只接受带前导 {@code +} 的连续数字，不识别国家、区号、分机或括号。
 * 已发布的 1.0.11 没有这个类。不使用 Android API。
 */
public class E164Util {

    private E164Util() {
    }

    /**
     * 判断文本是不是基础 E.164 号码。
     * 必须以 {@code +} 开头，后面是 8 到 15 位数字，第一位数字是 {@code 1-9}。
     * 不 trim，不接受空格、连字符、括号、分机或前导零。
     * null、空串、缺 {@code +}、位数不对或含非数字时返回 false，不抛异常。
     *
     * @param text 允许为 null
     * @return 符合上述规则时返回 true
     */
    public static boolean isValid(String text) {
        return digitsOrNull(text) != null;
    }

    /**
     * 返回去掉前导 {@code +} 后的数字。
     * 规则与 {@link #isValid(String)} 相同。非法文本抛出 {@link IllegalArgumentException}，不返回截断结果。
     *
     * @param text E.164 文本，不能为非法文本
     * @return 8 到 15 位数字
     */
    public static String digits(String text) {
        String digits = digitsOrNull(text);
        if (digits == null) {
            throw new IllegalArgumentException("e164 is invalid");
        }
        return digits;
    }

    private static String digitsOrNull(String text) {
        if (text == null || text.length() < 9 || text.length() > 16 || text.charAt(0) != '+') {
            return null;
        }
        if (text.charAt(1) < '1' || text.charAt(1) > '9') {
            return null;
        }
        for (int i = 2; i < text.length(); i++) {
            char current = text.charAt(i);
            if (current < '0' || current > '9') {
                return null;
            }
        }
        return text.substring(1);
    }
}
