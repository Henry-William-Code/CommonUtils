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

    @Test
    public void clearBit_clearsOnlyThatBit() {
        assertEquals(0L, BitUtil.clearBit(1L, 0));
        assertEquals(2L, BitUtil.clearBit(3L, 0));
        assertEquals(3L, BitUtil.clearBit(3L, 2));
        assertEquals(0L, BitUtil.clearBit(Long.MIN_VALUE, 63));
        assertFalse(BitUtil.testBit(BitUtil.clearBit(1L, 0), 0));
        assertTrue(BitUtil.testBit(1L, 0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void clearBit_rejectsNegativeIndex() {
        BitUtil.clearBit(1L, -1);
    }

    @Test
    public void toggleBit_flipsOnlyThatBit() {
        assertEquals(1L, BitUtil.toggleBit(0L, 0));
        assertEquals(0L, BitUtil.toggleBit(1L, 0));
        assertEquals(Long.MIN_VALUE, BitUtil.toggleBit(0L, 63));
        assertEquals(0L, BitUtil.toggleBit(Long.MIN_VALUE, 63));
        assertEquals(2L, BitUtil.toggleBit(3L, 0));
        assertTrue(BitUtil.testBit(1L, 0));
        assertEquals(0L, BitUtil.clearBit(1L, 0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void toggleBit_rejectsIndexPast63() {
        BitUtil.toggleBit(1L, 64);
    }

    @Test
    public void lowestSetBit_returnsTrailingZeroCount() {
        assertEquals(0, BitUtil.lowestSetBit(1L));
        assertEquals(3, BitUtil.lowestSetBit(8L));
        assertEquals(1, BitUtil.lowestSetBit(-2L));
        assertEquals(63, BitUtil.lowestSetBit(Long.MIN_VALUE));
        assertEquals(-1, BitUtil.lowestSetBit(0L));
        assertTrue(BitUtil.testBit(8L, 3));
    }

    @Test
    public void highestSetBit_returnsLeadingOne() {
        assertEquals(0, BitUtil.highestSetBit(1L));
        assertEquals(3, BitUtil.highestSetBit(8L));
        assertEquals(62, BitUtil.highestSetBit(Long.MAX_VALUE));
        assertEquals(63, BitUtil.highestSetBit(Long.MIN_VALUE));
        assertEquals(63, BitUtil.highestSetBit(-1L));
        assertEquals(-1, BitUtil.highestSetBit(0L));
        assertEquals(3, BitUtil.lowestSetBit(8L));
    }

    @Test
    public void rotateLeft_wrapsHighBitsAndMasksDistance() {
        assertEquals(2L, BitUtil.rotateLeft(1L, 1));
        assertEquals(Long.MIN_VALUE, BitUtil.rotateLeft(1L, 63));
        assertEquals(1L, BitUtil.rotateLeft(1L, 64));
        assertEquals(Long.MIN_VALUE, BitUtil.rotateLeft(1L, -1));
        assertEquals(0L, BitUtil.rotateLeft(0L, 5));
        assertEquals(1L, BitUtil.rotateLeft(Long.MIN_VALUE, 1));
        assertEquals(3, BitUtil.highestSetBit(8L));
    }

    @Test
    public void rotateRight_wrapsLowBitsAndMasksDistance() {
        assertEquals(Long.MIN_VALUE, BitUtil.rotateRight(1L, 1));
        assertEquals(1L << 62, BitUtil.rotateRight(Long.MIN_VALUE, 1));
        assertEquals(1L, BitUtil.rotateRight(1L, 64));
        assertEquals(1L, BitUtil.rotateRight(1L, 0));
        assertEquals(2L, BitUtil.rotateRight(1L, -1));
        assertEquals(2L, BitUtil.rotateLeft(1L, 1));
    }

    @Test
    public void bitCount_countsSetBits() {
        assertEquals(0, BitUtil.bitCount(0L));
        assertEquals(1, BitUtil.bitCount(1L));
        assertEquals(1, BitUtil.bitCount(Long.MIN_VALUE));
        assertEquals(64, BitUtil.bitCount(-1L));
        assertEquals(2, BitUtil.bitCount(3L));
        assertEquals(Long.MIN_VALUE, BitUtil.rotateRight(1L, 1));
    }

    @Test
    public void evenParity_isTrueForAnEvenBitCount() {
        assertTrue(BitUtil.evenParity(0L));
        assertFalse(BitUtil.evenParity(1L));
        assertTrue(BitUtil.evenParity(3L));
        assertTrue(BitUtil.evenParity(-1L));
        assertFalse(BitUtil.evenParity(Long.MIN_VALUE));
        assertEquals(2, BitUtil.bitCount(3L));
    }

    @Test
    public void leadingZeros_countsFromTheHighBit() {
        assertEquals(64, BitUtil.leadingZeros(0L));
        assertEquals(63, BitUtil.leadingZeros(1L));
        assertEquals(0, BitUtil.leadingZeros(-1L));
        assertEquals(0, BitUtil.leadingZeros(Long.MIN_VALUE));
        assertEquals(62, BitUtil.leadingZeros(2L));
        assertTrue(BitUtil.evenParity(0L));
    }

    @Test
    public void trailingZeros_countsFromTheLowBit() {
        assertEquals(64, BitUtil.trailingZeros(0L));
        assertEquals(0, BitUtil.trailingZeros(1L));
        assertEquals(1, BitUtil.trailingZeros(2L));
        assertEquals(0, BitUtil.trailingZeros(-1L));
        assertEquals(63, BitUtil.trailingZeros(Long.MIN_VALUE));
        assertEquals(64, BitUtil.leadingZeros(0L));
    }

    @Test
    public void oddParity_isTrueForAnOddBitCount() {
        assertFalse(BitUtil.oddParity(0L));
        assertTrue(BitUtil.oddParity(1L));
        assertFalse(BitUtil.oddParity(3L));
        assertFalse(BitUtil.oddParity(-1L));
        assertTrue(BitUtil.oddParity(Long.MIN_VALUE));
        assertEquals(63, BitUtil.trailingZeros(Long.MIN_VALUE));
    }

    @Test
    public void hammingDistance_countsDifferingBits() {
        assertEquals(0, BitUtil.hammingDistance(0L, 0L));
        assertEquals(1, BitUtil.hammingDistance(1L, 0L));
        assertEquals(2, BitUtil.hammingDistance(1L, 2L));
        assertEquals(64, BitUtil.hammingDistance(-1L, 0L));
        assertEquals(1, BitUtil.hammingDistance(Long.MIN_VALUE, 0L));
        assertTrue(BitUtil.oddParity(1L));
    }

    @Test
    public void signBit_readsTheHighestBit() {
        assertFalse(BitUtil.signBit(0L));
        assertFalse(BitUtil.signBit(Long.MAX_VALUE));
        assertTrue(BitUtil.signBit(-1L));
        assertTrue(BitUtil.signBit(Long.MIN_VALUE));
        assertEquals(64, BitUtil.hammingDistance(-1L, 0L));
    }
}
