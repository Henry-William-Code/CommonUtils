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

    /**
     * 返回最低的那个 1 所在的位号。
     * {@code lowestSetBit(1)} 是 0，{@code lowestSetBit(8)} 是 3，{@code lowestSetBit(Long.MIN_VALUE)} 是 63。
     * value 为 0 时返回 -1，不抛异常。不修改 {@link #testBit(long, int)} 和 {@link #toggleBit(long, int)}。
     *
     * @param value 原值
     * @return 0 到 63；没有 1 时返回 -1
     */
    public static int lowestSetBit(long value) {
        if (value == 0L) {
            return -1;
        }
        return Long.numberOfTrailingZeros(value);
    }

    /**
     * 返回最高的那个 1 所在的位号。
     * {@code highestSetBit(1)} 是 0，{@code highestSetBit(8)} 是 3，{@code highestSetBit(Long.MIN_VALUE)} 是 63。
     * {@code highestSetBit(-1)} 是 63。value 为 0 时返回 -1，不抛异常。
     * 不修改 {@link #lowestSetBit(long)} 和 {@link #testBit(long, int)}。
     *
     * @param value 原值
     * @return 0 到 63；没有 1 时返回 -1
     */
    public static int highestSetBit(long value) {
        if (value == 0L) {
            return -1;
        }
        return 63 - Long.numberOfLeadingZeros(value);
    }

    /**
     * 把 value 循环左移 distance 位。
     * 移出的高位从低位补回。distance 只取低 6 位，因此 64 与 0 相同，-1 等于左移 63 位。
     * {@code rotateLeft(1, 1)} 是 2，{@code rotateLeft(1, 63)} 是 {@link Long#MIN_VALUE}。
     * 不抛异常。不修改 {@link #highestSetBit(long)}。
     *
     * @param value    原值
     * @param distance 移位量，按 64 取模
     * @return 循环左移后的值
     */
    public static long rotateLeft(long value, int distance) {
        int shift = distance & 63;
        if (shift == 0) {
            return value;
        }
        return (value << shift) | (value >>> (64 - shift));
    }

    /**
     * 把 value 循环右移 distance 位。
     * 移出的低位从高位补回。distance 只取低 6 位，因此 64 与 0 相同，-1 等于右移 63 位。
     * {@code rotateRight(1, 1)} 是 {@link Long#MIN_VALUE}，{@code rotateRight(Long.MIN_VALUE, 1)} 是 {@code 1L << 62}。
     * 不抛异常。不修改 {@link #rotateLeft(long, int)}。
     *
     * @param value    原值
     * @param distance 移位量，按 64 取模
     * @return 循环右移后的值
     */
    public static long rotateRight(long value, int distance) {
        int shift = distance & 63;
        if (shift == 0) {
            return value;
        }
        return (value >>> shift) | (value << (64 - shift));
    }

    /**
     * 返回 value 里 1 的个数，范围是 0 到 64。
     * {@code bitCount(0)} 是 0，{@code bitCount(1)} 是 1，{@code bitCount(-1)} 是 64。
     * {@code bitCount(Long.MIN_VALUE)} 是 1。不抛异常。
     * 不修改 {@link #rotateRight(long, int)} 和 {@link #testBit(long, int)}。
     *
     * @param value 原值
     * @return 1 的个数
     */
    public static int bitCount(long value) {
        return Long.bitCount(value);
    }

    /**
     * 判断 value 里 1 的个数是不是偶数。
     * {@code evenParity(0)} 和 {@code evenParity(3)} 返回 true。{@code evenParity(1)} 返回 false。
     * {@code evenParity(-1)} 返回 true，因为 64 是偶数。不抛异常。
     * 不修改 {@link #bitCount(long)}。
     *
     * @param value 原值
     * @return 1 的个数为偶数时返回 true
     */
    public static boolean evenParity(long value) {
        return (Long.bitCount(value) & 1) == 0;
    }

    /**
     * 返回从最高位起连续 0 的个数，范围是 0 到 64。
     * {@code leadingZeros(0)} 是 64，{@code leadingZeros(1)} 是 63，{@code leadingZeros(-1)} 是 0。
     * {@code leadingZeros(Long.MIN_VALUE)} 是 0。不抛异常。
     * 不修改 {@link #highestSetBit(long)} 和 {@link #evenParity(long)}。
     *
     * @param value 原值
     * @return 前导零的个数
     */
    public static int leadingZeros(long value) {
        return Long.numberOfLeadingZeros(value);
    }

    /**
     * 返回从最低位起连续 0 的个数，范围是 0 到 64。
     * {@code trailingZeros(0)} 是 64，{@code trailingZeros(1)} 是 0，{@code trailingZeros(2)} 是 1。
     * {@code trailingZeros(Long.MIN_VALUE)} 是 63。不抛异常。
     * 不修改 {@link #lowestSetBit(long)} 和 {@link #leadingZeros(long)}。
     *
     * @param value 原值
     * @return 后导零的个数
     */
    public static int trailingZeros(long value) {
        return Long.numberOfTrailingZeros(value);
    }

    /**
     * 判断 value 里 1 的个数是不是奇数。
     * {@code oddParity(1)} 返回 true。{@code oddParity(0)} 和 {@code oddParity(3)} 返回 false。
     * {@code oddParity(-1)} 返回 false，因为 64 是偶数。不抛异常。
     * 不修改 {@link #evenParity(long)} 和 {@link #trailingZeros(long)}。
     *
     * @param value 原值
     * @return 1 的个数为奇数时返回 true
     */
    public static boolean oddParity(long value) {
        return (Long.bitCount(value) & 1) != 0;
    }

    /**
     * 返回两个 long 有多少位不同，范围是 0 到 64。
     * {@code hammingDistance(0, 0)} 是 0。{@code hammingDistance(1, 0)} 是 1。
     * {@code hammingDistance(-1, 0)} 是 64。不抛异常。
     * 不修改 {@link #bitCount(long)} 和 {@link #oddParity(long)}。
     * 这和 {@code BytesUtil.hamming} 不是同一个方法。
     *
     * @param left  左值
     * @param right 右值
     * @return 不同位的个数
     */
    public static int hammingDistance(long left, long right) {
        return Long.bitCount(left ^ right);
    }

    /**
     * 判断 value 的最高位是不是 1。
     * {@code signBit(0)} 和 {@code signBit(Long.MAX_VALUE)} 返回 false。
     * {@code signBit(-1)} 和 {@code signBit(Long.MIN_VALUE)} 返回 true。
     * 不抛异常。不修改 {@link #highestSetBit(long)} 和 {@link #hammingDistance(long, long)}。
     *
     * @param value 原值
     * @return 最高位为 1 时返回 true
     */
    public static boolean signBit(long value) {
        return value < 0L;
    }

    private static void checkIndex(int index) {
        if (index < 0 || index > 63) {
            throw new IllegalArgumentException("bit index is invalid");
        }
    }
}
