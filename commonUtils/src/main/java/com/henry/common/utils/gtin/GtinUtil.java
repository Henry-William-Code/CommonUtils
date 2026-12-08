package com.henry.common.utils.gtin;

/**
 * GS1 GTIN 校验位。覆盖 GTIN-8（EAN-8）、GTIN-12（UPC-A）、GTIN-13（EAN-13）和 GTIN-14。
 * 从右往左，校验位权重是 1，其左侧一位权重是 3，再往左交替为 1 和 3。加权和能被 10 整除才合法。
 * 这不是 Luhn：Luhn 把偶数位乘 2 后折成一位。本类不调用 {@code LuhnUtil}。
 * 长度 13 时，权重和 ISBN-13 相同，但本类不要求 978 或 979 前缀，也不去掉连字符或空格。
 * 因此带连字符的 ISBN 在这里非法，全 0 的 13 位数字是合法 GTIN，却不是合法 ISBN。本类不调用 {@code IsbnUtil}。
 * 不 trim。不加新依赖，不使用 Android API。类不能实例化。
 */
public class GtinUtil {

    private GtinUtil() {
    }

    /**
     * 判断文本是不是合法的 GTIN-8、GTIN-12、GTIN-13 或 GTIN-14。
     * 必须整段都是 {@code 0-9}，长度恰好是 8、12、13 或 14。前导零有意义，{@code 00000000} 合法。
     * 不 trim。空格、连字符、字母、正负号和全角数字都非法。
     * null、空串、长度不对或校验位错误时返回 false，不抛异常。
     *
     * @param text 待校验的数字串，允许为 null
     * @return 校验通过时返回 true
     */
    public static boolean isValid(String text) {
        if (!isAcceptedLength(text, true)) {
            return false;
        }
        int check = text.charAt(text.length() - 1) - '0';
        return check == checkDigitOf(text, text.length() - 1);
    }

    /**
     * 计算使完整号码通过 {@link #isValid(String)} 的校验位。
     * payload 必须只含 {@code 0-9}，长度恰好是 7、11、12 或 13，分别对应 GTIN-8、GTIN-12、GTIN-13、GTIN-14 去掉末位。
     * 对任意合法 payload，{@code isValid(payload + checkDigit(payload))} 为 true。
     * null、空串、含非数字、长度不是这四档，以及已经带校验位的 8、12、13、14 位号码，都抛出 {@link IllegalArgumentException}。
     * 不 trim，也不返回残缺号码。
     *
     * @param payload 不含校验位的数字串
     * @return 0 到 9 的校验位
     */
    public static int checkDigit(String payload) {
        if (!isAcceptedLength(payload, false)) {
            throw new IllegalArgumentException("gtin payload is invalid");
        }
        return checkDigitOf(payload, payload.length());
    }

    private static boolean isAcceptedLength(String text, boolean fullCode) {
        if (text == null || text.length() == 0 || !isDigits(text)) {
            return false;
        }
        int length = text.length();
        if (fullCode) {
            return length == 8 || length == 12 || length == 13 || length == 14;
        }
        return length == 7 || length == 11 || length == 12 || length == 13;
    }

    private static boolean isDigits(String text) {
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if (current < '0' || current > '9') {
                return false;
            }
        }
        return true;
    }

    /**
     * 计算前 digitCount 位的 GS1 校验位。这些位的最右侧权重是 3，因为再往右的校验位权重是 1。
     */
    private static int checkDigitOf(String digits, int digitCount) {
        int sum = 0;
        int weight = 3;
        for (int i = digitCount - 1; i >= 0; i--) {
            sum += (digits.charAt(i) - '0') * weight;
            weight = weight == 3 ? 1 : 3;
        }
        return (10 - (sum % 10)) % 10;
    }
}
