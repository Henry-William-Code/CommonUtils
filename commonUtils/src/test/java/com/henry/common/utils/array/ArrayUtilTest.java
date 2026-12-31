package com.henry.common.utils.array;

import com.henry.common.utils.collection.CollectionUtil;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class ArrayUtilTest {

    @Test
    public void isEmpty_intArray() {
        assertTrue(ArrayUtil.isEmpty((int[]) null));
        assertTrue(ArrayUtil.isEmpty(new int[0]));
        assertFalse(ArrayUtil.isEmpty(new int[] {0}));
    }

    @Test
    public void isEmpty_objectArray() {
        assertTrue(ArrayUtil.isEmpty((Object[]) null));
        assertTrue(ArrayUtil.isEmpty(new Object[0]));
        assertFalse(ArrayUtil.isEmpty(new Object[] {null}));
        assertFalse(ArrayUtil.isEmpty(new String[] {"a"}));
        assertTrue(CollectionUtil.isEmpty((Object[]) null));
    }

    @Test
    public void indexOfAndContains_objectArrayUsesNullSafeEquals() {
        assertEquals(-1, ArrayUtil.indexOf(null, "a"));
        assertFalse(ArrayUtil.contains(null, "a"));
        assertEquals(-1, ArrayUtil.indexOf(new Object[0], null));
        assertEquals(1, ArrayUtil.indexOf(new Object[] {null, "b", "b"}, "b"));
        assertTrue(ArrayUtil.contains(new Object[] {null, "b"}, null));
        assertFalse(ArrayUtil.contains(new String[] {"a"}, "A"));
        Object[] left = new Object[] {new String[] {"a"}};
        Object[] right = new Object[] {new String[] {"a"}};
        assertEquals(-1, ArrayUtil.indexOf(left, right[0]));
        assertEquals(0, ArrayUtil.indexOf(left, left[0]));
    }

    @Test
    public void indexOfAndContains_intArray() {
        assertEquals(-1, ArrayUtil.indexOf((int[]) null, 1));
        assertFalse(ArrayUtil.contains((int[]) null, 1));
        assertEquals(-1, ArrayUtil.indexOf(new int[0], 0));
        assertEquals(2, ArrayUtil.indexOf(new int[] {1, 1, 3}, 3));
        assertTrue(ArrayUtil.contains(new int[] {0, -1}, -1));
        assertFalse(ArrayUtil.contains(new int[] {1, 2}, 3));
    }

    @Test
    public void lastIndexOf_returnsLastMatch() {
        assertEquals(-1, ArrayUtil.lastIndexOf(null, 1));
        assertEquals(-1, ArrayUtil.lastIndexOf(new int[0], 0));
        assertEquals(2, ArrayUtil.lastIndexOf(new int[] {1, 3, 1}, 1));
        assertEquals(0, ArrayUtil.indexOf(new int[] {1, 3, 1}, 1));
        assertEquals(-1, ArrayUtil.lastIndexOf(new int[] {2, 3}, 1));
    }

    @Test
    public void lastIndexOf_objectArrayReturnsLastMatch() {
        assertEquals(-1, ArrayUtil.lastIndexOf((Object[]) null, "a"));
        assertEquals(-1, ArrayUtil.lastIndexOf(new Object[0], null));
        assertEquals(2, ArrayUtil.lastIndexOf(new Object[] {"b", null, "b"}, "b"));
        assertEquals(1, ArrayUtil.lastIndexOf(new Object[] {"a", null, "b"}, null));
        assertEquals(-1, ArrayUtil.lastIndexOf(new String[] {"a"}, "A"));
        Object[] nested = new Object[] {new int[] {1}, new int[] {1}};
        assertEquals(0, ArrayUtil.lastIndexOf(nested, nested[0]));
        assertEquals(-1, ArrayUtil.lastIndexOf(nested, new int[] {1}));
    }

    @Test
    public void concat_intArrayTreatsNullAsEmptyAndDoesNotMutate() {
        assertEquals(0, ArrayUtil.concat((int[]) null, (int[]) null).length);
        int[] left = new int[] {1, 2};
        int[] right = new int[] {3};
        int[] joined = ArrayUtil.concat(left, right);
        assertEquals(3, joined.length);
        assertEquals(1, joined[0]);
        assertEquals(2, joined[1]);
        assertEquals(3, joined[2]);
        joined[0] = 9;
        assertEquals(1, left[0]);
        assertEquals(3, right[0]);
        assertEquals(1, ArrayUtil.concat(new int[] {1}, null)[0]);
        assertEquals(2, ArrayUtil.concat(null, new int[] {2})[0]);
    }

    @Test
    public void concat_objectArrayAlwaysReturnsObjectArray() {
        assertEquals(0, ArrayUtil.concat((Object[]) null, (Object[]) null).length);
        assertEquals(Object[].class, ArrayUtil.concat((Object[]) null, (Object[]) null).getClass());
        Object[] empty = new Object[0];
        Object[] joinedEmpty = ArrayUtil.concat(empty, null);
        assertTrue(joinedEmpty != empty);
        assertEquals(0, joinedEmpty.length);
        String[] left = new String[] {"a", null};
        Integer[] right = new Integer[] {1};
        Object[] joined = ArrayUtil.concat(left, right);
        assertEquals(Object[].class, joined.getClass());
        assertEquals("a", joined[0]);
        assertEquals(null, joined[1]);
        assertEquals(1, joined[2]);
        joined[0] = "changed";
        assertEquals("a", left[0]);
        assertEquals(Integer.valueOf(1), right[0]);
        assertEquals(3, ArrayUtil.concat(new int[] {1, 2}, new int[] {3}).length);
        assertEquals(int[].class, ArrayUtil.concat(new int[] {1}, null).getClass());
    }

    @Test
    public void subarray_returnsNewRangeAndRejectsOutOfBounds() {
        assertNull(ArrayUtil.subarray((int[]) null, 0, 0));
        int[] data = new int[] {1, 2, 3, 4};
        int[] middle = ArrayUtil.subarray(data, 1, 3);
        assertEquals(2, middle.length);
        assertEquals(2, middle[0]);
        assertEquals(3, middle[1]);
        middle[0] = 9;
        assertEquals(2, data[1]);
        assertEquals(0, ArrayUtil.subarray(data, 2, 2).length);
        assertEquals(4, ArrayUtil.subarray(data, 0, 4).length);
        try {
            ArrayUtil.subarray(data, 0, 5);
            fail("expected IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException expected) {
            assertEquals(1, data[0]);
        }
        try {
            ArrayUtil.subarray(data, 3, 2);
            fail("expected IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException expected) {
            // 结束不能小于开始。
        }
        try {
            ArrayUtil.subarray(data, -1, 1);
            fail("expected IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException expected) {
            // 起始不能为负。
        }
    }

    @Test
    public void subarrayObject_returnsNewRangeAndRejectsOutOfBounds() {
        assertNull(ArrayUtil.subarray((Object[]) null, 0, 0));
        String[] data = new String[] {"a", null, "c", "d"};
        Object[] middle = ArrayUtil.subarray(data, 1, 3);
        assertEquals(Object[].class, middle.getClass());
        assertEquals(2, middle.length);
        assertNull(middle[0]);
        assertEquals("c", middle[1]);
        middle[1] = "changed";
        assertEquals("c", data[2]);
        assertEquals(0, ArrayUtil.subarray(data, 2, 2).length);
        assertEquals(4, ArrayUtil.subarray(data, 0, 4).length);
        assertEquals("a", ArrayUtil.subarray(data, 0, 4)[0]);
        try {
            ArrayUtil.subarray(data, 0, 5);
            fail("expected IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException expected) {
            assertEquals("a", data[0]);
        }
        try {
            ArrayUtil.subarray(data, 3, 2);
            fail("expected IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException expected) {
            // 结束不能小于开始。
        }
        try {
            ArrayUtil.subarray(data, -1, 1);
            fail("expected IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException expected) {
            // 起始不能为负。
        }
        assertEquals(2, ArrayUtil.subarray(new int[] {1, 2, 3}, 0, 2)[1]);
        assertNull(ArrayUtil.subarray((int[]) null, 0, 0));
    }

    @Test
    public void startsWith_nullEmptyAndDoesNotMutate() {
        assertFalse(ArrayUtil.startsWith((int[]) null, new int[] {1}));
        assertFalse(ArrayUtil.startsWith(new int[] {1}, (int[]) null));
        assertFalse(ArrayUtil.startsWith((int[]) null, (int[]) null));
        assertTrue(ArrayUtil.startsWith(new int[0], new int[0]));
        assertTrue(ArrayUtil.startsWith(new int[] {1}, new int[0]));
        assertFalse(ArrayUtil.startsWith(new int[0], new int[] {1}));
        int[] data = new int[] {1, 2, 3};
        int[] prefix = new int[] {1, 2};
        assertTrue(ArrayUtil.startsWith(data, prefix));
        assertTrue(ArrayUtil.startsWith(data, new int[] {1, 2, 3}));
        assertFalse(ArrayUtil.startsWith(data, new int[] {1, 3}));
        assertFalse(ArrayUtil.startsWith(data, new int[] {1, 2, 3, 4}));
        assertFalse(ArrayUtil.startsWith(data, new int[] {2}));
        prefix[0] = 9;
        assertEquals(1, data[0]);
        assertEquals(2, data[1]);
        assertEquals(3, data[2]);
        assertFalse(ArrayUtil.startsWith(data, prefix));
        assertTrue(ArrayUtil.startsWith(data, new int[] {1, 2}));
        assertEquals(2, ArrayUtil.subarray(new int[] {1, 2, 3}, 0, 2)[1]);
    }

    @Test
    public void endsWith_nullEmptyAndDoesNotMutate() {
        assertFalse(ArrayUtil.endsWith((int[]) null, new int[] {1}));
        assertFalse(ArrayUtil.endsWith(new int[] {1}, (int[]) null));
        assertFalse(ArrayUtil.endsWith((int[]) null, (int[]) null));
        assertTrue(ArrayUtil.endsWith(new int[0], new int[0]));
        assertTrue(ArrayUtil.endsWith(new int[] {1}, new int[0]));
        assertFalse(ArrayUtil.endsWith(new int[0], new int[] {1}));
        int[] data = new int[] {1, 2, 3};
        int[] suffix = new int[] {2, 3};
        assertTrue(ArrayUtil.endsWith(data, suffix));
        assertTrue(ArrayUtil.endsWith(data, new int[] {1, 2, 3}));
        assertFalse(ArrayUtil.endsWith(data, new int[] {1, 3}));
        assertFalse(ArrayUtil.endsWith(data, new int[] {1, 2, 3, 4}));
        assertFalse(ArrayUtil.endsWith(data, new int[] {2}));
        suffix[0] = 9;
        assertEquals(1, data[0]);
        assertEquals(2, data[1]);
        assertEquals(3, data[2]);
        assertFalse(ArrayUtil.endsWith(data, suffix));
        assertTrue(ArrayUtil.endsWith(data, new int[] {2, 3}));
        assertTrue(ArrayUtil.startsWith(data, new int[] {1, 2}));
        assertFalse(ArrayUtil.startsWith(data, new int[] {2, 3}));
    }

    @Test
    public void endsWithObject_matchesIndexOfEqualityAndNeedsCastForNull() {
        assertFalse(ArrayUtil.endsWith((Object[]) null, new Object[] {"a"}));
        assertFalse(ArrayUtil.endsWith(new Object[] {"a"}, (Object[]) null));
        assertFalse(ArrayUtil.endsWith((Object[]) null, (Object[]) null));
        assertFalse(ArrayUtil.endsWith((int[]) null, (int[]) null));
        assertTrue(ArrayUtil.endsWith(new Object[0], new Object[0]));
        assertTrue(ArrayUtil.endsWith(new Object[] {"a"}, new Object[0]));
        assertFalse(ArrayUtil.endsWith(new Object[0], new Object[] {"a"}));
        Object[] data = new Object[] {"a", null, "b", null};
        Object[] suffix = new Object[] {"b", null};
        assertTrue(ArrayUtil.endsWith(data, suffix));
        assertTrue(ArrayUtil.endsWith(data, new Object[] {"a", null, "b", null}));
        assertFalse(ArrayUtil.endsWith(data, new Object[] {null, "b"}));
        assertFalse(ArrayUtil.endsWith(data, new Object[] {"b", "null"}));
        assertFalse(ArrayUtil.endsWith(data, new Object[] {"a", null, "b", null, "c"}));
        assertTrue(ArrayUtil.endsWith(new String[] {"A", "b"}, new Object[] {"b"}));
        assertFalse(ArrayUtil.endsWith(new String[] {"A", "b"}, new Object[] {"B"}));
        suffix[0] = "changed";
        assertEquals("a", data[0]);
        assertNull(data[1]);
        assertEquals("b", data[2]);
        assertNull(data[3]);
        assertFalse(ArrayUtil.endsWith(data, suffix));
        assertTrue(ArrayUtil.endsWith(data, new Object[] {"b", null}));
        assertEquals(2, ArrayUtil.indexOf(data, "b"));
        assertTrue(ArrayUtil.endsWith(new int[] {1, 2, 3}, new int[] {2, 3}));
        assertFalse(ArrayUtil.endsWith(new int[] {1, 2, 3}, new int[] {1, 2}));
    }

    @Test
    public void startsWithObject_matchesEndsWithEqualityAndNeedsCastForNull() {
        assertFalse(ArrayUtil.startsWith((Object[]) null, new Object[] {"a"}));
        assertFalse(ArrayUtil.startsWith(new Object[] {"a"}, (Object[]) null));
        assertFalse(ArrayUtil.startsWith((Object[]) null, (Object[]) null));
        assertFalse(ArrayUtil.startsWith((int[]) null, (int[]) null));
        assertTrue(ArrayUtil.startsWith(new Object[0], new Object[0]));
        assertTrue(ArrayUtil.startsWith(new Object[] {"a"}, new Object[0]));
        assertFalse(ArrayUtil.startsWith(new Object[0], new Object[] {"a"}));
        Object[] data = new Object[] {null, "b", "a"};
        Object[] prefix = new Object[] {null, "b"};
        assertTrue(ArrayUtil.startsWith(data, prefix));
        assertTrue(ArrayUtil.startsWith(data, new Object[] {null, "b", "a"}));
        assertFalse(ArrayUtil.startsWith(data, new Object[] {"b", "a"}));
        assertFalse(ArrayUtil.startsWith(data, new Object[] {null, "B"}));
        assertFalse(ArrayUtil.startsWith(data, new Object[] {null, "b", "a", "c"}));
        assertTrue(ArrayUtil.startsWith(new String[] {"A", "b"}, new Object[] {new String("A")}));
        assertFalse(ArrayUtil.startsWith(new String[] {"A", "b"}, new Object[] {"a"}));
        int[] nested = new int[] {1, 2};
        int[] sameContents = new int[] {1, 2};
        Object[] withArray = new Object[] {nested, "tail"};
        assertTrue(ArrayUtil.startsWith(withArray, new Object[] {nested}));
        assertFalse(ArrayUtil.startsWith(withArray, new Object[] {sameContents}));
        assertFalse(ArrayUtil.startsWith(withArray, new Object[] {new int[] {1, 2}}));
        prefix[0] = "changed";
        assertNull(data[0]);
        assertEquals("b", data[1]);
        assertEquals("a", data[2]);
        assertFalse(ArrayUtil.startsWith(data, prefix));
        assertTrue(ArrayUtil.startsWith(data, new Object[] {null, "b"}));
        assertEquals(2, ArrayUtil.indexOf(data, "a"));
        assertTrue(ArrayUtil.endsWith(data, new Object[] {"a"}));
        assertTrue(ArrayUtil.startsWith(new int[] {1, 2, 3}, new int[] {1, 2}));
        assertFalse(ArrayUtil.startsWith(new int[] {1, 2, 3}, new int[] {2, 3}));
    }

    @Test
    public void reverse_returnsNewArrayAndDoesNotMutate() {
        assertNull(ArrayUtil.reverse(null));
        int[] empty = new int[0];
        int[] reversedEmpty = ArrayUtil.reverse(empty);
        assertArrayEquals(new int[0], reversedEmpty);
        assertTrue(empty != reversedEmpty);
        int[] single = new int[] {7};
        int[] reversedSingle = ArrayUtil.reverse(single);
        assertArrayEquals(new int[] {7}, reversedSingle);
        assertTrue(single != reversedSingle);
        assertEquals(7, single[0]);
        int[] data = new int[] {1, 2, 3, 4};
        int[] reversed = ArrayUtil.reverse(data);
        assertArrayEquals(new int[] {4, 3, 2, 1}, reversed);
        assertArrayEquals(new int[] {1, 2, 3, 4}, data);
        assertArrayEquals(data, ArrayUtil.reverse(reversed));
        assertTrue(ArrayUtil.startsWith(data, new int[] {1, 2}));
        reversed[0] = 9;
        assertEquals(1, data[0]);
    }

    @Test
    public void equals_intArrayComparesContents() {
        assertTrue(ArrayUtil.equals(null, null));
        assertFalse(ArrayUtil.equals(null, new int[0]));
        assertFalse(ArrayUtil.equals(new int[] {1}, null));
        int[] data = new int[] {1, 2};
        assertTrue(ArrayUtil.equals(data, data));
        assertTrue(ArrayUtil.equals(new int[] {1, 2}, new int[] {1, 2}));
        assertFalse(ArrayUtil.equals(new int[] {1, 2}, new int[] {2, 1}));
        assertFalse(ArrayUtil.equals(new int[] {1}, new int[] {1, 2}));
        assertTrue(ArrayUtil.equals(new int[0], new int[0]));
        int[] reversed = ArrayUtil.reverse(data);
        assertArrayEquals(new int[] {2, 1}, reversed);
        assertArrayEquals(new int[] {1, 2}, data);
    }

    @Test
    public void min_returnsSmallestAndKeepsInput() {
        int[] data = new int[] {3, Integer.MIN_VALUE, 1};
        assertEquals(Integer.MIN_VALUE, ArrayUtil.min(data));
        assertEquals(3, data[0]);
        assertEquals(7, ArrayUtil.min(new int[] {7}));
        assertTrue(ArrayUtil.equals(data, new int[] {3, Integer.MIN_VALUE, 1}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void min_rejectsNull() {
        ArrayUtil.min(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void min_rejectsEmpty() {
        ArrayUtil.min(new int[0]);
    }

    @Test
    public void max_returnsLargestAndKeepsInput() {
        int[] data = new int[] {3, Integer.MAX_VALUE, Integer.MIN_VALUE};
        assertEquals(Integer.MAX_VALUE, ArrayUtil.max(data));
        assertEquals(3, data[0]);
        assertEquals(7, ArrayUtil.max(new int[] {7}));
        assertEquals(Integer.MIN_VALUE, ArrayUtil.min(data));
    }

    @Test(expected = IllegalArgumentException.class)
    public void max_rejectsNull() {
        ArrayUtil.max(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void max_rejectsEmpty() {
        ArrayUtil.max(new int[0]);
    }

    @Test
    public void sum_usesLongAndKeepsInput() {
        int[] data = new int[] {Integer.MAX_VALUE, 1, Integer.MIN_VALUE};
        assertEquals(2147483648L, ArrayUtil.sum(new int[] {Integer.MAX_VALUE, 1}));
        assertEquals((long) Integer.MIN_VALUE, ArrayUtil.sum(new int[] {Integer.MIN_VALUE}));
        assertEquals(0L, ArrayUtil.sum(data));
        assertEquals(Integer.MAX_VALUE, data[0]);
        assertEquals(Integer.MAX_VALUE, ArrayUtil.max(data));
    }

    @Test(expected = IllegalArgumentException.class)
    public void sum_rejectsNull() {
        ArrayUtil.sum(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void sum_rejectsEmpty() {
        ArrayUtil.sum(new int[0]);
    }

    @Test
    public void count_countsMatchesAndKeepsInput() {
        int[] data = new int[] {1, Integer.MIN_VALUE, 1};
        assertEquals(2, ArrayUtil.count(data, 1));
        assertEquals(1, ArrayUtil.count(data, Integer.MIN_VALUE));
        assertEquals(0, ArrayUtil.count(data, 2));
        assertEquals(0, ArrayUtil.count(new int[0], 0));
        assertEquals(1, data[0]);
        assertEquals(2L, ArrayUtil.sum(new int[] {1, 1}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void count_rejectsNull() {
        ArrayUtil.count(null, 0);
    }

    @Test
    public void indexOfMin_returnsTheLeftmostMinimum() {
        int[] data = new int[] {3, Integer.MIN_VALUE, Integer.MIN_VALUE};
        assertEquals(1, ArrayUtil.indexOfMin(data));
        assertEquals(3, data[0]);
        assertEquals(0, ArrayUtil.indexOfMin(new int[] {7}));
        assertEquals(Integer.MIN_VALUE, ArrayUtil.min(data));
    }

    @Test(expected = IllegalArgumentException.class)
    public void indexOfMin_rejectsNull() {
        ArrayUtil.indexOfMin(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void indexOfMin_rejectsEmpty() {
        ArrayUtil.indexOfMin(new int[0]);
    }

    @Test
    public void indexOfMax_returnsTheLeftmostMaximum() {
        int[] data = new int[] {1, Integer.MAX_VALUE, Integer.MAX_VALUE};
        assertEquals(1, ArrayUtil.indexOfMax(data));
        assertEquals(1, data[0]);
        assertEquals(0, ArrayUtil.indexOfMax(new int[] {7}));
        assertEquals(1, ArrayUtil.indexOfMin(new int[] {3, 1, 1}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void indexOfMax_rejectsNull() {
        ArrayUtil.indexOfMax(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void indexOfMax_rejectsEmpty() {
        ArrayUtil.indexOfMax(new int[0]);
    }

    @Test
    public void isSorted_acceptsNonDecreasingArrays() {
        assertTrue(ArrayUtil.isSorted(new int[0]));
        assertTrue(ArrayUtil.isSorted(new int[] {7}));
        int[] data = new int[] {1, 1, 2};
        assertTrue(ArrayUtil.isSorted(data));
        assertEquals(1, data[0]);
        assertFalse(ArrayUtil.isSorted(new int[] {2, 1}));
        assertEquals(1, ArrayUtil.indexOfMax(new int[] {1, 3, 3}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void isSorted_rejectsNull() {
        ArrayUtil.isSorted(null);
    }

    @Test
    public void copy_returnsAnIndependentArray() {
        assertNull(ArrayUtil.copy(null));
        int[] empty = ArrayUtil.copy(new int[0]);
        assertEquals(0, empty.length);
        int[] data = new int[] {1, 2, 3};
        int[] copy = ArrayUtil.copy(data);
        assertArrayEquals(data, copy);
        copy[0] = 9;
        assertEquals(1, data[0]);
        assertTrue(ArrayUtil.isSorted(data));
    }
}
