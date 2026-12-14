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
}
