package com.henry.common.utils.color;

/**
 * 十六进制颜色。只接受带 {@code #} 的 RGB、ARGB、RRGGBB、AARRGGBB。
 * 不识别 {@code red}、{@code black} 等颜色名，也不解析 {@code rgb()} 或 {@code argb()}。
 * 不加新依赖，也不使用 Android API。已发布的 1.0.9 没有这个类。
 */
public class ColorUtil {

    private static final char[] HEX = {
            '0', '1', '2', '3', '4', '5', '6', '7',
            '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'
    };

    private ColorUtil() {
    }

    /**
     * 把十六进制颜色解析成 ARGB 的 32 位 int，alpha 在最高字节。
     * 接受 {@code #RGB}、{@code #ARGB}、{@code #RRGGBB}、{@code #AARRGGBB}。{@code #} 必须有，十六进制不区分大小写。
     * {@code #RGB} 扩展为不透明的 {@code #FFRRGGBB}，每个半字节重复一次，例如 {@code #0F8} 是 {@code 0xFF00FF88}。
     * {@code #ARGB} 扩展为 {@code #AARRGGBB}，每个半字节重复一次，例如 {@code #80F8} 是 {@code 0x8800FF88}。
     * {@code #RRGGBB} 的 alpha 是 {@code FF}。{@code #000} 是 {@code 0xFF000000}，不是 0。
     * 不 trim。前后空格、缺 {@code #}、{@code 0x} 前缀、长度不是 3/4/6/8、非十六进制字符，以及 null 或空串，
     * 都抛出 {@link IllegalArgumentException}，不返回 0，也不截断。
     *
     * @param text 带 {@code #} 的十六进制颜色，不能为 null
     * @return ARGB int
     */
    public static int parse(String text) {
        if (text == null || text.length() == 0 || text.charAt(0) != '#') {
            throw new IllegalArgumentException("color is invalid");
        }
        int hexLength = text.length() - 1;
        if (hexLength != 3 && hexLength != 4 && hexLength != 6 && hexLength != 8) {
            throw new IllegalArgumentException("color is invalid");
        }
        for (int i = 1; i < text.length(); i++) {
            if (hexValue(text.charAt(i)) < 0) {
                throw new IllegalArgumentException("color is invalid");
            }
        }
        String expanded = expand(text);
        int value = 0;
        for (int i = 0; i < expanded.length(); i++) {
            value = (value << 4) | hexValue(expanded.charAt(i));
        }
        return value;
    }

    /**
     * 把 ARGB int 写成大写 {@code #AARRGGBB}，共 9 个字符，alpha 不省略。
     * {@code toHex(0)} 是 {@code #00000000}，不是 {@code #FF000000}。
     * 对任意 int {@code n}，{@code parse(toHex(n))} 等于 n。
     *
     * @param color ARGB int
     * @return 9 个字符的大写十六进制颜色
     */
    public static String toHex(int color) {
        char[] out = new char[9];
        out[0] = '#';
        for (int i = 0; i < 8; i++) {
            int shift = (7 - i) * 4;
            out[i + 1] = HEX[(color >>> shift) & 0xf];
        }
        return new String(out);
    }

    /**
     * 把 ARGB int 写成大写 {@code #RRGGBB}，共 7 个字符，丢掉 alpha。
     * {@code toRgbHex(0)} 和 {@code toRgbHex(0xFF000000)} 都是 {@code #000000}。
     * {@code toRgbHex(0x80FF00AA)} 是 {@code #FF00AA}。alpha 为 0 时也不补成不透明，只是不写进结果。
     * 对任意 int {@code n}，{@code parse(toRgbHex(n))} 等于把 n 的 alpha 改成 {@code FF} 后的值。
     * 不修改 {@link #toHex(int)}：{@code toHex} 仍然返回 9 个字符的 {@code #AARRGGBB}。
     *
     * @param color ARGB int
     * @return 7 个字符的大写 RGB 颜色
     */
    public static String toRgbHex(int color) {
        char[] out = new char[7];
        out[0] = '#';
        for (int i = 0; i < 6; i++) {
            int shift = (5 - i) * 4;
            out[i + 1] = HEX[(color >>> shift) & 0xf];
        }
        return new String(out);
    }

    /**
     * 返回 ARGB int 的 alpha，范围是 0 到 255。
     * alpha 是最高字节。{@code alpha(0)} 是 0，{@code alpha(0x80FFFFFF)} 是 128，{@code alpha(0xFF000000)} 是 255。
     * 不修改入参。不修改 {@link #toHex(int)} 和 {@link #toRgbHex(int)}。
     *
     * @param color ARGB int
     * @return 0 到 255 的 alpha
     */
    public static int alpha(int color) {
        return (color >>> 24) & 0xff;
    }

