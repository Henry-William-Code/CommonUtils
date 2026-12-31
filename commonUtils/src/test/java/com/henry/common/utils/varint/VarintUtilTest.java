package com.henry.common.utils.varint;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

public class VarintUtilTest {

    @Test
    public void encodeUnsigned_writesLeb128() {
        assertArrayEquals(new byte[] {0}, VarintUtil.encodeUnsigned(0L));
        assertArrayEquals(new byte[] {127}, VarintUtil.encodeUnsigned(127L));
        assertArrayEquals(new byte[] {(byte) 0x80, 1}, VarintUtil.encodeUnsigned(128L));
        assertArrayEquals(new byte[] {(byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF,
                (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, 0x7F},
                VarintUtil.encodeUnsigned(Long.MAX_VALUE));
        assertEquals(0L, VarintUtil.decodeUnsigned(VarintUtil.encodeUnsigned(0L), 0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void encodeUnsigned_rejectsNegative() {
        VarintUtil.encodeUnsigned(-1L);
    }

    @Test
    public void decodeUnsigned_readsFromOffset() {
        byte[] data = new byte[] {9, (byte) 0x80, 1, 7};
        assertEquals(128L, VarintUtil.decodeUnsigned(data, 1));
        assertEquals(Long.MAX_VALUE, VarintUtil.decodeUnsigned(VarintUtil.encodeUnsigned(Long.MAX_VALUE), 0));
        assertEquals(9, data[0]);
        assertArrayEquals(new byte[] {127}, VarintUtil.encodeUnsigned(127L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void decodeUnsigned_rejectsTruncated() {
        VarintUtil.decodeUnsigned(new byte[] {(byte) 0x80}, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void decodeUnsigned_rejectsTooLong() {
        VarintUtil.decodeUnsigned(new byte[] {
                (byte) 0x80, (byte) 0x80, (byte) 0x80, (byte) 0x80, (byte) 0x80,
                (byte) 0x80, (byte) 0x80, (byte) 0x80, (byte) 0x80, 1
        }, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void decodeUnsigned_rejectsBadOffset() {
        VarintUtil.decodeUnsigned(new byte[] {1}, 1);
    }

    @Test
    public void encodedUnsignedLength_countsLeb128Bytes() {
        assertEquals(1, VarintUtil.encodedUnsignedLength(0L));
        assertEquals(1, VarintUtil.encodedUnsignedLength(127L));
        assertEquals(2, VarintUtil.encodedUnsignedLength(128L));
        assertEquals(9, VarintUtil.encodedUnsignedLength(Long.MAX_VALUE));
        assertEquals(2, VarintUtil.encodeUnsigned(128L).length);
    }

    @Test(expected = IllegalArgumentException.class)
    public void encodedUnsignedLength_rejectsNegative() {
        VarintUtil.encodedUnsignedLength(-1L);
    }
}
