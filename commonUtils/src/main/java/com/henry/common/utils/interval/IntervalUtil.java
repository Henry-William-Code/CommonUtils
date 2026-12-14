package com.henry.common.utils.interval;

/**
 * 半开区间 {@code [startInclusive, endExclusive)}。
 * 与 {@code MathematicsUtil.isInRange} 的闭区间不同。已发布的 1.0.11 没有这个类。
 */
public class IntervalUtil {

    private IntervalUtil() {
    }

    /**
     * 判断 value 是否落在半开区间内。
     * 包含 startInclusive，不包含 endExclusive。两端相等时区间为空，返回 false。
     * endExclusive 小于 startInclusive 时抛出 {@link IllegalArgumentException}，不交换边界。
     *
     * @param value          待判断的值
     * @param startInclusive 下界，包含
     * @param endExclusive   上界，不包含
     * @return 落在区间内时返回 true
     */
    public static boolean contains(long value, long startInclusive, long endExclusive) {
        if (endExclusive < startInclusive) {
            throw new IllegalArgumentException("end is before start");
        }
        return value >= startInclusive && value < endExclusive;
    }

    /**
     * 返回半开区间的长度。
     * 两端相等时返回 0。endExclusive 小于 startInclusive 时抛出 {@link IllegalArgumentException}。
     * 差值无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #contains(long, long, long)}。
     *
     * @param startInclusive 下界，包含
     * @param endExclusive   上界，不包含
     * @return 区间长度
     */
    public static long length(long startInclusive, long endExclusive) {
        if (endExclusive < startInclusive) {
            throw new IllegalArgumentException("end is before start");
        }
        long difference = endExclusive - startInclusive;
        if (((endExclusive ^ startInclusive) & (endExclusive ^ difference)) < 0L) {
            throw new ArithmeticException("long overflow");
        }
        return difference;
    }
}