    /**
     * 返回 ARGB int 的红色分量，范围是 0 到 255。
     * 红色是次高字节。{@code red(0x00FF0000)} 是 255，{@code red(0)} 是 0。
     * 不看 alpha。不修改 {@link #alpha(int)} 和 {@link #toRgbHex(int)}。
     *
     * @param color ARGB int
     * @return 0 到 255 的红色
     */
    public static int red(int color) {
        return (color >>> 16) & 0xff;
    }

    /**
     * 返回 ARGB int 的绿色分量，范围是 0 到 255。
     * 绿色是第三个字节。{@code green(0x0000FF00)} 是 255，{@code green(0)} 是 0。
     * 不看 alpha 和红色。不修改 {@link #red(int)} 和 {@link #alpha(int)}。
     *
     * @param color ARGB int
     * @return 0 到 255 的绿色
     */
    public static int green(int color) {
        return (color >>> 8) & 0xff;
    }

    /**
     * 返回 ARGB int 的蓝色分量，范围是 0 到 255。
     * 蓝色是最低字节。{@code blue(0x000000FF)} 是 255，{@code blue(0)} 是 0。
     * 不看 alpha、红色和绿色。不修改 {@link #green(int)} 和 {@link #red(int)}。
     *
     * @param color ARGB int
     * @return 0 到 255 的蓝色
     */
    public static int blue(int color) {
        return color & 0xff;
    }

    /**
     * 把 alpha 设为不透明，红绿蓝保持不变。
     * {@code opaque(0)} 是 {@code 0xFF000000}，{@code opaque(0x80ABCDEF)} 是 {@code 0xFFABCDEF}。
     * 已经不透明时返回原值。不修改 {@link #alpha(int)}、{@link #red(int)}、{@link #green(int)} 和 {@link #blue(int)}。
     *
     * @param color ARGB int
     * @return alpha 为 255 的颜色
     */
    public static int opaque(int color) {
        return color | 0xFF000000;
    }

    /**
     * 替换 alpha，红绿蓝保持不变。
     * alpha 只能是 0 到 255。超出范围抛出 {@link IllegalArgumentException}。
     * {@code withAlpha(0x80ABCDEF, 0)} 是 {@code 0x00ABCDEF}。
     * 不修改 {@link #opaque(int)}、{@link #alpha(int)} 和 {@link #blue(int)}。
     *
     * @param color ARGB int
     * @param alpha 0 到 255
     * @return 替换 alpha 后的颜色
     */
    public static int withAlpha(int color, int alpha) {
        if (alpha < 0 || alpha > 255) {
            throw new IllegalArgumentException("alpha is invalid");
        }
        return (color & 0x00FFFFFF) | (alpha << 24);
    }

    /**
     * 按整数亮度把颜色收成灰色，alpha 保持不变。
     * 亮度是 {@code (77 * red + 150 * green + 29 * blue) / 256}，三个权重加起来是 256。
     * {@code grayscale(0xFFFF0000)} 的红绿蓝都是 76。不四舍五入。
     * 不修改 {@link #red(int)}、{@link #green(int)}、{@link #blue(int)} 和 {@link #withAlpha(int, int)}。
     *
     * @param color ARGB int
     * @return alpha 不变、红绿蓝相等的颜色
     */
    public static int grayscale(int color) {
        int luma = (red(color) * 77 + green(color) * 150 + blue(color) * 29) >> 8;
        return (color & 0xFF000000) | (luma << 16) | (luma << 8) | luma;
    }

    /**
     * 反转红绿蓝，alpha 保持不变。
     * {@code invert(0)} 是 {@code 0x00FFFFFF}，{@code invert(0x80FF0000)} 是 {@code 0x8000FFFF}。
     * 不修改 {@link #grayscale(int)}、{@link #red(int)} 和 {@link #withAlpha(int, int)}。
     *
     * @param color ARGB int
     * @return alpha 不变、红绿蓝取反的颜色
     */
    public static int invert(int color) {
        return (color & 0xFF000000) | (~color & 0x00FFFFFF);
    }

    /**
     * 替换红色分量，alpha、绿和蓝保持不变。
     * red 只能是 0 到 255。超出范围抛出 {@link IllegalArgumentException}。
     * {@code withRed(0x80ABCDEF, 1)} 是 {@code 0x8001CDEF}。
     * 不修改 {@link #red(int)}、{@link #invert(int)} 和 {@link #withAlpha(int, int)}。
     *
     * @param color ARGB int
     * @param red   0 到 255
     * @return 替换红色后的颜色
     */
    public static int withRed(int color, int red) {
        if (red < 0 || red > 255) {
            throw new IllegalArgumentException("red is invalid");
        }
        return (color & 0xFF00FFFF) | (red << 16);
    }

