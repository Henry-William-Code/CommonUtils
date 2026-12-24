package com.henry.common.utils.clock;

/**
 * 一天内的时分秒。小时 0 到 23，分和秒 0 到 59。
 * 已发布的 1.0.13 没有这个类。不使用 Android API，也不使用设备时区。
 */
public class TimeOfDayUtil {

    private TimeOfDayUtil() {
    }

    /**
     * 判断时分秒是否落在一天之内。
     * 小时必须是 0 到 23，分和秒必须是 0 到 59。超出范围返回 false，不抛异常。
     *
     * @param hour   小时
     * @param minute 分钟
     * @param second 秒
     * @return 合法时返回 true
     */
    public static boolean isValid(int hour, int minute, int second) {
        return hour >= 0 && hour <= 23
                && minute >= 0 && minute <= 59
                && second >= 0 && second <= 59;
    }

    /**
     * 返回从当天 00:00:00 起的秒数，范围是 0 到 86399。
     * {@code toSecondOfDay(1, 2, 3)} 是 3723。{@code toSecondOfDay(23, 59, 59)} 是 86399。
     * {@link #isValid(int, int, int)} 为 false 时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #isValid(int, int, int)}。
     *
     * @param hour   小时
     * @param minute 分钟
     * @param second 秒
     * @return 当天秒数
     */
    public static int toSecondOfDay(int hour, int minute, int second) {
        if (!isValid(hour, minute, second)) {
            throw new IllegalArgumentException("time of day is invalid");
        }
        return hour * 3600 + minute * 60 + second;
    }
}
