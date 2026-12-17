package com.henry.common.utils.convert;

import com.henry.common.utils.string.StringUtil;

/**
 * 把文本安全地转成整数。失败时返回调用方给出的默认值，不抛出解析异常。
 * 已发布的 1.0.2 没有这个类。不代替会抛异常的 {@code DecimalUtil.checkNumber}。
 */
public class ConvertUtil {

    private ConvertUtil() {
    }

    /**
     * 把十进制文本解析成 int。
     * null、空串、只含空白、非法格式或超出 int 范围时返回 defaultValue，不抛异常。
     * 空白规则与 {@link StringUtil#isBlank(String)} 相同。非空白文本会去掉首尾空白后再解析，中间的空格不接受。
     * 允许 ASCII 正负号，不接受小数点、千分位、十六进制前缀或全角数字。
     * 默认值可以是任意 int。文本无效且默认值恰好等于某个合法数字时，返回值无法区分“解析成功”和“使用了默认值”。
     *
     * @param text         十进制文本，允许为 null
     * @param defaultValue 无法解析时返回的值
     * @return 解析结果或 defaultValue
     */
    public static int parseInt(String text, int defaultValue) {
        Long parsed = parseDecimal(text);
        if (parsed == null || parsed.longValue() < Integer.MIN_VALUE || parsed.longValue() > Integer.MAX_VALUE) {
            return defaultValue;
        }
        return parsed.intValue();
    }

    /**
     * 判断文本能否按 {@link #parseInt(String, int)} 的数字规则解析成 short。
     * null、空白、非法格式或超出 short 范围时返回 false，不抛异常。
     * 去掉首尾空白。允许 ASCII 正负号。不接受小数点、千分位或十六进制。
     * {@code 32768} 超出 short，但 {@link #isInt(String)} 仍返回 true。
     * 不修改 {@link #isInt(String)}。
     *
     * @param text 十进制文本，允许为 null
     * @return 能完整解析成 short 时返回 true
     */
    public static boolean isShort(String text) {
        Long parsed = parseDecimal(text);
        return parsed != null
                && parsed.longValue() >= Short.MIN_VALUE
                && parsed.longValue() <= Short.MAX_VALUE;
    }

    /**
     * 判断文本能否按十进制规则解析成 byte。
     * null、空白、非法格式或超出 byte 范围时返回 false，不抛异常。
     * 去掉首尾空白。允许 ASCII 正负号。不接受小数点、千分位或十六进制。
     * {@code 127} 和 {@code -128} 返回 true，{@code 128} 和 {@code -129} 返回 false。
     * 不修改 {@link #isShort(String)}。
     *
     * @param text 十进制文本，允许为 null
     * @return 能完整解析成 byte 时返回 true
     */
    public static boolean isByte(String text) {
        Long parsed = parseDecimal(text);
        return parsed != null
                && parsed.longValue() >= Byte.MIN_VALUE
                && parsed.longValue() <= Byte.MAX_VALUE;
    }

    /**
     * 判断文本能否按 {@link #parseInt(String, int)} 的规则解析成 int。
     * null、空白、非法格式或超出 int 范围时返回 false，不抛异常。
     * 去掉首尾空白。允许 ASCII 正负号。不接受小数点、千分位或十六进制。
     * 返回值不依赖默认值，因此可以区分“文本本身是不是 int”。
     *
     * @param text 十进制文本，允许为 null
     * @return 能完整解析成 int 时返回 true
     */
    public static boolean isInt(String text) {
        Long parsed = parseDecimal(text);
        return parsed != null
                && parsed.longValue() >= Integer.MIN_VALUE
                && parsed.longValue() <= Integer.MAX_VALUE;
    }

    /**
     * 把十进制文本解析成 long。
     * null、空串、只含空白、非法格式或超出 long 范围时返回 defaultValue，不抛异常。
     * 空白、正负号和拒绝的格式与 {@link #parseInt(String, int)} 相同。
     * 默认值可以是任意 long。文本无效且默认值恰好等于某个合法数字时，返回值无法区分“解析成功”和“使用了默认值”。
     *
     * @param text         十进制文本，允许为 null
     * @param defaultValue 无法解析时返回的值
     * @return 解析结果或 defaultValue
     */
    public static long parseLong(String text, long defaultValue) {
        Long parsed = parseDecimal(text);
        if (parsed == null) {
            return defaultValue;
        }
        return parsed.longValue();
    }

