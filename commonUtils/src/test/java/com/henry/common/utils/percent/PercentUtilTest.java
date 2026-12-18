package com.henry.common.utils.percent;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PercentUtilTest {

    @Test
    public void percent_requiresExactDivision() {
        assertEquals(25L, PercentUtil.percent(1L, 4L));
        assertEquals(-25L, PercentUtil.percent(-1L, 4L));
        assertEquals(-25L, PercentUtil.percent(1L, -4L));
        assertEquals(25L, PercentUtil.percent(-1L, -4L));
        assertEquals(0L, PercentUtil.percent(0L, -5L));
        assertEquals(100L, PercentUtil.percent(2L, 2L));
        assertEquals(2500L, PercentUtil.basisPoints(1L, 4L));
        assertEquals(1L, PercentUtil.basisPoints(1L, 10000L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void percent_rejectsNonExact() {
        PercentUtil.percent(1L, 3L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void percent_rejectsZeroDenominator() {
        PercentUtil.percent(1L, 0L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void basisPoints_rejectsOverflow() {
        PercentUtil.basisPoints(Long.MAX_VALUE, 1L);
    }

    @Test
    public void of_requiresAnExactPercent() {
        assertEquals(50L, PercentUtil.of(25L, 200L));
        assertEquals(5L, PercentUtil.of(100L, 5L));
        assertEquals(0L, PercentUtil.of(0L, 5L));
        assertEquals(-2L, PercentUtil.of(-25L, 8L));
        assertEquals(-2L, PercentUtil.of(25L, -8L));
        assertEquals(25L, PercentUtil.percent(1L, 4L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void of_rejectsNonExact() {
        PercentUtil.of(1L, 3L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void of_rejectsOverflow() {
        PercentUtil.of(200L, Long.MAX_VALUE);
    }
}
