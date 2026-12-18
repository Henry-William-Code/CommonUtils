package com.henry.common.utils.percent;

import java.math.BigInteger;

/**
 * 精确百分比。不做四舍五入，不能整除时拒绝。
 * 已发布的 1.0.11 没有这个类。不使用 Android API。
 */
public class PercentUtil {

    private static final BigInteger ONE_HUNDRED = BigInteger.valueOf(100L);
    private static final BigInteger TEN_THOUSAND = BigInteger.valueOf(10000L);
    private static final BigInteger LONG_MIN = BigInteger.valueOf(Long.MIN_VALUE);
    private static final BigInteger LONG_MAX = BigInteger.valueOf(Long.MAX_VALUE);

    private PercentUtil() {
    }

    /**
     * 返回精确的整数百分比。
     * {@code percent(1, 4)} 是 25。{@code percent(1, 3)} 不能整除，抛出 {@link IllegalArgumentException}。
     * 结果符号与商相同。{@code percent(-1, 4)} 是 -25。numerator 为 0 时返回 0。
     * denominator 为 0，或结果超出 long 时抛出 {@link IllegalArgumentException}。不四舍五入。
     *
     * @param numerator   分子
     * @param denominator 分母，不能为 0
     * @return 整数百分比
     */
    public static long percent(long numerator, long denominator) {
        return scaled(numerator, denominator, ONE_HUNDRED);
    }

    /**
     * 返回精确的基点。10000 基点等于 100%。
     * {@code basisPoints(1, 4)} 是 2500。不能整除、分母为 0 或结果超出 long 时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #percent(long, long)}。
     *
     * @param numerator   分子
     * @param denominator 分母，不能为 0
     * @return 整数基点
     */
    public static long basisPoints(long numerator, long denominator) {
        return scaled(numerator, denominator, TEN_THOUSAND);
    }

    /**
     * 返回 amount 的 percent%。
     * {@code of(25, 200)} 是 50，{@code of(100, 5)} 是 5，{@code of(0, 5)} 是 0。
     * 结果符号与乘积相同。{@code of(-25, 8)} 是 -2。
     * 不能被 100 整除，或结果超出 long 时抛出 {@link IllegalArgumentException}。不四舍五入。
     * 不修改 {@link #percent(long, long)} 和 {@link #basisPoints(long, long)}。
     *
     * @param percent 百分数，可以大于 100，也可以为负
     * @param amount  被取百分比的数
     * @return 精确的整数结果
     */
    public static long of(long percent, long amount) {
        BigInteger[] divided = BigInteger.valueOf(percent).multiply(BigInteger.valueOf(amount))
                .divideAndRemainder(ONE_HUNDRED);
        if (divided[1].signum() != 0
                || divided[0].compareTo(LONG_MIN) < 0
                || divided[0].compareTo(LONG_MAX) > 0) {
            throw new IllegalArgumentException("percent is not exact");
        }
        return divided[0].longValue();
    }

    private static long scaled(long numerator, long denominator, BigInteger scale) {
        if (denominator == 0L) {
            throw new IllegalArgumentException("denominator is zero");
        }
        BigInteger[] divided = BigInteger.valueOf(numerator).multiply(scale)
                .divideAndRemainder(BigInteger.valueOf(denominator));
        if (divided[1].signum() != 0
                || divided[0].compareTo(LONG_MIN) < 0
                || divided[0].compareTo(LONG_MAX) > 0) {
            throw new IllegalArgumentException("percent is not exact");
        }
        return divided[0].longValue();
    }
}
