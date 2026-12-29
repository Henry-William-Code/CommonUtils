package com.henry.common.utils.gray;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class GrayCodeUtilTest {

    @Test
    public void toGray_flipsAdjacentBits() {
        assertEquals(0L, GrayCodeUtil.toGray(0L));
        assertEquals(1L, GrayCodeUtil.toGray(1L));
        assertEquals(3L, GrayCodeUtil.toGray(2L));
        assertEquals(2L, GrayCodeUtil.toGray(3L));
        assertEquals(Long.MIN_VALUE ^ (Long.MIN_VALUE >>> 1), GrayCodeUtil.toGray(Long.MIN_VALUE));
        assertEquals(2L, GrayCodeUtil.fromGray(3L));
    }

    @Test
    public void fromGray_restoresTheOriginalValue() {
        assertEquals(0L, GrayCodeUtil.fromGray(0L));
        assertEquals(2L, GrayCodeUtil.fromGray(3L));
        assertEquals(3L, GrayCodeUtil.fromGray(2L));
        assertEquals(-1L, GrayCodeUtil.fromGray(GrayCodeUtil.toGray(-1L)));
        assertEquals(Long.MIN_VALUE, GrayCodeUtil.fromGray(GrayCodeUtil.toGray(Long.MIN_VALUE)));
        assertEquals(Long.MAX_VALUE, GrayCodeUtil.fromGray(GrayCodeUtil.toGray(Long.MAX_VALUE)));
        assertEquals(3L, GrayCodeUtil.toGray(2L));
    }
}
