package com.henry.common.utils.varint;

/**
 * 无符号 LEB128 变长整数。只接受 0 到 {@link Long#MAX_VALUE}。
 * 已发布的 1.0.13 没有这个类。不使用 Android API。
 */
public class VarintUtil {

    private VarintUtil() {
    }

    /**
     * 把非负 long 编成无符号 LEB128。
     * {@code encodeUnsigned(0)} 是 {@code {0}}。{@code encodeUnsigned(127)} 是 {@code {127}}。
     * {@code encodeUnsigned(128)} 是 {@code {(byte) 0x80, 1}}。
     * value 小于 0 时抛出 {@link IllegalArgumentException}。每次返回新数组。
     *
     * @param value 0 到 {@link Long#MAX_VALUE}
     * @return 编码后的字节
     */
    public static byte[] encodeUnsigned(long value) {
        if (value < 0L) {
            throw new IllegalArgumentException("value is negative");
        }
        byte[] buffer = new byte[9];
        int length = 0;
        long remaining = value;
        while (remaining >= 128L) {
            buffer[length] = (byte) ((remaining & 0x7FL) | 0x80L);
            length++;
            remaining >>>= 7;
        }
        buffer[length] = (byte) remaining;
        length++;
        byte[] encoded = new byte[length];
        System.arraycopy(buffer, 0, encoded, 0, length);
        return encoded;
    }

    /**
     * 从 offset 起解码一个无符号 LEB128，返回解码后的值。
     * 最多读取 9 个字节。结果必须落在 0 到 {@link Long#MAX_VALUE}。
     * data 为 null、offset 越界、编码被截断、超过 9 字节，或解出的值超出 long 时抛出 {@link IllegalArgumentException}。
     * 不修改 data。不修改 {@link #encodeUnsigned(long)}。
     *
     * @param data   编码字节，不能为 null
     * @param offset 起始下标
     * @return 解码后的非负值
     */
    public static long decodeUnsigned(byte[] data, int offset) {
        if (data == null) {
            throw new IllegalArgumentException("data is null");
        }
        if (offset < 0 || offset >= data.length) {
            throw new IllegalArgumentException("offset is invalid");
        }
        long result = 0L;
        int shift = 0;
        for (int i = 0; i < 9; i++) {
            int index = offset + i;
            if (index >= data.length) {
                throw new IllegalArgumentException("varint is truncated");
            }
            int current = data[index] & 0xFF;
            result |= ((long) (current & 0x7F)) << shift;
            if ((current & 0x80) == 0) {
                if (result < 0L) {
                    throw new IllegalArgumentException("varint is out of range");
                }
                return result;
            }
            shift += 7;
        }
        throw new IllegalArgumentException("varint is too long");
    }

    /**
     * 返回非负 long 编成无符号 LEB128 后的字节数，范围是 1 到 9。
     * {@code encodedUnsignedLength(0)} 和 {@code encodedUnsignedLength(127)} 是 1。
     * {@code encodedUnsignedLength(128)} 是 2。{@code encodedUnsignedLength(Long.MAX_VALUE)} 是 9。
     * value 小于 0 时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #encodeUnsigned(long)}。
     *
     * @param value 0 到 {@link Long#MAX_VALUE}
     * @return 编码字节数
     */
    public static int encodedUnsignedLength(long value) {
        if (value < 0L) {
            throw new IllegalArgumentException("value is negative");
        }
        int length = 1;
        long remaining = value;
        while (remaining >= 128L) {
            length++;
            remaining >>>= 7;
        }
        return length;
    }
}
