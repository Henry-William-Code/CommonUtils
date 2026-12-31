package com.henry.common.utils.fraction;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class FractionUtilTest {

    @Test
    public void reduce_movesSignToNumerator() {
        assertArrayEquals(new long[] {1L, 2L}, FractionUtil.reduce(2L, 4L));
        assertArrayEquals(new long[] {-1L, 2L}, FractionUtil.reduce(-2L, 4L));
        assertArrayEquals(new long[] {-1L, 2L}, FractionUtil.reduce(2L, -4L));
        assertArrayEquals(new long[] {1L, 2L}, FractionUtil.reduce(-2L, -4L));
        assertArrayEquals(new long[] {0L, 1L}, FractionUtil.reduce(0L, -5L));
        assertArrayEquals(new long[] {Long.MIN_VALUE / 2L, 1L}, FractionUtil.reduce(Long.MIN_VALUE, 2L));
        long[] once = FractionUtil.reduce(2L, 4L);
        once[0] = 9L;
        assertArrayEquals(new long[] {1L, 2L}, FractionUtil.reduce(2L, 4L));
        assertEquals(0, FractionUtil.compare(1L, 2L, 2L, 4L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void reduce_rejectsZeroDenominator() {
        FractionUtil.reduce(1L, 0L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void reduce_rejectsMinValueOverNegativeOne() {
        FractionUtil.reduce(Long.MIN_VALUE, -1L);
    }

    @Test
    public void compare_usesCrossMultiply() {
        assertEquals(0, FractionUtil.compare(-1L, 2L, 1L, -2L));
        assertEquals(-1, FractionUtil.compare(1L, 3L, 1L, 2L));
        assertEquals(1, FractionUtil.compare(Long.MAX_VALUE, 1L, Long.MAX_VALUE, 2L));
        assertEquals(1, FractionUtil.compare(Long.MIN_VALUE, -1L, -1L, 1L));
        assertArrayEquals(new long[] {1L, 2L}, FractionUtil.reduce(1L, 2L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void compare_rejectsZeroDenominator() {
        FractionUtil.compare(1L, 0L, 1L, 1L);
    }

    @Test
    public void isInteger_acceptsExactQuotientsIncludingMinValue() {
        assertTrue(FractionUtil.isInteger(4L, 2L));
        assertTrue(FractionUtil.isInteger(-4L, 2L));
        assertTrue(FractionUtil.isInteger(0L, -5L));
        assertTrue(FractionUtil.isInteger(Long.MIN_VALUE, -1L));
        assertFalse(FractionUtil.isInteger(2L, 4L));
        assertArrayEquals(new long[] {1L, 2L}, FractionUtil.reduce(2L, 4L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void isInteger_rejectsZeroDenominator() {
        FractionUtil.isInteger(1L, 0L);
    }

    @Test
    public void add_reducesTheSum() {
        assertArrayEquals(new long[] {1L, 1L}, FractionUtil.add(1L, 2L, 1L, 2L));
        assertArrayEquals(new long[] {1L, 2L}, FractionUtil.add(1L, 3L, 1L, 6L));
        assertArrayEquals(new long[] {0L, 1L}, FractionUtil.add(-1L, 2L, 1L, 2L));
        assertArrayEquals(new long[] {-1L, 2L}, FractionUtil.add(1L, -2L, 0L, 3L));
        assertTrue(FractionUtil.isInteger(1L, 1L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void add_rejectsZeroDenominator() {
        FractionUtil.add(1L, 0L, 1L, 1L);
    }

    @Test
    public void subtract_reducesTheDifference() {
        assertArrayEquals(new long[] {0L, 1L}, FractionUtil.subtract(1L, 2L, 1L, 2L));
        assertArrayEquals(new long[] {1L, 6L}, FractionUtil.subtract(1L, 2L, 1L, 3L));
        assertArrayEquals(new long[] {-1L, 6L}, FractionUtil.subtract(1L, 3L, 1L, 2L));
        assertArrayEquals(new long[] {1L, 2L}, FractionUtil.subtract(1L, -2L, 1L, -1L));
        assertArrayEquals(new long[] {1L, 1L}, FractionUtil.add(1L, 2L, 1L, 2L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void subtract_rejectsZeroDenominator() {
        FractionUtil.subtract(1L, 1L, 1L, 0L);
    }

    @Test
    public void multiply_reducesTheProduct() {
        assertArrayEquals(new long[] {1L, 3L}, FractionUtil.multiply(1L, 2L, 2L, 3L));
        assertArrayEquals(new long[] {-1L, 4L}, FractionUtil.multiply(-1L, 2L, 1L, 2L));
        assertArrayEquals(new long[] {0L, 1L}, FractionUtil.multiply(0L, 5L, 3L, 7L));
        assertArrayEquals(new long[] {1L, 3L}, FractionUtil.multiply(1L, -2L, -2L, 3L));
        assertArrayEquals(new long[] {0L, 1L}, FractionUtil.subtract(1L, 2L, 1L, 2L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void multiply_rejectsZeroDenominator() {
        FractionUtil.multiply(1L, 0L, 1L, 1L);
    }

    @Test
    public void divide_reducesTheQuotient() {
        assertArrayEquals(new long[] {3L, 2L}, FractionUtil.divide(1L, 2L, 1L, 3L));
        assertArrayEquals(new long[] {-1L, 1L}, FractionUtil.divide(-1L, 2L, 1L, 2L));
        assertArrayEquals(new long[] {1L, 1L}, FractionUtil.divide(1L, 2L, 1L, 2L));
        assertArrayEquals(new long[] {1L, 3L}, FractionUtil.multiply(1L, 2L, 2L, 3L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void divide_rejectsZeroDivisor() {
        FractionUtil.divide(1L, 2L, 0L, 3L);
    }

    @Test
    public void negate_reducesTheOpposite() {
        assertArrayEquals(new long[] {-1L, 2L}, FractionUtil.negate(1L, 2L));
        assertArrayEquals(new long[] {-1L, 2L}, FractionUtil.negate(-2L, -4L));
        assertArrayEquals(new long[] {0L, 1L}, FractionUtil.negate(0L, -5L));
        assertArrayEquals(new long[] {3L, 2L}, FractionUtil.divide(1L, 2L, 1L, 3L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void negate_rejectsMinNumerator() {
        FractionUtil.negate(Long.MIN_VALUE, 1L);
    }
}
