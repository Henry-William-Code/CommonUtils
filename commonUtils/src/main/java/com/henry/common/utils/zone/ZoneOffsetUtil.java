package com.henry.common.utils.zone;

/**
 * UTC 偏移。只用总分钟数，不使用 {@code java.time}。
 * 已发布的 1.0.12 没有这个类。不使用 Android API。
 */
public class ZoneOffsetUtil {

    private static final int MAX_MINUTES = 18 * 60;

    private ZoneOffsetUtil() {
    }

    /**
     * 把偏移文本换成相对 UTC 的总分钟数。东区为正。
     * {@code Z} 和 {@code z} 是 0。{@code +08:00}、{@code +0800} 和 {@code +08} 都是 480。{@code -05:30} 是 -330。
     * 小时必须是两位，范围 00 到 18。分钟必须是 00 到 59；小时为 18 时分钟只能是 00。
     * 不 trim。null、空串、缺少正负号、位数不对或超出范围时抛出 {@link IllegalArgumentException}。
     *
     * @param text 偏移文本，不能为 null
     * @return -1080 到 1080 的总分钟数
     */
    public static int toTotalMinutes(String text) {
        if (text == null || text.length() == 0) {
            throw new IllegalArgumentException("offset is empty");
        }
        if ("Z".equals(text) || "z".equals(text)) {
            return 0;
        }
        int sign = sign(text.charAt(0));
        String body = text.substring(1);
        int hours;
        int minutes;
        if (body.length() == 2) {
            hours = readTwo(body, 0);
            minutes = 0;
        } else if (body.length() == 4) {
            hours = readTwo(body, 0);
            minutes = readTwo(body, 2);
        } else if (body.length() == 5 && body.charAt(2) == ':') {
            hours = readTwo(body, 0);
            minutes = readTwo(body, 3);
        } else {
            throw new IllegalArgumentException("offset is invalid");
        }
        if (hours > 18 || minutes > 59 || (hours == 18 && minutes != 0)) {
            throw new IllegalArgumentException("offset is out of range");
        }
        return sign * (hours * 60 + minutes);
    }

    /**
     * 把总分钟数格式化成偏移文本。
     * 0 返回 {@code Z}。正数返回 {@code +HH:mm}，负数返回 {@code -HH:mm}。
     * {@code format(480)} 是 {@code +08:00}，{@code format(-330)} 是 {@code -05:30}。
     * 超出 -1080 到 1080 时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #toTotalMinutes(String)}。
     *
     * @param totalMinutes 相对 UTC 的总分钟数
     * @return {@code Z} 或带符号的 {@code HH:mm}
     */
    public static String format(int totalMinutes) {
        if (totalMinutes < -MAX_MINUTES || totalMinutes > MAX_MINUTES) {
            throw new IllegalArgumentException("offset is out of range");
        }
        if (totalMinutes == 0) {
            return "Z";
        }
        int absolute = totalMinutes < 0 ? -totalMinutes : totalMinutes;
        int hours = absolute / 60;
        int minutes = absolute % 60;
        char[] out = new char[6];
        out[0] = totalMinutes < 0 ? '-' : '+';
        out[1] = (char) ('0' + hours / 10);
        out[2] = (char) ('0' + hours % 10);
        out[3] = ':';
        out[4] = (char) ('0' + minutes / 10);
        out[5] = (char) ('0' + minutes % 10);
        return new String(out);
    }

    private static int sign(char current) {
        if (current == '+') {
            return 1;
        }
        if (current == '-') {
            return -1;
        }
        throw new IllegalArgumentException("offset is invalid");
    }

    private static int readTwo(String text, int offset) {
        char tens = text.charAt(offset);
        char ones = text.charAt(offset + 1);
        if (tens < '0' || tens > '9' || ones < '0' || ones > '9') {
            throw new IllegalArgumentException("offset is invalid");
        }
        return (tens - '0') * 10 + (ones - '0');
    }
}
