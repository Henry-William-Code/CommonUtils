package com.henry.common.utils.aspect;

import java.math.BigInteger;

/**
 * 整数宽高的容纳缩放。不放大，不能整除的边向下取整。
 * 已发布的 1.0.12 没有这个类。不使用 Android API。
 */
public class AspectUtil {

    private static final BigInteger LONG_MAX = BigInteger.valueOf(Long.MAX_VALUE);

    private AspectUtil() {
    }

    /**
     * 判断原尺寸是否已经落在限制框内。
     * 四个数都必须大于 0，否则抛出 {@link IllegalArgumentException}。
     * 宽和高分别小于等于上限时返回 true，不比较比例。
     *
     * @param width     原宽，必须为正
     * @param height    原高，必须为正
     * @param maxWidth  最大宽，必须为正
     * @param maxHeight 最大高，必须为正
     * @return 不超出限制框时返回 true
     */
    public static boolean fits(long width, long height, long maxWidth, long maxHeight) {
        checkPositive(width, height, maxWidth, maxHeight);
        return width <= maxWidth && height <= maxHeight;
    }

    /**
     * 把原尺寸缩进限制框，保持整数比例，不放大。
     * 已经放得下时返回原宽高。更宽时宽取最大宽，高按比例向下取整；更高时高取最大高，宽按比例向下取整。
     * 取整后另一边变成 0 时抛出 {@link IllegalArgumentException}。四个数都必须大于 0。
     * 每次返回新数组。不修改 {@link #fits(long, long, long, long)}。
     *
     * @param width     原宽，必须为正
     * @param height    原高，必须为正
     * @param maxWidth  最大宽，必须为正
     * @param maxHeight 最大高，必须为正
     * @return 长度为 2 的数组，下标 0 是宽，下标 1 是高
     */
    public static long[] contain(long width, long height, long maxWidth, long maxHeight) {
        checkPositive(width, height, maxWidth, maxHeight);
        if (width <= maxWidth && height <= maxHeight) {
            return new long[] {width, height};
        }
        BigInteger widthLimit = BigInteger.valueOf(width).multiply(BigInteger.valueOf(maxHeight));
        BigInteger heightLimit = BigInteger.valueOf(height).multiply(BigInteger.valueOf(maxWidth));
        if (widthLimit.compareTo(heightLimit) >= 0) {
            return new long[] {maxWidth, scale(height, maxWidth, width)};
        }
        return new long[] {scale(width, maxHeight, height), maxHeight};
    }

    private static long scale(long numerator, long multiplier, long denominator) {
        BigInteger value = BigInteger.valueOf(numerator).multiply(BigInteger.valueOf(multiplier))
                .divide(BigInteger.valueOf(denominator));
        if (value.signum() <= 0 || value.compareTo(LONG_MAX) > 0) {
            throw new IllegalArgumentException("aspect truncates to zero");
        }
        return value.longValue();
    }

    private static void checkPositive(long width, long height, long maxWidth, long maxHeight) {
        if (width <= 0L || height <= 0L || maxWidth <= 0L || maxHeight <= 0L) {
            throw new IllegalArgumentException("size is invalid");
        }
    }
}
