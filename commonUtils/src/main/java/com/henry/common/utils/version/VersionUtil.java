package com.henry.common.utils.version;

import com.henry.common.utils.string.StringUtil;

/**
 * 点号数字版本比较。
 * 已发布的 1.0.6 没有这个类。不使用 Android API。
 */
public class VersionUtil {

    private VersionUtil() {
    }

    /**
     * 按点号分段比较两个版本号。
     * {@code 1.0.10} 大于 {@code 1.0.2}。缺少的段按 0 处理，因此 {@code 1.0} 等于 {@code 1.0.0}。
     * 前导零不改变数值。不 trim 非空白文本。
     * null、空串、只含空白、空段、非数字或某一段超出 long 范围时抛出 {@link IllegalArgumentException}。
     * 不接受正负号、字母前缀或空格。
     *
     * @param left  左侧版本，不能为 null
     * @param right 右侧版本，不能为 null
     * @return 左侧较小返回负数，相等返回 0，左侧较大返回正数
     */
    public static int compare(String left, String right) {
        long[] leftParts = parse(left);
        long[] rightParts = parse(right);
        int count = Math.max(leftParts.length, rightParts.length);
        for (int i = 0; i < count; i++) {
            long leftValue = i < leftParts.length ? leftParts[i] : 0L;
            long rightValue = i < rightParts.length ? rightParts[i] : 0L;
            if (leftValue != rightValue) {
                return leftValue < rightValue ? -1 : 1;
            }
        }
        return 0;
    }

