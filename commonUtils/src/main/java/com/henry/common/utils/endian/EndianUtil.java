package com.henry.common.utils.endian;

/**
 * 大端字节序的 32 位整数读写。高字节在低下标。
 * 已发布的 1.0.12 没有这个类。不使用 Android API。
 */
public class EndianUtil {

    private EndianUtil() {
    }

    /**
     * 从 data 的 offset 起读取 4 个字节，按大端解释成 int。
     * {@code getInt(new byte[] {0, 0, 0, 1}, 0)} 是 1。最高字节是 {@code (byte) 0xff} 时结果为负。
     * data 为 null，或 offset 小于 0，或剩余字节不足 4 个时抛出 {@link IllegalArgumentException}。
     * 不修改 data。
     *
     * @param data   原数组，不能为 null
     * @param offset 起始下标
     * @return 大端 int
     */
    public static int getInt(byte[] data, int offset) {
        check(data, offset, 4);
        return ((data[offset] & 0xff) << 24)
                | ((data[offset + 1] & 0xff) << 16)
                | ((data[offset + 2] & 0xff) << 8)
                | (data[offset + 3] & 0xff);
    }

    /**
     * 把 value 按大端写入 data 的 offset 起的 4 个字节。
     * {@code 0x01020304} 写成 {@code 01 02 03 04}。{@code Integer.MIN_VALUE} 写成 {@code 80 00 00 00}。
     * data 为 null，或 offset 越界时抛出 {@link IllegalArgumentException}，不写入部分字节。
     * 不修改 {@link #getInt(byte[], int)} 的读取规则。
     *
     * @param data   目标数组，不能为 null
     * @param offset 起始下标
     * @param value  要写入的 int
     */
    public static void putInt(byte[] data, int offset, int value) {
        check(data, offset, 4);
        data[offset] = (byte) (value >>> 24);
        data[offset + 1] = (byte) (value >>> 16);
        data[offset + 2] = (byte) (value >>> 8);
        data[offset + 3] = (byte) value;
    }

    /**
     * 从 data 的 offset 起按大端读取 4 个字节，返回无符号值，范围是 0 到 4294967295。
     * {@code getUnsignedInt(new byte[] {0, 0, 0, 1}, 0)} 是 1。
     * 四个 {@code (byte) 0xff} 返回 4294967295。
     * data 为 null，或 offset 小于 0，或剩余字节不足 4 个时抛出 {@link IllegalArgumentException}。
     * 不修改 data。不修改 {@link #getInt(byte[], int)}。
     *
     * @param data   原数组，不能为 null
     * @param offset 起始下标
     * @return 0 到 4294967295
     */
    public static long getUnsignedInt(byte[] data, int offset) {
        check(data, offset, 4);
        return ((data[offset] & 0xffL) << 24)
                | ((data[offset + 1] & 0xffL) << 16)
                | ((data[offset + 2] & 0xffL) << 8)
                | (data[offset + 3] & 0xffL);
    }

    /**
     * 从 data 的 offset 起读取 2 个字节，按大端解释成 short。
     * {@code getShort(new byte[] {0, 1}, 0)} 是 1。最高字节是 {@code (byte) 0xff} 时结果为负。
     * data 为 null，或 offset 小于 0，或剩余字节不足 2 个时抛出 {@link IllegalArgumentException}。
     * 不修改 data。不修改 {@link #getInt(byte[], int)}。
     *
     * @param data   原数组，不能为 null
     * @param offset 起始下标
     * @return 大端 short
     */
    public static short getShort(byte[] data, int offset) {
        check(data, offset, 2);
        return (short) (((data[offset] & 0xff) << 8) | (data[offset + 1] & 0xff));
    }

