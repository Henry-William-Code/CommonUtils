package com.henry.common.utils.fraction;

import java.math.BigInteger;

/**
 * 整数分数。约分和比较都用精确整数，不转成浮点。
 * 已发布的 1.0.12 没有这个类。不使用 Android API。
 */
public class FractionUtil {

    private static final BigInteger LONG_MIN = BigInteger.valueOf(Long.MIN_VALUE);
    private static final BigInteger LONG_MAX = BigInteger.valueOf(Long.MAX_VALUE);

    private FractionUtil() {
    }

    /**
     * 把分数约成最简形式，分母为正。
     * {@code reduce(2, 4)} 是 {@code {1, 2}}，{@code reduce(-2, 4)} 和 {@code reduce(2, -4)} 都是 {@code {-1, 2}}。
     * {@code reduce(0, -5)} 是 {@code {0, 1}}。分母为 0 时抛出 {@link IllegalArgumentException}。
     * 约分后的分子或分母超出 long 时同样抛出 {@link IllegalArgumentException}，例如 {@code Long.MIN_VALUE} 除以 -1。
     * 每次返回新数组。
     *
     * @param numerator   分子
     * @param denominator 分母，不能为 0
     * @return 长度为 2 的数组，下标 0 是分子，下标 1 是正分母
     */
    public static long[] reduce(long numerator, long denominator) {
        if (denominator == 0L) {
            throw new IllegalArgumentException("denominator is zero");
        }
        BigInteger numeratorValue = BigInteger.valueOf(numerator);
        BigInteger denominatorValue = BigInteger.valueOf(denominator);
        if (denominatorValue.signum() < 0) {
            numeratorValue = numeratorValue.negate();
            denominatorValue = denominatorValue.negate();
        }
        BigInteger divisor = numeratorValue.gcd(denominatorValue);
        return new long[] {
                toLong(numeratorValue.divide(divisor)),
                toLong(denominatorValue.divide(divisor))
        };
    }

    /**
     * 比较两个分数。
     * 左分数小于右分数时返回 -1，相等返回 0，大于返回 1。
     * 任一分母为 0 时抛出 {@link IllegalArgumentException}。符号随各自的分子分母，不先约分到 long。
     * {@code compare(1, 2, 2, 4)} 是 0，{@code compare(-1, 2, 1, -2)} 也是 0。
     * 不修改 {@link #reduce(long, long)}。
     *
     * @param leftNumerator    左分子
     * @param leftDenominator  左分母，不能为 0
     * @param rightNumerator   右分子
     * @param rightDenominator 右分母，不能为 0
     * @return -1、0 或 1
     */
    public static int compare(long leftNumerator, long leftDenominator,
            long rightNumerator, long rightDenominator) {
        if (leftDenominator == 0L || rightDenominator == 0L) {
            throw new IllegalArgumentException("denominator is zero");
        }
        BigInteger left = BigInteger.valueOf(leftNumerator).multiply(BigInteger.valueOf(rightDenominator));
        BigInteger right = BigInteger.valueOf(rightNumerator).multiply(BigInteger.valueOf(leftDenominator));
        int comparison = left.compareTo(right);
        if ((leftDenominator < 0L) != (rightDenominator < 0L)) {
            comparison = -comparison;
        }
        return comparison;
    }

    /**
     * 判断分数是不是整数。
     * 分母能整除分子时返回 true，包括 {@code isInteger(0, -5)} 和 {@code isInteger(Long.MIN_VALUE, -1)}。
     * {@code isInteger(2, 4)} 返回 false。分母为 0 时抛出 {@link IllegalArgumentException}。
     * 不要求约分后的值落在 long 里。不修改 {@link #reduce(long, long)}。
     *
     * @param numerator   分子
     * @param denominator 分母，不能为 0
     * @return 分数是整数时返回 true
     */
    public static boolean isInteger(long numerator, long denominator) {
        if (denominator == 0L) {
            throw new IllegalArgumentException("denominator is zero");
        }
        BigInteger divisor = BigInteger.valueOf(denominator).abs();
        return BigInteger.valueOf(numerator).remainder(divisor).signum() == 0;
    }

