package com.henry.common.utils.width;

/**
 * 按显示宽度估算字符串。宽字符占 2，组合记号和 C0/C1 控制符占 0，其余占 1。
 * 这是固定范围的近似，不是完整的 Unicode East Asian Width 表。
 * 已发布的 1.0.13 没有这个类。不使用 Android API。
 */
public class DisplayWidthUtil {

    private DisplayWidthUtil() {
    }

    /**
     * 返回文本的显示宽度。
     * null 或空串返回 0。按 Unicode 码点计算，不按 {@code char}。
     * 不成对的代理项按宽度 1 计算，不抛异常。
     * 不修改 {@link #isWide(int)}。
     *
     * @param text 原文，允许为 null
     * @return 显示宽度
     */
    public static int width(String text) {
        if (text == null || text.length() == 0) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < text.length(); ) {
            int codePoint = text.codePointAt(i);
            total += widthOf(codePoint);
            i += Character.charCount(codePoint);
        }
        return total;
    }

    /**
     * 判断码点是不是宽字符。
     * 宽字符包括部分汉字、假名、谚文和全角形式。组合记号和控制符返回 false。
     * 码点超出 Unicode 范围时返回 false，不抛异常。
     *
     * @param codePoint Unicode 码点
     * @return 宽字符时返回 true
     */
    public static boolean isWide(int codePoint) {
        return widthOf(codePoint) == 2;
    }

    private static int widthOf(int codePoint) {
        if (codePoint < 0 || codePoint > 0x10FFFF) {
            return 0;
        }
        if (codePoint <= 0x1F || (codePoint >= 0x7F && codePoint <= 0x9F)) {
            return 0;
        }
        if (isCombining(codePoint)) {
            return 0;
        }
        if (isWideRange(codePoint)) {
            return 2;
        }
        return 1;
    }

    private static boolean isCombining(int codePoint) {
        return (codePoint >= 0x0300 && codePoint <= 0x036F)
                || (codePoint >= 0x20D0 && codePoint <= 0x20FF)
                || (codePoint >= 0xFE20 && codePoint <= 0xFE2F);
    }

    private static boolean isWideRange(int codePoint) {
        return (codePoint >= 0x1100 && codePoint <= 0x115F)
                || (codePoint >= 0x2E80 && codePoint <= 0xA4CF && codePoint != 0x303F)
                || (codePoint >= 0xAC00 && codePoint <= 0xD7A3)
                || (codePoint >= 0xF900 && codePoint <= 0xFAFF)
                || (codePoint >= 0xFE10 && codePoint <= 0xFE19)
                || (codePoint >= 0xFE30 && codePoint <= 0xFE6F)
                || (codePoint >= 0xFF01 && codePoint <= 0xFF60)
                || (codePoint >= 0xFFE0 && codePoint <= 0xFFE6)
                || (codePoint >= 0x20000 && codePoint <= 0x3FFFD);
    }
}
