package com.henry.common.utils.point;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PointUtilTest {

    @Test
    public void manhattan_addsAxisDistances() {
        assertEquals(0L, PointUtil.manhattan(1L, 2L, 1L, 2L));
        assertEquals(7L, PointUtil.manhattan(0L, 0L, 3L, 4L));
        assertEquals(7L, PointUtil.manhattan(3L, 4L, 0L, 0L));
        assertEquals(Long.MAX_VALUE, PointUtil.manhattan(0L, 0L, Long.MAX_VALUE, 0L));
        assertEquals(4L, PointUtil.chebyshev(0L, 0L, 3L, 4L));
    }

    @Test(expected = ArithmeticException.class)
    public void manhattan_rejectsOverflow() {
        PointUtil.manhattan(Long.MIN_VALUE, Long.MIN_VALUE, Long.MAX_VALUE, Long.MAX_VALUE);
    }

    @Test
    public void chebyshev_usesTheLargerAxis() {
        assertEquals(0L, PointUtil.chebyshev(5L, 5L, 5L, 5L));
        assertEquals(4L, PointUtil.chebyshev(0L, 0L, 3L, 4L));
        assertEquals(4L, PointUtil.chebyshev(0L, 0L, -3L, 4L));
        assertEquals(Long.MAX_VALUE, PointUtil.chebyshev(0L, 0L, Long.MAX_VALUE, 1L));
        assertEquals(7L, PointUtil.manhattan(0L, 0L, 3L, 4L));
    }

    @Test(expected = ArithmeticException.class)
    public void chebyshev_rejectsMinAndMax() {
        PointUtil.chebyshev(Long.MIN_VALUE, 0L, Long.MAX_VALUE, 0L);
    }
}
