package com.henry.common.utils.zigzag;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ZigZagUtilTest {

    @Test
    public void encode_mapsSignedValuesToZigZag() {
        assertEquals(0L, ZigZagUtil.encode(0L));
        assertEquals(1L, ZigZagUtil.encode(-1L));
        assertEquals(2L, ZigZagUtil.encode(1L));
        assertEquals(3L, ZigZagUtil.encode(-2L));
        assertEquals(4L, ZigZagUtil.encode(2L));
        assertEquals(-1L, ZigZagUtil.encode(Long.MIN_VALUE));
        assertEquals(-2L, ZigZagUtil.encode(Long.MAX_VALUE));
        assertEquals(-1L, ZigZagUtil.decode(1L));
    }

    @Test
    public void decode_restoresTheOriginalValue() {
        assertEquals(0L, ZigZagUtil.decode(0L));
        assertEquals(-1L, ZigZagUtil.decode(1L));
        assertEquals(1L, ZigZagUtil.decode(2L));
        assertEquals(Long.MIN_VALUE, ZigZagUtil.decode(ZigZagUtil.encode(Long.MIN_VALUE)));
        assertEquals(Long.MAX_VALUE, ZigZagUtil.decode(ZigZagUtil.encode(Long.MAX_VALUE)));
        assertEquals(-2L, ZigZagUtil.decode(ZigZagUtil.encode(-2L)));
        assertEquals(1L, ZigZagUtil.encode(-1L));
    }
}
