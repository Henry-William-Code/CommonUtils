package com.henry.common.utils.money;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class MoneyUtilTest {

    @Test
    public void toMinor_padsShortFractionsAndRejectsRounding() {
        assertEquals(1234L, MoneyUtil.toMinor("12.34", 2));
        assertEquals(120L, MoneyUtil.toMinor("1.2", 2));
        assertEquals(1200L, MoneyUtil.toMinor("12", 2));
        assertEquals(120L, MoneyUtil.toMinor("  +01.20\t", 2));
        assertEquals(-1234L, MoneyUtil.toMinor("-12.34", 2));
        assertEquals(0L, MoneyUtil.toMinor("-0.00", 2));
        assertEquals(5L, MoneyUtil.toMinor("0.05", 2));
        assertEquals(Long.MIN_VALUE, MoneyUtil.toMinor(MoneyUtil.fromMinor(Long.MIN_VALUE, 2), 2));
        assertEquals(Long.MAX_VALUE, MoneyUtil.toMinor(MoneyUtil.fromMinor(Long.MAX_VALUE, 0), 0));
    }

    @Test
    public void fromMinor_writesFixedFraction() {
        assertEquals("12.34", MoneyUtil.fromMinor(1234L, 2));
        assertEquals("0.05", MoneyUtil.fromMinor(5L, 2));
        assertEquals("-0.05", MoneyUtil.fromMinor(-5L, 2));
        assertEquals("0.00", MoneyUtil.fromMinor(0L, 2));
        assertEquals("1.00", MoneyUtil.fromMinor(100L, 2));
        assertEquals("12", MoneyUtil.fromMinor(12L, 0));
        assertEquals("-12", MoneyUtil.fromMinor(-12L, 0));
        assertEquals(1234L, MoneyUtil.toMinor(MoneyUtil.fromMinor(1234L, 2), 2));
    }

    @Test(expected = IllegalArgumentException.class)
    public void toMinor_rejectsExtraFraction() {
        MoneyUtil.toMinor("1.234", 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void toMinor_rejectsNull() {
        MoneyUtil.toMinor(null, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void fromMinor_rejectsBadScale() {
        MoneyUtil.fromMinor(1L, 9);
    }
}
