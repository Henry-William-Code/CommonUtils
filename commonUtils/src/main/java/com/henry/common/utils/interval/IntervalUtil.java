package com.henry.common.utils.interval;

import java.math.BigInteger;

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

    /**
     * 判断两个半开区间是否有公共点。
     * 只在端点相接时不算重叠，因此 {@code [0, 2)} 与 {@code [2, 4)} 返回 false，{@code [0, 3)} 与 {@code [2, 4)} 返回 true。
     * 空区间不与任何区间重叠。任一边的上界小于下界时抛出 {@link IllegalArgumentException}，不交换边界。
     * 不修改 {@link #contains(long, long, long)} 和 {@link #length(long, long)}。
     *
     * @param leftStart  左下界，包含
     * @param leftEnd    左上界，不包含
     * @param rightStart 右下界，包含
     * @param rightEnd   右上界，不包含
     * @return 有公共点时返回 true
     */
    public static boolean overlaps(long leftStart, long leftEnd, long rightStart, long rightEnd) {
        if (leftEnd < leftStart || rightEnd < rightStart) {
            throw new IllegalArgumentException("end is before start");
        }
        long start = leftStart > rightStart ? leftStart : rightStart;
        long end = leftEnd < rightEnd ? leftEnd : rightEnd;
        return start < end;
    }

    /**
     * 把 value 收进半开区间。
     * 小于 startInclusive 时返回 startInclusive。大于等于 endExclusive 时返回 endExclusive - 1。
     * 空区间，或上界小于下界时抛出 {@link IllegalArgumentException}，不交换边界。
     * 这与 {@code MathematicsUtil.clamp} 的闭区间不同。
     * 不修改 {@link #contains(long, long, long)} 和 {@link #overlaps(long, long, long, long)}。
     *
     * @param value          原值
     * @param startInclusive 下界，包含
     * @param endExclusive   上界，不包含
     * @return 落在区间内的值
     */
    public static long clamp(long value, long startInclusive, long endExclusive) {
        if (endExclusive < startInclusive) {
            throw new IllegalArgumentException("end is before start");
        }
        if (endExclusive == startInclusive) {
            throw new IllegalArgumentException("interval is empty");
        }
        if (value < startInclusive) {
            return startInclusive;
        }
        if (value >= endExclusive) {
            return endExclusive - 1L;
        }
        return value;
    }

    /**
     * 返回两个半开区间重叠部分的长度。
     * 没有公共点时返回 0，包括只在端点相接和空区间。
     * 任一边的上界小于下界时抛出 {@link IllegalArgumentException}，不交换边界。
     * 重叠长度无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #overlaps(long, long, long, long)} 和 {@link #clamp(long, long, long)}。
     *
     * @param leftStart  左下界，包含
     * @param leftEnd    左上界，不包含
     * @param rightStart 右下界，包含
     * @param rightEnd   右上界，不包含
     * @return 重叠长度；没有重叠时返回 0
     */
    public static long intersectionLength(long leftStart, long leftEnd, long rightStart, long rightEnd) {
        if (leftEnd < leftStart || rightEnd < rightStart) {
            throw new IllegalArgumentException("end is before start");
        }
        long start = leftStart > rightStart ? leftStart : rightStart;
        long end = leftEnd < rightEnd ? leftEnd : rightEnd;
        if (start >= end) {
            return 0L;
        }
        return length(start, end);
    }

    /**
     * 判断内区间是否落在外区间里。
     * 非空内区间要求下界不小于外下界，且上界不大于外上界。
     * 空内区间在其下界落在外区间内时返回 true。{@code [10, 10)} 不在 {@code [0, 10)} 里。
     * 任一边的上界小于下界时抛出 {@link IllegalArgumentException}，不交换边界。
     * 不修改 {@link #contains(long, long, long)} 和 {@link #intersectionLength(long, long, long, long)}。
     *
     * @param outerStart 外下界，包含
     * @param outerEnd   外上界，不包含
     * @param innerStart 内下界，包含
     * @param innerEnd   内上界，不包含
     * @return 内区间落在外区间里时返回 true
     */
    public static boolean containsInterval(long outerStart, long outerEnd, long innerStart, long innerEnd) {
        if (outerEnd < outerStart || innerEnd < innerStart) {
            throw new IllegalArgumentException("end is before start");
        }
        if (innerStart == innerEnd) {
            return innerStart >= outerStart && innerStart < outerEnd;
        }
        return innerStart >= outerStart && innerEnd <= outerEnd;
    }

    /**
     * 返回两个半开区间并集覆盖的长度。
     * 不相交或只在端点相接时，返回两段长度之和。有重叠时减去重叠长度。
     * 任一边的上界小于下界时抛出 {@link IllegalArgumentException}，不交换边界。
     * 任一段长度或并集长度无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #intersectionLength(long, long, long, long)} 和 {@link #containsInterval(long, long, long, long)}。
     *
     * @param leftStart  左下界，包含
     * @param leftEnd    左上界，不包含
     * @param rightStart 右下界，包含
     * @param rightEnd   右上界，不包含
     * @return 并集长度
     */
    public static long unionLength(long leftStart, long leftEnd, long rightStart, long rightEnd) {
        long leftLength = length(leftStart, leftEnd);
        long rightLength = length(rightStart, rightEnd);
        long overlap = intersectionLength(leftStart, leftEnd, rightStart, rightEnd);
        BigInteger union = BigInteger.valueOf(leftLength)
                .add(BigInteger.valueOf(rightLength))
                .subtract(BigInteger.valueOf(overlap));
        if (union.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            throw new ArithmeticException("long overflow");
        }
        return union.longValue();
    }

    /**
     * 返回两个半开区间之间的空隙长度。
     * 重叠或端点相接时返回 0。{@code gapLength(0, 2, 5, 7)} 是 3。
     * 任一边的上界小于下界时抛出 {@link IllegalArgumentException}，不交换边界。
     * 空隙长度无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #overlaps(long, long, long, long)} 和 {@link #unionLength(long, long, long, long)}。
     *
     * @param leftStart  左下界，包含
     * @param leftEnd    左上界，不包含
     * @param rightStart 右下界，包含
     * @param rightEnd   右上界，不包含
     * @return 空隙长度；没有空隙时返回 0
     */
    public static long gapLength(long leftStart, long leftEnd, long rightStart, long rightEnd) {
        if (leftEnd < leftStart || rightEnd < rightStart) {
            throw new IllegalArgumentException("end is before start");
        }
        if (leftEnd <= rightStart) {
            return leftEnd == rightStart ? 0L : length(leftEnd, rightStart);
        }
        if (rightEnd <= leftStart) {
            return rightEnd == leftStart ? 0L : length(rightEnd, leftStart);
        }
        return 0L;
    }
}