    /**
     * 返回两个分数的和，并约成最简形式，分母为正。
     * {@code add(1, 2, 1, 2)} 是 {@code {1, 1}}。{@code add(1, 3, 1, 6)} 是 {@code {1, 2}}。
     * {@code add(-1, 2, 1, 2)} 是 {@code {0, 1}}。
     * 任一分母为 0，或约分后的分子分母超出 long 时抛出 {@link IllegalArgumentException}。
     * 每次返回新数组。不修改 {@link #reduce(long, long)} 和 {@link #isInteger(long, long)}。
     *
     * @param leftNumerator    左分子
     * @param leftDenominator  左分母，不能为 0
     * @param rightNumerator   右分子
     * @param rightDenominator 右分母，不能为 0
     * @return 长度为 2 的数组，下标 0 是分子，下标 1 是正分母
     */
    public static long[] add(long leftNumerator, long leftDenominator,
            long rightNumerator, long rightDenominator) {
        if (leftDenominator == 0L || rightDenominator == 0L) {
            throw new IllegalArgumentException("denominator is zero");
        }
        BigInteger numerator = BigInteger.valueOf(leftNumerator).multiply(BigInteger.valueOf(rightDenominator))
                .add(BigInteger.valueOf(rightNumerator).multiply(BigInteger.valueOf(leftDenominator)));
        BigInteger denominator = BigInteger.valueOf(leftDenominator).multiply(BigInteger.valueOf(rightDenominator));
        BigInteger divisor = numerator.gcd(denominator);
        numerator = numerator.divide(divisor);
        denominator = denominator.divide(divisor);
        if (denominator.signum() < 0) {
            numerator = numerator.negate();
            denominator = denominator.negate();
        }
        return new long[] {toLong(numerator), toLong(denominator)};
    }

    /**
     * 返回两个分数的差，并约成最简形式，分母为正。
     * {@code subtract(1, 2, 1, 2)} 是 {@code {0, 1}}。{@code subtract(1, 2, 1, 3)} 是 {@code {1, 6}}。
     * {@code subtract(1, 3, 1, 2)} 是 {@code {-1, 6}}。
     * 任一分母为 0，或约分后的分子分母超出 long 时抛出 {@link IllegalArgumentException}。
     * 每次返回新数组。不修改 {@link #add(long, long, long, long)} 和 {@link #reduce(long, long)}。
     *
     * @param leftNumerator    左分子
     * @param leftDenominator  左分母，不能为 0
     * @param rightNumerator   右分子
     * @param rightDenominator 右分母，不能为 0
     * @return 长度为 2 的数组，下标 0 是分子，下标 1 是正分母
     */
    public static long[] subtract(long leftNumerator, long leftDenominator,
            long rightNumerator, long rightDenominator) {
        if (leftDenominator == 0L || rightDenominator == 0L) {
            throw new IllegalArgumentException("denominator is zero");
        }
        BigInteger numerator = BigInteger.valueOf(leftNumerator).multiply(BigInteger.valueOf(rightDenominator))
                .subtract(BigInteger.valueOf(rightNumerator).multiply(BigInteger.valueOf(leftDenominator)));
        BigInteger denominator = BigInteger.valueOf(leftDenominator).multiply(BigInteger.valueOf(rightDenominator));
        BigInteger divisor = numerator.gcd(denominator);
        numerator = numerator.divide(divisor);
        denominator = denominator.divide(divisor);
        if (denominator.signum() < 0) {
            numerator = numerator.negate();
            denominator = denominator.negate();
        }
        return new long[] {toLong(numerator), toLong(denominator)};
    }

