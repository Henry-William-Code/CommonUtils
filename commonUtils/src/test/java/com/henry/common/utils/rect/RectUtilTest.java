package com.henry.common.utils.rect;

import org.junit.Test;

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
}