    /**
     * 判断文本能否按 {@link #parseLong(String, long)} 的规则解析成 long。
     * null、空白、非法格式或超出 long 范围时返回 false，不抛异常。
     * 去掉首尾空白。允许 ASCII 正负号。不接受小数点、千分位或十六进制。
     * 不修改 {@link #isInt(String)}。
     *
     * @param text 十进制文本，允许为 null
     * @return 能完整解析成 long 时返回 true
     */
    public static boolean isLong(String text) {
        return parseDecimal(text) != null;
    }

    /**
     * 把文本解析成布尔值。
     * null、空串、只含空白，或不是 true / false 时返回 defaultValue，不抛异常。
     * 去掉首尾空白后，只接受 ASCII 大小写不敏感的 {@code true} 和 {@code false}。
     * 不接受 1、0、yes、no 或全角字母。中间有空白时返回默认值。
     * 默认值可以是 true 或 false。文本无效时无法从返回值区分“解析成功”和“使用了默认值”。
     *
     * @param text         文本，允许为 null
     * @param defaultValue 无法解析时返回的值
     * @return true、false 或 defaultValue
     */
    public static boolean parseBoolean(String text, boolean defaultValue) {
        if (StringUtil.isBlank(text)) {
            return defaultValue;
        }
        String trimmed = trimWhitespace(text);
        if (equalsIgnoreAsciiCase(trimmed, "true")) {
            return true;
        }
        if (equalsIgnoreAsciiCase(trimmed, "false")) {
            return false;
        }
        return defaultValue;
    }

    /**
     * 把十进制文本解析成有限的 double。
     * null、空串、只含空白、非法格式，或结果为 NaN、无穷大时返回 defaultValue，不抛异常。
     * 空白规则和去掉首尾空白的方式与 {@link #parseInt(String, int)} 相同。中间空白不接受。
     * 允许 ASCII 正负号、小数点和标准十进制指数，例如 {@code 1.5e2}。
     * 不接受千分位、全角数字、逗号小数，也不接受 {@code 0x} 十六进制浮点。
     * 文本本身是 NaN 或 Infinity，以及大数溢出成无穷大，都返回默认值。
     * 下溢成 0 的有限结果会返回 0，不换成默认值。
     * 不修改 {@link #parseInt(String, int)}、{@link #parseLong(String, long)} 和 {@link #parseBoolean(String, boolean)}。
     *
     * @param text         十进制文本，允许为 null
     * @param defaultValue 无法得到有限数值时返回的值
     * @return 有限解析结果或 defaultValue
     */
    public static double parseDouble(String text, double defaultValue) {
        if (StringUtil.isBlank(text)) {
            return defaultValue;
        }
        String trimmed = trimWhitespace(text);
        if (trimmed.length() == 0 || isRejectedFloatText(trimmed)) {
            return defaultValue;
        }
        try {
            double value = Double.parseDouble(trimmed);
            if (Double.isNaN(value) || Double.isInfinite(value)) {
                return defaultValue;
            }
            return value;
        } catch (NumberFormatException ex) {
            return defaultValue;
        }
    }

    /**
     * 把十进制文本解析成有限的 float。
     * 空白、正负号、指数和拒绝规则与 {@link #parseDouble(String, double)} 相同。
     * 结果为 NaN、无穷大，或超出 float 范围而变成无穷大时返回 defaultValue。
     * 不修改 {@link #parseDouble(String, double)}、{@link #parseInt(String, int)}、
     * {@link #parseLong(String, long)} 和 {@link #parseBoolean(String, boolean)}。
     *
     * @param text         十进制文本，允许为 null
     * @param defaultValue 无法得到有限数值时返回的值
     * @return 有限解析结果或 defaultValue
     */
    public static float parseFloat(String text, float defaultValue) {
        if (StringUtil.isBlank(text)) {
            return defaultValue;
        }
        String trimmed = trimWhitespace(text);
        if (trimmed.length() == 0 || isRejectedFloatText(trimmed)) {
            return defaultValue;
        }
        try {
            float value = Float.parseFloat(trimmed);
            if (Float.isNaN(value) || Float.isInfinite(value)) {
                return defaultValue;
            }
            return value;
        } catch (NumberFormatException ex) {
            return defaultValue;
        }
    }

