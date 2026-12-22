package com.henry.common.utils.grid;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class GridUtilTest {

    @Test
    public void column_wrapsWithinTheWidth() {
        assertEquals(0, GridUtil.column(0, 3));
        assertEquals(2, GridUtil.column(2, 3));
        assertEquals(0, GridUtil.column(3, 3));
        assertEquals(1, GridUtil.column(4, 3));
        assertEquals(0, GridUtil.column(Integer.MAX_VALUE, 1));
        assertEquals(0, GridUtil.row(0, 3));
    }

    @Test(expected = IllegalArgumentException.class)
    public void column_rejectsNegativeIndex() {
        GridUtil.column(-1, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void column_rejectsZeroWidth() {
        GridUtil.column(0, 0);
    }

    @Test
    public void row_countsCompletedRows() {
        assertEquals(0, GridUtil.row(2, 3));
        assertEquals(1, GridUtil.row(3, 3));
        assertEquals(1, GridUtil.row(4, 3));
        assertEquals(Integer.MAX_VALUE, GridUtil.row(Integer.MAX_VALUE, 1));
        assertEquals(1, GridUtil.column(4, 3));
    }

    @Test(expected = IllegalArgumentException.class)
    public void row_rejectsNegativeWidth() {
        GridUtil.row(1, -1);
    }
}
