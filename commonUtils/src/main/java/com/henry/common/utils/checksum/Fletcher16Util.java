package com.henry.common.utils.checksum;

import java.nio.charset.StandardCharsets;

/**
 * Fletcher-16 校验。两个累加器都对 255 取模，结果是 {@code (sum2 << 8) | sum1}。
 * 与同包的 {@link Crc16Util}、{@link Crc32Util}、{@link Adler32Util} 不是同一个算法。
 * 已发布的 1.0.14 没有这个类。不使用 Android API。
 */
public class Fletcher16Util {

    private Fletcher16Util() {
    }

    /**
     * 计算字节数组的 Fletcher-16。
     * data 为 null 或空数组时返回 0。因此无法从返回值区分 null 和空数组。
     * 结果范围是 0 到 65535。ASCII {@code abcde} 的结果是 {@code 0xC8F0}。
     * 不修改 data。
     *
     * @param data 原始字节，允许为 null
     * @return Fletcher-16
     */
    public static int checksum(byte[] data) {
        int sum1 = 0;
        int sum2 = 0;
        if (data != null) {
            for (int i = 0; i < data.length; i++) {
                sum1 = (sum1 + (data[i] & 0xFF)) % 255;
                sum2 = (sum2 + sum1) % 255;
            }
        }
        return (sum2 << 8) | sum1;
    }

    /**
     * 按 UTF-8 计算文本的 Fletcher-16。
     * text 为 null 或空串时返回 0。规则与 {@link #checksum(byte[])} 相同。
     * 不修改 {@link #checksum(byte[])}。
     *
     * @param text 文本，允许为 null
     * @return Fletcher-16
     */
    public static int checksumUtf8(String text) {
        if (text == null || text.length() == 0) {
            return 0;
        }
        return checksum(text.getBytes(StandardCharsets.UTF_8));
    }
}
