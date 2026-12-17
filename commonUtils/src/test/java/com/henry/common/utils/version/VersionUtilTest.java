package com.henry.common.utils.version;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class VersionUtilTest {

    @Test
    public void compare_numericSegmentsAndMissingZeros() {
        assertEquals(0, VersionUtil.compare("1", "1.0"));
        assertEquals(0, VersionUtil.compare("1.0", "1.0.0"));
        assertEquals(0, VersionUtil.compare("01.02", "1.2"));
        assertTrue(VersionUtil.compare("1.0.10", "1.0.2") > 0);
        assertTrue(VersionUtil.compare("1.0.2", "1.0.10") < 0);
        assertTrue(VersionUtil.compare("1.2", "1.10") < 0);
        assertTrue(VersionUtil.compare("2", "1.9.9") > 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void compare_rejectsNull() {
        VersionUtil.compare(null, "1");
    }

    @Test(expected = IllegalArgumentException.class)
    public void compare_rejectsBlank() {
        VersionUtil.compare("1", " \t");
    }

    @Test(expected = IllegalArgumentException.class)
    public void compare_rejectsEmptySegment() {
        VersionUtil.compare("1.", "1");
    }

    @Test(expected = IllegalArgumentException.class)
    public void compare_rejectsNonDigits() {
        VersionUtil.compare("1.0.0-beta", "1");
    }

    @Test(expected = IllegalArgumentException.class)
    public void compare_rejectsLeadingSpace() {
        VersionUtil.compare(" 1", "1");
    }

    @Test(expected = IllegalArgumentException.class)
    public void compare_rejectsSegmentOverflow() {
        VersionUtil.compare("9223372036854775808", "1");
    }

    @Test
    public void isValid_matchesCompareAndDoesNotThrow() {
        assertTrue(VersionUtil.isValid("1"));
        assertTrue(VersionUtil.isValid("1.0"));
        assertTrue(VersionUtil.isValid("1.0.0"));
        assertTrue(VersionUtil.isValid("01.02"));
        assertTrue(VersionUtil.isValid("0"));
        assertTrue(VersionUtil.isValid("9223372036854775807"));
        assertFalse(VersionUtil.isValid(null));
        assertFalse(VersionUtil.isValid(""));
        assertFalse(VersionUtil.isValid(" "));
        assertFalse(VersionUtil.isValid(" \t"));
        assertFalse(VersionUtil.isValid("1."));
        assertFalse(VersionUtil.isValid(".1"));
        assertFalse(VersionUtil.isValid("1..2"));
        assertFalse(VersionUtil.isValid("+1"));
        assertFalse(VersionUtil.isValid("-1"));
        assertFalse(VersionUtil.isValid("1.a"));
        assertFalse(VersionUtil.isValid("1.0.0-beta"));
        assertFalse(VersionUtil.isValid(" 1"));
        assertFalse(VersionUtil.isValid("1 "));
        assertFalse(VersionUtil.isValid("9223372036854775808"));
        assertFalse(VersionUtil.isValid("１"));
        assertEquals(0, VersionUtil.compare("1.0", "1.0.0"));
        assertTrue(VersionUtil.compare("1.0.10", "1.0.2") > 0);
        try {
            VersionUtil.compare("1.", "1");
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            assertFalse(VersionUtil.isValid("1."));
        }
    }

    @Test
    public void isAtLeast_usesCompareAndRejectsTheSameInvalidText() {
        assertTrue(VersionUtil.isAtLeast("1.0.10", "1.0.2"));
        assertTrue(VersionUtil.isAtLeast("1.0", "1.0.0"));
        assertTrue(VersionUtil.isAtLeast("1.0.0", "1.0"));
        assertTrue(VersionUtil.isAtLeast("01", "1"));
        assertTrue(VersionUtil.isAtLeast("1.2.0", "1.2"));
        assertFalse(VersionUtil.isAtLeast("1.0", "1.0.1"));
        assertFalse(VersionUtil.isAtLeast("1.0.2", "1.0.10"));
        assertFalse(VersionUtil.isAtLeast("1.2", "1.10"));
        assertTrue(VersionUtil.compare("1.0.10", "1.0.2") > 0);
        assertEquals(0, VersionUtil.compare("1.0", "1.0.0"));
        assertTrue(VersionUtil.isValid("1.0.10"));
        assertFalse(VersionUtil.isValid(" 1"));
        assertFalse(VersionUtil.isValid(null));
        assertIllegal(" 1", "1");
        assertIllegal("1", "1 ");
        assertIllegal(null, "1");
        assertIllegal("1", null);
        assertIllegal(null, null);
        assertIllegal("", "1");
        assertIllegal("1.", "1");
        assertIllegal("1", "1.a");
        assertIllegal("1.0.0-beta", "1");
        assertIllegal("9223372036854775808", "1");
        assertIllegal("+1", "1");
    }

    @Test
    public void isAtMost_usesCompareAndRejectsTheSameInvalidText() {
        assertTrue(VersionUtil.isAtMost("1.0.2", "1.0.10"));
        assertTrue(VersionUtil.isAtMost("1.0", "1.0.0"));
        assertTrue(VersionUtil.isAtMost("1.0.0", "1.0"));
        assertTrue(VersionUtil.isAtMost("1", "01"));
        assertFalse(VersionUtil.isAtMost("1.0.10", "1.0.2"));
        assertFalse(VersionUtil.isAtMost("1.10", "1.2"));
        assertFalse(VersionUtil.isAtMost("1.0.1", "1.0"));
        assertEquals(0, VersionUtil.compare("1.0", "1.0.0"));
        assertTrue(VersionUtil.compare("1.0.2", "1.0.10") < 0);
        assertTrue(VersionUtil.isAtLeast("1.0.10", "1.0.2"));
        assertTrue(VersionUtil.isValid("1.0.2"));
        assertFalse(VersionUtil.isValid(" 1"));
        assertFalse(VersionUtil.isValid(null));
        assertAtMostIllegal(" 1", "1");
        assertAtMostIllegal("1", "1 ");
        assertAtMostIllegal(null, "1");
        assertAtMostIllegal("1", null);
        assertAtMostIllegal(null, null);
        assertAtMostIllegal("", "1");
        assertAtMostIllegal("1.", "1");
        assertAtMostIllegal("1", "1.a");
        assertAtMostIllegal("9223372036854775808", "1");
        assertAtMostIllegal("+1", "1");
    }

    private static void assertAtMostIllegal(String version, String maximum) {
        try {
            VersionUtil.isAtMost(version, maximum);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            assertTrue(version == null || maximum == null
                    || !VersionUtil.isValid(version) || !VersionUtil.isValid(maximum));
        }
    }

    @Test
    public void major_returnsTheFirstSegment() {
        assertEquals(1L, VersionUtil.major("1.10.2"));
        assertEquals(1L, VersionUtil.major("01.2"));
        assertEquals(0L, VersionUtil.major("0.1"));
        assertEquals(12L, VersionUtil.major("12"));
        assertTrue(VersionUtil.isValid("1.10.2"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void major_rejectsBlank() {
        VersionUtil.major(" ");
    }

    @Test(expected = IllegalArgumentException.class)
    public void major_rejectsEmptySegment() {
        VersionUtil.major("1.");
    }

    @Test
    public void minor_returnsTheSecondSegmentOrZero() {
        assertEquals(10L, VersionUtil.minor("1.10.2"));
        assertEquals(2L, VersionUtil.minor("1.02"));
        assertEquals(0L, VersionUtil.minor("1"));
        assertEquals(0L, VersionUtil.minor("1.0"));
        assertEquals(1L, VersionUtil.major("1.10.2"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void minor_rejectsEmptySegment() {
        VersionUtil.minor("1.");
    }

    @Test
    public void patch_returnsTheThirdSegmentOrZero() {
        assertEquals(10L, VersionUtil.patch("1.2.10"));
        assertEquals(3L, VersionUtil.patch("1.2.03"));
        assertEquals(0L, VersionUtil.patch("1"));
        assertEquals(0L, VersionUtil.patch("1.2"));
        assertEquals(2L, VersionUtil.minor("1.2.10"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void patch_rejectsBlank() {
        VersionUtil.patch(" ");
    }

    @Test
    public void segmentCount_countsActualSegments() {
        assertEquals(1, VersionUtil.segmentCount("1"));
        assertEquals(2, VersionUtil.segmentCount("1.2"));
        assertEquals(3, VersionUtil.segmentCount("1.2.10"));
        assertEquals(3, VersionUtil.segmentCount("1.2.03"));
        assertEquals(0L, VersionUtil.patch("1"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void segmentCount_rejectsBlank() {
        VersionUtil.segmentCount(" ");
    }

    @Test(expected = IllegalArgumentException.class)
    public void segmentCount_rejectsEmptySegment() {
        VersionUtil.segmentCount("1.");
    }

    @Test
    public void normalize_stripsLeadingZeros() {
        assertEquals("1.2.0", VersionUtil.normalize("01.002.0"));
        assertEquals("0", VersionUtil.normalize("00"));
        assertEquals("1.2", VersionUtil.normalize("1.2"));
        String canonical = "1.2";
        assertTrue(VersionUtil.normalize(canonical) == canonical);
        assertEquals(3L, VersionUtil.patch("1.2.03"));
        assertEquals(2, VersionUtil.segmentCount("01.2"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void normalize_rejectsBlank() {
        VersionUtil.normalize(" ");
    }

    private static void assertIllegal(String version, String minimum) {
        try {
            VersionUtil.isAtLeast(version, minimum);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            assertTrue(version == null || minimum == null
                    || !VersionUtil.isValid(version) || !VersionUtil.isValid(minimum));
        }
    }
}
