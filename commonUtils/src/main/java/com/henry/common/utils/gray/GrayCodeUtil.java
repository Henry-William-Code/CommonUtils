package com.henry.common.utils.gray;

/**
 * 二进制反射格雷码。相邻值只有一位不同。
 * 已发布的 1.0.14 没有这个类。不使用 Android API。
 */
public class GrayCodeUtil {

    private GrayCodeUtil() {
    }

    /**
     * 把普通二进制转成格雷码。
     * {@code toGray(0)} 是 0，{@code toGray(1)} 是 1，{@code toGray(2)} 是 3，{@code toGray(3)} 是 2。
     * 不抛异常。
     *
     * @param value 原值
     * @return 格雷码
     */
    public static long toGray(long value) {
        return value ^ (value >>> 1);
    }

    /**
     * 把格雷码转回普通二进制。
     * {@code fromGray(0)} 是 0，{@code fromGray(3)} 是 2，{@code fromGray(2)} 是 3。
     * {@code fromGray(toGray(value))} 等于 value。不抛异常。
     * 不修改 {@link #toGray(long)}。
     *
     * @param gray 格雷码
     * @return 原值
     */
    public static long fromGray(long gray) {
        long value = gray;
        long mask = gray;
        while (mask != 0L) {
            mask >>>= 1;
            value ^= mask;
        }
        return value;
    }
}
