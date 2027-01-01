package com.henry.common.utils.align;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class AlignUtilTest {

    @Test
    public void alignDown_movesTowardNegativeInfinity() {
        assertEquals(0L, AlignUtil.alignDown(0L, 8L));
        assertEquals(8L, AlignUtil.alignDown(9L, 8L));
        assertEquals(8L, AlignUtil.alignDown(8L, 8L));
        assertEquals(-8L, AlignUtil.alignDown(-1L, 8L));
        assertEquals(Long.MIN_VALUE, AlignUtil.alignDown(Long.MIN_VALUE, 8L));
        assertEquals(0L, AlignUtil.alignUp(0L, 8L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void alignDown_rejectsNonPowerOfTwo() {
        AlignUtil.alignDown(8L, 6L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void alignDown_rejectsZero() {
        AlignUtil.alignDown(1L, 0L);
    }

    @Test
    public void alignUp_movesTowardPositiveInfinity() {
        assertEquals(0L, AlignUtil.alignUp(0L, 8L));
        assertEquals(8L, AlignUtil.alignUp(1L, 8L));
        assertEquals(8L, AlignUtil.alignUp(8L, 8L));
        assertEquals(0L, AlignUtil.alignUp(-1L, 8L));
        assertEquals(-8L, AlignUtil.alignUp(-8L, 8L));
        assertEquals(Long.MAX_VALUE, AlignUtil.alignUp(Long.MAX_VALUE, 1L));
        assertEquals(8L, AlignUtil.alignDown(9L, 8L));
    }

    @Test(expected = ArithmeticException.class)
    public void alignUp_rejectsOverflow() {
        AlignUtil.alignUp(Long.MAX_VALUE, 2L);
    }

    @Test
    public void isAligned_checksTheAlignmentMask() {
        assertTrue(AlignUtil.isAligned(8L, 8L));
        assertTrue(AlignUtil.isAligned(-8L, 8L));
        assertTrue(AlignUtil.isAligned(0L, 8L));
        assertFalse(AlignUtil.isAligned(9L, 8L));
        assertEquals(8L, AlignUtil.alignDown(9L, 8L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void isAligned_rejectsNonPowerOfTwo() {
        AlignUtil.isAligned(8L, 3L);
    }

    @Test
    public void padding_returnsTheBytesStillNeeded() {
        assertEquals(0L, AlignUtil.padding(8L, 8L));
        assertEquals(7L, AlignUtil.padding(9L, 8L));
        assertEquals(1L, AlignUtil.padding(-1L, 8L));
        assertEquals(0L, AlignUtil.padding(0L, 8L));
        assertEquals(16L, AlignUtil.alignUp(9L, 8L));
        assertTrue(AlignUtil.isAligned(8L, 8L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void padding_rejectsNonPowerOfTwo() {
        AlignUtil.padding(8L, 3L);
    }

    @Test(expected = ArithmeticException.class)
    public void padding_rejectsOverflow() {
        AlignUtil.padding(Long.MAX_VALUE, 2L);
    }
}
