package com.henry.common.utils.httpdate;

import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/**
 * RFC 7231 的 IMF-fixdate（RFC 1123）。
 * 只接受并生成 {@code EEE, dd MMM yyyy HH:mm:ss GMT}，例如 {@code Sun, 06 Nov 1994 08:49:37 GMT}。
 * 不实现 rfc850 或 asctime。始终使用 GMT，星期和月份使用固定英文缩写，不受默认 Locale 影响。
 * 不考虑闰秒。不使用 {@code java.time}，不使用 Android API。类不能实例化。
 */
public class HttpDateUtil {

    private static final String[] WEEKDAYS = {
            "Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"
    };

    private static final String[] MONTHS = {
            "Jan", "Feb", "Mar", "Apr", "May", "Jun",
            "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };

    private static final TimeZone GMT = TimeZone.getTimeZone("GMT");

    private HttpDateUtil() {
    }

    /**
     * 把 epoch 毫秒格式化成固定 29 字符的 IMF-fixdate：{@code EEE, dd MMM yyyy HH:mm:ss GMT}。
     * 日和年为数字，日不足两位时补 0，年固定四位。毫秒不写入结果。
     * 使用 GMT，不使用设备时区和默认 Locale。
     * 公历年不在 1 到 9999，因而不能写成这 29 个字符时，抛出 {@link IllegalArgumentException}。
     *
     * @param millis epoch 毫秒
     * @return 29 个字符的 IMF-fixdate
     */
    public static String format(long millis) {
        Calendar calendar = Calendar.getInstance(GMT, Locale.US);
        calendar.setTimeInMillis(millis);
        int year = calendar.get(Calendar.YEAR);
        // Calendar.AD 的值是 1。本库按 Android API 23 的 android.jar 编译，这个桩没有暴露 AD 常量。
        if (calendar.get(Calendar.ERA) != 1 || year < 1 || year > 9999) {
            throw new IllegalArgumentException("http date year is out of range");
        }
        StringBuilder builder = new StringBuilder(29);
        builder.append(WEEKDAYS[calendar.get(Calendar.DAY_OF_WEEK) - 1]);
        builder.append(", ");
        append2(builder, calendar.get(Calendar.DAY_OF_MONTH));
        builder.append(' ');
        builder.append(MONTHS[calendar.get(Calendar.MONTH)]);
        builder.append(' ');
        append4(builder, year);
        builder.append(' ');
        append2(builder, calendar.get(Calendar.HOUR_OF_DAY));
        builder.append(':');
        append2(builder, calendar.get(Calendar.MINUTE));
        builder.append(':');
        append2(builder, calendar.get(Calendar.SECOND));
        builder.append(" GMT");
        return builder.toString();
    }

    /**
     * 解析 IMF-fixdate。不 trim。只接受 {@link #format(long)} 生成的那种 29 字符形式。
     * null、空串、格式不对、日期不存在、星期与日期不一致、时区不是 {@code GMT}、以及其他非法输入，
     * 都抛出 {@link IllegalArgumentException}，不返回 0。
     * 不接受 rfc850、asctime、{@code UTC} 或小写星期月份。秒为 60 时拒绝。不考虑闰秒。
     *
     * @param text IMF-fixdate 文本，不能为 null
     * @return 对应的 epoch 毫秒，毫秒位为 0
     */
    public static long parse(String text) {
        if (text == null || text.length() != 29) {
            throw new IllegalArgumentException("http date is invalid");
        }
        String weekday = text.substring(0, 3);
        int weekdayIndex = indexOf(WEEKDAYS, weekday);
        if (weekdayIndex < 0 || text.charAt(3) != ',' || text.charAt(4) != ' ') {
            throw new IllegalArgumentException("http date is invalid");
        }
        int day = twoDigits(text, 5);
        if (day < 0 || text.charAt(7) != ' ') {
            throw new IllegalArgumentException("http date is invalid");
        }
        String monthName = text.substring(8, 11);
        int month = indexOf(MONTHS, monthName);
        if (month < 0 || text.charAt(11) != ' ') {
            throw new IllegalArgumentException("http date is invalid");
        }
        int year = fourDigits(text, 12);
        if (year < 0 || text.charAt(16) != ' ') {
            throw new IllegalArgumentException("http date is invalid");
        }
        int hour = twoDigits(text, 17);
        if (hour < 0 || hour > 23 || text.charAt(19) != ':') {
            throw new IllegalArgumentException("http date is invalid");
        }
        int minute = twoDigits(text, 20);
        if (minute < 0 || minute > 59 || text.charAt(22) != ':') {
            throw new IllegalArgumentException("http date is invalid");
        }
        int second = twoDigits(text, 23);
        if (second < 0 || second > 59 || !" GMT".equals(text.substring(25))) {
            throw new IllegalArgumentException("http date is invalid");
        }
        Calendar calendar = Calendar.getInstance(GMT, Locale.US);
        calendar.setLenient(false);
        calendar.clear();
        calendar.setTimeZone(GMT);
        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.MONTH, month);
        calendar.set(Calendar.DAY_OF_MONTH, day);
        calendar.set(Calendar.HOUR_OF_DAY, hour);
        calendar.set(Calendar.MINUTE, minute);
        calendar.set(Calendar.SECOND, second);
        calendar.set(Calendar.MILLISECOND, 0);
        long millis;
        try {
            millis = calendar.getTimeInMillis();
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("http date is invalid");
        }
        if (calendar.get(Calendar.DAY_OF_WEEK) != weekdayIndex + 1
                || calendar.get(Calendar.YEAR) != year
                || calendar.get(Calendar.MONTH) != month
                || calendar.get(Calendar.DAY_OF_MONTH) != day
                || calendar.get(Calendar.HOUR_OF_DAY) != hour
                || calendar.get(Calendar.MINUTE) != minute
                || calendar.get(Calendar.SECOND) != second) {
            throw new IllegalArgumentException("http date is invalid");
        }
        return millis;
    }

    private static int indexOf(String[] values, String text) {
        for (int i = 0; i < values.length; i++) {
            if (values[i].equals(text)) {
                return i;
            }
        }
        return -1;
    }

    private static int twoDigits(String text, int offset) {
        char high = text.charAt(offset);
        char low = text.charAt(offset + 1);
        if (high < '0' || high > '9' || low < '0' || low > '9') {
            return -1;
        }
        return (high - '0') * 10 + (low - '0');
    }

    private static int fourDigits(String text, int offset) {
        int value = 0;
        for (int i = 0; i < 4; i++) {
            char current = text.charAt(offset + i);
            if (current < '0' || current > '9') {
                return -1;
            }
            value = value * 10 + (current - '0');
        }
        return value;
    }

    private static void append2(StringBuilder builder, int value) {
        builder.append((char) ('0' + value / 10));
        builder.append((char) ('0' + value % 10));
    }

    private static void append4(StringBuilder builder, int value) {
        builder.append((char) ('0' + value / 1000));
        builder.append((char) ('0' + (value / 100) % 10));
        builder.append((char) ('0' + (value / 10) % 10));
        builder.append((char) ('0' + value % 10));
    }
}
