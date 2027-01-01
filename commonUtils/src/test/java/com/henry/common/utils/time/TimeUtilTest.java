package com.henry.common.utils.time;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class TimeUtilTest {

    @Test
    public void daysBetween_wholeDaysTruncateTowardZero() {
        assertEquals(0L, TimeUtil.daysBetween(0L, 0L));
        assertEquals(0L, TimeUtil.daysBetween(1000L, 1000L));
        assertEquals(0L, TimeUtil.daysBetween(0L, 86399999L));
        assertEquals(1L, TimeUtil.daysBetween(0L, 86400000L));
        assertEquals(2L, TimeUtil.daysBetween(0L, 86400000L * 2 + 10));
        assertEquals(0L, TimeUtil.daysBetween(0L, -1L));
        assertEquals(0L, TimeUtil.daysBetween(100L, 100L - 86399999L));
        assertEquals(-1L, TimeUtil.daysBetween(86400000L, 0L));
        assertEquals(-1L, TimeUtil.daysBetween(0L, -86400000L));
    }

    @Test(expected = ArithmeticException.class)
    public void daysBetween_rejectsLongOverflow() {
        TimeUtil.daysBetween(-1L, Long.MAX_VALUE);
    }

    @Test
    public void hoursBetween_truncatesTowardZero() {
        assertEquals(0L, TimeUtil.hoursBetween(0L, 3599999L));
        assertEquals(1L, TimeUtil.hoursBetween(0L, 3600000L));
        assertEquals(0L, TimeUtil.hoursBetween(0L, -1L));
        assertEquals(-1L, TimeUtil.hoursBetween(3600000L, 0L));
        assertEquals(2L, TimeUtil.hoursBetween(0L, 3600000L * 2 + 10L));
    }

    @Test
    public void minutesBetween_truncatesTowardZero() {
        assertEquals(0L, TimeUtil.minutesBetween(0L, 59999L));
        assertEquals(1L, TimeUtil.minutesBetween(0L, 60000L));
        assertEquals(0L, TimeUtil.minutesBetween(0L, -1L));
        assertEquals(-1L, TimeUtil.minutesBetween(60000L, 0L));
    }

    @Test(expected = ArithmeticException.class)
    public void hoursBetween_rejectsLongOverflow() {
        TimeUtil.hoursBetween(-1L, Long.MAX_VALUE);
    }

    @Test(expected = ArithmeticException.class)
    public void minutesBetween_rejectsLongOverflow() {
        TimeUtil.minutesBetween(Long.MIN_VALUE, 1L);
    }

    @Test
    public void secondsBetween_truncatesTowardZero() {
        assertEquals(0L, TimeUtil.secondsBetween(0L, 999L));
        assertEquals(1L, TimeUtil.secondsBetween(0L, 1000L));
        assertEquals(0L, TimeUtil.secondsBetween(0L, -1L));
        assertEquals(-1L, TimeUtil.secondsBetween(1000L, 0L));
        assertEquals(1L, TimeUtil.minutesBetween(0L, 60000L));
    }

    @Test(expected = ArithmeticException.class)
    public void secondsBetween_rejectsLongOverflow() {
        TimeUtil.secondsBetween(-1L, Long.MAX_VALUE);
    }

    @Test
    public void addDays_movesByExactUtcDayLength() {
        assertEquals(86400000L, TimeUtil.addDays(0L, 1));
        assertEquals(-86400000L, TimeUtil.addDays(0L, -1));
        assertEquals(1000L, TimeUtil.addDays(1000L, 0));
        assertEquals(0L, TimeUtil.addDays(86400000L, -1));
        assertEquals(Long.MAX_VALUE, TimeUtil.addDays(Long.MAX_VALUE, 0));
        assertEquals(Long.MIN_VALUE, TimeUtil.addDays(Long.MIN_VALUE, 0));
        assertEquals(0L, TimeUtil.addDays(Integer.MAX_VALUE * 86400000L, -Integer.MAX_VALUE));
    }

    @Test
    public void addHours_movesByExactHourLength() {
        assertEquals(3600000L, TimeUtil.addHours(0L, 1));
        assertEquals(-3600000L, TimeUtil.addHours(0L, -1));
        assertEquals(1000L, TimeUtil.addHours(1000L, 0));
        assertEquals(0L, TimeUtil.addHours(3600000L, -1));
        assertEquals(Long.MAX_VALUE, TimeUtil.addHours(Long.MAX_VALUE, 0));
        assertEquals((long) Integer.MAX_VALUE * 3600000L, TimeUtil.addHours(0L, Integer.MAX_VALUE));
    }

    @Test(expected = ArithmeticException.class)
    public void addHours_rejectsPositiveOverflow() {
        TimeUtil.addHours(Long.MAX_VALUE, 1);
    }

    @Test(expected = ArithmeticException.class)
    public void addHours_rejectsNegativeOverflow() {
        TimeUtil.addHours(Long.MIN_VALUE, -1);
    }

    @Test
    public void addMinutes_movesByExactMinuteLength() {
        assertEquals(60000L, TimeUtil.addMinutes(0L, 1));
        assertEquals(-60000L, TimeUtil.addMinutes(0L, -1));
        assertEquals(1000L, TimeUtil.addMinutes(1000L, 0));
        assertEquals(0L, TimeUtil.addMinutes(60000L, -1));
        assertEquals(Long.MAX_VALUE, TimeUtil.addMinutes(Long.MAX_VALUE, 0));
        assertEquals((long) Integer.MAX_VALUE * 60000L, TimeUtil.addMinutes(0L, Integer.MAX_VALUE));
    }

    @Test(expected = ArithmeticException.class)
    public void addMinutes_rejectsPositiveOverflow() {
        TimeUtil.addMinutes(Long.MAX_VALUE, 1);
    }

    @Test(expected = ArithmeticException.class)
    public void addMinutes_rejectsNegativeOverflow() {
        TimeUtil.addMinutes(Long.MIN_VALUE, -1);
    }

    @Test
    public void addSeconds_movesByExactSecondLength() {
        assertEquals(1000L, TimeUtil.addSeconds(0L, 1));
        assertEquals(-1000L, TimeUtil.addSeconds(0L, -1));
        assertEquals(1000L, TimeUtil.addSeconds(1000L, 0));
        assertEquals(0L, TimeUtil.addSeconds(1000L, -1));
        assertEquals(Long.MAX_VALUE, TimeUtil.addSeconds(Long.MAX_VALUE, 0));
        assertEquals((long) Integer.MAX_VALUE * 1000L, TimeUtil.addSeconds(0L, Integer.MAX_VALUE));
    }

    @Test(expected = ArithmeticException.class)
    public void addSeconds_rejectsPositiveOverflow() {
        TimeUtil.addSeconds(Long.MAX_VALUE, 1);
    }

    @Test(expected = ArithmeticException.class)
    public void addSeconds_rejectsNegativeOverflow() {
        TimeUtil.addSeconds(Long.MIN_VALUE, -1);
    }

    @Test(expected = ArithmeticException.class)
    public void addDays_rejectsPositiveOverflow() {
        TimeUtil.addDays(Long.MAX_VALUE, 1);
    }

    @Test(expected = ArithmeticException.class)
    public void addDays_rejectsNegativeOverflow() {
        TimeUtil.addDays(Long.MIN_VALUE, -1);
    }

    @Test
    public void isSameDay_usesFlooredUtcDayNotLocalZone() {
        assertTrue(TimeUtil.isSameDay(0L, 0L));
        assertTrue(TimeUtil.isSameDay(0L, 86399999L));
        assertFalse(TimeUtil.isSameDay(0L, 86400000L));
        assertFalse(TimeUtil.isSameDay(-1L, 0L));
        assertTrue(TimeUtil.isSameDay(-1L, -86400000L));
        assertFalse(TimeUtil.isSameDay(-86400001L, -86400000L));
        assertTrue(TimeUtil.isSameDay(86400000L * 2, 86400000L * 2 + 86399999L));
        assertTrue(TimeUtil.isSameDay(Long.MIN_VALUE, Long.MIN_VALUE));
        assertTrue(TimeUtil.isSameDay(Long.MAX_VALUE, Long.MAX_VALUE));
    }

    @Test
    public void startOfUtcDay_usesSameFloorBoundaryAsIsSameDay() {
        assertEquals(0L, TimeUtil.startOfUtcDay(0L));
        assertEquals(0L, TimeUtil.startOfUtcDay(86399999L));
        assertEquals(86400000L, TimeUtil.startOfUtcDay(86400000L));
        assertEquals(-86400000L, TimeUtil.startOfUtcDay(-1L));
        assertEquals(-86400000L, TimeUtil.startOfUtcDay(-86400000L));
        assertEquals(-172800000L, TimeUtil.startOfUtcDay(-86400001L));
        assertUtcDayStart(Long.MAX_VALUE);
    }

    @Test(expected = ArithmeticException.class)
    public void startOfUtcDay_rejectsMinValueBecauseStartDoesNotFit() {
        TimeUtil.startOfUtcDay(Long.MIN_VALUE);
    }

    @Test
    public void endOfUtcDay_isLastMillisecondOfTheSameUtcDay() {
        assertEquals(86399999L, TimeUtil.endOfUtcDay(0L));
        assertEquals(86399999L, TimeUtil.endOfUtcDay(86399999L));
        assertEquals(172799999L, TimeUtil.endOfUtcDay(86400000L));
        assertEquals(-1L, TimeUtil.endOfUtcDay(-1L));
        assertEquals(-1L, TimeUtil.endOfUtcDay(-86400000L));
        assertEquals(-86400001L, TimeUtil.endOfUtcDay(-86400001L));
        long sample = 86400000L * 3 + 20L;
        long end = TimeUtil.endOfUtcDay(sample);
        assertTrue(end >= sample);
        assertTrue(TimeUtil.isSameDay(sample, end));
        assertEquals(TimeUtil.startOfUtcDay(sample), TimeUtil.startOfUtcDay(end));
        assertEquals(TimeUtil.startOfUtcDay(sample) + 86399999L, end);
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcDay_rejectsMaxValueBecauseEndDoesNotFit() {
        TimeUtil.endOfUtcDay(Long.MAX_VALUE);
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcDay_rejectsMinValueBecauseStartDoesNotFit() {
        TimeUtil.endOfUtcDay(Long.MIN_VALUE);
    }

    @Test
    public void addMillis_addsExactDelta() {
        assertEquals(0L, TimeUtil.addMillis(0L, 0L));
        assertEquals(1L, TimeUtil.addMillis(0L, 1L));
        assertEquals(-1L, TimeUtil.addMillis(0L, -1L));
        assertEquals(Long.MAX_VALUE, TimeUtil.addMillis(Long.MAX_VALUE, 0L));
        assertEquals(Long.MIN_VALUE, TimeUtil.addMillis(Long.MIN_VALUE, 0L));
        assertEquals(0L, TimeUtil.addMillis(Long.MAX_VALUE, Long.MIN_VALUE + 1L));
    }

    @Test(expected = ArithmeticException.class)
    public void addMillis_rejectsPositiveOverflow() {
        TimeUtil.addMillis(Long.MAX_VALUE, 1L);
    }

    @Test(expected = ArithmeticException.class)
    public void addMillis_rejectsNegativeOverflow() {
        TimeUtil.addMillis(Long.MIN_VALUE, -1L);
    }

    @Test
    public void millisBetween_returnsExactDifference() {
        assertEquals(0L, TimeUtil.millisBetween(0L, 0L));
        assertEquals(1L, TimeUtil.millisBetween(0L, 1L));
        assertEquals(-1L, TimeUtil.millisBetween(1L, 0L));
        assertEquals(999L, TimeUtil.millisBetween(0L, 999L));
        assertEquals(1L, TimeUtil.secondsBetween(0L, 1000L));
        assertEquals(Long.MIN_VALUE, TimeUtil.millisBetween(0L, Long.MIN_VALUE));
    }

    @Test(expected = ArithmeticException.class)
    public void millisBetween_rejectsOverflow() {
        TimeUtil.millisBetween(Long.MIN_VALUE, Long.MAX_VALUE);
    }

    @Test
    public void addWeeks_matchesSevenDays() {
        assertEquals(0L, TimeUtil.addWeeks(0L, 0));
        assertEquals(7L * 86400000L, TimeUtil.addWeeks(0L, 1));
        assertEquals(TimeUtil.addDays(5L, 14), TimeUtil.addWeeks(5L, 2));
        assertEquals(TimeUtil.addDays(5L, -7), TimeUtil.addWeeks(5L, -1));
        assertEquals(0L, TimeUtil.addWeeks(7L * 86400000L, -1));
    }

    @Test(expected = ArithmeticException.class)
    public void addWeeks_rejectsPositiveOverflow() {
        TimeUtil.addWeeks(Long.MAX_VALUE, 1);
    }

    @Test(expected = ArithmeticException.class)
    public void addWeeks_rejectsNegativeOverflow() {
        TimeUtil.addWeeks(Long.MIN_VALUE, -1);
    }

    @Test
    public void weeksBetween_truncatesTowardZero() {
        assertEquals(0L, TimeUtil.weeksBetween(0L, 0L));
        assertEquals(0L, TimeUtil.weeksBetween(0L, 7L * 86400000L - 1L));
        assertEquals(1L, TimeUtil.weeksBetween(0L, 7L * 86400000L));
        assertEquals(-1L, TimeUtil.weeksBetween(7L * 86400000L, 0L));
        assertEquals(1L, TimeUtil.addWeeks(0L, 1) / (7L * 86400000L));
    }

    @Test(expected = ArithmeticException.class)
    public void weeksBetween_rejectsOverflow() {
        TimeUtil.weeksBetween(Long.MIN_VALUE, Long.MAX_VALUE);
    }

    @Test
    public void startOfUtcHour_usesFloorAndStaysInTheSameHour() {
        assertEquals(0L, TimeUtil.startOfUtcHour(0L));
        assertEquals(0L, TimeUtil.startOfUtcHour(3599999L));
        assertEquals(3600000L, TimeUtil.startOfUtcHour(3600000L));
        assertEquals(3600000L, TimeUtil.startOfUtcHour(3600001L));
        assertEquals(-3600000L, TimeUtil.startOfUtcHour(-1L));
        assertEquals(-3600000L, TimeUtil.startOfUtcHour(-3600000L));
        assertEquals(0L, TimeUtil.startOfUtcHour(-1L) % 3600000L);
        long sample = -3600001L;
        long start = TimeUtil.startOfUtcHour(sample);
        assertTrue(start <= sample);
        assertTrue(sample < start + 3600000L);
        assertEquals(TimeUtil.startOfUtcDay(0L), 0L);
    }

    @Test(expected = ArithmeticException.class)
    public void startOfUtcHour_rejectsMinValue() {
        TimeUtil.startOfUtcHour(Long.MIN_VALUE);
    }

    @Test
    public void endOfUtcHour_isLastMillisecondOfTheSameUtcHour() {
        assertEquals(3599999L, TimeUtil.endOfUtcHour(0L));
        assertEquals(3599999L, TimeUtil.endOfUtcHour(3599999L));
        assertEquals(7199999L, TimeUtil.endOfUtcHour(3600000L));
        assertEquals(7199999L, TimeUtil.endOfUtcHour(3600001L));
        assertEquals(-1L, TimeUtil.endOfUtcHour(-1L));
        assertEquals(-1L, TimeUtil.endOfUtcHour(-3600000L));
        assertEquals(-3600001L, TimeUtil.endOfUtcHour(-3600001L));
        long sample = 3600000L * 3 + 20L;
        assertEquals(TimeUtil.startOfUtcHour(sample) + 3599999L, TimeUtil.endOfUtcHour(sample));
        long overflowStart = TimeUtil.startOfUtcHour(Long.MAX_VALUE);
        assertEquals(overflowStart - 1L, TimeUtil.endOfUtcHour(overflowStart - 1L));
        assertEquals(0L, TimeUtil.startOfUtcHour(0L));
        assertEquals(86399999L, TimeUtil.endOfUtcDay(0L));
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcHour_rejectsMaxValueBecauseEndDoesNotFit() {
        TimeUtil.endOfUtcHour(Long.MAX_VALUE);
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcHour_rejectsMinValueBecauseStartDoesNotFit() {
        TimeUtil.endOfUtcHour(Long.MIN_VALUE);
    }

    @Test
    public void startOfUtcMinute_usesFloorAndStaysInTheSameMinute() {
        assertEquals(0L, TimeUtil.startOfUtcMinute(0L));
        assertEquals(0L, TimeUtil.startOfUtcMinute(59999L));
        assertEquals(60000L, TimeUtil.startOfUtcMinute(60000L));
        assertEquals(60000L, TimeUtil.startOfUtcMinute(60001L));
        assertEquals(-60000L, TimeUtil.startOfUtcMinute(-1L));
        assertEquals(-60000L, TimeUtil.startOfUtcMinute(-60000L));
        assertEquals(-120000L, TimeUtil.startOfUtcMinute(-60001L));
        assertEquals(0L, TimeUtil.startOfUtcMinute(-1L) % 60000L);
        long sample = -60001L;
        long start = TimeUtil.startOfUtcMinute(sample);
        assertTrue(start <= sample);
        assertTrue(sample < start + 60000L);
        long maxStart = TimeUtil.startOfUtcMinute(Long.MAX_VALUE);
        assertEquals(0L, maxStart % 60000L);
        assertTrue(maxStart <= Long.MAX_VALUE);
        assertTrue(Long.MAX_VALUE - maxStart < 60000L);
        assertEquals(0L, TimeUtil.startOfUtcHour(0L));
        assertEquals(0L, TimeUtil.startOfUtcDay(0L));
    }

    @Test(expected = ArithmeticException.class)
    public void startOfUtcMinute_rejectsMinValue() {
        TimeUtil.startOfUtcMinute(Long.MIN_VALUE);
    }

    @Test
    public void endOfUtcMinute_isLastMillisecondOfTheSameUtcMinute() {
        assertEquals(59999L, TimeUtil.endOfUtcMinute(0L));
        assertEquals(59999L, TimeUtil.endOfUtcMinute(59999L));
        assertEquals(119999L, TimeUtil.endOfUtcMinute(60000L));
        assertEquals(119999L, TimeUtil.endOfUtcMinute(60001L));
        assertEquals(-1L, TimeUtil.endOfUtcMinute(-1L));
        assertEquals(-1L, TimeUtil.endOfUtcMinute(-60000L));
        assertEquals(-60001L, TimeUtil.endOfUtcMinute(-60001L));
        long sample = 60000L * 3 + 20L;
        assertEquals(TimeUtil.startOfUtcMinute(sample) + 59999L, TimeUtil.endOfUtcMinute(sample));
        long overflowStart = TimeUtil.startOfUtcMinute(Long.MAX_VALUE);
        assertEquals(TimeUtil.startOfUtcMinute(overflowStart - 1L) + 59999L,
                TimeUtil.endOfUtcMinute(overflowStart - 1L));
        assertEquals(0L, TimeUtil.startOfUtcMinute(0L));
        assertEquals(3599999L, TimeUtil.endOfUtcHour(0L));
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcMinute_rejectsMaxValueBecauseEndDoesNotFit() {
        TimeUtil.endOfUtcMinute(Long.MAX_VALUE);
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcMinute_rejectsMinuteStartWhoseEndDoesNotFit() {
        TimeUtil.endOfUtcMinute(TimeUtil.startOfUtcMinute(Long.MAX_VALUE));
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcMinute_rejectsMinValueBecauseStartDoesNotFit() {
        TimeUtil.endOfUtcMinute(Long.MIN_VALUE);
    }

    @Test
    public void startOfUtcWeek_startsOnMondayUtc() {
        assertEquals(-259200000L, TimeUtil.startOfUtcWeek(0L));
        assertEquals(-259200000L, TimeUtil.startOfUtcWeek(-1L));
        assertEquals(-259200000L, TimeUtil.startOfUtcWeek(-259200000L));
        assertEquals(-864000000L, TimeUtil.startOfUtcWeek(-259200001L));
        assertEquals(345600000L, TimeUtil.startOfUtcWeek(345600000L));
        assertEquals(-259200000L, TimeUtil.startOfUtcWeek(345599999L));
        assertEquals(1704067200000L, TimeUtil.startOfUtcWeek(1704067200000L));
        assertEquals(1704067200000L, TimeUtil.startOfUtcWeek(1704671999000L));
        assertEquals(1704672000000L, TimeUtil.startOfUtcWeek(1704672000000L));
        long minDay = -9223372036828800000L;
        assertEquals(minDay, TimeUtil.startOfUtcWeek(minDay));
        assertEquals(minDay, TimeUtil.startOfUtcDay(minDay));
        long maxWeek = TimeUtil.startOfUtcWeek(Long.MAX_VALUE);
        assertTrue(maxWeek <= Long.MAX_VALUE);
        assertTrue(Long.MAX_VALUE - maxWeek < 7L * 86400000L);
        assertEquals(0L, maxWeek % 86400000L);
        assertEquals(0L, TimeUtil.startOfUtcDay(0L));
        assertEquals(0L, TimeUtil.startOfUtcHour(0L));
        assertEquals(0L, TimeUtil.startOfUtcMinute(0L));
        assertEquals(86399999L, TimeUtil.endOfUtcDay(0L));
    }

    @Test(expected = ArithmeticException.class)
    public void startOfUtcWeek_rejectsMinValueBecauseStartDoesNotFit() {
        TimeUtil.startOfUtcWeek(Long.MIN_VALUE);
    }

    @Test(expected = ArithmeticException.class)
    public void startOfUtcWeek_rejectsWeekStartThatDoesNotFit() {
        TimeUtil.startOfUtcWeek(-9223372036828800001L);
    }

    @Test
    public void endOfUtcWeek_isSundayLastMillisecondOfTheSameUtcWeek() {
        assertEquals(345599999L, TimeUtil.endOfUtcWeek(0L));
        assertEquals(345599999L, TimeUtil.endOfUtcWeek(-1L));
        assertEquals(345599999L, TimeUtil.endOfUtcWeek(-259200000L));
        assertEquals(345599999L, TimeUtil.endOfUtcWeek(345599999L));
        assertEquals(-259200001L, TimeUtil.endOfUtcWeek(-259200001L));
        assertEquals(-864000000L, TimeUtil.startOfUtcWeek(-259200001L));
        assertEquals(950399999L, TimeUtil.endOfUtcWeek(345600000L));
        assertEquals(1704067200000L + 604799999L, TimeUtil.endOfUtcWeek(1704067200000L));
        assertEquals(1704671999999L, TimeUtil.endOfUtcWeek(1704671999000L));
        long monday = 345600000L;
        assertEquals(monday + 604799999L, TimeUtil.endOfUtcWeek(monday));
        assertEquals(monday + 604799999L, TimeUtil.endOfUtcWeek(monday + 3L * 86400000L));
        assertEquals(TimeUtil.startOfUtcWeek(monday + 7L * 86400000L) - 1L, TimeUtil.endOfUtcWeek(monday));
        long sample = -259200000L + 86400000L;
        assertEquals(TimeUtil.startOfUtcWeek(sample) + 604799999L, TimeUtil.endOfUtcWeek(sample));
        long overflowStart = TimeUtil.startOfUtcWeek(Long.MAX_VALUE);
        assertEquals(overflowStart - 1L, TimeUtil.endOfUtcWeek(overflowStart - 1L));
        assertEquals(TimeUtil.startOfUtcWeek(overflowStart - 1L) + 604799999L,
                TimeUtil.endOfUtcWeek(overflowStart - 1L));
        assertEquals(-259200000L, TimeUtil.startOfUtcWeek(0L));
        assertEquals(86399999L, TimeUtil.endOfUtcDay(0L));
        assertEquals(3599999L, TimeUtil.endOfUtcHour(0L));
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcWeek_rejectsMaxValueBecauseEndDoesNotFit() {
        TimeUtil.endOfUtcWeek(Long.MAX_VALUE);
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcWeek_rejectsWeekStartWhoseEndDoesNotFit() {
        TimeUtil.endOfUtcWeek(TimeUtil.startOfUtcWeek(Long.MAX_VALUE));
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcWeek_rejectsMinValueBecauseStartDoesNotFit() {
        TimeUtil.endOfUtcWeek(Long.MIN_VALUE);
    }

    @Test
    public void startOfUtcMonth_usesProlepticGregorianMonthStart() {
        assertEquals(0L, TimeUtil.startOfUtcMonth(0L));
        assertEquals(0L, TimeUtil.startOfUtcMonth(1252800000L));
        assertEquals(0L, TimeUtil.startOfUtcMonth(2678399999L));
        assertEquals(2678400000L, TimeUtil.startOfUtcMonth(2678400000L));
        assertEquals(2678400000L, TimeUtil.startOfUtcMonth(5097599999L));
        assertEquals(5097600000L, TimeUtil.startOfUtcMonth(5097600000L));
        assertEquals(65750400000L, TimeUtil.startOfUtcMonth(65750400000L));
        assertEquals(65750400000L, TimeUtil.startOfUtcMonth(68169600000L));
        assertEquals(-2678400000L, TimeUtil.startOfUtcMonth(-1L));
        assertEquals(-2678400000L, TimeUtil.startOfUtcMonth(-86400000L));
        assertEquals(-2678400000L, TimeUtil.startOfUtcMonth(-2678400000L));
        assertEquals(-2206310400000L, TimeUtil.startOfUtcMonth(-2203977600000L));
        assertEquals(-2203891200000L, TimeUtil.startOfUtcMonth(-2203891200000L));
        assertEquals(949363200000L, TimeUtil.startOfUtcMonth(951782400000L));
        assertEquals(951868800000L, TimeUtil.startOfUtcMonth(951868800000L));
        assertEquals(1706745600000L, TimeUtil.startOfUtcMonth(1709164800000L));
        assertEquals(1711929600000L, TimeUtil.startOfUtcMonth(1713139200000L));
        assertEquals(1701388800000L, TimeUtil.startOfUtcMonth(1703980800000L));
        assertEquals(1704067200000L, TimeUtil.startOfUtcMonth(1704067200000L));
        assertEquals(-12212553600000L, TimeUtil.startOfUtcMonth(-12212553600000L));
        assertEquals(-11673417600000L, TimeUtil.startOfUtcMonth(-11670998400000L));
        assertEquals(-62135596800000L, TimeUtil.startOfUtcMonth(-62135596800000L));
        assertEquals(-9223372035532800000L, TimeUtil.startOfUtcMonth(-9223372035532800000L));
        assertEquals(-9223372035532800000L, TimeUtil.startOfUtcMonth(-9223372033027200000L));
        assertEquals(9223372032768000000L, TimeUtil.startOfUtcMonth(9223372035360000000L));
        assertEquals(9223372035446400000L, TimeUtil.startOfUtcMonth(9223372036828800000L));
        assertEquals(9223372035446400000L, TimeUtil.startOfUtcMonth(Long.MAX_VALUE));
        assertEquals(-259200000L, TimeUtil.startOfUtcWeek(0L));
        assertEquals(0L, TimeUtil.startOfUtcDay(0L));
    }

    @Test
    public void endOfUtcMonth_isLastMillisecondAndKeepsExistingEnds() {
        assertEquals(2678399999L, TimeUtil.endOfUtcMonth(0L));
        assertEquals(2678399999L, TimeUtil.endOfUtcMonth(1252800000L));
        assertEquals(2678399999L, TimeUtil.endOfUtcMonth(2678399999L));
        assertEquals(5097599999L, TimeUtil.endOfUtcMonth(2678400000L));
        assertEquals(5097599999L, TimeUtil.endOfUtcMonth(5011200000L));
        assertEquals(68255999999L, TimeUtil.endOfUtcMonth(65750400000L));
        assertEquals(68255999999L, TimeUtil.endOfUtcMonth(68169600000L));
        assertEquals(-1L, TimeUtil.endOfUtcMonth(-1L));
        assertEquals(-1L, TimeUtil.endOfUtcMonth(-86400000L));
        assertEquals(-1L, TimeUtil.endOfUtcMonth(-2678400000L));
        assertEquals(-2203891200001L, TimeUtil.endOfUtcMonth(-2206310400000L));
        assertEquals(-2203891200001L, TimeUtil.endOfUtcMonth(-2203977600000L));
        assertEquals(951868799999L, TimeUtil.endOfUtcMonth(949363200000L));
        assertEquals(951868799999L, TimeUtil.endOfUtcMonth(951782400000L));
        assertEquals(1709251199999L, TimeUtil.endOfUtcMonth(1709164800000L));
        assertEquals(1714521599999L, TimeUtil.endOfUtcMonth(1713139200000L));
        assertEquals(1704067199999L, TimeUtil.endOfUtcMonth(1703980800000L));
        assertEquals(-12209875200001L, TimeUtil.endOfUtcMonth(-12212553600000L));
        assertEquals(-11670912000001L, TimeUtil.endOfUtcMonth(-11670998400000L));
        assertEquals(-62132918400001L, TimeUtil.endOfUtcMonth(-62135596800000L));
        assertEquals(-9223372032940800001L, TimeUtil.endOfUtcMonth(-9223372035532800000L));
        assertEquals(-9223372032940800001L, TimeUtil.endOfUtcMonth(-9223372033027200000L));
        assertEquals(9223372035446399999L, TimeUtil.endOfUtcMonth(9223372032768000000L));
        assertEquals(9223372035446399999L, TimeUtil.endOfUtcMonth(9223372035360000000L));
        assertEquals(TimeUtil.startOfUtcMonth(0L) + 31L * 86400000L - 1L, TimeUtil.endOfUtcMonth(0L));
        assertEquals(345599999L, TimeUtil.endOfUtcWeek(0L));
        assertEquals(86399999L, TimeUtil.endOfUtcDay(0L));
        assertEquals(3599999L, TimeUtil.endOfUtcHour(0L));
    }

    @Test(expected = ArithmeticException.class)
    public void startOfUtcMonth_rejectsMinValueBecauseMonthStartDoesNotFit() {
        TimeUtil.startOfUtcMonth(Long.MIN_VALUE);
    }

    @Test(expected = ArithmeticException.class)
    public void startOfUtcMonth_rejectsMonthWhoseStartDoesNotFit() {
        TimeUtil.startOfUtcMonth(-9223372035619200000L);
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcMonth_rejectsMaxValueBecauseEndDoesNotFit() {
        TimeUtil.endOfUtcMonth(Long.MAX_VALUE);
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcMonth_rejectsMonthWhoseNextStartDoesNotFit() {
        TimeUtil.endOfUtcMonth(9223372035446400000L);
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcMonth_rejectsWhenMonthStartDoesNotFitEvenIfEndWould() {
        assertTrue(-9223372035532800001L > Long.MIN_VALUE);
        TimeUtil.endOfUtcMonth(-9223372035619200000L);
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcMonth_rejectsMinValueBecauseStartDoesNotFit() {
        TimeUtil.endOfUtcMonth(Long.MIN_VALUE);
    }

    @Test
    public void startOfUtcYear_usesProlepticGregorianYearStart() {
        assertEquals(0L, TimeUtil.startOfUtcYear(0L));
        assertEquals(0L, TimeUtil.startOfUtcYear(1252800000L));
        assertEquals(0L, TimeUtil.startOfUtcYear(31535999999L));
        assertEquals(31536000000L, TimeUtil.startOfUtcYear(31536000000L));
        assertEquals(-31536000000L, TimeUtil.startOfUtcYear(-1L));
        assertEquals(-31536000000L, TimeUtil.startOfUtcYear(-86400000L));
        assertEquals(-31536000000L, TimeUtil.startOfUtcYear(-31536000000L));
        assertEquals(-63158400000L, TimeUtil.startOfUtcYear(-63158400000L));
        assertEquals(63072000000L, TimeUtil.startOfUtcYear(63072000000L));
        assertEquals(63072000000L, TimeUtil.startOfUtcYear(68169600000L));
        assertEquals(-2208988800000L, TimeUtil.startOfUtcYear(-2208988800000L));
        assertEquals(-2208988800000L, TimeUtil.startOfUtcYear(-2203977600000L));
        assertEquals(946684800000L, TimeUtil.startOfUtcYear(946684800000L));
        assertEquals(946684800000L, TimeUtil.startOfUtcYear(951782400000L));
        assertEquals(9223372017129600000L, TimeUtil.startOfUtcYear(Long.MAX_VALUE));
        assertEquals(9223372017129600000L, TimeUtil.startOfUtcYear(9223372017129600000L));
        assertEquals(-9223372017043200000L, TimeUtil.startOfUtcYear(-9223372017043200000L));
        assertEquals(0L, TimeUtil.startOfUtcMonth(0L));
        assertEquals(9223372035446400000L, TimeUtil.startOfUtcMonth(Long.MAX_VALUE));
        assertYearLength(0L, 365);
        assertYearLength(31536000000L, 365);
        assertYearLength(-1L, 365);
        assertYearLength(63072000000L, 366);
        assertYearLength(68169600000L, 366);
        assertYearLength(-2208988800000L, 365);
        assertYearLength(-2203977600000L, 365);
        assertYearLength(946684800000L, 366);
        assertYearLength(951782400000L, 366);
        assertYearLength(-63158400000L, 366);
        assertYearLength(-9223372017043200000L, 365);
    }

    @Test
    public void endOfUtcYear_isLastMillisecondAndKeepsExistingEnds() {
        assertEquals(31535999999L, TimeUtil.endOfUtcYear(0L));
        assertEquals(31535999999L, TimeUtil.endOfUtcYear(1252800000L));
        assertEquals(31535999999L, TimeUtil.endOfUtcYear(31535999999L));
        assertEquals(-1L, TimeUtil.endOfUtcYear(-1L));
        assertEquals(-1L, TimeUtil.endOfUtcYear(-31536000000L));
        assertEquals(-31536000001L, TimeUtil.endOfUtcYear(-63158400000L));
        assertEquals(94694399999L, TimeUtil.endOfUtcYear(63072000000L));
        assertEquals(94694399999L, TimeUtil.endOfUtcYear(68169600000L));
        assertEquals(-2177452800001L, TimeUtil.endOfUtcYear(-2208988800000L));
        assertEquals(-2177452800001L, TimeUtil.endOfUtcYear(-2203977600000L));
        assertEquals(978307199999L, TimeUtil.endOfUtcYear(946684800000L));
        assertEquals(978307199999L, TimeUtil.endOfUtcYear(951782400000L));
        assertEquals(-9223371985507200001L, TimeUtil.endOfUtcYear(-9223372017043200000L));
        assertEquals(31535999999L, TimeUtil.endOfUtcMonth(31535999999L));
        assertEquals(2678399999L, TimeUtil.endOfUtcMonth(0L));
        assertEquals(345599999L, TimeUtil.endOfUtcWeek(0L));
        assertEquals(86399999L, TimeUtil.endOfUtcDay(0L));
        assertEquals(-9223372035532800000L, TimeUtil.startOfUtcMonth(-9223372035532800000L));
    }

    @Test(expected = ArithmeticException.class)
    public void startOfUtcYear_rejectsMinValueBecauseYearStartDoesNotFit() {
        TimeUtil.startOfUtcYear(Long.MIN_VALUE);
    }

    @Test(expected = ArithmeticException.class)
    public void startOfUtcYear_rejectsYearWhoseStartDoesNotFit() {
        TimeUtil.startOfUtcYear(-9223372035532800000L);
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcYear_rejectsMaxValueBecauseEndDoesNotFit() {
        TimeUtil.endOfUtcYear(Long.MAX_VALUE);
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcYear_rejectsWhenYearStartDoesNotFitEvenIfEndWould() {
        assertEquals(-9223372035532800000L, TimeUtil.startOfUtcMonth(-9223372035532800000L));
        TimeUtil.endOfUtcYear(-9223372035532800000L);
    }

    @Test(expected = ArithmeticException.class)
    public void endOfUtcYear_rejectsMinValueBecauseStartDoesNotFit() {
        TimeUtil.endOfUtcYear(Long.MIN_VALUE);
    }

    private static void assertYearLength(long millis, int days) {
        long start = TimeUtil.startOfUtcYear(millis);
        long end = TimeUtil.endOfUtcYear(millis);
        assertEquals((long) days * 86400000L, end - start + 1L);
        assertEquals(start, TimeUtil.startOfUtcYear(start));
        assertEquals(start, TimeUtil.startOfUtcYear(end));
        assertEquals(end, TimeUtil.endOfUtcYear(start));
        assertEquals(end, TimeUtil.endOfUtcYear(end));
        assertEquals(start, TimeUtil.startOfUtcMonth(start));
        assertEquals(end, TimeUtil.endOfUtcMonth(end));
    }

    @Test
    public void lengthOfUtcMonth_countsProlepticGregorianDays() {
        assertMonthDays(0L, 31);
        assertMonthDays(2678400000L, 28);
        assertMonthDays(5097600000L, 31);
        assertMonthDays(7776000000L, 30);
        assertMonthDays(65750400000L, 29);
        assertMonthDays(68169600000L, 29);
        assertMonthDays(-1L, 31);
        assertMonthDays(-2206310400000L, 28);
        assertMonthDays(-2208988800000L, 31);
        assertMonthDays(949363200000L, 29);
        assertMonthDays(951782400000L, 29);
        assertMonthDays(-62164540800000L, 29);
        assertMonthDays(-62162121600000L, 29);
        assertMonthDays(-62162035200000L, 31);
        assertMonthDays(-65320214400000L, 28);
        assertMonthDays(-65317881600000L, 28);
        assertMonthDays(-65317795200000L, 31);
        assertMonthDays(-74787321600000L, 29);
        assertMonthDays(-74784902400000L, 29);
        assertMonthDays(-62288352000000L, 29);
        assertMonthDays(-9223372035532800000L, 30);
        assertEquals(31, TimeUtil.lengthOfUtcMonth(Long.MIN_VALUE));
        assertEquals(31, TimeUtil.lengthOfUtcMonth(-9223372035619200000L));
        assertEquals(31, TimeUtil.lengthOfUtcMonth(9223372035446400000L));
        assertEquals(31, TimeUtil.lengthOfUtcMonth(Long.MAX_VALUE));
        assertEquals(0L, TimeUtil.startOfUtcMonth(0L));
        assertEquals(2678399999L, TimeUtil.endOfUtcMonth(0L));
        assertEquals(-9223372035532800000L, TimeUtil.startOfUtcMonth(-9223372035532800000L));
        assertEquals(9223372035446400000L, TimeUtil.startOfUtcMonth(Long.MAX_VALUE));
    }

    @Test(expected = ArithmeticException.class)
    public void lengthOfUtcMonth_doesNotChangeOverflowOfMonthStart() {
        TimeUtil.startOfUtcMonth(Long.MIN_VALUE);
    }

    @Test(expected = ArithmeticException.class)
    public void lengthOfUtcMonth_doesNotChangeOverflowOfMonthEnd() {
        TimeUtil.endOfUtcMonth(Long.MAX_VALUE);
    }

    private static void assertMonthDays(long millis, int days) {
        long start = TimeUtil.startOfUtcMonth(millis);
        long end = TimeUtil.endOfUtcMonth(millis);
        assertEquals(days, TimeUtil.lengthOfUtcMonth(millis));
        assertEquals(days, TimeUtil.lengthOfUtcMonth(start));
        assertEquals(days, TimeUtil.lengthOfUtcMonth(end));
        assertEquals((long) days, (end - start + 1L) / 86400000L);
    }

    @Test
    public void lengthOfUtcYear_usesProlepticGregorian() {
        assertEquals(365, TimeUtil.lengthOfUtcYear(0L));
        assertEquals(366, TimeUtil.lengthOfUtcYear(63072000000L));
        assertEquals(365, TimeUtil.lengthOfUtcYear(-2206310400000L));
        assertEquals(366, TimeUtil.lengthOfUtcYear(951782400000L));
        assertEquals(366, TimeUtil.lengthOfUtcYear(-62164540800000L));
        int earliest = TimeUtil.lengthOfUtcYear(Long.MIN_VALUE);
        int latest = TimeUtil.lengthOfUtcYear(Long.MAX_VALUE);
        assertTrue(earliest == 365 || earliest == 366);
        assertTrue(latest == 365 || latest == 366);
        assertEquals(31, TimeUtil.lengthOfUtcMonth(0L));
    }

    @Test
    public void dayOfUtcMonth_startsAtOne() {
        assertEquals(1, TimeUtil.dayOfUtcMonth(0L));
        assertEquals(31, TimeUtil.dayOfUtcMonth(30L * 86400000L));
        assertEquals(1, TimeUtil.dayOfUtcMonth(31L * 86400000L));
        assertEquals(29, TimeUtil.dayOfUtcMonth(68169600000L));
        assertTrue(TimeUtil.dayOfUtcMonth(Long.MIN_VALUE) >= 1);
        assertTrue(TimeUtil.dayOfUtcMonth(Long.MAX_VALUE) <= 31);
        assertEquals(31, TimeUtil.lengthOfUtcMonth(0L));
    }

    @Test
    public void dayOfUtcYear_countsFromJanuaryFirst() {
        assertEquals(1, TimeUtil.dayOfUtcYear(0L));
        assertEquals(31, TimeUtil.dayOfUtcYear(30L * 86400000L));
        assertEquals(32, TimeUtil.dayOfUtcYear(31L * 86400000L));
        assertEquals(60, TimeUtil.dayOfUtcYear(68169600000L));
        assertEquals(1, TimeUtil.dayOfUtcMonth(0L));
        assertTrue(TimeUtil.dayOfUtcYear(Long.MIN_VALUE) >= 1);
        assertTrue(TimeUtil.dayOfUtcYear(Long.MAX_VALUE) <= 366);
    }

    @Test
    public void hourOfUtcDay_usesFloorDayBoundary() {
        assertEquals(0, TimeUtil.hourOfUtcDay(0L));
        assertEquals(1, TimeUtil.hourOfUtcDay(3600000L));
        assertEquals(23, TimeUtil.hourOfUtcDay(86399999L));
        assertEquals(23, TimeUtil.hourOfUtcDay(-1L));
        assertEquals(23, TimeUtil.hourOfUtcDay(-3600000L));
        assertEquals(0, TimeUtil.hourOfUtcDay(-86400000L));
        assertEquals(1, TimeUtil.dayOfUtcYear(0L));
    }

    @Test
    public void minuteOfUtcHour_usesFloorHourBoundary() {
        assertEquals(0, TimeUtil.minuteOfUtcHour(0L));
        assertEquals(1, TimeUtil.minuteOfUtcHour(60000L));
        assertEquals(59, TimeUtil.minuteOfUtcHour(3599999L));
        assertEquals(0, TimeUtil.minuteOfUtcHour(3600000L));
        assertEquals(59, TimeUtil.minuteOfUtcHour(-1L));
        assertEquals(59, TimeUtil.minuteOfUtcHour(-60000L));
        assertEquals(0, TimeUtil.minuteOfUtcHour(-3600000L));
        assertEquals(0, TimeUtil.hourOfUtcDay(0L));
    }

    @Test
    public void secondOfUtcMinute_usesFloorMinuteBoundary() {
        assertEquals(0, TimeUtil.secondOfUtcMinute(0L));
        assertEquals(1, TimeUtil.secondOfUtcMinute(1000L));
        assertEquals(59, TimeUtil.secondOfUtcMinute(59999L));
        assertEquals(0, TimeUtil.secondOfUtcMinute(60000L));
        assertEquals(59, TimeUtil.secondOfUtcMinute(-1L));
        assertEquals(59, TimeUtil.secondOfUtcMinute(-1000L));
        assertEquals(0, TimeUtil.secondOfUtcMinute(-60000L));
        assertEquals(0, TimeUtil.minuteOfUtcHour(0L));
    }

    @Test
    public void millisOfUtcSecond_usesFloorSecondBoundary() {
        assertEquals(0, TimeUtil.millisOfUtcSecond(0L));
        assertEquals(999, TimeUtil.millisOfUtcSecond(999L));
        assertEquals(0, TimeUtil.millisOfUtcSecond(1000L));
        assertEquals(999, TimeUtil.millisOfUtcSecond(-1L));
        assertEquals(0, TimeUtil.millisOfUtcSecond(-1000L));
        assertEquals(0, TimeUtil.secondOfUtcMinute(0L));
    }

    @Test
    public void dayOfUtcWeek_usesIsoMondayAndFloorDay() {
        assertEquals(4, TimeUtil.dayOfUtcWeek(0L));
        assertEquals(5, TimeUtil.dayOfUtcWeek(86400000L));
        assertEquals(7, TimeUtil.dayOfUtcWeek(3L * 86400000L));
        assertEquals(1, TimeUtil.dayOfUtcWeek(4L * 86400000L));
        assertEquals(3, TimeUtil.dayOfUtcWeek(-1L));
        assertEquals(3, TimeUtil.dayOfUtcWeek(-86400000L));
        assertEquals(2, TimeUtil.dayOfUtcWeek(-86400001L));
        assertEquals(1, TimeUtil.dayOfUtcYear(0L));
    }

    @Test
    public void weekOfUtcYear_usesTheThursdayOfTheWeek() {
        assertEquals(1, TimeUtil.weekOfUtcYear(0L));
        assertEquals(1, TimeUtil.weekOfUtcYear(86400000L));
        assertEquals(1, TimeUtil.weekOfUtcYear(3L * 86400000L));
        assertEquals(2, TimeUtil.weekOfUtcYear(4L * 86400000L));
        assertEquals(1, TimeUtil.weekOfUtcYear(-1L));
        assertEquals(1, TimeUtil.weekOfUtcYear(-86400000L));
        assertEquals(52, TimeUtil.weekOfUtcYear(-4L * 86400000L));
        assertEquals(4, TimeUtil.dayOfUtcWeek(0L));
    }

    @Test
    public void quarterOfUtcYear_splitsTheYearIntoFour() {
        assertEquals(1, TimeUtil.quarterOfUtcYear(0L));
        assertEquals(2, TimeUtil.quarterOfUtcYear(90L * 86400000L));
        assertEquals(3, TimeUtil.quarterOfUtcYear(181L * 86400000L));
        assertEquals(4, TimeUtil.quarterOfUtcYear(273L * 86400000L));
        assertEquals(4, TimeUtil.quarterOfUtcYear(-1L));
        assertEquals(1, TimeUtil.dayOfUtcMonth(0L));
        assertEquals(1, TimeUtil.weekOfUtcYear(0L));
    }

    @Test
    public void weekYear_usesTheThursdayOfTheWeek() {
        assertEquals(1970L, TimeUtil.weekYear(0L));
        assertEquals(1970L, TimeUtil.weekYear(-1L));
        assertEquals(1970L, TimeUtil.weekYear(-86400000L));
        assertEquals(2020L, TimeUtil.weekYear(18628L * 86400000L));
        assertEquals(53, TimeUtil.weekOfUtcYear(18628L * 86400000L));
        assertEquals(1, TimeUtil.quarterOfUtcYear(0L));
    }

    @Test
    public void secondOfUtcDay_usesFloorDayBoundary() {
        assertEquals(0, TimeUtil.secondOfUtcDay(0L));
        assertEquals(1, TimeUtil.secondOfUtcDay(1000L));
        assertEquals(86399, TimeUtil.secondOfUtcDay(86399000L));
        assertEquals(0, TimeUtil.secondOfUtcDay(86400000L));
        assertEquals(86399, TimeUtil.secondOfUtcDay(-1L));
        assertEquals(86399, TimeUtil.secondOfUtcDay(-1000L));
        assertEquals(0, TimeUtil.secondOfUtcDay(-86400000L));
        assertEquals(1970L, TimeUtil.weekYear(0L));
    }

    @Test
    public void minuteOfUtcDay_usesFloorDayBoundary() {
        assertEquals(0, TimeUtil.minuteOfUtcDay(0L));
        assertEquals(1, TimeUtil.minuteOfUtcDay(60000L));
        assertEquals(1439, TimeUtil.minuteOfUtcDay(86399999L));
        assertEquals(0, TimeUtil.minuteOfUtcDay(86400000L));
        assertEquals(1439, TimeUtil.minuteOfUtcDay(-1L));
        assertEquals(1439, TimeUtil.minuteOfUtcDay(-60000L));
        assertEquals(0, TimeUtil.minuteOfUtcDay(-86400000L));
        assertEquals(0, TimeUtil.secondOfUtcDay(0L));
    }

    @Test
    public void isUtcWeekend_marksSaturdayAndSunday() {
        assertFalse(TimeUtil.isUtcWeekend(0L));
        assertTrue(TimeUtil.isUtcWeekend(2L * 86400000L));
        assertTrue(TimeUtil.isUtcWeekend(3L * 86400000L));
        assertFalse(TimeUtil.isUtcWeekend(4L * 86400000L));
        assertTrue(TimeUtil.isUtcWeekend(-4L * 86400000L));
        assertFalse(TimeUtil.isUtcWeekend(-1L));
        assertEquals(4, TimeUtil.dayOfUtcWeek(0L));
        assertEquals(0, TimeUtil.minuteOfUtcDay(0L));
    }

    @Test
    public void monthOfUtcYear_usesFloorDayBoundary() {
        assertEquals(1, TimeUtil.monthOfUtcYear(0L));
        assertEquals(12, TimeUtil.monthOfUtcYear(-1L));
        assertEquals(2, TimeUtil.monthOfUtcYear(31L * 86400000L));
        assertEquals(12, TimeUtil.monthOfUtcYear(364L * 86400000L));
        assertEquals(12, TimeUtil.monthOfUtcYear(-86400000L));
        assertFalse(TimeUtil.isUtcWeekend(0L));
    }

    @Test
    public void isUtcWeekday_marksMondayThroughFriday() {
        assertTrue(TimeUtil.isUtcWeekday(0L));
        assertTrue(TimeUtil.isUtcWeekday(86400000L));
        assertFalse(TimeUtil.isUtcWeekday(2L * 86400000L));
        assertFalse(TimeUtil.isUtcWeekday(3L * 86400000L));
        assertTrue(TimeUtil.isUtcWeekday(4L * 86400000L));
        assertFalse(TimeUtil.isUtcWeekday(-4L * 86400000L));
        assertTrue(TimeUtil.isUtcWeekday(-1L));
        assertFalse(TimeUtil.isUtcWeekend(0L));
        assertEquals(4, TimeUtil.dayOfUtcWeek(0L));
    }

    private static void assertUtcDayStart(long millis) {
        long start = TimeUtil.startOfUtcDay(millis);
        assertEquals(0L, start % 86400000L);
        assertTrue(start <= millis);
        assertTrue(TimeUtil.isSameDay(start, millis));
    }
}
