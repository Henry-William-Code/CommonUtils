package com.henry.common.utils.object;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class ObjectUtilTest {

    @Test
    public void defaultIfNull_returnsValueOrDefault() {
        assertEquals("a", ObjectUtil.defaultIfNull("a", "b"));
        assertEquals("b", ObjectUtil.defaultIfNull(null, "b"));
        assertNull(ObjectUtil.defaultIfNull(null, null));
        assertEquals("", ObjectUtil.defaultIfNull("", "b"));
    }

    @Test
    public void equals_isNullSafeAndUsesObjectEquals() {
        assertTrue(ObjectUtil.equals(null, null));
        assertFalse(ObjectUtil.equals(null, "a"));
        assertFalse(ObjectUtil.equals("a", null));
        assertTrue(ObjectUtil.equals("a", new String("a")));
        assertFalse(ObjectUtil.equals("a", "A"));
        assertFalse(ObjectUtil.equals(new String[]{"a"}, new String[]{"a"}));
        String[] same = new String[]{"a"};
        assertTrue(ObjectUtil.equals(same, same));
    }

    @Test
    public void firstNonNull_skipsNullsAndAcceptsEmptyInput() {
        assertNull(ObjectUtil.firstNonNull());
        assertNull(ObjectUtil.firstNonNull((Object[]) null));
        assertNull(ObjectUtil.firstNonNull(null, null));
        assertEquals("b", ObjectUtil.firstNonNull(null, "b", "c"));
        assertEquals("a", ObjectUtil.firstNonNull("a", null));
        assertEquals("", ObjectUtil.firstNonNull("", "b"));
    }

    @Test
    public void toStringOrEmpty_returnsEmptyForNullAndDoesNotFormatArrayContents() {
        assertEquals("", ObjectUtil.toStringOrEmpty(null));
        assertEquals("12", ObjectUtil.toStringOrEmpty(Integer.valueOf(12)));
        assertEquals("a", ObjectUtil.toStringOrEmpty("a"));
        String text = ObjectUtil.toStringOrEmpty(new int[] {1, 2});
        assertTrue(text.startsWith("[I@"));
    }

    @Test
    public void hashCode_nullIsZeroAndUsesObjectHashCode() {
        assertEquals(0, ObjectUtil.hashCode(null));
        assertEquals("a".hashCode(), ObjectUtil.hashCode("a"));
        int[] data = new int[] {1, 2};
        assertEquals(data.hashCode(), ObjectUtil.hashCode(data));
    }

    @Test
    public void countNonNull_countsOnlyPresentValues() {
        assertEquals(0, ObjectUtil.countNonNull((Object[]) null));
        assertEquals(0, ObjectUtil.countNonNull());
        assertEquals(0, ObjectUtil.countNonNull(null, null));
        assertEquals(1, ObjectUtil.countNonNull(null, "a", null));
        assertEquals(2, ObjectUtil.countNonNull("a", Integer.valueOf(1)));
    }

    @Test
    public void allNonNull_isTrueForEmptyInputAndFalseWhenAnyValueIsNull() {
        assertTrue(ObjectUtil.allNonNull());
        assertTrue(ObjectUtil.allNonNull((Object[]) null));
        Object[] absent = null;
        assertTrue(ObjectUtil.allNonNull(absent));
        assertTrue(ObjectUtil.allNonNull("a", "b"));
        assertTrue(ObjectUtil.allNonNull(""));
        assertTrue(ObjectUtil.allNonNull(Integer.valueOf(0), ""));
        assertFalse(ObjectUtil.allNonNull((Object) null));
        assertFalse(ObjectUtil.allNonNull("a", null));
        assertFalse(ObjectUtil.allNonNull(null, "a"));
        assertFalse(ObjectUtil.allNonNull("a", null, "b"));
        assertEquals(0, ObjectUtil.countNonNull((Object[]) null));
        assertEquals(0, ObjectUtil.countNonNull());
        assertNull(ObjectUtil.firstNonNull());
        assertEquals("a", ObjectUtil.firstNonNull(null, "a"));
    }

    @Test
    public void anyNonNull_isFalseForEmptyInputAndTrueWhenAnyValueExists() {
        assertFalse(ObjectUtil.anyNonNull());
        assertFalse(ObjectUtil.anyNonNull((Object[]) null));
        Object[] absent = null;
        assertFalse(ObjectUtil.anyNonNull(absent));
        assertFalse(ObjectUtil.anyNonNull((Object) null));
        assertFalse(ObjectUtil.anyNonNull(null, null));
        assertTrue(ObjectUtil.anyNonNull("a"));
        assertTrue(ObjectUtil.anyNonNull(""));
        assertTrue(ObjectUtil.anyNonNull(Integer.valueOf(0)));
        assertTrue(ObjectUtil.anyNonNull(null, "a"));
        assertTrue(ObjectUtil.anyNonNull("a", null));
        assertTrue(ObjectUtil.anyNonNull(null, null, "b"));
        assertFalse(ObjectUtil.anyNonNull(new Object[] {null, null}));
        assertTrue(ObjectUtil.anyNonNull(new Object[] {null, ""}));
        assertEquals(ObjectUtil.countNonNull((Object[]) null) > 0, ObjectUtil.anyNonNull((Object[]) null));
        assertEquals(ObjectUtil.countNonNull() > 0, ObjectUtil.anyNonNull());
        assertEquals(ObjectUtil.countNonNull(null, "a") > 0, ObjectUtil.anyNonNull(null, "a"));
        assertEquals(ObjectUtil.countNonNull(null, null) > 0, ObjectUtil.anyNonNull(null, null));
        assertTrue(ObjectUtil.allNonNull((Object[]) null));
        assertTrue(ObjectUtil.allNonNull());
        assertFalse(ObjectUtil.anyNonNull((Object[]) null));
        assertFalse(ObjectUtil.anyNonNull());
        assertEquals("a", ObjectUtil.firstNonNull(null, "a"));
    }

    @Test
    public void anyNull_isTrueOnlyWhenAnElementIsNull() {
        assertFalse(ObjectUtil.anyNull());
        assertFalse(ObjectUtil.anyNull((Object[]) null));
        Object[] absent = null;
        assertFalse(ObjectUtil.anyNull(absent));
        assertTrue(ObjectUtil.allNonNull((Object[]) null));
        assertTrue(ObjectUtil.allNonNull());
        assertFalse(ObjectUtil.anyNonNull((Object[]) null));
        assertTrue(ObjectUtil.anyNull((Object) null));
        assertTrue(ObjectUtil.anyNull(Integer.valueOf(1), null));
        assertTrue(ObjectUtil.anyNull(null, Integer.valueOf(2)));
        assertFalse(ObjectUtil.anyNull(Integer.valueOf(1), Integer.valueOf(2)));
        assertFalse(ObjectUtil.anyNull(""));
        assertFalse(ObjectUtil.anyNull(Integer.valueOf(0)));
        assertTrue(ObjectUtil.anyNull("a", null, "b"));
        assertFalse(ObjectUtil.anyNull("a", "b"));
        assertTrue(ObjectUtil.anyNull(new Object[] {null}));
        assertFalse(ObjectUtil.anyNull(new Object[] {"a", ""}));
        assertEquals("a", ObjectUtil.firstNonNull(null, "a"));
        assertTrue(ObjectUtil.anyNonNull("a", null));
    }

    @Test
    public void allNull_isVacuousForEmptyAndRejectsValues() {
        assertTrue(ObjectUtil.allNull((Object[]) null));
        assertTrue(ObjectUtil.allNull());
        assertTrue(ObjectUtil.allNull((Object) null));
        assertTrue(ObjectUtil.allNull(null, null));
        assertFalse(ObjectUtil.allNull(""));
        assertFalse(ObjectUtil.allNull(Integer.valueOf(0)));
        assertFalse(ObjectUtil.allNull("a", null));
        assertTrue(ObjectUtil.allNonNull((Object[]) null));
        assertFalse(ObjectUtil.anyNull((Object[]) null));
    }

    @Test
    public void countNull_countsOnlyNullElements() {
        assertEquals(0, ObjectUtil.countNull((Object[]) null));
        assertEquals(0, ObjectUtil.countNull());
        assertEquals(1, ObjectUtil.countNull((Object) null));
        assertEquals(1, ObjectUtil.countNull("a", null, "b"));
        assertEquals(0, ObjectUtil.countNull("a"));
        assertEquals(1, ObjectUtil.countNonNull("a", null));
    }

    @Test
    public void firstNullIndex_returnsTheFirstNullOrMinusOne() {
        assertEquals(-1, ObjectUtil.firstNullIndex((Object[]) null));
        assertEquals(-1, ObjectUtil.firstNullIndex());
        assertEquals(0, ObjectUtil.firstNullIndex((Object) null));
        assertEquals(1, ObjectUtil.firstNullIndex("a", null, "b"));
        assertEquals(-1, ObjectUtil.firstNullIndex("a"));
        assertEquals(1, ObjectUtil.countNull("a", null));
    }

    @Test
    public void firstNonNullIndex_returnsTheFirstPresentValue() {
        assertEquals(-1, ObjectUtil.firstNonNullIndex((Object[]) null));
        assertEquals(-1, ObjectUtil.firstNonNullIndex());
        assertEquals(-1, ObjectUtil.firstNonNullIndex((Object) null));
        assertEquals(1, ObjectUtil.firstNonNullIndex(null, "a", "b"));
        assertEquals(0, ObjectUtil.firstNonNullIndex("a"));
        assertEquals(1, ObjectUtil.firstNullIndex("a", null, "b"));
    }

    @Test
    public void lastNonNullIndex_returnsTheLastPresentValue() {
        assertEquals(-1, ObjectUtil.lastNonNullIndex((Object[]) null));
        assertEquals(-1, ObjectUtil.lastNonNullIndex());
        assertEquals(-1, ObjectUtil.lastNonNullIndex((Object) null));
        assertEquals(2, ObjectUtil.lastNonNullIndex("a", null, "b", null));
        assertEquals(0, ObjectUtil.lastNonNullIndex("a"));
        assertEquals(1, ObjectUtil.firstNonNullIndex(null, "a", "b"));
    }
}
