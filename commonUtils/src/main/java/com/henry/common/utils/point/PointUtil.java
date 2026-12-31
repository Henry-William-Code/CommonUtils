package com.henry.common.utils.point;

import java.math.BigInteger;

/**
 * 平面整数点的距离。与 {@code GeoUtil} 的经纬度距离不同。
 * 已发布的 1.0.14 没有这个类。不使用 Android API。
 */
public class PointUtil {

    private PointUtil() {
    }

    /**
     * 返回曼哈顿距离 {@code |x1-x2| + |y1-y2|}。
     * {@code manhattan(0, 0, 3, 4)} 是 7。同一点返回 0。
     * 结果无法用 long 表示时抛出 {@link ArithmeticException}。
     *
     * @param x1 第一点横坐标
     * @param y1 第一点纵坐标
     * @param x2 第二点横坐标
     * @param y2 第二点纵坐标
     * @return 曼哈顿距离
     */
    public static long manhattan(long x1, long y1, long x2, long y2) {
        BigInteger distance = absDiff(x1, x2).add(absDiff(y1, y2));
        return toLong(distance);
    }

    /**
     * 返回切比雪夫距离，也就是横纵坐标差的绝对值中较大的那个。
     * {@code chebyshev(0, 0, 3, 4)} 是 4。同一点返回 0。
     * 结果无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #manhattan(long, long, long, long)}。
     *
     * @param x1 第一点横坐标
     * @param y1 第一点纵坐标
     * @param x2 第二点横坐标
     * @param y2 第二点纵坐标
     * @return 切比雪夫距离
     */
    public static long chebyshev(long x1, long y1, long x2, long y2) {
        BigInteger dx = absDiff(x1, x2);
        BigInteger dy = absDiff(y1, y2);
        return toLong(dx.max(dy));
    }

    private static BigInteger absDiff(long left, long right) {
        return BigInteger.valueOf(left).subtract(BigInteger.valueOf(right)).abs();
    }

    private static long toLong(BigInteger value) {
        if (value.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            throw new ArithmeticException("long overflow");
        }
        return value.longValue();
    }
}
