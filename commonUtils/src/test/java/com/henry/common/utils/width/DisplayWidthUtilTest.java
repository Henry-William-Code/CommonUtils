package com.henry.common.utils.width;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class DisplayWidthUtilTest {

    @Test
    public void width_countsWideAndCombiningCodePoints() {
        assertEquals(0, DisplayWidthUtil.width(null));
        assertEquals(0, DisplayWidthUtil.width(""));
        assertEquals(2, DisplayWidthUtil.width("ab"));
        assertEquals(2, DisplayWidthUtil.width("中"));
        assertEquals(3, DisplayWidthUtil.width("a中"));
        assertEquals(1, DisplayWidthUtil.width("e\u0301"));
        assertEquals(0, DisplayWidthUtil.width("\n"));
        assertEquals(1, DisplayWidthUtil.width("\uD800"));
        assertTrue(DisplayWidthUtil.isWide('中'));
        assertFalse(DisplayWidthUtil.isWide('a'));
        assertFalse(DisplayWidthUtil.isWide(0x0301));
        assertFalse(DisplayWidthUtil.isWide(-1));
    }
}
