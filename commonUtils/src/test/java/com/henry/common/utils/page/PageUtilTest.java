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

    @Test
    public void pageOf_usesTruncatedDivision() {
        assertEquals(0, PageUtil.pageOf(0, 10));
        assertEquals(0, PageUtil.pageOf(9, 10));
        assertEquals(1, PageUtil.pageOf(10, 10));
        assertEquals(Integer.MAX_VALUE, PageUtil.pageOf(Integer.MAX_VALUE, 1));
        assertEquals(20, PageUtil.offset(2, 10));
    }

    @Test(expected = IllegalArgumentException.class)
    public void pageOf_rejectsNegativeIndex() {
        PageUtil.pageOf(-1, 10);
    }

    @Test(expected = IllegalArgumentException.class)
    public void pageOf_rejectsZeroPageSize() {
        PageUtil.pageOf(0, 0);
    }

    @Test
    public void itemCount_returnsTheItemsOnThatPage() {
        assertEquals(0, PageUtil.itemCount(0, 0, 10));
        assertEquals(10, PageUtil.itemCount(25, 0, 10));
        assertEquals(10, PageUtil.itemCount(25, 1, 10));
        assertEquals(5, PageUtil.itemCount(25, 2, 10));
        assertEquals(0, PageUtil.itemCount(25, 3, 10));
        assertEquals(1, PageUtil.pageCount(10, 10));
    }

    @Test(expected = IllegalArgumentException.class)
    public void itemCount_rejectsNegativePage() {
        PageUtil.itemCount(10, -1, 5);
    }

    @Test
    public void lastPage_isTheFinalZeroBasedPage() {
        assertEquals(-1, PageUtil.lastPage(0, 10));
        assertEquals(0, PageUtil.lastPage(10, 10));
        assertEquals(1, PageUtil.lastPage(11, 10));
        assertEquals(2, PageUtil.lastPage(25, 10));
        assertEquals(Integer.MAX_VALUE - 1, PageUtil.lastPage(Integer.MAX_VALUE, 1));
        assertEquals(5, PageUtil.itemCount(25, 2, 10));
    }

    @Test(expected = IllegalArgumentException.class)
    public void lastPage_rejectsNegativeTotal() {
        PageUtil.lastPage(-1, 10);
    }

    @Test(expected = IllegalArgumentException.class)
    public void lastPage_rejectsZeroPageSize() {
        PageUtil.lastPage(10, 0);
    }
}