    /**
     * 判断文本能否被 {@link #compare(String, String)} 接受。
     * 当且仅当 {@code compare} 不会因该文本抛出 {@link IllegalArgumentException} 时返回 true。
     * 规则与 {@link #compare(String, String)} 的单侧解析相同：点号分段，每段是无符号十进制，
     * 无空段，无正负号、字母或空格，段不溢出 long。前导零可以。
     * null、空串、只含空白和非法格式返回 false，不抛异常。
     * 不修改 {@link #compare(String, String)}：非法文本调用 {@code compare} 仍然抛出 {@link IllegalArgumentException}。
     *
     * @param text 允许为 null
     * @return 可以被 {@code compare} 接受时返回 true
     */
    public static boolean isValid(String text) {
        try {
            parse(text);
            return true;
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    /**
     * 判断 version 是否不低于 minimum。
     * 等价于 {@code compare(version, minimum) >= 0}。相等时返回 true，缺少的段仍按 0 处理。
     * 参数顺序是待判断的版本在前，下界在后。
     * null、空串、只含空白、空段、非数字或某一段超出 long 范围时，抛出 {@link IllegalArgumentException}，规则与 {@link #compare(String, String)} 相同。
     * 不 trim。不修改 {@link #compare(String, String)} 和 {@link #isValid(String)}：非法文本调用 {@code compare} 仍然抛异常，调用 {@code isValid} 仍然返回 false。
     *
     * @param version 待判断的版本，不能为 null
     * @param minimum 下界版本，不能为 null
     * @return version 大于或等于 minimum 时返回 true
     */
    public static boolean isAtLeast(String version, String minimum) {
        return compare(version, minimum) >= 0;
    }

    /**
     * 判断 version 是否不高于 maximum。
     * 等价于 {@code compare(version, maximum) <= 0}。相等时返回 true，缺少的段仍按 0 处理。
     * 参数顺序是待判断的版本在前，上界在后。
     * null、空串、只含空白、空段、非数字或某一段超出 long 范围时，抛出 {@link IllegalArgumentException}，规则与 {@link #compare(String, String)} 相同。
     * 不 trim。不修改 {@link #compare(String, String)}、{@link #isValid(String)} 和 {@link #isAtLeast(String, String)}：
     * 非法文本调用 {@code compare} 仍然抛异常，调用 {@code isValid} 仍然返回 false。
     *
     * @param version 待判断的版本，不能为 null
     * @param maximum 上界版本，不能为 null
     * @return version 小于或等于 maximum 时返回 true
     */
    public static boolean isAtMost(String version, String maximum) {
        return compare(version, maximum) <= 0;
    }

    /**
     * 返回版本号的第一段。
     * {@code 1.10.2} 返回 1，{@code 01.2} 返回 1，{@code 0.1} 返回 0。
     * 解析规则与 {@link #compare(String, String)} 的单侧相同。不 trim。
     * null、空串、只含空白、空段、非数字或某一段超出 long 范围时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #compare(String, String)} 和 {@link #isValid(String)}。
     *
     * @param version 点号版本，不能为 null
     * @return 第一段的数值
     */
    public static long major(String version) {
        return parse(version)[0];
    }

    /**
     * 返回版本号的第二段。
     * 只有一段时返回 0，因此 {@code minor("1")} 是 0，{@code minor("1.0")} 也是 0。
     * {@code 1.10.2} 返回 10，{@code 1.02} 返回 2。
     * 解析规则与 {@link #major(String)} 相同。不 trim。
     * null、空串、只含空白、空段、非数字或某一段超出 long 范围时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #major(String)} 和 {@link #compare(String, String)}。
     *
     * @param version 点号版本，不能为 null
     * @return 第二段的数值；没有第二段时返回 0
     */
    public static long minor(String version) {
        long[] parts = parse(version);
        if (parts.length < 2) {
            return 0L;
        }
        return parts[1];
    }

    /**
     * 返回版本号的第三段。
     * 不足三段时返回 0，因此 {@code patch("1")} 和 {@code patch("1.2")} 都是 0。
     * {@code 1.2.10} 返回 10，{@code 1.2.03} 返回 3。
     * 解析规则与 {@link #minor(String)} 相同。不 trim。
     * null、空串、只含空白、空段、非数字或某一段超出 long 范围时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #minor(String)} 和 {@link #major(String)}。
     *
     * @param version 点号版本，不能为 null
     * @return 第三段的数值；没有第三段时返回 0
     */
    public static long patch(String version) {
        long[] parts = parse(version);
        if (parts.length < 3) {
            return 0L;
        }
        return parts[2];
    }

    /**
     * 返回版本号的段数。
     * {@code segmentCount("1")} 是 1，{@code segmentCount("1.2")} 是 2，{@code segmentCount("1.2.10")} 是 3。
     * {@code 1.2.03} 仍是 3 段。解析规则与 {@link #patch(String)} 相同。不 trim。
     * null、空串、只含空白、空段、非数字或某一段超出 long 范围时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #patch(String)}、{@link #minor(String)} 和 {@link #major(String)}。
     *
     * @param version 点号版本，不能为 null
     * @return 点号分开的段数
     */
    public static int segmentCount(String version) {
        return parse(version).length;
    }

    /**
     * 去掉每一段的前导零。
     * {@code normalize("01.002.0")} 是 {@code 1.2.0}，{@code normalize("00")} 是 {@code 0}。
     * 本来没有前导零时返回原字符串。解析规则与 {@link #segmentCount(String)} 相同。不 trim。
     * null、空串、只含空白、空段、非数字或某一段超出 long 范围时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #patch(String)} 和 {@link #segmentCount(String)}。
     *
     * @param version 点号版本，不能为 null
     * @return 去掉前导零后的版本；本来已规范时返回原字符串
     */
    public static String normalize(String version) {
        long[] parts = parse(version);
        String[] raw = version.split("\\.", -1);
        StringBuilder out = new StringBuilder(version.length());
        boolean canonical = true;
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                out.append('.');
            }
            String rendered = Long.toString(parts[i]);
            out.append(rendered);
            if (!rendered.equals(raw[i])) {
                canonical = false;
            }
        }
        if (canonical) {
            return version;
        }
        return out.toString();
    }

    private static long[] parse(String version) {
        if (StringUtil.isBlank(version)) {
            throw new IllegalArgumentException("version is empty");
        }
        String[] parts = version.split("\\.", -1);
        long[] values = new long[parts.length];
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i];
            if (part.length() == 0) {
                throw new IllegalArgumentException("version segment is empty");
            }
            long value = 0L;
            for (int j = 0; j < part.length(); j++) {
                char current = part.charAt(j);
                if (current < '0' || current > '9') {
                    throw new IllegalArgumentException("version segment is not a number");
                }
                int digit = current - '0';
                if (value > (Long.MAX_VALUE - digit) / 10L) {
                    throw new IllegalArgumentException("version segment overflows");
                }
                value = value * 10L + digit;
            }
            values[i] = value;
        }
        return values;
    }
}
