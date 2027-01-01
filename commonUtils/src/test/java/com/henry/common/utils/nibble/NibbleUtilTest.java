package com.henry.common.utils.nibble;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class NibbleUtilTest {

    @Test
    public void high_returnsTheUpperFourBits() {
        assertEquals(0, NibbleUtil.high((byte) 0x0F));
        assertEquals(10, NibbleUtil.high((byte) 0xAB));
        assertEquals(15, NibbleUtil.high((byte) 0xFF));
        assertEquals(1, NibbleUtil.high((byte) 0x10));
        assertEquals(11, NibbleUtil.low((byte) 0xAB));
    }

    @Test
    public void low_returnsTheLowerFourBits() {
        assertEquals(15, NibbleUtil.low((byte) 0x0F));
        assertEquals(11, NibbleUtil.low((byte) 0xAB));
        assertEquals(15, NibbleUtil.low((byte) 0xFF));
        assertEquals(0, NibbleUtil.low((byte) 0x10));
        assertEquals(10, NibbleUtil.high((byte) 0xAB));
    }
}
