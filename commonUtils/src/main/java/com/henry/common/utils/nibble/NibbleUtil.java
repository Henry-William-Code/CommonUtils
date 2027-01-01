package com.henry.common.utils.nibble;

/**
 * 一个字节里的高低半字节。每个半字节的范围是 0 到 15。
 * 已发布的 1.0.14 没有这个类。不使用 Android API。
 */
public class NibbleUtil {

    private NibbleUtil() {
    }

    /**
     * 返回 value 的高 4 位，范围是 0 到 15。
     * {@code high(0xAB)} 是 10。{@code high((byte) 0xFF)} 是 15。不抛异常。
     *
     * @param value 原字节
     * @return 高半字节
     */
    public static int high(byte value) {
        return (value >>> 4) & 0x0F;
    }

    /**
     * 返回 value 的低 4 位，范围是 0 到 15。
     * {@code low(0xAB)} 是 11。{@code low((byte) 0xFF)} 是 15。不抛异常。
     * 不修改 {@link #high(byte)}。
     *
     * @param value 原字节
     * @return 低半字节
     */
    public static int low(byte value) {
        return value & 0x0F;
    }
}
