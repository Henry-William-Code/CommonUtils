package com.henry.common.utils.align;

/**
 * 把整数对齐到 2 的幂。alignment 必须是正的 2 的幂。
 * 已发布的 1.0.12 没有这个类。不使用 Android API。
 */
public class AlignUtil {

    private AlignUtil() {
    }

    /**
     * 向下对齐到 alignment 的倍数，也就是不大于 value 的最大倍数。
     * {@code alignDown(0, 8)} 是 0，{@code alignDown(9, 8)} 是 8，{@code alignDown(-1, 8)} 是 -8。
     * 已经对齐时返回原值。alignment 不是正的 2 的幂时抛出 {@link IllegalArgumentException}。
     *
     * @param value     原值
     * @param alignment 正的 2 的幂
     * @return 向下对齐后的值
     */
    public static long alignDown(long value, long alignment) {
        long mask = mask(alignment);
        return value & ~mask;
    }

    /**
     * 向上对齐到 alignment 的倍数，也就是不小于 value 的最小倍数。
     * {@code alignUp(0, 8)} 是 0，{@code alignUp(1, 8)} 是 8，{@code alignUp(-1, 8)} 是 0。
     * 已经对齐时返回原值。加法溢出时抛出 {@link ArithmeticException}。
     * alignment 不是正的 2 的幂时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #alignDown(long, long)}。
     *
     * @param value     原值
     * @param alignment 正的 2 的幂
     * @return 向上对齐后的值
     */
    public static long alignUp(long value, long alignment) {
        long mask = mask(alignment);
        if ((value & mask) == 0L) {
            return value;
        }
        long sum = value + mask;
        if (((value ^ sum) & (mask ^ sum)) < 0L) {
            throw new ArithmeticException("long overflow");
        }
        return sum & ~mask;
    }

    /**
     * 判断 value 是不是 alignment 的整数倍。
     * {@code isAligned(8, 8)} 和 {@code isAligned(-8, 8)} 返回 true。{@code isAligned(9, 8)} 返回 false。
     * alignment 不是正的 2 的幂时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #alignDown(long, long)} 和 {@link #alignUp(long, long)}。
     *
     * @param value     原值
     * @param alignment 正的 2 的幂
     * @return 已经对齐时返回 true
     */
    public static boolean isAligned(long value, long alignment) {
        long mask = mask(alignment);
        return (value & mask) == 0L;
    }

    /**
     * 返回把 value 向上对齐还需要加上的数量。
     * 已经对齐时返回 0。{@code padding(9, 8)} 是 7。{@code padding(8, 8)} 是 0。
     * {@code padding(-1, 8)} 是 1。alignment 不是正的 2 的幂时抛出 {@link IllegalArgumentException}。
     * 向上对齐溢出时抛出 {@link ArithmeticException}。
     * 不修改 {@link #alignUp(long, long)} 和 {@link #isAligned(long, long)}。
     *
     * @param value     原值
     * @param alignment 正的 2 的幂
     * @return 还需要加上的数量
     */
    public static long padding(long value, long alignment) {
        long aligned = alignUp(value, alignment);
        return aligned - value;
    }

    private static long mask(long alignment) {
        if (alignment <= 0L || (alignment & (alignment - 1L)) != 0L) {
            throw new IllegalArgumentException("alignment is invalid");
        }
        return alignment - 1L;
    }
}
