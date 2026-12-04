package com.henry.common.utils.duration;

/**
 * 把毫秒格式化或解析成固定单位的紧凑时长文本。
 * 一天按 86400000 毫秒，一小时 3600000，一分钟 60000，一秒 1000。不考虑闰秒，也不考虑月和年。
 * {@code m} 是分钟，不是月。不使用 {@code java.time}，不加新依赖，不使用 Android API。类不能实例化。
 */
public class DurationUtil {

    private static final long DAY_MILLIS = 86400000L;
    private static final long HOUR_MILLIS = 3600000L;
    private static final long MINUTE_MILLIS = 60000L;
    private static final long SECOND_MILLIS = 1000L;

    private static final int RANK_DAY = 4;
    private static final int RANK_HOUR = 3;
    private static final int RANK_MINUTE = 2;
    private static final int RANK_SECOND = 1;
    private static final int RANK_MILLI = 0;

    private DurationUtil() {
    }

    /**
     * 把毫秒格式化成紧凑时长。
     * 单位从大到小是 {@code d}、{@code h}、{@code m}、{@code s}、{@code ms}。只输出非零单位，单位之间没有空格，也没有加号。
     * 例如 {@code 90061001} 得到 {@code 1d1h1m1s1ms}，{@code 3600000} 得到 {@code 1h}，{@code 0} 得到 {@code 0ms}。
     * 负数先写 {@code -}，再格式化绝对值，例如 {@code -1500} 得到 {@code -1s500ms}。
     * {@link Long#MIN_VALUE} 无法取绝对值，抛出 {@link ArithmeticException}，不返回残缺结果。
     * 除 {@link Long#MIN_VALUE} 外，对任意 long n，{@code parse(format(n))} 等于 n。
     *
     * @param millis 毫秒，可以为负数或 0
     * @return 紧凑时长文本
     */
    public static String format(long millis) {
        if (millis == Long.MIN_VALUE) {
            throw new ArithmeticException("long overflow");
        }
        if (millis == 0L) {
            return "0ms";
        }
        StringBuilder builder = new StringBuilder();
        if (millis < 0L) {
            builder.append('-');
            millis = -millis;
        }
        long days = millis / DAY_MILLIS;
        millis %= DAY_MILLIS;
        long hours = millis / HOUR_MILLIS;
        millis %= HOUR_MILLIS;
        long minutes = millis / MINUTE_MILLIS;
        millis %= MINUTE_MILLIS;
        long seconds = millis / SECOND_MILLIS;
        long remainder = millis % SECOND_MILLIS;
        appendUnit(builder, days, 'd');
        appendUnit(builder, hours, 'h');
        appendUnit(builder, minutes, 'm');
        appendUnit(builder, seconds, 's');
        if (remainder != 0L) {
            builder.append(remainder).append("ms");
        }
        return builder.toString();
    }

