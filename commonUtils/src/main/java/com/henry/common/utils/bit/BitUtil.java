package com.henry.common.utils.bit;

/**
 * long 的单个二进制位。位号 0 是最低位，63 是符号位。
 * 已发布的 1.0.11 没有这个类。不使用 Android API。
 */
public class BitUtil {

    private BitUtil() {
    }

    /**
     * 判断 value 的第 index 位是否为 1。
     * index 只能是 0 到 63。超出范围抛出 {@link IllegalArgumentException}。
     * {@code testBit(Long.MIN_VALUE, 63)} 为 true。不修改 value。
     *
     * @param value 原值
     * @param index 位号，0 是最低位
     * @return 该位为 1 时返回 true
     */
    public static boolean testBit(long value, int index) {
        checkIndex(index);
        return (value & (1L << index)) != 0L;
    }

    /**
     * 把第 index 位设为 1，返回新值。
     * 其他位保持不变。该位已经是 1 时返回原值。
     * index 只能是 0 到 63。超出范围抛出 {@link IllegalArgumentException}。
     * {@code setBit(0L, 63)} 等于 {@link Long#MIN_VALUE}。
     *
     * @param value 原值
     * @param index 位号，0 是最低位
     * @return 置位后的值
     */
    public static long setBit(long value, int index) {
        checkIndex(index);
        return value | (1L << index);
    }

    /**
     * 把第 index 位清为 0，返回新值。
     * 其他位保持不变。该位已经是 0 时返回原值。
     * index 只能是 0 到 63。超出范围抛出 {@link IllegalArgumentException}。
     * {@code clearBit(Long.MIN_VALUE, 63)} 等于 0。
     * 不修改 {@link #setBit(long, int)} 和 {@link #testBit(long, int)}。
     *
     * @param value 原值
     * @param index 位号，0 是最低位
     * @return 清位后的值
     */
    public static long clearBit(long value, int index) {
        checkIndex(index);
        return value & ~(1L << index);
    }

    /**
     * 翻转第 index 位，返回新值。
     * 该位是 0 时变成 1，是 1 时变成 0。其他位保持不变。
     * index 只能是 0 到 63。超出范围抛出 {@link IllegalArgumentException}。
     * {@code toggleBit(Long.MIN_VALUE, 63)} 等于 0，{@code toggleBit(0, 63)} 等于 {@link Long#MIN_VALUE}。
     * 不修改 {@link #setBit(long, int)} 和 {@link #clearBit(long, int)}。
     *
     * @param value 原值
     * @param index 位号，0 是最低位
     * @return 翻转后的值
     */
    public static long toggleBit(long value, int index) {
        checkIndex(index);
        return value ^ (1L << index);
    }

    private static void checkIndex(int index) {
        if (index < 0 || index > 63) {
            throw new IllegalArgumentException("bit index is invalid");
        }
    }
}