    /**
     * 把 value 的低 16 位按大端写入 data 的 offset 起的 2 个字节。
     * {@code 0x0102} 写成 {@code 01 02}。{@code -1} 写成 {@code FF FF}。
     * data 为 null，或 offset 越界时抛出 {@link IllegalArgumentException}，不写入部分字节。
     * 不修改 {@link #getShort(byte[], int)} 的读取规则。
     *
     * @param data   目标数组，不能为 null
     * @param offset 起始下标
     * @param value  要写入的 short
     */
    public static void putShort(byte[] data, int offset, short value) {
        check(data, offset, 2);
        data[offset] = (byte) (value >>> 8);
        data[offset + 1] = (byte) value;
    }

    /**
     * 从 data 的 offset 起按大端读取 2 个字节，返回无符号值，范围是 0 到 65535。
     * {@code getUnsignedShort(new byte[] {0, 1}, 0)} 是 1。
     * {@code getUnsignedShort(new byte[] {(byte) 0xff, (byte) 0xff}, 0)} 是 65535。
     * data 为 null，或 offset 小于 0，或剩余字节不足 2 个时抛出 {@link IllegalArgumentException}。
     * 不修改 data。不修改 {@link #getShort(byte[], int)}。
     *
     * @param data   原数组，不能为 null
     * @param offset 起始下标
     * @return 0 到 65535
     */
    public static int getUnsignedShort(byte[] data, int offset) {
        check(data, offset, 2);
        return ((data[offset] & 0xff) << 8) | (data[offset + 1] & 0xff);
    }

    /**
     * 把 0 到 65535 的 value 按大端写入 data 的 offset 起的 2 个字节。
     * {@code 1} 写成 {@code 00 01}。{@code 65535} 写成 {@code FF FF}。
     * value 超出 0 到 65535，或 data 为 null，或 offset 越界时抛出 {@link IllegalArgumentException}，不写入部分字节。
     * 不修改 {@link #getUnsignedShort(byte[], int)} 的读取规则。
     *
     * @param data   目标数组，不能为 null
     * @param offset 起始下标
     * @param value  0 到 65535
     */
    public static void putUnsignedShort(byte[] data, int offset, int value) {
        if (value < 0 || value > 65535) {
            throw new IllegalArgumentException("value is out of range");
        }
        check(data, offset, 2);
        data[offset] = (byte) (value >>> 8);
        data[offset + 1] = (byte) value;
    }

    /**
     * 从 data 的 offset 起读取 8 个字节，按大端解释成 long。
     * 末字节是 1、其余是 0 时返回 1。最高字节是 {@code (byte) 0x80}、其余是 0 时返回 {@link Long#MIN_VALUE}。
     * data 为 null，或 offset 小于 0，或剩余字节不足 8 个时抛出 {@link IllegalArgumentException}。
     * 不修改 data。不修改 {@link #getInt(byte[], int)} 和 {@link #getShort(byte[], int)}。
     *
     * @param data   原数组，不能为 null
     * @param offset 起始下标
     * @return 大端 long
     */
    public static long getLong(byte[] data, int offset) {
        check(data, offset, 8);
        long value = 0L;
        for (int i = 0; i < 8; i++) {
            value = (value << 8) | (data[offset + i] & 0xffL);
        }
        return value;
    }

    /**
     * 把 value 按大端写入 data 的 offset 起的 8 个字节。
     * {@code 1} 写成末字节 1、其余 0。{@code Long.MIN_VALUE} 写成 {@code 80} 后面 7 个 0。
     * data 为 null，或 offset 越界时抛出 {@link IllegalArgumentException}，不写入部分字节。
     * 不修改 {@link #getLong(byte[], int)} 的读取规则。
     *
     * @param data   目标数组，不能为 null
     * @param offset 起始下标
     * @param value  要写入的 long
     */
    public static void putLong(byte[] data, int offset, long value) {
        check(data, offset, 8);
        for (int i = 0; i < 8; i++) {
            data[offset + i] = (byte) (value >>> (56 - 8 * i));
        }
    }

    private static void check(byte[] data, int offset, int width) {
        if (data == null) {
            throw new IllegalArgumentException("array is null");
        }
        if (offset < 0 || offset > data.length - width) {
            throw new IllegalArgumentException("offset is invalid");
        }
    }
}