    /**
     * 替换绿色分量，alpha、红和蓝保持不变。
     * green 只能是 0 到 255。超出范围抛出 {@link IllegalArgumentException}。
     * {@code withGreen(0x80ABCDEF, 1)} 是 {@code 0x80AB01EF}。
     * 不修改 {@link #green(int)}、{@link #withRed(int, int)} 和 {@link #withAlpha(int, int)}。
     *
     * @param color ARGB int
     * @param green 0 到 255
     * @return 替换绿色后的颜色
     */
    public static int withGreen(int color, int green) {
        if (green < 0 || green > 255) {
            throw new IllegalArgumentException("green is invalid");
        }
        return (color & 0xFFFF00FF) | (green << 8);
    }

    /**
     * 替换蓝色分量，alpha、红和绿保持不变。
     * blue 只能是 0 到 255。超出范围抛出 {@link IllegalArgumentException}。
     * {@code withBlue(0x80ABCDEF, 1)} 是 {@code 0x80ABCD01}。
     * 不修改 {@link #blue(int)}、{@link #withGreen(int, int)} 和 {@link #withAlpha(int, int)}。
     *
     * @param color ARGB int
     * @param blue  0 到 255
     * @return 替换蓝色后的颜色
     */
    public static int withBlue(int color, int blue) {
        if (blue < 0 || blue > 255) {
            throw new IllegalArgumentException("blue is invalid");
        }
        return (color & 0xFFFFFF00) | blue;
    }

    /**
     * 把 alpha、红、绿、蓝合成一个 ARGB int。
     * 四个分量都只能是 0 到 255。超出范围抛出 {@link IllegalArgumentException}。
     * {@code of(128, 171, 205, 239)} 是 {@code 0x80ABCDEF}。
     * 不修改 {@link #alpha(int)}、{@link #red(int)}、{@link #green(int)}、{@link #blue(int)} 和 {@link #withBlue(int, int)}。
     *
     * @param alpha 0 到 255
     * @param red   0 到 255
     * @param green 0 到 255
     * @param blue  0 到 255
     * @return 合成后的颜色
     */
    public static int of(int alpha, int red, int green, int blue) {
        if (alpha < 0 || alpha > 255 || red < 0 || red > 255
                || green < 0 || green > 255 || blue < 0 || blue > 255) {
            throw new IllegalArgumentException("color component is invalid");
        }
        return (alpha << 24) | (red << 16) | (green << 8) | blue;
    }

    /**
     * 判断颜色是不是不透明，也就是 alpha 等于 255。
     * {@code isOpaque(0xFFABCDEF)} 返回 true。{@code isOpaque(0x80ABCDEF)} 返回 false。
     * 不抛异常。不修改 {@link #alpha(int)}、{@link #opaque(int)} 和 {@link #of(int, int, int, int)}。
     *
     * @param color ARGB int
     * @return alpha 为 255 时返回 true
     */
    public static boolean isOpaque(int color) {
        return (color >>> 24) == 255;
    }

    /**
     * 判断颜色是不是全透明，也就是 alpha 等于 0。
     * {@code isTransparent(0x00ABCDEF)} 返回 true。{@code isTransparent(0x80ABCDEF)} 返回 false。
     * 不抛异常。不修改 {@link #alpha(int)} 和 {@link #isOpaque(int)}。
     *
     * @param color ARGB int
     * @return alpha 为 0 时返回 true
     */
    public static boolean isTransparent(int color) {
        return (color >>> 24) == 0;
    }

    private static String expand(String text) {
        int hexLength = text.length() - 1;
        if (hexLength == 8) {
            return text.substring(1);
        }
        StringBuilder out = new StringBuilder(8);
        if (hexLength == 6) {
            out.append("FF");
            out.append(text, 1, text.length());
            return out.toString();
        }
        if (hexLength == 3) {
            out.append("FF");
        }
        for (int i = 1; i < text.length(); i++) {
            char current = text.charAt(i);
            out.append(current);
            out.append(current);
        }
        return out.toString();
    }

    private static int hexValue(char current) {
        if (current >= '0' && current <= '9') {
            return current - '0';
        }
        if (current >= 'a' && current <= 'f') {
            return current - 'a' + 10;
        }
        if (current >= 'A' && current <= 'F') {
            return current - 'A' + 10;
        }
        return -1;
    }
}
