package com.henry.common.utils.stats;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class StatsUtilTest {

    @Test
    public void median_usesTheLowerMiddleAndKeepsInput() {
        int[] data = new int[] {4, 1, 3, 2};
        assertEquals(2, StatsUtil.median(data));
        assertEquals(4, data[0]);
        assertEquals(2, StatsUtil.median(new int[] {3, 1, 2}));
        assertEquals(7, StatsUtil.median(new int[] {7}));
        assertEquals(Integer.MIN_VALUE, StatsUtil.median(new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE}));
        assertEquals(2, StatsUtil.mode(new int[] {1, 2, 2}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void median_rejectsNull() {
        StatsUtil.median(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void median_rejectsEmpty() {
        StatsUtil.median(new int[0]);
    }

    @Test
    public void mode_prefersTheSmallerValueOnATie() {
        int[] data = new int[] {2, 1, 2, 1};
        assertEquals(1, StatsUtil.mode(data));
        assertEquals(2, data[0]);
        assertEquals(2, StatsUtil.mode(new int[] {1, 2, 2, 3}));
        assertEquals(5, StatsUtil.mode(new int[] {5}));
        assertEquals(2, StatsUtil.median(new int[] {3, 1, 2}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void mode_rejectsEmpty() {
        StatsUtil.mode(new int[0]);
    }

    @Test
    public void mean_floorsTowardNegativeInfinity() {
        int[] data = new int[] {1, 2, 3};
        assertEquals(2, StatsUtil.mean(data));
        assertEquals(1, data[0]);
        assertEquals(1, StatsUtil.mean(new int[] {1, 2}));
        assertEquals(-3, StatsUtil.mean(new int[] {-3, -2}));
        assertEquals(7, StatsUtil.mean(new int[] {7}));
        assertEquals(Integer.MIN_VALUE, StatsUtil.mean(new int[] {Integer.MIN_VALUE, Integer.MIN_VALUE}));
        assertEquals(2, StatsUtil.median(new int[] {3, 1, 2}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void mean_rejectsEmpty() {
        StatsUtil.mean(new int[0]);
    }

    @Test
    public void span_returnsMaxMinusMin() {
        int[] data = new int[] {3, 1, 2};
        assertEquals(2L, StatsUtil.span(data));
        assertEquals(3, data[0]);
        assertEquals(0L, StatsUtil.span(new int[] {7}));
        assertEquals(4294967295L, StatsUtil.span(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE}));
        assertEquals(2, StatsUtil.mean(new int[] {1, 2, 3}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void span_rejectsEmpty() {
        StatsUtil.span(new int[0]);
    }
}
