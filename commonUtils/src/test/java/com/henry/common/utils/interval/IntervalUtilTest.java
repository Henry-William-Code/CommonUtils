package com.henry.common.utils.interval;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class IntervalUtilTest {

    @Test
    public void contains_isHalfOpen() {
        assertTrue(IntervalUtil.contains(0L, 0L, 10L));
        assertTrue(IntervalUtil.contains(9L, 0L, 10L));
        assertFalse(IntervalUtil.contains(10L, 0L, 10L));
        assertFalse(IntervalUtil.contains(-1L, 0L, 10L));
        assertFalse(IntervalUtil.contains(0L, 0L, 0L));
        assertTrue(IntervalUtil.contains(Long.MIN_VALUE, Long.MIN_VALUE, Long.MAX_VALUE));
        assertEquals(10L, IntervalUtil.length(0L, 10L));
        assertEquals(0L, IntervalUtil.length(5L, 5L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void contains_rejectsReversedEnds() {
        IntervalUtil.contains(1L, 10L, 0L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void length_rejectsReversedEnds() {
        IntervalUtil.length(10L, 0L);
    }

    @Test(expected = ArithmeticException.class)
    public void length_rejectsOverflow() {
        IntervalUtil.length(Long.MIN_VALUE, Long.MAX_VALUE);
    }

    @Test
    public void overlaps_ignoresASharedEndpoint() {
        assertFalse(IntervalUtil.overlaps(0L, 2L, 2L, 4L));
        assertTrue(IntervalUtil.overlaps(0L, 3L, 2L, 4L));
        assertTrue(IntervalUtil.overlaps(0L, 5L, 1L, 2L));
        assertFalse(IntervalUtil.overlaps(2L, 2L, 0L, 4L));
        assertFalse(IntervalUtil.overlaps(-5L, -1L, -1L, 3L));
        assertTrue(IntervalUtil.overlaps(-5L, 0L, -1L, 3L));
        assertFalse(IntervalUtil.contains(2L, 0L, 2L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void overlaps_rejectsReversedEnds() {
        IntervalUtil.overlaps(3L, 1L, 0L, 2L);
    }
}
