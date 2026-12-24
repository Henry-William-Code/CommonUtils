package com.henry.common.utils.edit;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class EditDistanceUtilTest {

    @Test
    public void distance_countsInsertDeleteAndReplace() {
        assertEquals(0, EditDistanceUtil.distance("", ""));
        assertEquals(3, EditDistanceUtil.distance("", "abc"));
        assertEquals(3, EditDistanceUtil.distance("abc", ""));
        assertEquals(0, EditDistanceUtil.distance("same", "same"));
        assertEquals(3, EditDistanceUtil.distance("kitten", "sitting"));
        assertEquals(1, EditDistanceUtil.distance("a", "b"));
        assertTrue(EditDistanceUtil.within("a", "a", 0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void distance_rejectsNull() {
        EditDistanceUtil.distance(null, "a");
    }

    @Test
    public void within_comparesAgainstTheLimit() {
        assertFalse(EditDistanceUtil.within("a", "b", 0));
        assertTrue(EditDistanceUtil.within("a", "b", 1));
        assertEquals(1, EditDistanceUtil.distance("a", "b"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void within_rejectsNegativeMax() {
        EditDistanceUtil.within("a", "b", -1);
    }
}
