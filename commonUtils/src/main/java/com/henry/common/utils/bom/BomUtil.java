package com.henry.common.utils.bom;

/**
 * 识别字节序标记。只看开头，不解码正文。
 * 已发布的 1.0.12 没有这个类。不使用 Android API。
 */
public class BomUtil {

    private BomUtil() {
    }

    /**
     * 返回开头 BOM 的字节数。
     * UTF-8 是 3，UTF-16 是 2，UTF-32 是 4。没有 BOM 时返回 0。
     * {@code FF FE 00 00} 按 UTF-32LE 算 4，不是 UTF-16LE。
     * data 为 null 时抛出 {@link IllegalArgumentException}。空数组返回 0。不修改 data。
     *
     * @param data 文件或缓冲区开头，不能为 null
     * @return 0、2、3 或 4
     */
    public static int length(byte[] data) {
        return detect(data);
    }

    /**
     * 返回开头 BOM 对应的字符集名称。
     * 可能是 {@code UTF-8}、{@code UTF-16LE}、{@code UTF-16BE}、{@code UTF-32LE}、{@code UTF-32BE}。
     * 没有 BOM 时返回空串。规则与 {@link #length(byte[])} 相同。
     * data 为 null 时抛出 {@link IllegalArgumentException}。不修改 data。
     *
     * @param data 文件或缓冲区开头，不能为 null
     * @return 字符集名称；没有 BOM 时返回空串
     */
    public static String charset(byte[] data) {
        switch (detect(data)) {
            case 3:
                return "UTF-8";
            case 4:
                if ((data[0] & 0xff) == 0xff) {
                    return "UTF-32LE";
                }
                return "UTF-32BE";
            case 2:
                if ((data[0] & 0xff) == 0xff) {
                    return "UTF-16LE";
                }
                return "UTF-16BE";
            default:
                return "";
        }
    }

    private static int detect(byte[] data) {
        if (data == null) {
            throw new IllegalArgumentException("array is null");
        }
        if (startsWith(data, new int[] {0xff, 0xfe, 0x00, 0x00})) {
            return 4;
        }
        if (startsWith(data, new int[] {0x00, 0x00, 0xfe, 0xff})) {
            return 4;
        }
        if (startsWith(data, new int[] {0xef, 0xbb, 0xbf})) {
            return 3;
        }
        if (startsWith(data, new int[] {0xff, 0xfe}) || startsWith(data, new int[] {0xfe, 0xff})) {
            return 2;
        }
        return 0;
    }

    private static boolean startsWith(byte[] data, int[] prefix) {
        if (data.length < prefix.length) {
            return false;
        }
        for (int i = 0; i < prefix.length; i++) {
            if ((data[i] & 0xff) != prefix[i]) {
                return false;
            }
        }
        return true;
    }
}
