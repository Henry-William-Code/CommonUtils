package com.henry.common.utils.interval;

import com.henry.common.utils.calculate.MathematicsUtil;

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

    @Test
    public void clamp_staysInsideTheHalfOpenInterval() {
        assertEquals(5L, IntervalUtil.clamp(5L, 0L, 10L));
        assertEquals(0L, IntervalUtil.clamp(-1L, 0L, 10L));
        assertEquals(9L, IntervalUtil.clamp(10L, 0L, 10L));
        assertEquals(0L, IntervalUtil.clamp(0L, 0L, 1L));
        assertTrue(IntervalUtil.contains(5L, 0L, 10L));
        assertEquals(5L, MathematicsUtil.clamp(5L, 0L, 10L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void clamp_rejectsEmptyInterval() {
        IntervalUtil.clamp(0L, 1L, 1L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void clamp_rejectsReversedEnds() {
        IntervalUtil.clamp(0L, 2L, 1L);
    }

    @Test
    public void intersectionLength_isZeroWhenIntervalsOnlyTouch() {
        assertEquals(2L, IntervalUtil.intersectionLength(0L, 5L, 3L, 8L));
        assertEquals(0L, IntervalUtil.intersectionLength(0L, 2L, 2L, 4L));
        assertEquals(0L, IntervalUtil.intersectionLength(1L, 1L, 0L, 4L));
        assertEquals(1L, IntervalUtil.intersectionLength(Long.MIN_VALUE, Long.MAX_VALUE, 0L, 1L));
        assertTrue(IntervalUtil.overlaps(0L, 5L, 3L, 8L));
        assertEquals(9L, IntervalUtil.clamp(10L, 0L, 10L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void intersectionLength_rejectsReversedEnds() {
        IntervalUtil.intersectionLength(2L, 1L, 0L, 2L);
    }

    @Test(expected = ArithmeticException.class)
    public void intersectionLength_rejectsOverflow() {
        IntervalUtil.intersectionLength(Long.MIN_VALUE, Long.MAX_VALUE, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    @Test
    public void containsInterval_requiresTheInnerRangeToFit() {
        assertTrue(IntervalUtil.containsInterval(0L, 10L, 2L, 5L));
        assertTrue(IntervalUtil.containsInterval(0L, 10L, 0L, 10L));
        assertFalse(IntervalUtil.containsInterval(0L, 10L, 2L, 11L));
        assertTrue(IntervalUtil.containsInterval(0L, 10L, 0L, 0L));
        assertFalse(IntervalUtil.containsInterval(0L, 10L, 10L, 10L));
        assertTrue(IntervalUtil.contains(2L, 0L, 10L));
        assertEquals(2L, IntervalUtil.intersectionLength(0L, 5L, 3L, 8L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void containsInterval_rejectsReversedEnds() {
        IntervalUtil.containsInterval(0L, 10L, 5L, 2L);
    }

    @Test
    public void unionLength_addsDisjointAndSubtractsOverlap() {
        assertEquals(8L, IntervalUtil.unionLength(0L, 5L, 3L, 8L));
        assertEquals(4L, IntervalUtil.unionLength(0L, 2L, 2L, 4L));
        assertEquals(4L, IntervalUtil.unionLength(0L, 2L, 5L, 7L));
        assertEquals(2L, IntervalUtil.unionLength(0L, 2L, 0L, 2L));
        assertTrue(IntervalUtil.containsInterval(0L, 10L, 2L, 5L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void unionLength_rejectsReversedEnds() {
        IntervalUtil.unionLength(2L, 1L, 0L, 2L);
    }

    @Test(expected = ArithmeticException.class)
    public void unionLength_rejectsOverflow() {
        IntervalUtil.unionLength(0L, Long.MAX_VALUE, Long.MIN_VALUE, 0L);
    }

    @Test
    public void gapLength_measuresTheSpaceBetweenIntervals() {
        assertEquals(3L, IntervalUtil.gapLength(0L, 2L, 5L, 7L));
        assertEquals(3L, IntervalUtil.gapLength(5L, 7L, 0L, 2L));
        assertEquals(0L, IntervalUtil.gapLength(0L, 2L, 2L, 4L));
        assertEquals(0L, IntervalUtil.gapLength(0L, 5L, 3L, 8L));
        assertEquals(8L, IntervalUtil.unionLength(0L, 5L, 3L, 8L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void gapLength_rejectsReversedEnds() {
        IntervalUtil.gapLength(2L, 1L, 0L, 2L);
    }

    @Test(expected = ArithmeticException.class)
    public void gapLength_rejectsOverflow() {
        IntervalUtil.gapLength(Long.MIN_VALUE, Long.MIN_VALUE + 1L, Long.MAX_VALUE - 1L, Long.MAX_VALUE);
    }
}
