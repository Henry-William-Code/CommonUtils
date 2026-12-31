package com.henry.common.utils.checksum;

import java.nio.charset.StandardCharsets;

/**
 * CRC-16/CCITT-FALSE 校验。多项式 {@code 0x1021}，初始值 {@code 0xFFFF}，不反射，结果不异或。
 * 与同包的 {@link Crc32Util}、{@link Adler32Util} 不是同一个算法。
 * 已发布的 1.0.14 没有这个类。不使用 Android API。
 */
public class Crc16Util {

    private Crc16Util() {
    }

    /**
     * 计算字节数组的 CRC-16/CCITT-FALSE。
     * data 为 null 或空数组时返回 {@code 0xFFFF}，这是该算法的初始值。
     * 因此无法从返回值区分 null 和空数组。
     * 结果范围是 0 到 65535。ASCII {@code 123456789} 的结果是 {@code 0x29B1}。
     * 不修改 data。
     *
     * @param data 原始字节，允许为 null
     * @return CRC-16
     */
    public static int checksum(byte[] data) {
        int crc = 0xFFFF;
        if (data == null) {
            return crc;
        }
        for (int i = 0; i < data.length; i++) {
            crc ^= (data[i] & 0xFF) << 8;
            for (int bit = 0; bit < 8; bit++) {
                if ((crc & 0x8000) != 0) {
                    crc = ((crc << 1) ^ 0x1021) & 0xFFFF;
                } else {
                    crc = (crc << 1) & 0xFFFF;
                }
            }
        }
        return crc;
    }

    /**
     * 按 UTF-8 计算文本的 CRC-16/CCITT-FALSE。
     * text 为 null 或空串时返回 {@code 0xFFFF}。规则与 {@link #checksum(byte[])} 相同。
     * 不修改 {@link #checksum(byte[])}。
     *
     * @param text 文本，允许为 null
     * @return CRC-16
     */
    public static int checksumUtf8(String text) {
        if (text == null || text.length() == 0) {
            return 0xFFFF;
        }
        return checksum(text.getBytes(StandardCharsets.UTF_8));
    }
}
