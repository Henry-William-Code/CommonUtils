package com.henry.common.utils.money;

/**
 * 十进制金额和最小货币单位之间的换算。
 * 不用浮点，也不做四舍五入。已发布的 1.0.11 没有这个类。
 */
public class MoneyUtil {

    private static final long[] POW10 = {
            1L,
            10L,
            100L,
            1000L,
            10000L,
            100000L,
            1000000L,
            10000000L,
            100000000L
    };

    private MoneyUtil() {
    }

    /**
     * 把十进制金额换成最小单位。
     * scale 是小数位数，只能是 0 到 8。{@code toMinor("12.34", 2)} 是 1234，{@code toMinor("1.2", 2)} 是 120。
     * 允许首尾空白和可选的 ASCII {@code +}、{@code -}。必须有至少一位整数。小数位少于 scale 时在末尾补 0。
     * 小数位多于 scale、出现第二个点、千分位、字母或中间空格时抛出 {@link IllegalArgumentException}，不四舍五入。
     * 结果超出 long，或 scale 不在 0 到 8 时同样抛出 {@link IllegalArgumentException}。
     * {@code -0}、{@code -0.00} 返回 0。
     *
     * @param amount 十进制金额，不能为 null
     * @param scale  小数位数，0 到 8
     * @return 最小单位
     */
    public static long toMinor(String amount, int scale) {
        factor(scale);
        if (amount == null) {
            throw new IllegalArgumentException("amount is empty");
        }
        String text = trim(amount);
        if (text.length() == 0) {
            throw new IllegalArgumentException("amount is empty");
        }
        int index = 0;
        boolean negative = false;
        char first = text.charAt(0);
        if (first == '+' || first == '-') {
            negative = first == '-';
            index = 1;
        }
        int integerStart = index;
        while (index < text.length() && isDigit(text.charAt(index))) {
            index++;
        }
        if (index == integerStart) {
            throw new IllegalArgumentException("amount is invalid");
        }
        String integerDigits = text.substring(integerStart, index);
        String fractionDigits = "";
        if (index < text.length() && text.charAt(index) == '.') {
            int fractionStart = index + 1;
            index = fractionStart;
            while (index < text.length() && isDigit(text.charAt(index))) {
                index++;
            }
            if (index == fractionStart || index - fractionStart > scale) {
                throw new IllegalArgumentException("amount is invalid");
            }
            fractionDigits = text.substring(fractionStart, index);
        }
        if (index != text.length()) {
            throw new IllegalArgumentException("amount is invalid");
        }
        StringBuilder digits = new StringBuilder(integerDigits);
        digits.append(fractionDigits);
        for (int i = fractionDigits.length(); i < scale; i++) {
            digits.append('0');
        }
        return parseSigned(digits.toString(), negative);
    }

    /**
     * 把最小单位写成十进制金额。
     * scale 只能是 0 到 8。scale 为 0 时不写小数点。
     * 小数部分按 scale 补前导零。{@code fromMinor(5, 2)} 是 {@code 0.05}，{@code fromMinor(-5, 2)} 是 {@code -0.05}。
     * 不写千分位，也不去掉小数末尾的 0。{@code fromMinor(100, 2)} 是 {@code 1.00}。
     * 对任意能放进 long 的 minor，{@code toMinor(fromMinor(minor, scale), scale)} 等于 minor。
     *
     * @param minor 最小单位
     * @param scale 小数位数，0 到 8
     * @return 十进制金额
     */
    public static String fromMinor(long minor, int scale) {
        long factor = factor(scale);
        if (minor == Long.MIN_VALUE) {
            String digits = "9223372036854775808";
            if (scale == 0) {
                return "-" + digits;
            }
            int split = digits.length() - scale;
            return "-" + digits.substring(0, split) + "." + digits.substring(split);
        }
        if (scale == 0) {
            return Long.toString(minor);
        }
        boolean negative = minor < 0L;
        long absolute = negative ? -minor : minor;
        long whole = absolute / factor;
        long fraction = absolute % factor;
        StringBuilder out = new StringBuilder();
        if (negative && absolute != 0L) {
            out.append('-');
        }
        out.append(whole);
        out.append('.');
        String digits = Long.toString(fraction);
        for (int i = digits.length(); i < scale; i++) {
            out.append('0');
        }
        out.append(digits);
        return out.toString();
    }

    private static long parseSigned(String digits, boolean negative) {
        int start = 0;
        while (start < digits.length() - 1 && digits.charAt(start) == '0') {
            start++;
        }
        if (negative) {
            long value = 0L;
            for (int i = start; i < digits.length(); i++) {
                int digit = digits.charAt(i) - '0';
                if (value < Long.MIN_VALUE / 10L) {
                    throw new IllegalArgumentException("amount overflows");
                }
                value *= 10L;
                if (value < Long.MIN_VALUE + digit) {
                    throw new IllegalArgumentException("amount overflows");
                }
                value -= digit;
            }
            return value;
        }
        long value = 0L;
        for (int i = start; i < digits.length(); i++) {
            int digit = digits.charAt(i) - '0';
            if (value > (Long.MAX_VALUE - digit) / 10L) {
                throw new IllegalArgumentException("amount overflows");
            }
            value = value * 10L + digit;
        }
        return value;
    }

    private static long factor(int scale) {
        if (scale < 0 || scale >= POW10.length) {
            throw new IllegalArgumentException("scale is invalid");
        }
        return POW10[scale];
    }

    private static String trim(String text) {
        int start = 0;
        int end = text.length();
        while (start < end && Character.isWhitespace(text.charAt(start))) {
            start++;
        }
        while (end > start && Character.isWhitespace(text.charAt(end - 1))) {
            end--;
        }
        return text.substring(start, end);
    }

    private static boolean isDigit(char current) {
        return current >= '0' && current <= '9';
    }
}
