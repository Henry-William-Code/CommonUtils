package com.henry.common.utils.date;

/**
 * 公历年月日。日历是 proleptic Gregorian，年和 {@code TimeUtil} 的 UTC 日历相同。
 * 年可以是任意 int，包括 0 和负数。已发布的 1.0.13 没有这个类。不使用 Android API。
 */
public class CivilDateUtil {

    private CivilDateUtil() {
    }

    /**
     * 判断年月日是不是合法公历日期。
     * 月必须是 1 到 12，日必须是 1 到该月天数。闰年 2 月可以是 29 日。
     * {@code isValid(2024, 2, 29)} 返回 true。{@code isValid(2023, 2, 29)} 返回 false。
     * 不抛异常。
     *
     * @param year  年，允许为 0 或负数
     * @param month 月
     * @param day   日
     * @return 合法时返回 true
     */
    public static boolean isValid(int year, int month, int day) {
        if (month < 1 || month > 12 || day < 1) {
            return false;
        }
        return day <= monthLength(year, month);
    }

    /**
     * 返回该年该月的天数，范围是 28 到 31。
     * {@code daysInMonth(2024, 2)} 是 29。{@code daysInMonth(2023, 2)} 是 28。
     * {@code daysInMonth(1900, 2)} 是 28。{@code daysInMonth(2000, 2)} 是 29。
     * month 不是 1 到 12 时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #isValid(int, int, int)}。
     *
     * @param year  年，允许为 0 或负数
     * @param month 月，必须是 1 到 12
     * @return 该月天数
     */
    public static int daysInMonth(int year, int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("month is invalid");
        }
        return monthLength(year, month);
    }

    private static int monthLength(int year, int month) {
        if (month == 2) {
            return isLeapYear(year) ? 29 : 28;
        }
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            return 30;
        }
        return 31;
    }

    private static boolean isLeapYear(int year) {
        if (year % 4 != 0) {
            return false;
        }
        if (year % 100 != 0) {
            return true;
        }
        return year % 400 == 0;
    }
}