    /**
     * 判断文本能否按 {@link #parseDouble(String, double)} 的规则解析成有限 double。
     * null、空白、非法格式、NaN 或无穷大时返回 false，不抛异常。
     * 去掉首尾空白。允许 ASCII 正负号、小数点和标准十进制指数。
     * 不接受千分位、全角数字、逗号小数或十六进制浮点。
     * 下溢成 0 的有限结果返回 true。返回值不依赖默认值。
     * 不修改 {@link #parseDouble(String, double)}、{@link #isInt(String)} 和 {@link #isLong(String)}。
     *
     * @param text 十进制文本，允许为 null
     * @return 能解析成有限 double 时返回 true
     */
    public static boolean isDouble(String text) {
        if (StringUtil.isBlank(text)) {
            return false;
        }
        String trimmed = trimWhitespace(text);
        if (trimmed.length() == 0 || isRejectedFloatText(trimmed)) {
            return false;
        }
        try {
            double value = Double.parseDouble(trimmed);
            return !Double.isNaN(value) && !Double.isInfinite(value);
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    /**
     * 判断文本能否按 {@link #parseFloat(String, float)} 的规则解析成有限 float。
     * 与 {@link #isDouble(String)} 对称，但范围对齐 float。
     * null、空白、非法格式、NaN、无穷大，或超出 float 范围变成无穷的值，都返回 false，不抛异常。
     * 去掉首尾空白。允许 ASCII 正负号、小数点和标准十进制指数。
     * 不接受千分位、全角数字、逗号小数或十六进制浮点。
     * 下溢成 0 的有限 float 返回 true。返回值不依赖默认值。
     * 不修改 {@link #parseFloat(String, float)} 和 {@link #isDouble(String)}。
     *
     * @param text 十进制文本，允许为 null
     * @return 能解析成有限 float 时返回 true
     */
    public static boolean isFloat(String text) {
        if (StringUtil.isBlank(text)) {
            return false;
        }
        String trimmed = trimWhitespace(text);
        if (trimmed.length() == 0 || isRejectedFloatText(trimmed)) {
            return false;
        }
        try {
            float value = Float.parseFloat(trimmed);
            return !Float.isNaN(value) && !Float.isInfinite(value);
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    /**
     * 判断文本是不是 {@link #parseBoolean(String, boolean)} 能识别的 true 或 false。
     * 先按 {@link #parseBoolean(String, boolean)} 处理空白：{@link StringUtil#isBlank(String)} 时返回 false；
     * 否则去掉首尾空白后，用 ASCII 忽略大小写比较。
     * 只有恰好为 {@code true} 或 {@code false} 时返回 true。
     * null、空串、只含空白、{@code 1}、{@code 0}、{@code yes} 和其他文本都返回 false，不抛异常。
     * 不修改 {@link #parseBoolean(String, boolean)}。
     *
     * @param text 文本，允许为 null
     * @return 去掉首尾空白后恰好是 true 或 false 时返回 true
     */
    public static boolean isBoolean(String text) {
        if (StringUtil.isBlank(text)) {
            return false;
        }
        String trimmed = trimWhitespace(text);
        return equalsIgnoreAsciiCase(trimmed, "true") || equalsIgnoreAsciiCase(trimmed, "false");
    }

    /**
     * @return 解析成功时返回对应 long；空白、格式错误或溢出时返回 null
     */
    private static Long parseDecimal(String text) {
        if (StringUtil.isBlank(text)) {
            return null;
        }
        String trimmed = trimWhitespace(text);
        if (trimmed.length() == 0) {
            return null;
        }
        int index = 0;
        boolean negative = false;
        char first = trimmed.charAt(0);
        if (first == '+' || first == '-') {
            negative = first == '-';
            index = 1;
        }
        if (index >= trimmed.length()) {
            return null;
        }
        long value = 0L;
        for (int i = index; i < trimmed.length(); i++) {
            char current = trimmed.charAt(i);
            if (current < '0' || current > '9') {
                return null;
            }
            int digit = current - '0';
            if (value < Long.MIN_VALUE / 10L) {
                return null;
            }
            value *= 10L;
            if (value < Long.MIN_VALUE + digit) {
                return null;
            }
            value -= digit;
        }
        if (!negative) {
            if (value == Long.MIN_VALUE) {
                return null;
            }
            return Long.valueOf(-value);
        }
        return Long.valueOf(value);
    }

    private static String trimWhitespace(String text) {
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

    private static boolean equalsIgnoreAsciiCase(String text, String expectedLower) {
        if (text.length() != expectedLower.length()) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if (current >= 'A' && current <= 'Z') {
                current = (char) (current + ('a' - 'A'));
            }
            if (current != expectedLower.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isRejectedFloatText(String text) {
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if (current == 'x' || current == 'X' || current == 'p' || current == 'P') {
                return true;
            }
        }
        int start = 0;
        if (text.charAt(0) == '+' || text.charAt(0) == '-') {
            start = 1;
        }
        int length = text.length() - start;
        if (length == 3 && equalsIgnoreAsciiCase(text.substring(start), "nan")) {
            return true;
        }
        return length == 8 && equalsIgnoreAsciiCase(text.substring(start), "infinity");
    }
}
