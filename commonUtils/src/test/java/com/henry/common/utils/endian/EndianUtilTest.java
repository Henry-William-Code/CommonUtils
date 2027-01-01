package com.henry.common.utils.endian;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

public class EndianUtilTest {

    @Test
    public void getInt_readsBigEndian() {
        assertEquals(1, EndianUtil.getInt(new byte[] {0, 0, 0, 1}, 0));
        assertEquals(0xFF000000, EndianUtil.getInt(new byte[] {(byte) 0xff, 0, 0, 0}, 0));
        assertEquals(0x01020304, EndianUtil.getInt(new byte[] {0, 1, 2, 3, 4}, 1));
        byte[] data = new byte[] {9, 1, 2, 3, 4};
        assertEquals(0x01020304, EndianUtil.getInt(data, 1));
        assertEquals(9, data[0]);
    }

    @Test(expected = IllegalArgumentException.class)
    public void getInt_rejectsNull() {
        EndianUtil.getInt(null, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void getInt_rejectsShortTail() {
        EndianUtil.getInt(new byte[] {1, 2, 3}, 0);
    }

    @Test
    public void putInt_writesBigEndian() {
        byte[] data = new byte[] {9, 0, 0, 0, 0, 8};
        EndianUtil.putInt(data, 1, 0x01020304);
        assertArrayEquals(new byte[] {9, 1, 2, 3, 4, 8}, data);
        EndianUtil.putInt(data, 1, Integer.MIN_VALUE);
        assertArrayEquals(new byte[] {9, (byte) 0x80, 0, 0, 0, 8}, data);
        assertEquals(Integer.MIN_VALUE, EndianUtil.getInt(data, 1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void putInt_rejectsNegativeOffset() {
        EndianUtil.putInt(new byte[4], -1, 1);
    }

    @Test
    public void getShort_readsBigEndian() {
        assertEquals(1, EndianUtil.getShort(new byte[] {0, 1}, 0));
        assertEquals(-1, EndianUtil.getShort(new byte[] {(byte) 0xff, (byte) 0xff}, 0));
        assertEquals(0x0102, EndianUtil.getShort(new byte[] {9, 1, 2}, 1));
        byte[] data = new byte[] {9, 1, 2};
        assertEquals(0x0102, EndianUtil.getShort(data, 1));
        assertEquals(9, data[0]);
        assertEquals(1, EndianUtil.getInt(new byte[] {0, 0, 0, 1}, 0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void getShort_rejectsShortTail() {
        EndianUtil.getShort(new byte[] {1}, 0);
    }

    @Test
    public void putShort_writesBigEndian() {
        byte[] data = new byte[] {9, 0, 0, 8};
        EndianUtil.putShort(data, 1, (short) 0x0102);
        assertArrayEquals(new byte[] {9, 1, 2, 8}, data);
        EndianUtil.putShort(data, 1, (short) -1);
        assertArrayEquals(new byte[] {9, (byte) 0xff, (byte) 0xff, 8}, data);
        assertEquals(-1, EndianUtil.getShort(data, 1));
        EndianUtil.putShort(data, 1, Short.MIN_VALUE);
        assertEquals(Short.MIN_VALUE, EndianUtil.getShort(data, 1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void putShort_rejectsShortTail() {
        EndianUtil.putShort(new byte[] {1}, 0, (short) 1);
    }

    @Test
    public void getLong_readsBigEndian() {
        assertEquals(1L, EndianUtil.getLong(new byte[] {0, 0, 0, 0, 0, 0, 0, 1}, 0));
        assertEquals(Long.MIN_VALUE, EndianUtil.getLong(new byte[] {
                (byte) 0x80, 0, 0, 0, 0, 0, 0, 0}, 0));
        byte[] data = new byte[] {9, 0, 0, 0, 0, 0, 0, 0, 1};
        assertEquals(1L, EndianUtil.getLong(data, 1));
        assertEquals(9, data[0]);
        assertEquals(1, EndianUtil.getInt(new byte[] {0, 0, 0, 1}, 0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void getLong_rejectsShortTail() {
        EndianUtil.getLong(new byte[] {1, 2, 3, 4, 5, 6, 7}, 0);
    }

    @Test
    public void putLong_writesBigEndian() {
        byte[] data = new byte[] {9, 0, 0, 0, 0, 0, 0, 0, 0, 8};
        EndianUtil.putLong(data, 1, 1L);
        assertArrayEquals(new byte[] {9, 0, 0, 0, 0, 0, 0, 0, 1, 8}, data);
        EndianUtil.putLong(data, 1, Long.MIN_VALUE);
        assertEquals(Long.MIN_VALUE, EndianUtil.getLong(data, 1));
        assertEquals(9, data[0]);
        assertEquals(8, data[9]);
    }

    @Test(expected = IllegalArgumentException.class)
    public void putLong_rejectsShortTail() {
        EndianUtil.putLong(new byte[] {1, 2, 3, 4, 5, 6, 7}, 0, 1L);
    }

    @Test
    public void getUnsignedShort_readsTheUnsignedValue() {
        assertEquals(1, EndianUtil.getUnsignedShort(new byte[] {0, 1}, 0));
        assertEquals(65535, EndianUtil.getUnsignedShort(new byte[] {(byte) 0xff, (byte) 0xff}, 0));
        assertEquals(-1, EndianUtil.getShort(new byte[] {(byte) 0xff, (byte) 0xff}, 0));
        byte[] data = new byte[] {9, 1, 2};
        assertEquals(258, EndianUtil.getUnsignedShort(data, 1));
        assertEquals(9, data[0]);
    }

    @Test(expected = IllegalArgumentException.class)
    public void getUnsignedShort_rejectsShortTail() {
        EndianUtil.getUnsignedShort(new byte[] {1}, 0);
    }

    @Test
    public void putUnsignedShort_writesBigEndian() {
        byte[] data = new byte[] {9, 0, 0, 8};
        EndianUtil.putUnsignedShort(data, 1, 1);
        assertEquals(0, data[1]);
        assertEquals(1, data[2]);
        EndianUtil.putUnsignedShort(data, 1, 65535);
        assertEquals(0xff, data[1] & 0xff);
        assertEquals(0xff, data[2] & 0xff);
        assertEquals(9, data[0]);
        assertEquals(8, data[3]);
        assertEquals(65535, EndianUtil.getUnsignedShort(data, 1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void putUnsignedShort_rejectsOutOfRange() {
        EndianUtil.putUnsignedShort(new byte[2], 0, 65536);
    }

    @Test
    public void getUnsignedInt_readsTheUnsignedBigEndianValue() {
        assertEquals(1L, EndianUtil.getUnsignedInt(new byte[] {0, 0, 0, 1}, 0));
        assertEquals(4294967295L, EndianUtil.getUnsignedInt(
                new byte[] {(byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xff}, 0));
        assertEquals(0x01020304L, EndianUtil.getUnsignedInt(new byte[] {9, 1, 2, 3, 4}, 1));
        byte[] data = new byte[] {9, 1, 2, 3, 4};
        assertEquals(0x01020304L, EndianUtil.getUnsignedInt(data, 1));
        assertEquals(9, data[0]);
        assertEquals(-1, EndianUtil.getInt(
                new byte[] {(byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xff}, 0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void getUnsignedInt_rejectsNull() {
        EndianUtil.getUnsignedInt(null, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void getUnsignedInt_rejectsShortTail() {
        EndianUtil.getUnsignedInt(new byte[] {1, 2, 3}, 0);
    }
}
