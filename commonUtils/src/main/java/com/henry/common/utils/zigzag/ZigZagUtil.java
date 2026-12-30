package com.henry.common.utils.zigzag;

/**
 * ZigZag 编码。把有符号 long 映射成适合变长整数的非负形态，但结果仍放在 long 里。
 * 已发布的 1.0.14 没有这个类。不使用 Android API。
 */
public class ZigZagUtil {

    private ZigZagUtil() {
    }

    /**
     * 把有符号值编成 ZigZag。
     * {@code encode(0)} 是 0，{@code encode(-1)} 是 1，{@code encode(1)} 是 2，{@code encode(-2)} 是 3。
     * {@code encode(Long.MIN_VALUE)} 是 -1。不抛异常。
     *
     * @param value 原值
     * @return ZigZag 编码
     */
    public static long encode(long value) {
        return (value << 1) ^ (value >> 63);
    }

    /**
     * 把 ZigZag 编码还原成有符号值。
     * {@code decode(0)} 是 0，{@code decode(1)} 是 -1，{@code decode(2)} 是 1。
     * {@code decode(encode(value))} 等于 value。不抛异常。
     * 不修改 {@link #encode(long)}。
     *
     * @param encoded ZigZag 编码
     * @return 原值
     */
    public static long decode(long encoded) {
        return (encoded >>> 1) ^ -(encoded & 1L);
    }
}
