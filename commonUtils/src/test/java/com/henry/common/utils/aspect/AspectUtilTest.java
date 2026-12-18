package com.henry.common.utils.aspect;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class AspectUtilTest {

    @Test
    public void contain_doesNotEnlargeAndFloorsTheOtherSide() {
        assertArrayEquals(new long[] {10L, 10L}, AspectUtil.contain(10L, 10L, 40L, 40L));
        assertArrayEquals(new long[] {40L, 20L}, AspectUtil.contain(100L, 50L, 40L, 40L));
        assertArrayEquals(new long[] {20L, 40L}, AspectUtil.contain(50L, 100L, 40L, 40L));
        long[] once = AspectUtil.contain(100L, 50L, 40L, 40L);
        once[0] = 1L;
        assertArrayEquals(new long[] {40L, 20L}, AspectUtil.contain(100L, 50L, 40L, 40L));
        assertTrue(AspectUtil.fits(10L, 10L, 40L, 40L));
        assertFalse(AspectUtil.fits(100L, 50L, 40L, 40L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void contain_rejectsTruncationToZero() {
        AspectUtil.contain(3L, 1L, 1L, 100L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void fits_rejectsNonPositive() {
        AspectUtil.fits(0L, 1L, 1L, 1L);
    }
}
