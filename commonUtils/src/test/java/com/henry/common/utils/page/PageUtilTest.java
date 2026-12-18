package com.henry.common.utils.page;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PageUtilTest {

    @Test
    public void pageCount_roundsUpAndKeepsZeroEmpty() {
        assertEquals(0, PageUtil.pageCount(0, 10));
        assertEquals(1, PageUtil.pageCount(1, 10));
        assertEquals(1, PageUtil.pageCount(10, 10));
        assertEquals(2, PageUtil.pageCount(11, 10));
        assertEquals(Integer.MAX_VALUE, PageUtil.pageCount(Integer.MAX_VALUE, 1));
        assertEquals(0, PageUtil.offset(0, 10));
    }

    @Test(expected = IllegalArgumentException.class)
    public void pageCount_rejectsNegativeTotal() {
        PageUtil.pageCount(-1, 10);
    }

    @Test(expected = IllegalArgumentException.class)
    public void pageCount_rejectsZeroPageSize() {
        PageUtil.pageCount(1, 0);
    }

    @Test
    public void offset_isZeroBased() {
        assertEquals(0, PageUtil.offset(0, 10));
        assertEquals(20, PageUtil.offset(2, 10));
        assertEquals(1, PageUtil.pageCount(10, 10));
    }

    @Test(expected = IllegalArgumentException.class)
    public void offset_rejectsNegativePage() {
        PageUtil.offset(-1, 10);
    }

    @Test(expected = IllegalArgumentException.class)
    public void offset_rejectsOverflow() {
        PageUtil.offset(Integer.MAX_VALUE, 2);
    }
}
