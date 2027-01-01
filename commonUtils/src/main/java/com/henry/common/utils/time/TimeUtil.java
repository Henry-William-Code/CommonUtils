package com.henry.common.utils.time;

import android.text.TextUtils;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 时间：2019-08-23 14:29 <br>
 * 作者：龚鹏<br>
 * 描述：时间处理工具类
 */
public class TimeUtil {


    /**
     * 根据时间值获取时间格式
     *
     * @param format
     * @param time
     * @return
     */
    public static String getFormatTime(String format, Date time) {
        return getFormatTime(format, time.getTime());
    }

    /**
     * 根据毫秒值获取时间格式
     *
     * @param format
     * @param time
     * @return
     */
    public static String getFormatTime(String format, String time) {
        try {
            return getFormatTime(format, Long.parseLong(time));
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * 根据毫秒值获取时间格式
     *
     * @param format
     * @param time
     * @return
     */
    public static String getFormatTime(String format, long time) {
        return new SimpleDateFormat(format).format(new Date(time));
    }

    /**
     * 是否包含当前时间
     *
     * @param startTime
     * @param endTime
     * @return
     */
    public static boolean isContainsTime(String startTime, String endTime) {
        try {
            if (Long.parseLong(startTime) < System.currentTimeMillis() && System.currentTimeMillis() < Long.parseLong(endTime)) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

    }

    /**
     * 是否大于结束时间
     *
     * @param endTime
     * @param endTime
     * @return
     */
    public static boolean isAfterEndTime(String endTime) {
        if(TextUtils.isEmpty(endTime)) {
            return true;
        }

        try {
            if (System.currentTimeMillis() < Long.parseLong(endTime)) {
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }


    /**
     * 文本字符串转为时间类型
     * @param format
     * @param dateText
     * @return
     */
    public static Date stringSwitchDate(String format, String dateText) {
        try{
            return new SimpleDateFormat(format).parse(dateText);
        }catch (Exception e) {
            e.printStackTrace();
            return new Date();
        }

    }

    /**
     * 计算两个毫秒时间戳相差的整天数。
     * 以 86400000 毫秒为 1 天做整数除法，向 0 截断，不按设备时区折算日历日期。
     * endMillis 小于 startMillis 时结果为负数。
     * 两个时间戳的差值无法用 long 表示时抛出 {@link ArithmeticException}。
     *
     * @param startMillis 开始时间，毫秒
     * @param endMillis   结束时间，毫秒
     * @return 相差的整天数
     */
    public static long daysBetween(long startMillis, long endMillis) {
        long diff = endMillis - startMillis;
        if (((endMillis ^ startMillis) & (endMillis ^ diff)) < 0) {
            throw new ArithmeticException("long overflow");
        }
        return diff / 86400000L;
    }

    /**
     * 计算两个毫秒时间戳相差的整小时数。
     * 以 3600000 毫秒为 1 小时做整数除法，向 0 截断，不按设备时区折算。
     * endMillis 小于 startMillis 时结果为负数。
     * 两个时间戳的差值无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #daysBetween(long, long)}。
     *
     * @param startMillis 开始时间，毫秒
     * @param endMillis   结束时间，毫秒
     * @return 相差的整小时数
     */
    public static long hoursBetween(long startMillis, long endMillis) {
        return divideElapsed(startMillis, endMillis, 3600000L);
    }

    /**
     * 计算两个毫秒时间戳相差的整分钟数。
     * 以 60000 毫秒为 1 分钟做整数除法，向 0 截断，不按设备时区折算。
     * endMillis 小于 startMillis 时结果为负数。
     * 两个时间戳的差值无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #daysBetween(long, long)} 和 {@link #hoursBetween(long, long)}。
     *
     * @param startMillis 开始时间，毫秒
     * @param endMillis   结束时间，毫秒
     * @return 相差的整分钟数
     */
    public static long minutesBetween(long startMillis, long endMillis) {
        return divideElapsed(startMillis, endMillis, 60000L);
    }

    /**
     * 计算两个毫秒时间戳相差的整秒数。
     * 以 1000 毫秒为 1 秒做整数除法，向 0 截断，不按设备时区折算。
     * endMillis 小于 startMillis 时结果为负数。
     * 两个时间戳的差值无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #minutesBetween(long, long)}。
     *
     * @param startMillis 开始时间，毫秒
     * @param endMillis   结束时间，毫秒
     * @return 相差的整秒数
     */
    public static long secondsBetween(long startMillis, long endMillis) {
        return divideElapsed(startMillis, endMillis, 1000L);
    }

    /**
     * 计算两个毫秒时间戳相差的整周数。
     * 一周按 7 天、每天 86400000 毫秒做整数除法，向 0 截断，不使用设备时区。
     * endMillis 小于 startMillis 时结果为负数。
     * 两个时间戳的差值无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #daysBetween(long, long)} 和 {@link #addWeeks(long, int)}。
     *
     * @param startMillis 开始时间，毫秒
     * @param endMillis   结束时间，毫秒
     * @return 相差的整周数
     */
    public static long weeksBetween(long startMillis, long endMillis) {
        return divideElapsed(startMillis, endMillis, 7L * 86400000L);
    }

    /**
     * 计算两个毫秒时间戳的精确差值。
     * 结果是 endMillis 减 startMillis，不换算成秒，也不使用设备时区。
     * 差值无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #secondsBetween(long, long)}。
     *
     * @param startMillis 开始时间，毫秒
     * @param endMillis   结束时间，毫秒
     * @return 相差的毫秒数；结束较早时为负数
     */
    public static long millisBetween(long startMillis, long endMillis) {
        long diff = endMillis - startMillis;
        if (((endMillis ^ startMillis) & (endMillis ^ diff)) < 0) {
            throw new ArithmeticException("long overflow");
        }
        return diff;
    }

    private static long divideElapsed(long startMillis, long endMillis, long unitMillis) {
        long diff = endMillis - startMillis;
        if (((endMillis ^ startMillis) & (endMillis ^ diff)) < 0) {
            throw new ArithmeticException("long overflow");
        }
        return diff / unitMillis;
    }

    /**
     * 在毫秒时间戳上增加或减少整天。
     * 一天按 86400000 毫秒计算，不使用设备时区，也不处理夏令时。
     * days 可以为负数或 0。days 先提升为 long 再乘以一天的毫秒数，这个乘法不会溢出。
     * 相加的结果无法用 long 表示时抛出 {@link ArithmeticException}。
     *
     * @param millis 起始毫秒
     * @param days   增加的天数，负数表示向前
     * @return 增加后天的毫秒时间戳
     */
    public static long addDays(long millis, int days) {
        long delta = (long) days * 86400000L;
        long sum = millis + delta;
        if (((millis ^ sum) & (delta ^ sum)) < 0) {
            throw new ArithmeticException("long overflow");
        }
        return sum;
    }

    /**
     * 在毫秒时间戳上增加或减少整周。
     * 一周按 7 天、每天 86400000 毫秒计算，不使用设备时区，也不处理夏令时。
     * weeks 可以为负数或 0。weeks 先提升为 long 再乘以一周的毫秒数，这个乘法不会溢出。
     * 相加的结果无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #addDays(long, int)}。
     *
     * @param millis 起始毫秒
     * @param weeks  增加的周数，负数表示向前
     * @return 增加后的毫秒时间戳
     */
    public static long addWeeks(long millis, int weeks) {
        long delta = (long) weeks * 7L * 86400000L;
        long sum = millis + delta;
        if (((millis ^ sum) & (delta ^ sum)) < 0) {
            throw new ArithmeticException("long overflow");
        }
        return sum;
    }

    /**
     * 在毫秒时间戳上增加或减少整小时。
     * 一小时按 3600000 毫秒计算，不使用设备时区，也不处理夏令时。
     * hours 可以为负数或 0。hours 先提升为 long 再乘以一小时的毫秒数，这个乘法不会溢出。
     * 相加的结果无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不代替 {@link #addDays(long, int)}。
     *
     * @param millis 起始毫秒
     * @param hours  增加的小时数，负数表示向前
     * @return 增加后的毫秒时间戳
     */
    public static long addHours(long millis, int hours) {
        long delta = (long) hours * 3600000L;
        long sum = millis + delta;
        if (((millis ^ sum) & (delta ^ sum)) < 0) {
            throw new ArithmeticException("long overflow");
        }
        return sum;
    }

    /**
     * 在毫秒时间戳上增加或减少整分钟。
     * 一分钟按 60000 毫秒计算，不使用设备时区，也不处理夏令时。
     * minutes 可以为负数或 0。minutes 先提升为 long 再乘以一分钟的毫秒数，这个乘法不会溢出。
     * 相加的结果无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不代替 {@link #addHours(long, int)} 或 {@link #addDays(long, int)}。
     *
     * @param millis  起始毫秒
     * @param minutes 增加的分钟数，负数表示向前
     * @return 增加后的毫秒时间戳
     */
    public static long addMinutes(long millis, int minutes) {
        long delta = (long) minutes * 60000L;
        long sum = millis + delta;
        if (((millis ^ sum) & (delta ^ sum)) < 0) {
            throw new ArithmeticException("long overflow");
        }
        return sum;
    }

    /**
     * 在毫秒时间戳上增加或减少整秒。
     * 一秒按 1000 毫秒计算，不使用设备时区，也不处理夏令时。
     * seconds 可以为负数或 0。seconds 先提升为 long 再乘以一秒的毫秒数，这个乘法不会溢出。
     * 相加的结果无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不代替 {@link #addMinutes(long, int)}、{@link #addHours(long, int)} 或 {@link #addDays(long, int)}。
     *
     * @param millis  起始毫秒
     * @param seconds 增加的秒数，负数表示向前
     * @return 增加后的毫秒时间戳
     */
    public static long addSeconds(long millis, int seconds) {
        long delta = (long) seconds * 1000L;
        long sum = millis + delta;
        if (((millis ^ sum) & (delta ^ sum)) < 0) {
            throw new ArithmeticException("long overflow");
        }
        return sum;
    }

    /**
     * 在毫秒时间戳上增加或减少任意毫秒。
     * delta 可以为负数或 0。不使用设备时区，也不把毫秒换成秒。
     * 相加的结果无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #addSeconds(long, int)}。
     *
     * @param millis 起始毫秒
     * @param delta  增加的毫秒，负数表示向前
     * @return 增加后的毫秒时间戳
     */
    public static long addMillis(long millis, long delta) {
        long sum = millis + delta;
        if (((millis ^ sum) & (delta ^ sum)) < 0) {
            throw new ArithmeticException("long overflow");
        }
        return sum;
    }

    /**
     * 判断两个毫秒时间戳是否落在同一个 UTC 日。
     * 日界是 {@code floor(millis / 86400000)}，不是设备本地日历，也不是 Java 整数除法的向 0 截断。
     * 因此纪元前不足一天的时间不会和 1970-01-01 算成同一天：{@code isSameDay(-1L, 0L)} 为 false。
     *
     * @param millisA 毫秒时间戳
     * @param millisB 毫秒时间戳
     * @return 同一个 UTC 日时返回 true
     */
    public static boolean isSameDay(long millisA, long millisB) {
        return utcDayIndex(millisA) == utcDayIndex(millisB);
    }

    /**
     * 返回 millis 所在 UTC 日的起始毫秒。
     * 日界与 {@link #isSameDay(long, long)} 相同，使用 {@code floor(millis / 86400000)}，不是设备时区。
     * 结果是 86400000 的整数倍。{@link Long#MIN_VALUE} 所在 UTC 日的起点小于 long 最小值，因此抛出 {@link ArithmeticException}。
     *
     * @param millis 毫秒时间戳
     * @return 该 UTC 日 00:00:00.000 的毫秒值
     */
    public static long startOfUtcDay(long millis) {
        long day = utcDayIndex(millis);
        long start = day * 86400000L;
        if (day != 0 && start / day != 86400000L) {
            throw new ArithmeticException("long overflow");
        }
        return start;
    }

    /**
     * 返回 millis 所在 UTC 小时的起始毫秒。
     * 小时界是 {@code floor(millis / 3600000)}，不是向 0 截断，也不使用设备时区。
     * 结果是 3600000 的整数倍，并且与原时间戳落在同一个 UTC 小时。
     * 结果无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #startOfUtcDay(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 该 UTC 小时起点的毫秒值
     */
    public static long startOfUtcHour(long millis) {
        long hour = millis / 3600000L;
        if (millis < 0L && millis % 3600000L != 0L) {
            hour--;
        }
        long start = hour * 3600000L;
        if (hour != 0L && start / hour != 3600000L) {
            throw new ArithmeticException("long overflow");
        }
        return start;
    }

    /**
     * 返回 millis 所在 UTC 分钟的起始毫秒。
     * 按 floor 对齐到 60000 毫秒，实现方式与 {@link #startOfUtcHour(long)} 对 3600000 的处理相同，包括负数方向。
     * 结果是 60000 的整数倍，并且与原时间戳落在同一个 UTC 分钟。不使用设备时区。
     * 结果无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #startOfUtcHour(long)} 和 {@link #startOfUtcDay(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 该 UTC 分钟起点的毫秒值
     */
    public static long startOfUtcMinute(long millis) {
        long minute = millis / 60000L;
        if (millis < 0L && millis % 60000L != 0L) {
            minute--;
        }
        long start = minute * 60000L;
        if (minute != 0L && start / minute != 60000L) {
            throw new ArithmeticException("long overflow");
        }
        return start;
    }

    /**
     * 返回 millis 所在 ISO-8601 周的起点，也就是该周周一 00:00:00.000 UTC 的毫秒值。
     * 一周从周一开始。1970-01-01 是周四，它所在周的起点是 1969-12-29 00:00:00.000 UTC，即 -259200000。
     * 按 86400000 毫秒为一天做 floor 对齐，不使用设备时区。
     * 结果无法用 long 表示时抛出 {@link ArithmeticException}，与 {@link #startOfUtcDay(long)} 和 {@link #startOfUtcHour(long)} 一样，尤其靠近 {@link Long#MIN_VALUE}。
     * 不修改已有的 startOf 和 endOf 方法。
     *
     * @param millis 毫秒时间戳
     * @return 该 UTC 周周一 00:00:00.000 的毫秒值
     */
    public static long startOfUtcWeek(long millis) {
        long day = millis / 86400000L;
        if (millis < 0 && millis % 86400000L != 0) {
            day--;
        }
        long daysAfterMonday = (day + 3L) % 7L;
        if (daysAfterMonday < 0L) {
            daysAfterMonday += 7L;
        }
        long weekStartDay = day - daysAfterMonday;
        long start = weekStartDay * 86400000L;
        if (weekStartDay != 0L && start / weekStartDay != 86400000L) {
            throw new ArithmeticException("long overflow");
        }
        return start;
    }

    /**
     * 返回 millis 所在 ISO-8601 周的最后一毫秒，也就是该周周日 23:59:59.999 UTC。
     * 一周从周一开始。结果等于 {@link #startOfUtcWeek(long)} 再加 604799999 毫秒。
     * 不使用设备时区。
     * {@link #startOfUtcWeek(long)} 无法表示周起点时抛出 {@link ArithmeticException}；
     * 周终点无法用 long 表示时同样抛出 {@link ArithmeticException}。
     * 溢出检测与 {@link #endOfUtcDay(long)}、{@link #endOfUtcHour(long)} 相同。
     * 不修改已有的 startOf 和 endOf 方法。
     *
     * @param millis 毫秒时间戳
     * @return 该 UTC 周周日 23:59:59.999 的毫秒值
     */
    public static long endOfUtcWeek(long millis) {
        long start = startOfUtcWeek(millis);
        long delta = 604799999L;
        long end = start + delta;
        if (((start ^ end) & (delta ^ end)) < 0) {
            throw new ArithmeticException("long overflow");
        }
        return end;
    }

    /**
     * 返回 millis 所在 UTC 日的最后一毫秒。
     * 日界与 {@link #startOfUtcDay(long)} 相同。结果等于该日起点再加 86399999 毫秒。
     * {@link Long#MIN_VALUE} 的日起点无法表示，{@link Long#MAX_VALUE} 所在日的终点大于 long 最大值，这两种情况都抛出 {@link ArithmeticException}。
     *
     * @param millis 毫秒时间戳
     * @return 该 UTC 日 23:59:59.999 的毫秒值
     */
    public static long endOfUtcDay(long millis) {
        long start = startOfUtcDay(millis);
        long delta = 86399999L;
        long end = start + delta;
        if (((start ^ end) & (delta ^ end)) < 0) {
            throw new ArithmeticException("long overflow");
        }
        return end;
    }

    /**
     * 返回 millis 所在 UTC 小时的最后一毫秒。
     * 小时界与 {@link #startOfUtcHour(long)} 相同，不使用设备时区。
     * 结果等于该小时起点再加 3599999 毫秒。
     * {@link #startOfUtcHour(long)} 在 {@link Long#MIN_VALUE} 时抛出 {@link ArithmeticException}；
     * 小时终点无法用 long 表示时同样抛出 {@link ArithmeticException}。
     * 不修改 {@link #startOfUtcHour(long)} 和 {@link #endOfUtcDay(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 该 UTC 小时最后一毫秒
     */
    public static long endOfUtcHour(long millis) {
        long start = startOfUtcHour(millis);
        long delta = 3599999L;
        long end = start + delta;
        if (((start ^ end) & (delta ^ end)) < 0) {
            throw new ArithmeticException("long overflow");
        }
        return end;
    }

    /**
     * 返回 millis 所在 UTC 分钟的最后一毫秒。
     * 分钟界与 {@link #startOfUtcMinute(long)} 相同，不使用设备时区。
     * 结果等于该分钟起点再加 59999 毫秒。
     * {@link #startOfUtcMinute(long)} 在 {@link Long#MIN_VALUE} 时抛出 {@link ArithmeticException}；
     * 分钟终点无法用 long 表示时同样抛出 {@link ArithmeticException}。溢出检测与 {@link #endOfUtcHour(long)} 相同。
     * 不修改 {@link #startOfUtcMinute(long)} 和 {@link #endOfUtcHour(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 该 UTC 分钟最后一毫秒
     */
    public static long endOfUtcMinute(long millis) {
        long start = startOfUtcMinute(millis);
        long delta = 59999L;
        long end = start + delta;
        if (((start ^ end) & (delta ^ end)) < 0) {
            throw new ArithmeticException("long overflow");
        }
        return end;
    }

    /**
     * 返回 millis 所在 UTC 月的起始毫秒，也就是该月 1 日 00:00:00.000 UTC。
     * 日历是 proleptic Gregorian：按 400 年置闰规则向两侧延伸，没有 1582 年的儒略历切换。
     * 一天固定 86400000 毫秒，使用与 {@link #startOfUtcDay(long)} 相同的 floor 日界，不使用设备时区，不考虑闰秒，也不使用 {@code java.time}。
     * 月起点的毫秒值无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改已有的 startOf 和 endOf 方法。
     *
     * @param millis 毫秒时间戳
     * @return 该 UTC 月 1 日 00:00:00.000 的毫秒值
     */
    public static long startOfUtcMonth(long millis) {
        long[] date = civilFromUnixDay(utcDayIndex(millis));
        return utcDayMillis(unixDayFromCivil(date[0], (int) date[1], 1));
    }

    /**
     * 返回 millis 所在 UTC 月的最后一毫秒。
     * 月界与 {@link #startOfUtcMonth(long)} 相同：proleptic Gregorian，一天 86400000 毫秒，不使用设备时区，不考虑闰秒。
     * 先求月起点。起点无法用 long 表示时抛出 {@link ArithmeticException}，即使该月终点本身落在 long 范围内也是这样。
     * 这与 {@link #endOfUtcDay(long)}、{@link #endOfUtcWeek(long)} 先求起点再得到终点的做法一致。
     * 终点是下月 1 日 00:00:00.000 UTC 的前一毫秒。下月起点或终点无法用 long 表示时同样抛出 {@link ArithmeticException}。
     * 不修改已有的 startOf 和 endOf 方法。
     *
     * @param millis 毫秒时间戳
     * @return 该 UTC 月最后一毫秒
     */
    public static long endOfUtcMonth(long millis) {
        long start = startOfUtcMonth(millis);
        long[] date = civilFromUnixDay(utcDayIndex(millis));
        long nextYear = date[1] == 12L ? date[0] + 1L : date[0];
        int nextMonth = date[1] == 12L ? 1 : (int) date[1] + 1;
        long nextStart = utcDayMillis(unixDayFromCivil(nextYear, nextMonth, 1));
        if (nextStart == Long.MIN_VALUE) {
            throw new ArithmeticException("long overflow");
        }
        long end = nextStart - 1L;
        if (end < start) {
            throw new ArithmeticException("long overflow");
        }
        return end;
    }

    /**
     * 返回 millis 所在 UTC 年的起始毫秒，也就是该年 1 月 1 日 00:00:00.000 UTC。
     * 日历与 {@link #startOfUtcMonth(long)} 相同：proleptic Gregorian，一天 86400000 毫秒，
     * 日界是 floor，不使用设备时区，不考虑闰秒，也不使用 {@code java.time}。
     * 年起点无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改已有的 startOf 和 endOf 方法。
     *
     * @param millis 毫秒时间戳
     * @return 该 UTC 年 1 月 1 日 00:00:00.000 的毫秒值
     */
    public static long startOfUtcYear(long millis) {
        long[] date = civilFromUnixDay(utcDayIndex(millis));
        return utcDayMillis(unixDayFromCivil(date[0], 1, 1));
    }

    /**
     * 返回 millis 所在 UTC 年的最后一毫秒。
     * 年界与 {@link #startOfUtcYear(long)} 相同：proleptic Gregorian，一天 86400000 毫秒，不使用设备时区，不考虑闰秒。
     * 先求年起点。起点无法用 long 表示时抛出 {@link ArithmeticException}，即使该年终点本身落在 long 范围内也是这样。
     * 这与 {@link #endOfUtcMonth(long)} 先求起点再得到终点的做法一致。
     * 终点是下一年 1 月 1 日 00:00:00.000 UTC 的前一毫秒。下一年起点或终点无法用 long 表示时同样抛出 {@link ArithmeticException}。
     * {@link Long#MAX_VALUE} 所在年的起点可以表示，终点超出 long，因此抛出 {@link ArithmeticException}。
     * 不修改已有的 startOf 和 endOf 方法。
     *
     * @param millis 毫秒时间戳
     * @return 该 UTC 年最后一毫秒
     */
    public static long endOfUtcYear(long millis) {
        long start = startOfUtcYear(millis);
        long[] date = civilFromUnixDay(utcDayIndex(millis));
        long nextStart = utcDayMillis(unixDayFromCivil(date[0] + 1L, 1, 1));
        if (nextStart == Long.MIN_VALUE) {
            throw new ArithmeticException("long overflow");
        }
        long end = nextStart - 1L;
        if (end < start) {
            throw new ArithmeticException("long overflow");
        }
        return end;
    }

    /**
     * 返回 millis 所在 UTC 月的天数，只可能是 28、29、30 或 31。
     * 日历与 {@link #startOfUtcMonth(long)} 相同：proleptic Gregorian，一天固定 86400000 毫秒，
     * 日界是 floor，不使用设备时区，不考虑闰秒，也不使用 {@code java.time}。
     * 2 月在年份能被 4 整除、且不能被 100 整除或能被 400 整除时是 29 天。年份按这个规则向两侧延伸，
     * 因此公元 0 年和公元前 400 年是闰年，1900 和公元前 100 年不是。负年份的余数符号与 Java {@code %} 一致。
     * 4、6、9、11 月是 30 天，其余月份是 31 天。
     * 当月起点和终点都能用 long 表示时，天数等于
     * {@code (endOfUtcMonth(millis) - startOfUtcMonth(millis) + 1) / 86400000}。
     * 本方法不调用这两个方法。月起点或终点无法用 long 表示时，那两个方法抛出 {@link ArithmeticException}，
     * 本方法仍然返回天数，包括 {@link Long#MIN_VALUE} 和 {@link Long#MAX_VALUE}。
     * 不修改已有的 startOf 和 endOf 方法。
     *
     * @param millis 毫秒时间戳
     * @return 该 UTC 月的天数
     */
    public static int lengthOfUtcMonth(long millis) {
        long[] date = civilFromUnixDay(utcDayIndex(millis));
        int month = (int) date[1];
        if (month == 2) {
            return isProlepticLeapYear(date[0]) ? 29 : 28;
        }
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            return 30;
        }
        return 31;
    }

    /**
     * 返回 millis 所在 UTC 年的天数，只可能是 365 或 366。
     * 日历与 {@link #lengthOfUtcMonth(long)} 相同：proleptic Gregorian，一天固定 86400000 毫秒，
     * 日界是 floor，不使用设备时区，不考虑闰秒，也不使用 {@code java.time}。
     * 年份能被 4 整除、且不能被 100 整除或能被 400 整除时返回 366。公元 0 年和 2000 年是 366，1900 年是 365。
     * 本方法不调用 {@link #startOfUtcYear(long)} 或 {@link #endOfUtcYear(long)}。
     * 那两个方法因溢出抛出 {@link ArithmeticException} 时，本方法仍然返回天数，包括 {@link Long#MIN_VALUE} 和 {@link Long#MAX_VALUE}。
     *
     * @param millis 毫秒时间戳
     * @return 该 UTC 年的天数
     */
    public static int lengthOfUtcYear(long millis) {
        long[] date = civilFromUnixDay(utcDayIndex(millis));
        return isProlepticLeapYear(date[0]) ? 366 : 365;
    }

    /**
     * 返回 millis 所在 UTC 月内的日，范围是 1 到 31。
     * 日历与 {@link #lengthOfUtcMonth(long)} 相同：proleptic Gregorian，一天固定 86400000 毫秒，
     * 日界是 floor，不使用设备时区，不考虑闰秒。
     * {@code 0} 是 1970-01-01，因此返回 1。本方法不因 long 边界抛出 {@link ArithmeticException}。
     * 不修改 {@link #lengthOfUtcMonth(long)} 和 {@link #startOfUtcMonth(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 月内日，从 1 开始
     */
    public static int dayOfUtcMonth(long millis) {
        return (int) civilFromUnixDay(utcDayIndex(millis))[2];
    }

    /**
     * 返回 millis 所在 UTC 年的第几天，范围是 1 到 366。
     * 1 月 1 日是 1。闰年 2 月 29 日是 60，平年 3 月 1 日是 60。
     * 日历与 {@link #dayOfUtcMonth(long)} 相同，不使用设备时区。
     * 本方法不因 long 边界抛出 {@link ArithmeticException}。
     * 不修改 {@link #dayOfUtcMonth(long)} 和 {@link #lengthOfUtcYear(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 年内日，从 1 开始
     */
    public static int dayOfUtcYear(long millis) {
        long[] date = civilFromUnixDay(utcDayIndex(millis));
        int day = (int) date[2];
        for (int month = 1; month < date[1]; month++) {
            day += utcMonthLength(date[0], month);
        }
        return day;
    }

    /**
     * 返回 millis 所在 UTC 日的小时，范围是 0 到 23。
     * 日界与 {@link #dayOfUtcMonth(long)} 相同，是 floor，不是向 0 截断。
     * {@code 0} 返回 0，{@code -1} 返回 23。不使用设备时区，也不抛出 {@link ArithmeticException}。
     * 不修改 {@link #dayOfUtcMonth(long)} 和 {@link #startOfUtcHour(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 0 到 23 的小时
     */
    public static int hourOfUtcDay(long millis) {
        long remainder = millis % 86400000L;
        if (millis < 0L && remainder != 0L) {
            remainder += 86400000L;
        }
        return (int) (remainder / 3600000L);
    }

    /**
     * 返回 millis 在所在 UTC 小时内的分钟，范围是 0 到 59。
     * 小时界与 {@link #hourOfUtcDay(long)} 相同，是 floor，不是向 0 截断。
     * {@code 0} 返回 0，{@code 60000} 返回 1，{@code -1} 返回 59。不使用设备时区，也不抛出 {@link ArithmeticException}。
     * 不修改 {@link #hourOfUtcDay(long)} 和 {@link #startOfUtcMinute(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 0 到 59 的分钟
     */
    public static int minuteOfUtcHour(long millis) {
        long remainder = millis % 3600000L;
        if (millis < 0L && remainder != 0L) {
            remainder += 3600000L;
        }
        return (int) (remainder / 60000L);
    }

    /**
     * 返回 millis 在所在 UTC 分钟内的秒，范围是 0 到 59。
     * 分钟界与 {@link #minuteOfUtcHour(long)} 相同，是 floor，不是向 0 截断。
     * {@code 0} 返回 0，{@code 1000} 返回 1，{@code -1} 返回 59。不使用设备时区，也不抛出 {@link ArithmeticException}。
     * 不修改 {@link #minuteOfUtcHour(long)} 和 {@link #startOfUtcMinute(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 0 到 59 的秒
     */
    public static int secondOfUtcMinute(long millis) {
        long remainder = millis % 60000L;
        if (millis < 0L && remainder != 0L) {
            remainder += 60000L;
        }
        return (int) (remainder / 1000L);
    }

    /**
     * 返回 millis 在所在 UTC 秒内的毫秒，范围是 0 到 999。
     * 秒界与 {@link #secondOfUtcMinute(long)} 相同，是 floor，不是向 0 截断。
     * {@code 0} 返回 0，{@code 999} 返回 999，{@code 1000} 返回 0，{@code -1} 返回 999。
     * 不使用设备时区，也不抛出 {@link ArithmeticException}。
     * 不修改 {@link #secondOfUtcMinute(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 0 到 999 的毫秒
     */
    public static int millisOfUtcSecond(long millis) {
        long remainder = millis % 1000L;
        if (millis < 0L && remainder != 0L) {
            remainder += 1000L;
        }
        return (int) remainder;
    }

    /**
     * 返回 millis 所在 UTC 日的 ISO 星期，周一是 1，周日是 7。
     * 1970-01-01 是周四，因此 {@code dayOfUtcWeek(0)} 是 4。
     * 日界与 {@link #dayOfUtcMonth(long)} 相同，是 floor，不是向 0 截断。{@code -1} 仍是周三，返回 3。
     * 不使用设备时区，也不抛出 {@link ArithmeticException}。
     * 不修改 {@link #dayOfUtcYear(long)} 和 {@link #secondOfUtcMinute(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 1 到 7
     */
    public static int dayOfUtcWeek(long millis) {
        long days = millis / 86400000L;
        if (millis < 0L && millis % 86400000L != 0L) {
            days--;
        }
        long shifted = days + 3L;
        long remainder = shifted % 7L;
        if (remainder < 0L) {
            remainder += 7L;
        }
        return (int) remainder + 1;
    }

    /**
     * 返回 millis 所在 UTC 日的 ISO 周数，范围是 1 到 53。
     * 一周从周一开始。该周的周四决定周数，因此 1970-01-01 返回 1，1970-01-05 返回 2。
     * {@code -1} 仍落在 1969-12-31，这一周的周四是 1970-01-01，所以返回 1。
     * 日界与 {@link #dayOfUtcWeek(long)} 相同。不使用设备时区，也不抛出 {@link ArithmeticException}。
     * 不修改 {@link #dayOfUtcWeek(long)} 和 {@link #dayOfUtcYear(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 1 到 53 的 ISO 周数
     */
    public static int weekOfUtcYear(long millis) {
        long day = utcDayIndex(millis);
        int weekday = dayOfUtcWeek(millis);
        long thursday = day + (4L - weekday);
        long[] date = civilFromUnixDay(thursday);
        int ordinal = (int) date[2];
        for (int month = 1; month < date[1]; month++) {
            ordinal += utcMonthLength(date[0], month);
        }
        return (ordinal - 1) / 7 + 1;
    }

    /**
     * 返回 millis 所在 UTC 年的季度，范围是 1 到 4。
     * 1 月到 3 月是 1，4 月到 6 月是 2，7 月到 9 月是 3，10 月到 12 月是 4。
     * {@code 0} 是 1970-01-01，返回 1。{@code -1} 是 1969-12-31，返回 4。
     * 日历与 {@link #dayOfUtcMonth(long)} 相同。不使用设备时区，也不抛出 {@link ArithmeticException}。
     * 不修改 {@link #weekOfUtcYear(long)} 和 {@link #dayOfUtcMonth(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 1 到 4
     */
    public static int quarterOfUtcYear(long millis) {
        int month = (int) civilFromUnixDay(utcDayIndex(millis))[1];
        return (month - 1) / 3 + 1;
    }

    /**
     * 返回 millis 所在 ISO 周的周年。
     * 周年由该周的周四决定，因此可以和日历年不同。
     * {@code weekYear(0)} 是 1970。{@code -1} 是 1969-12-31，这一周的周四是 1970-01-01，所以返回 1970。
     * 2021-01-01 的周年是 2020。日界与 {@link #weekOfUtcYear(long)} 相同。不抛出 {@link ArithmeticException}。
     * 不修改 {@link #weekOfUtcYear(long)} 和 {@link #quarterOfUtcYear(long)}。
     *
     * @param millis 毫秒时间戳
     * @return ISO 周年
     */
    public static long weekYear(long millis) {
        long day = utcDayIndex(millis);
        int weekday = dayOfUtcWeek(millis);
        long thursday = day + (4L - weekday);
        return civilFromUnixDay(thursday)[0];
    }

    /**
     * 返回 millis 在所在 UTC 日内的秒，范围是 0 到 86399。
     * 日界与 {@link #dayOfUtcMonth(long)} 相同，是 floor，不是向 0 截断。
     * {@code 0} 返回 0，{@code 1000} 返回 1，{@code -1} 返回 86399。
     * 不使用设备时区，也不抛出 {@link ArithmeticException}。
     * 不修改 {@link #weekYear(long)} 和 {@link #millisOfUtcSecond(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 0 到 86399 的秒
     */
    public static int secondOfUtcDay(long millis) {
        long remainder = millis % 86400000L;
        if (millis < 0L && remainder != 0L) {
            remainder += 86400000L;
        }
        return (int) (remainder / 1000L);
    }

    /**
     * 返回 millis 在所在 UTC 日内的分钟，范围是 0 到 1439。
     * 日界与 {@link #secondOfUtcDay(long)} 相同，是 floor，不是向 0 截断。
     * {@code 0} 返回 0，{@code 60000} 返回 1，{@code -1} 返回 1439。
     * 不使用设备时区，也不抛出 {@link ArithmeticException}。
     * 不修改 {@link #secondOfUtcDay(long)} 和 {@link #minuteOfUtcHour(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 0 到 1439 的分钟
     */
    public static int minuteOfUtcDay(long millis) {
        long remainder = millis % 86400000L;
        if (millis < 0L && remainder != 0L) {
            remainder += 86400000L;
        }
        return (int) (remainder / 60000L);
    }

    /**
     * 判断 millis 所在的 UTC 日是不是周六或周日。
     * 星期编号与 {@link #dayOfUtcWeek(long)} 相同：周一是 1，周日是 7。
     * {@code isUtcWeekend(0)} 返回 false，因为 1970-01-01 是周四。
     * {@code isUtcWeekend(2 * 86400000L)} 返回 true，因为那天是周六。
     * 日界是 floor。不使用设备时区，也不抛出 {@link ArithmeticException}。
     * 不修改 {@link #dayOfUtcWeek(long)} 和 {@link #minuteOfUtcDay(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 周六或周日时返回 true
     */
    public static boolean isUtcWeekend(long millis) {
        int day = dayOfUtcWeek(millis);
        return day == 6 || day == 7;
    }

    /**
     * 返回 millis 所在 UTC 月，范围是 1 到 12。
     * 日历与 {@link #dayOfUtcMonth(long)} 相同，日界是 floor。
     * {@code 0} 是 1970-01-01，因此返回 1。{@code -1} 是 1969-12-31，因此返回 12。
     * 不使用设备时区，也不抛出 {@link ArithmeticException}。
     * 不修改 {@link #dayOfUtcMonth(long)} 和 {@link #isUtcWeekend(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 1 到 12 的月份
     */
    public static int monthOfUtcYear(long millis) {
        return (int) civilFromUnixDay(utcDayIndex(millis))[1];
    }

    /**
     * 判断 millis 所在的 UTC 日是不是周一到周五。
     * 星期编号与 {@link #dayOfUtcWeek(long)} 相同：周一是 1，周日是 7。
     * {@code isUtcWeekday(0)} 返回 true，因为 1970-01-01 是周四。
     * {@code isUtcWeekday(2 * 86400000L)} 返回 false，因为那天是周六。
     * 日界是 floor。不使用设备时区，也不抛出 {@link ArithmeticException}。
     * 不修改 {@link #isUtcWeekend(long)} 和 {@link #monthOfUtcYear(long)}。
     *
     * @param millis 毫秒时间戳
     * @return 周一到周五时返回 true
     */
    public static boolean isUtcWeekday(long millis) {
        return !isUtcWeekend(millis);
    }

    private static int utcMonthLength(long year, int month) {
        if (month == 2) {
            return isProlepticLeapYear(year) ? 29 : 28;
        }
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            return 30;
        }
        return 31;
    }

    private static boolean isProlepticLeapYear(long year) {
        if (year % 4L != 0L) {
            return false;
        }
        if (year % 100L != 0L) {
            return true;
        }
        return year % 400L == 0L;
    }

    private static long utcDayIndex(long millis) {
        long day = millis / 86400000L;
        if (millis < 0 && millis % 86400000L != 0) {
            day--;
        }
        return day;
    }

    private static long utcDayMillis(long day) {
        long start = day * 86400000L;
        if (day != 0L && start / day != 86400000L) {
            throw new ArithmeticException("long overflow");
        }
        return start;
    }

    /**
     * Unix 日序号转公历年月日。返回值依次是年、月、日。月和日从 1 开始。
     * 算法是 Howard Hinnant 的 civil_from_days，除法向 0 截断，与 Java long 除法一致。
     */
    private static long[] civilFromUnixDay(long unixDay) {
        long shifted = unixDay + 719468L;
        long era = shifted >= 0L ? shifted / 146097L : (shifted - 146096L) / 146097L;
        long dayOfEra = shifted - era * 146097L;
        long yearOfEra = (dayOfEra - dayOfEra / 1460L + dayOfEra / 36524L - dayOfEra / 146096L) / 365L;
        long year = yearOfEra + era * 400L;
        long dayOfYear = dayOfEra - (365L * yearOfEra + yearOfEra / 4L - yearOfEra / 100L);
        long monthPart = (5L * dayOfYear + 2L) / 153L;
        long day = dayOfYear - (153L * monthPart + 2L) / 5L + 1L;
        long month = monthPart < 10L ? monthPart + 3L : monthPart - 9L;
        if (month <= 2L) {
            year++;
        }
        return new long[] {year, month, day};
    }

    /**
     * 公历年月日转 Unix 日序号。month 和 day 从 1 开始。
     */
    private static long unixDayFromCivil(long year, int month, int day) {
        long shiftedYear = year - (month <= 2 ? 1L : 0L);
        long era = shiftedYear >= 0L ? shiftedYear / 400L : (shiftedYear - 399L) / 400L;
        long yearOfEra = shiftedYear - era * 400L;
        int monthIndex = month + (month > 2 ? -3 : 9);
        long dayOfYear = (153L * monthIndex + 2L) / 5L + day - 1L;
        long dayOfEra = yearOfEra * 365L + yearOfEra / 4L - yearOfEra / 100L + dayOfYear;
        return era * 146097L + dayOfEra - 719468L;
    }
}