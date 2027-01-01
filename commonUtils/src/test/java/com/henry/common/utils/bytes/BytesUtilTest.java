package com.henry.common.utils.bytes;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class BytesUtilTest {

    @Test
    public void isEmpty_nullAndZeroLength() {
        assertTrue(BytesUtil.isEmpty(null));
        assertTrue(BytesUtil.isEmpty(new byte[0]));
        assertFalse(BytesUtil.isEmpty(new byte[] {0}));
    }

    @Test
    public void concat_treatsNullAsEmptyAndDoesNotMutateInputs() {
        assertArrayEquals(new byte[0], BytesUtil.concat(null, null));
        byte[] left = new byte[] {1, 2};
        byte[] right = new byte[] {3};
        byte[] joined = BytesUtil.concat(left, right);
        assertArrayEquals(new byte[] {1, 2, 3}, joined);
        assertArrayEquals(new byte[] {1, 2}, left);
        assertArrayEquals(new byte[] {3}, right);
        joined[0] = 9;
        assertArrayEquals(new byte[] {1, 2}, left);
        assertArrayEquals(new byte[] {1}, BytesUtil.concat(new byte[] {1}, null));
        assertArrayEquals(new byte[] {2}, BytesUtil.concat(null, new byte[] {2}));
        assertArrayEquals(new byte[0], BytesUtil.concat(new byte[0], new byte[0]));
    }

    @Test
    public void indexOf_returnsFirstByteAndDoesNotMutate() {
        assertEquals(-1, BytesUtil.indexOf(null, (byte) 1));
        assertEquals(-1, BytesUtil.indexOf(new byte[0], (byte) 0));
        byte[] data = new byte[] {1, 2, 1};
        assertEquals(0, BytesUtil.indexOf(data, (byte) 1));
        assertEquals(1, BytesUtil.indexOf(data, (byte) 2));
        assertEquals(-1, BytesUtil.indexOf(data, (byte) 3));
        assertEquals(0, BytesUtil.indexOf(new byte[] {(byte) 0xff}, (byte) -1));
        assertArrayEquals(new byte[] {1, 2, 1}, data);
    }

    @Test
    public void lastIndexOf_returnsLastByteAndDoesNotMutate() {
        assertEquals(-1, BytesUtil.lastIndexOf(null, (byte) 1));
        assertEquals(-1, BytesUtil.lastIndexOf(new byte[0], (byte) 0));
        byte[] data = new byte[] {1, 2, 1};
        assertEquals(2, BytesUtil.lastIndexOf(data, (byte) 1));
        assertEquals(0, BytesUtil.indexOf(data, (byte) 1));
        assertEquals(-1, BytesUtil.lastIndexOf(data, (byte) 3));
        assertEquals(0, BytesUtil.lastIndexOf(new byte[] {(byte) 0xff}, (byte) -1));
        assertArrayEquals(new byte[] {1, 2, 1}, data);
    }

    @Test
    public void contains_usesByteEqualityAndDoesNotChangeIndexOf() {
        assertFalse(BytesUtil.contains(null, (byte) 1));
        assertFalse(BytesUtil.contains(new byte[0], (byte) 0));
        byte[] data = new byte[] {1, 2, 1};
        assertTrue(BytesUtil.contains(data, (byte) 2));
        assertFalse(BytesUtil.contains(data, (byte) 3));
        assertTrue(BytesUtil.contains(new byte[] {(byte) 0xff}, (byte) -1));
        assertTrue(BytesUtil.contains(new byte[] {(byte) -1}, (byte) 0xff));
        assertEquals(1, BytesUtil.indexOf(data, (byte) 2));
        assertEquals(2, BytesUtil.lastIndexOf(data, (byte) 1));
        assertArrayEquals(new byte[] {1, 2, 1}, data);
    }

    @Test
    public void startsWith_nullEmptyAndByteEquality() {
        assertFalse(BytesUtil.startsWith(null, new byte[] {1}));
        assertFalse(BytesUtil.startsWith(new byte[] {1}, null));
        assertFalse(BytesUtil.startsWith(null, null));
        assertTrue(BytesUtil.startsWith(new byte[0], new byte[0]));
        assertTrue(BytesUtil.startsWith(new byte[] {1}, new byte[0]));
        byte[] data = new byte[] {1, 2, 3};
        assertTrue(BytesUtil.startsWith(data, new byte[] {1, 2}));
        assertFalse(BytesUtil.startsWith(data, new byte[] {1, 3}));
        assertFalse(BytesUtil.startsWith(data, new byte[] {1, 2, 3, 4}));
        assertTrue(BytesUtil.startsWith(new byte[] {(byte) 0xff}, new byte[] {(byte) -1}));
        assertArrayEquals(new byte[] {1, 2, 3}, data);
    }

    @Test
    public void endsWith_nullEmptyAndByteEquality() {
        assertFalse(BytesUtil.endsWith(null, new byte[] {1}));
        assertFalse(BytesUtil.endsWith(new byte[] {1}, null));
        assertFalse(BytesUtil.endsWith(null, null));
        assertTrue(BytesUtil.endsWith(new byte[0], new byte[0]));
        assertTrue(BytesUtil.endsWith(new byte[] {1}, new byte[0]));
        byte[] data = new byte[] {1, 2, 3};
        byte[] suffix = new byte[] {2, 3};
        assertTrue(BytesUtil.endsWith(data, suffix));
        assertFalse(BytesUtil.endsWith(data, new byte[] {1, 2}));
        assertFalse(BytesUtil.endsWith(data, new byte[] {1, 2, 3, 4}));
        assertTrue(BytesUtil.endsWith(new byte[] {(byte) 0xff}, new byte[] {(byte) -1}));
        assertTrue(BytesUtil.endsWith(new byte[] {(byte) -1}, new byte[] {(byte) 0xff}));
        suffix[0] = 9;
        assertArrayEquals(new byte[] {1, 2, 3}, data);
        assertTrue(BytesUtil.startsWith(data, new byte[] {1, 2}));
        assertFalse(BytesUtil.endsWith(data, new byte[] {9, 3}));
    }

    @Test
    public void indexOfPattern_findsFirstSliceAndTreatsSignedBytesAsEqual() {
        assertEquals(-1, BytesUtil.indexOf((byte[]) null, new byte[] {1}));
        assertEquals(-1, BytesUtil.indexOf(new byte[] {1}, (byte[]) null));
        assertEquals(-1, BytesUtil.indexOf((byte[]) null, (byte[]) null));
        assertEquals(0, BytesUtil.indexOf(new byte[0], new byte[0]));
        assertEquals(0, BytesUtil.indexOf(new byte[] {1}, new byte[0]));
        assertEquals(-1, BytesUtil.indexOf(new byte[0], new byte[] {1}));
        byte[] data = new byte[] {1, 2, 3, 2, 3};
        byte[] pattern = new byte[] {2, 3};
        assertEquals(1, BytesUtil.indexOf(data, pattern));
        assertEquals(0, BytesUtil.indexOf(new byte[] {1, 2, 1, 2}, new byte[] {1, 2, 1}));
        assertEquals(0, BytesUtil.indexOf(new byte[] {1, 2, 1, 2}, new byte[] {1, 2}));
        assertEquals(1, BytesUtil.indexOf(new byte[] {0, 1, 1}, new byte[] {1, 1}));
        assertEquals(-1, BytesUtil.indexOf(data, new byte[] {3, 4}));
        assertEquals(-1, BytesUtil.indexOf(data, new byte[] {1, 2, 3, 2, 3, 4}));
        assertEquals(0, BytesUtil.indexOf(new byte[] {(byte) 0xff, 1}, new byte[] {(byte) -1}));
        assertEquals(1, BytesUtil.indexOf(new byte[] {0, (byte) -1}, new byte[] {(byte) 0xff}));
        pattern[0] = 9;
        assertArrayEquals(new byte[] {1, 2, 3, 2, 3}, data);
        assertEquals(-1, BytesUtil.indexOf(data, pattern));
        assertEquals(1, BytesUtil.indexOf(data, new byte[] {2, 3}));
        assertEquals(0, BytesUtil.indexOf(data, (byte) 1));
        assertEquals(1, BytesUtil.indexOf(data, (byte) 2));
        assertEquals(3, BytesUtil.lastIndexOf(data, (byte) 2));
    }

    @Test
    public void lastIndexOfPattern_findsLastSliceAndTreatsSignedBytesAsEqual() {
        assertEquals(-1, BytesUtil.lastIndexOf((byte[]) null, new byte[] {1}));
        assertEquals(-1, BytesUtil.lastIndexOf(new byte[] {1}, (byte[]) null));
        assertEquals(-1, BytesUtil.lastIndexOf((byte[]) null, (byte[]) null));
        assertEquals(0, BytesUtil.lastIndexOf(new byte[0], new byte[0]));
        assertEquals(1, BytesUtil.lastIndexOf(new byte[] {1}, new byte[0]));
        assertEquals(-1, BytesUtil.lastIndexOf(new byte[0], new byte[] {1}));
        byte[] data = new byte[] {1, 2, 3, 2, 3};
        byte[] pattern = new byte[] {2, 3};
        assertEquals(3, BytesUtil.lastIndexOf(data, pattern));
        assertEquals(1, BytesUtil.indexOf(data, pattern));
        assertEquals(1, BytesUtil.lastIndexOf(new byte[] {1, 1, 1}, new byte[] {1, 1}));
        assertEquals(2, BytesUtil.lastIndexOf(new byte[] {1, 2, 1, 2}, new byte[] {1, 2}));
        assertEquals(-1, BytesUtil.lastIndexOf(data, new byte[] {3, 4}));
        assertEquals(-1, BytesUtil.lastIndexOf(data, new byte[] {1, 2, 3, 2, 3, 4}));
        assertEquals(0, BytesUtil.lastIndexOf(new byte[] {(byte) 0xff}, new byte[] {(byte) -1}));
        assertEquals(1, BytesUtil.lastIndexOf(new byte[] {0, (byte) -1}, new byte[] {(byte) 0xff}));
        pattern[0] = 9;
        assertArrayEquals(new byte[] {1, 2, 3, 2, 3}, data);
        assertEquals(-1, BytesUtil.lastIndexOf(data, pattern));
        assertEquals(3, BytesUtil.lastIndexOf(data, new byte[] {2, 3}));
        assertEquals(1, BytesUtil.indexOf(data, new byte[] {2, 3}));
        assertEquals(3, BytesUtil.lastIndexOf(data, (byte) 2));
        assertEquals(0, BytesUtil.indexOf(data, (byte) 1));
    }

    @Test
    public void subarray_returnsNewRangeAndRejectsOutOfBounds() {
        assertNull(BytesUtil.subarray(null, 0, 0));
        byte[] data = new byte[] {1, 2, (byte) 0xff, 4};
        byte[] middle = BytesUtil.subarray(data, 1, 3);
        assertEquals(2, middle.length);
        assertEquals(2, middle[0]);
        assertEquals((byte) 0xff, middle[1]);
        assertEquals((byte) -1, middle[1]);
        middle[0] = 9;
        assertEquals(2, data[1]);
        assertEquals(0, BytesUtil.subarray(data, 2, 2).length);
        assertEquals(4, BytesUtil.subarray(data, 0, 4).length);
        assertEquals(1, BytesUtil.subarray(data, 0, 4)[0]);
        byte[] empty = BytesUtil.subarray(data, 4, 4);
        assertEquals(0, empty.length);
        empty = new byte[] {7};
        assertEquals(4, data[3]);
        try {
            BytesUtil.subarray(data, 0, 5);
            fail("expected IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException expected) {
            assertEquals(1, data[0]);
        }
        try {
            BytesUtil.subarray(data, 3, 2);
            fail("expected IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException expected) {
            // 结束不能小于开始。
        }
        try {
            BytesUtil.subarray(data, -1, 1);
            fail("expected IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException expected) {
            // 起始不能为负。
        }
        assertEquals(1, BytesUtil.indexOf(data, (byte) 2));
        assertArrayEquals(new byte[] {1, 2}, BytesUtil.subarray(new byte[] {1, 2, 3}, 0, 2));
    }

    @Test
    public void containsPattern_matchesIndexOfAndDoesNotMutate() {
        assertFalse(BytesUtil.contains((byte[]) null, new byte[] {1}));
        assertFalse(BytesUtil.contains(new byte[] {1}, (byte[]) null));
        assertFalse(BytesUtil.contains((byte[]) null, (byte[]) null));
        assertTrue(BytesUtil.contains(new byte[0], new byte[0]));
        assertTrue(BytesUtil.contains(new byte[] {1}, new byte[0]));
        assertFalse(BytesUtil.contains(new byte[0], new byte[] {1}));
        byte[] data = new byte[] {1, 2, 3, 2, 3};
        byte[] pattern = new byte[] {2, 3};
        assertTrue(BytesUtil.contains(data, pattern));
        assertTrue(BytesUtil.contains(data, pattern) == (BytesUtil.indexOf(data, pattern) >= 0));
        assertEquals(1, BytesUtil.indexOf(data, pattern));
        assertFalse(BytesUtil.contains(data, new byte[] {3, 4}));
        assertEquals(-1, BytesUtil.indexOf(data, new byte[] {3, 4}));
        assertFalse(BytesUtil.contains(data, new byte[] {1, 2, 3, 2, 3, 4}));
        assertTrue(BytesUtil.contains(new byte[] {(byte) 0xff}, new byte[] {(byte) -1}));
        assertTrue(BytesUtil.contains(new byte[] {(byte) -1, 2}, new byte[] {(byte) 0xff, 2}));
        assertTrue(BytesUtil.contains(data, (byte) 2));
        assertFalse(BytesUtil.contains(data, (byte) 9));
        pattern[0] = 9;
        assertEquals(1, data[0]);
        assertEquals(2, data[1]);
        assertFalse(BytesUtil.contains(data, pattern));
        assertTrue(BytesUtil.contains(data, new byte[] {2, 3}));
        assertEquals(3, BytesUtil.lastIndexOf(data, new byte[] {2, 3}));
    }

    @Test
    public void equals_comparesBytesAndTreatsBothNullAsEqual() {
        assertTrue(BytesUtil.equals(null, null));
        assertFalse(BytesUtil.equals(null, new byte[0]));
        assertFalse(BytesUtil.equals(new byte[0], null));
        byte[] data = new byte[] {1, (byte) 0xff, 2};
        assertTrue(BytesUtil.equals(data, data));
        assertTrue(BytesUtil.equals(new byte[0], new byte[0]));
        assertTrue(BytesUtil.equals(new byte[] {1, (byte) 0xff}, new byte[] {1, (byte) -1}));
        assertTrue(BytesUtil.equals(new byte[] {(byte) -1}, new byte[] {(byte) 0xff}));
        assertFalse(BytesUtil.equals(new byte[] {1, 2}, new byte[] {1}));
        assertFalse(BytesUtil.equals(new byte[] {1, 2}, new byte[] {1, 3}));
        assertFalse(BytesUtil.equals(new byte[] {1}, new byte[] {1, 0}));
        byte[] copy = new byte[] {1, (byte) 0xff, 2};
        assertTrue(BytesUtil.equals(data, copy));
        copy[1] = 0;
        assertEquals((byte) 0xff, data[1]);
        assertFalse(BytesUtil.equals(data, copy));
        assertTrue(BytesUtil.contains(data, (byte) 0xff));
        assertEquals(1, BytesUtil.indexOf(data, (byte) -1));
    }

    @Test
    public void xor_returnsNewArrayAndKeepsInputs() {
        assertEquals(0, BytesUtil.xor(new byte[0], new byte[0]).length);
        byte[] left = new byte[] {(byte) 0xff, 0x0f};
        byte[] right = new byte[] {(byte) 0x0f, (byte) 0xff};
        byte[] mixed = BytesUtil.xor(left, right);
        assertArrayEquals(new byte[] {(byte) 0xf0, (byte) 0xf0}, mixed);
        assertArrayEquals(new byte[] {(byte) 0xff, 0x0f}, left);
        assertArrayEquals(new byte[] {0, 0}, BytesUtil.xor(new byte[] {(byte) 0xff, (byte) -1}, new byte[] {(byte) 0xff, (byte) 0xff}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void xor_rejectsNull() {
        BytesUtil.xor(null, new byte[] {1});
    }

    @Test(expected = IllegalArgumentException.class)
    public void xor_rejectsDifferentLengths() {
        BytesUtil.xor(new byte[] {1}, new byte[] {1, 2});
    }

    @Test
    public void reverse_returnsNewArrayAndKeepsInput() {
        assertNull(BytesUtil.reverse(null));
        byte[] empty = new byte[0];
        byte[] reversedEmpty = BytesUtil.reverse(empty);
        assertTrue(reversedEmpty != empty);
        assertEquals(0, reversedEmpty.length);
        byte[] data = new byte[] {1, (byte) 0xff, 2};
        byte[] reversed = BytesUtil.reverse(data);
        assertArrayEquals(new byte[] {2, (byte) 0xff, 1}, reversed);
        assertArrayEquals(new byte[] {1, (byte) -1, 2}, data);
        assertArrayEquals(new byte[] {7}, BytesUtil.reverse(new byte[] {7}));
        assertArrayEquals(new byte[] {(byte) 0xff, 0x0f}, BytesUtil.xor(new byte[] {(byte) 0xff, 0x0f}, new byte[] {0, 0}));
    }

    @Test
    public void count_countsMatchingBytesAndKeepsInput() {
        byte[] data = new byte[] {1, (byte) 0xff, 1};
        assertEquals(2, BytesUtil.count(data, (byte) 1));
        assertEquals(1, BytesUtil.count(data, (byte) -1));
        assertEquals(0, BytesUtil.count(data, (byte) 2));
        assertEquals(0, BytesUtil.count(new byte[0], (byte) 0));
        assertEquals(1, data[0]);
        assertNull(BytesUtil.reverse(null));
    }

    @Test(expected = IllegalArgumentException.class)
    public void count_rejectsNull() {
        BytesUtil.count(null, (byte) 0);
    }

    @Test
    public void hamming_countsDifferingBytes() {
        assertEquals(0, BytesUtil.hamming(new byte[0], new byte[0]));
        assertEquals(0, BytesUtil.hamming(new byte[] {(byte) 0xff}, new byte[] {(byte) -1}));
        assertEquals(2, BytesUtil.hamming(new byte[] {1, 2, 3}, new byte[] {1, 9, 8}));
        byte[] left = new byte[] {1, 2};
        assertEquals(1, BytesUtil.hamming(left, new byte[] {1, 3}));
        assertEquals(1, left[0]);
        assertTrue(BytesUtil.equals(left, new byte[] {1, 2}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void hamming_rejectsNull() {
        BytesUtil.hamming(null, new byte[] {1});
    }

    @Test(expected = IllegalArgumentException.class)
    public void hamming_rejectsDifferentLengths() {
        BytesUtil.hamming(new byte[] {1}, new byte[] {1, 2});
    }

    @Test
    public void mismatch_returnsTheFirstDifferingIndex() {
        assertEquals(-1, BytesUtil.mismatch(new byte[0], new byte[0]));
        assertEquals(-1, BytesUtil.mismatch(new byte[] {1, 2}, new byte[] {1, 2}));
        assertEquals(1, BytesUtil.mismatch(new byte[] {1, 2, 3}, new byte[] {1, 9, 3}));
        assertEquals(2, BytesUtil.mismatch(new byte[] {1, 2}, new byte[] {1, 2, 3}));
        assertEquals(0, BytesUtil.mismatch(new byte[0], new byte[] {1}));
        byte[] left = new byte[] {1, 2};
        assertEquals(-1, BytesUtil.mismatch(left, new byte[] {1, 2}));
        assertEquals(1, left[0]);
        assertEquals(0, BytesUtil.hamming(left, new byte[] {1, 2}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void mismatch_rejectsNull() {
        BytesUtil.mismatch(null, new byte[] {1});
    }

    @Test
    public void commonPrefixLength_countsTheSharedStart() {
        assertEquals(0, BytesUtil.commonPrefixLength(new byte[0], new byte[] {1}));
        assertEquals(2, BytesUtil.commonPrefixLength(new byte[] {1, 2, 3}, new byte[] {1, 2, 9}));
        assertEquals(2, BytesUtil.commonPrefixLength(new byte[] {1, 2}, new byte[] {1, 2, 3}));
        assertEquals(0, BytesUtil.commonPrefixLength(new byte[] {1}, new byte[] {2}));
        byte[] left = new byte[] {1, 2};
        assertEquals(2, BytesUtil.commonPrefixLength(left, new byte[] {1, 2}));
        assertEquals(1, left[0]);
        assertEquals(-1, BytesUtil.mismatch(left, new byte[] {1, 2}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void commonPrefixLength_rejectsNull() {
        BytesUtil.commonPrefixLength(null, new byte[] {1});
    }

    @Test
    public void commonSuffixLength_countsTheSharedEnd() {
        assertEquals(0, BytesUtil.commonSuffixLength(new byte[0], new byte[] {1}));
        assertEquals(2, BytesUtil.commonSuffixLength(new byte[] {1, 2, 3}, new byte[] {9, 2, 3}));
        assertEquals(2, BytesUtil.commonSuffixLength(new byte[] {2, 3}, new byte[] {1, 2, 3}));
        assertEquals(0, BytesUtil.commonSuffixLength(new byte[] {1}, new byte[] {2}));
        byte[] left = new byte[] {1, 2};
        assertEquals(2, BytesUtil.commonSuffixLength(left, new byte[] {1, 2}));
        assertEquals(1, left[0]);
        assertEquals(2, BytesUtil.commonPrefixLength(left, new byte[] {1, 2}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void commonSuffixLength_rejectsNull() {
        BytesUtil.commonSuffixLength(null, new byte[] {1});
    }
}
