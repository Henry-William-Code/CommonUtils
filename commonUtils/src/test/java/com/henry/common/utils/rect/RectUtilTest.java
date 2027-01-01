package com.henry.common.utils.rect;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class RectUtilTest {

    @Test
    public void contains_isHalfOpenOnBothAxes() {
        assertTrue(RectUtil.contains(0L, 0L, 0L, 0L, 2L, 3L));
        assertTrue(RectUtil.contains(1L, 2L, 0L, 0L, 2L, 3L));
        assertFalse(RectUtil.contains(2L, 1L, 0L, 0L, 2L, 3L));
        assertFalse(RectUtil.contains(1L, 3L, 0L, 0L, 2L, 3L));
        assertFalse(RectUtil.contains(0L, 0L, 1L, 1L, 1L, 2L));
        assertFalse(RectUtil.contains(0L, 0L, 0L, 0L, 0L, 1L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void contains_rejectsReversedWidth() {
        RectUtil.contains(0L, 0L, 2L, 0L, 1L, 1L);
    }

    @Test
    public void intersects_ignoresASharedEdge() {
        assertFalse(RectUtil.intersects(0L, 0L, 2L, 2L, 2L, 0L, 4L, 2L));
        assertTrue(RectUtil.intersects(0L, 0L, 3L, 2L, 2L, 1L, 4L, 3L));
        assertFalse(RectUtil.intersects(0L, 0L, 2L, 0L, 0L, 0L, 2L, 2L));
        assertFalse(RectUtil.intersects(0L, 0L, 2L, 2L, 1L, 2L, 3L, 4L));
        assertTrue(RectUtil.contains(1L, 1L, 0L, 0L, 2L, 2L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void intersects_rejectsReversedHeight() {
        RectUtil.intersects(0L, 2L, 1L, 1L, 0L, 0L, 1L, 1L);
    }

    @Test
    public void width_isTheHalfOpenSpan() {
        assertEquals(5L, RectUtil.width(0L, 5L));
        assertEquals(0L, RectUtil.width(5L, 5L));
        assertEquals(1L, RectUtil.width(Long.MAX_VALUE - 1L, Long.MAX_VALUE));
        assertTrue(RectUtil.contains(0L, 0L, 0L, 0L, 2L, 3L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void width_rejectsReversedEnds() {
        RectUtil.width(5L, 0L);
    }

    @Test(expected = ArithmeticException.class)
    public void width_rejectsOverflow() {
        RectUtil.width(Long.MIN_VALUE, Long.MAX_VALUE);
    }

    @Test
    public void height_isTheHalfOpenSpan() {
        assertEquals(3L, RectUtil.height(0L, 3L));
        assertEquals(0L, RectUtil.height(5L, 5L));
        assertEquals(1L, RectUtil.height(Long.MAX_VALUE - 1L, Long.MAX_VALUE));
        assertEquals(5L, RectUtil.width(0L, 5L));
        assertTrue(RectUtil.contains(0L, 0L, 0L, 0L, 2L, 3L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void height_rejectsReversedEnds() {
        RectUtil.height(3L, 0L);
    }

    @Test(expected = ArithmeticException.class)
    public void height_rejectsOverflow() {
        RectUtil.height(Long.MIN_VALUE, Long.MAX_VALUE);
    }

    @Test
    public void containsRect_requiresBothAxesToFit() {
        assertTrue(RectUtil.containsRect(0L, 0L, 10L, 10L, 2L, 2L, 5L, 5L));
        assertTrue(RectUtil.containsRect(0L, 0L, 10L, 10L, 0L, 0L, 10L, 10L));
        assertFalse(RectUtil.containsRect(0L, 0L, 10L, 10L, 2L, 2L, 11L, 5L));
        assertTrue(RectUtil.containsRect(0L, 0L, 10L, 10L, 0L, 0L, 0L, 0L));
        assertFalse(RectUtil.containsRect(0L, 0L, 10L, 10L, 10L, 10L, 10L, 10L));
        assertEquals(3L, RectUtil.height(0L, 3L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void containsRect_rejectsReversedInnerWidth() {
        RectUtil.containsRect(0L, 0L, 10L, 10L, 5L, 0L, 2L, 3L);
    }

    @Test
    public void area_multipliesWidthAndHeight() {
        assertEquals(6L, RectUtil.area(0L, 0L, 2L, 3L));
        assertEquals(0L, RectUtil.area(0L, 0L, 0L, 3L));
        assertEquals(1L, RectUtil.area(Long.MAX_VALUE - 1L, 0L, Long.MAX_VALUE, 1L));
        assertEquals(5L, RectUtil.width(0L, 5L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void area_rejectsReversedWidth() {
        RectUtil.area(2L, 0L, 1L, 3L);
    }

    @Test(expected = ArithmeticException.class)
    public void area_rejectsOverflow() {
        RectUtil.area(0L, 0L, Long.MAX_VALUE, 2L);
    }

    @Test
    public void perimeter_doublesWidthPlusHeight() {
        assertEquals(10L, RectUtil.perimeter(0L, 0L, 2L, 3L));
        assertEquals(0L, RectUtil.perimeter(0L, 0L, 0L, 0L));
        assertEquals(6L, RectUtil.perimeter(0L, 0L, 0L, 3L));
        assertEquals(6L, RectUtil.area(0L, 0L, 2L, 3L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void perimeter_rejectsReversedWidth() {
        RectUtil.perimeter(2L, 0L, 1L, 3L);
    }

    @Test(expected = ArithmeticException.class)
    public void perimeter_rejectsOverflow() {
        RectUtil.perimeter(0L, 0L, Long.MAX_VALUE, 1L);
    }
}