    /**
     * 把紧凑时长文本解析成毫秒。
     * 可去掉两端空白。空白按 {@link Character#isWhitespace(char)} 判断，因此空格、制表符和换行会去掉，不间断空格 U+00A0 会保留。
     * 只去掉两端。数字和单位之间、段和段之间都不允许空白。
     * 允许开头一个 {@code +} 或 {@code -}，符号在 trim 之后、数字之前。
     * 单位不区分大小写。{@code MS} 和 {@code Ms} 都是毫秒；单独的 {@code m} 或 {@code M} 是分钟。
     * 至少一段「非负整数 + 单位」。单位必须是 d、h、m、s、ms 之一。每一种单位最多出现一次，并且必须从大到小，不得乱序。
     * 允许中间的零单位，例如 {@code 1h0m} 等于 {@code 1h}。单独的 {@code 0ms}、{@code 0s}、{@code 0d} 都等于 0。
     * 数字不得有前导零，除非该数字就是 {@code 0}。{@code 01h} 非法，{@code 0h1m} 合法。
     * 不允许小数，也不允许没有单位的裸数字。
     * null、空串、只含空白、符号后没有段、未知单位、单位重复或乱序、前导零，以及结果超出 long 范围，都抛出 {@link IllegalArgumentException}，不返回部分结果。
     * 累加时先按正数计算。负数 {@link Long#MIN_VALUE} 的绝对值大于 {@link Long#MAX_VALUE}，不能通过「先算正值再取负」得到，因此同样抛出 {@link IllegalArgumentException}。
     *
     * @param text 紧凑时长，不能为 null
     * @return 毫秒；负数文本返回负数
     */
    public static long parse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("duration is empty");
        }
        int start = 0;
        int end = text.length();
        while (start < end && Character.isWhitespace(text.charAt(start))) {
            start++;
        }
        while (end > start && Character.isWhitespace(text.charAt(end - 1))) {
            end--;
        }
        if (start == end) {
            throw new IllegalArgumentException("duration is empty");
        }
        int index = start;
        boolean negative = false;
        char sign = text.charAt(index);
        if (sign == '+' || sign == '-') {
            negative = sign == '-';
            index++;
        }
        if (index >= end) {
            throw new IllegalArgumentException("duration is invalid");
        }
        long total = 0L;
        int previousRank = RANK_DAY + 1;
        while (index < end) {
            if (text.charAt(index) < '0' || text.charAt(index) > '9') {
                throw new IllegalArgumentException("duration is invalid");
            }
            long count;
            if (text.charAt(index) == '0') {
                index++;
                if (index < end && text.charAt(index) >= '0' && text.charAt(index) <= '9') {
                    throw new IllegalArgumentException("duration has a leading zero");
                }
                count = 0L;
            } else {
                count = 0L;
                while (index < end && text.charAt(index) >= '0' && text.charAt(index) <= '9') {
                    int digit = text.charAt(index) - '0';
                    if (count > (Long.MAX_VALUE - digit) / 10L) {
                        throw new IllegalArgumentException("duration overflows");
                    }
                    count = count * 10L + digit;
                    index++;
                }
            }
            int rank = readUnitRank(text, index, end);
            if (rank >= previousRank) {
                throw new IllegalArgumentException("duration units are out of order");
            }
            previousRank = rank;
            long unitMillis = unitMillis(rank);
            index += unitLength(rank);
            if (count > Long.MAX_VALUE / unitMillis) {
                throw new IllegalArgumentException("duration overflows");
            }
            long part = count * unitMillis;
            if (total > Long.MAX_VALUE - part) {
                throw new IllegalArgumentException("duration overflows");
            }
            total += part;
        }
        if (!negative || total == 0L) {
            return total;
        }
        return -total;
    }

    private static void appendUnit(StringBuilder builder, long value, char unit) {
        if (value != 0L) {
            builder.append(value).append(unit);
        }
    }

    /**
     * 读取当前位置的单位。毫秒必须先于分钟识别。调用方保证 index 还没到 end。
     */
    private static int readUnitRank(String text, int index, int end) {
        if (index >= end) {
            throw new IllegalArgumentException("duration unit is missing");
        }
        char current = toLowerAsciiLetter(text.charAt(index));
        if (current == 'm') {
            if (index + 1 < end && toLowerAsciiLetter(text.charAt(index + 1)) == 's') {
                return RANK_MILLI;
            }
            return RANK_MINUTE;
        }
        if (current == 's') {
            return RANK_SECOND;
        }
        if (current == 'h') {
            return RANK_HOUR;
        }
        if (current == 'd') {
            return RANK_DAY;
        }
        throw new IllegalArgumentException("duration unit is invalid");
    }

    private static char toLowerAsciiLetter(char current) {
        if (current >= 'A' && current <= 'Z') {
            return (char) (current - 'A' + 'a');
        }
        return current;
    }

    private static int unitLength(int rank) {
        return rank == RANK_MILLI ? 2 : 1;
    }

    private static long unitMillis(int rank) {
        if (rank == RANK_DAY) {
            return DAY_MILLIS;
        }
        if (rank == RANK_HOUR) {
            return HOUR_MILLIS;
        }
        if (rank == RANK_MINUTE) {
            return MINUTE_MILLIS;
        }
        if (rank == RANK_SECOND) {
            return SECOND_MILLIS;
        }
        return 1L;
    }
}
