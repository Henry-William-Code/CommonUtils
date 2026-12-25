package com.henry.common.utils.checksum;

import java.nio.charset.StandardCharsets;
import java.util.zip.Adler32;

/**
 * Adler-32 校验。
 * 与同包的 {@link Crc32Util} 不同。已发布的 1.0.13 没有这个类。
 * 只使用 JDK 的 {@link Adler32}，不使用 Android API。
 */
public class Adler32Util {

    private Adler32Util() {
    }

    /**
     * 计算字节数组的 Adler-32。
     * data 为 null 或空数组时返回 1，这是 Adler-32 的初始值。
     * 因此无法从返回值区分 null 和空数组。
     * 结果是无符号 32 位值，放在 long 的低 32 位，范围是 0 到 4294967295。
     * {@code checksum("123456789")} 对应的字节结果是 {@code 0x091E01DE}。
     * 不修改 data。
     *
     * @param data 原始字节，允许为 null
     * @return Adler-32
     */
    public static long checksum(byte[] data) {
        Adler32 adler32 = new Adler32();
        if (data != null && data.length > 0) {
            adler32.update(data);
        }
        return adler32.getValue();
    }

    /**
     * 按 UTF-8 计算文本的 Adler-32。
     * text 为 null 或空串时返回 1。规则与 {@link #checksum(byte[])} 相同。
     * 不修改 {@link #checksum(byte[])}。
     *
     * @param text 文本，允许为 null
     * @return Adler-32
     */
    public static long checksumUtf8(String text) {
        if (text == null || text.length() == 0) {
            return 1L;
        }
        return checksum(text.getBytes(StandardCharsets.UTF_8));
    }
}