    /**
     * 返回两个分数的积，并约成最简形式，分母为正。
     * {@code multiply(1, 2, 2, 3)} 是 {@code {1, 3}}。{@code multiply(-1, 2, 1, 2)} 是 {@code {-1, 4}}。
     * {@code multiply(0, 5, 3, 7)} 是 {@code {0, 1}}。
     * 任一分母为 0，或约分后的分子分母超出 long 时抛出 {@link IllegalArgumentException}。
     * 每次返回新数组。不修改 {@link #subtract(long, long, long, long)} 和 {@link #reduce(long, long)}。
     *
     * @param leftNumerator    左分子
     * @param leftDenominator  左分母，不能为 0
     * @param rightNumerator   右分子
     * @param rightDenominator 右分母，不能为 0
     * @return 长度为 2 的数组，下标 0 是分子，下标 1 是正分母
     */
    public static long[] multiply(long leftNumerator, long leftDenominator,
            long rightNumerator, long rightDenominator) {
        if (leftDenominator == 0L || rightDenominator == 0L) {
            throw new IllegalArgumentException("denominator is zero");
        }
        BigInteger numerator = BigInteger.valueOf(leftNumerator).multiply(BigInteger.valueOf(rightNumerator));
        BigInteger denominator = BigInteger.valueOf(leftDenominator).multiply(BigInteger.valueOf(rightDenominator));
        BigInteger divisor = numerator.gcd(denominator);
        numerator = numerator.divide(divisor);
        denominator = denominator.divide(divisor);
        if (denominator.signum() < 0) {
            numerator = numerator.negate();
            denominator = denominator.negate();
        }
        return new long[] {toLong(numerator), toLong(denominator)};
    }

    /**
     * 返回两个分数的商，并约成最简形式，分母为正。
     * {@code divide(1, 2, 1, 3)} 是 {@code {3, 2}}。{@code divide(-1, 2, 1, 2)} 是 {@code {-1, 1}}。
     * 任一分母为 0，或右分子为 0，或约分后超出 long 时抛出 {@link IllegalArgumentException}。
     * 每次返回新数组。不修改 {@link #multiply(long, long, long, long)} 和 {@link #reduce(long, long)}。
     *
     * @param leftNumerator    左分子
     * @param leftDenominator  左分母，不能为 0
     * @param rightNumerator   右分子，不能为 0
     * @param rightDenominator 右分母，不能为 0
     * @return 长度为 2 的数组，下标 0 是分子，下标 1 是正分母
     */
    public static long[] divide(long leftNumerator, long leftDenominator,
            long rightNumerator, long rightDenominator) {
        if (leftDenominator == 0L || rightDenominator == 0L) {
            throw new IllegalArgumentException("denominator is zero");
        }
        if (rightNumerator == 0L) {
            throw new IllegalArgumentException("divisor is zero");
        }
        return multiply(leftNumerator, leftDenominator, rightDenominator, rightNumerator);
    }

    /**
     * 返回分数的相反数，并约成最简形式，分母为正。
     * {@code negate(1, 2)} 是 {@code {-1, 2}}。{@code negate(-2, -4)} 是 {@code {-1, 2}}。
     * {@code negate(0, -5)} 是 {@code {0, 1}}。
     * 分母为 0，或约分后超出 long 时抛出 {@link IllegalArgumentException}，例如 {@code negate(Long.MIN_VALUE, 1)}。
     * 每次返回新数组。不修改 {@link #reduce(long, long)} 和 {@link #divide(long, long, long, long)}。
     *
     * @param numerator   分子
     * @param denominator 分母，不能为 0
     * @return 长度为 2 的数组，下标 0 是分子，下标 1 是正分母
     */
    public static long[] negate(long numerator, long denominator) {
        if (denominator == 0L) {
            throw new IllegalArgumentException("denominator is zero");
        }
        BigInteger numeratorValue = BigInteger.valueOf(numerator).negate();
        BigInteger denominatorValue = BigInteger.valueOf(denominator);
        BigInteger divisor = numeratorValue.gcd(denominatorValue);
        numeratorValue = numeratorValue.divide(divisor);
        denominatorValue = denominatorValue.divide(divisor);
        if (denominatorValue.signum() < 0) {
            numeratorValue = numeratorValue.negate();
            denominatorValue = denominatorValue.negate();
        }
        return new long[] {toLong(numeratorValue), toLong(denominatorValue)};
    }

    private static long toLong(BigInteger value) {
        if (value.compareTo(LONG_MIN) < 0 || value.compareTo(LONG_MAX) > 0) {
            throw new IllegalArgumentException("fraction is out of range");
        }
        return value.longValue();
    }
}
