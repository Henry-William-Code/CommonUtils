package com.henry.common.utils.bit;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class BitUtilTest {

    @Test
    public void testBit_readsTheRequestedBit() {
        assertFalse(BitUtil.testBit(0L, 0));
        assertTrue(BitUtil.testBit(1L, 0));
        assertFalse(BitUtil.testBit(1L, 1));
        assertTrue(BitUtil.testBit(Long.MIN_VALUE, 63));
        assertFalse(BitUtil.testBit(Long.MAX_VALUE, 63));
        assertTrue(BitUtil.testBit(0x80L, 7));
    }

    @Test
    public void setBit_setsOnlyThatBit() {
        assertEquals(1L, BitUtil.setBit(0L, 0));
        assertEquals(1L, BitUtil.setBit(1L, 0));
        assertEquals(3L, BitUtil.setBit(1L, 1));
        assertEquals(Long.MIN_VALUE, BitUtil.setBit(0L, 63));
        assertTrue(BitUtil.testBit(BitUtil.setBit(0L, 5), 5));
        assertFalse(BitUtil.testBit(BitUtil.setBit(0L, 5), 4));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBit_rejectsNegativeIndex() {
        BitUtil.testBit(1L, -1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void setBit_rejectsIndexPast63() {
        BitUtil.setBit(1L, 64);
    }
}
