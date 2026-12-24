package com.henry.common.utils.clock;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class TimeOfDayUtilTest {

    @Test
    public void isValid_acceptsTheDayBounds() {
        assertTrue(TimeOfDayUtil.isValid(0, 0, 0));
        assertTrue(TimeOfDayUtil.isValid(23, 59, 59));
        assertFalse(TimeOfDayUtil.isValid(24, 0, 0));
        assertFalse(TimeOfDayUtil.isValid(0, 60, 0));
        assertFalse(TimeOfDayUtil.isValid(0, 0, 60));
        assertFalse(TimeOfDayUtil.isValid(-1, 0, 0));
        assertEquals(0, TimeOfDayUtil.toSecondOfDay(0, 0, 0));
    }

    @Test
    public void toSecondOfDay_countsFromMidnight() {
        assertEquals(3723, TimeOfDayUtil.toSecondOfDay(1, 2, 3));
        assertEquals(86399, TimeOfDayUtil.toSecondOfDay(23, 59, 59));
        assertTrue(TimeOfDayUtil.isValid(1, 2, 3));
    }

    @Test(expected = IllegalArgumentException.class)
    public void toSecondOfDay_rejectsHour24() {
        TimeOfDayUtil.toSecondOfDay(24, 0, 0);
    }
}
