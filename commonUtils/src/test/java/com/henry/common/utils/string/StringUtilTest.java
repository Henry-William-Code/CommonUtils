package com.henry.common.utils.string;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class StringUtilTest {

    @Test
    public void isEmpty_keepsPublishedBehavior() {
        assertTrue(StringUtil.isEmpty(null));
        assertTrue(StringUtil.isEmpty(""));
        assertFalse(StringUtil.isEmpty(" "));
        assertFalse(StringUtil.isEmpty("a"));
    }

    @Test
    public void isBlank_nullEmptyAndWhitespace() {
        assertTrue(StringUtil.isBlank(null));
        assertTrue(StringUtil.isBlank(""));
        assertTrue(StringUtil.isBlank(" "));
        assertTrue(StringUtil.isBlank(" \t\n\r\f"));
        assertTrue(StringUtil.isBlank("\u3000"));
        assertFalse(StringUtil.isBlank("\u00A0"));
        assertFalse(StringUtil.isBlank("a"));
        assertFalse(StringUtil.isBlank(" a "));
    }

    @Test
    public void equals_nullAndCase() {
        assertTrue(StringUtil.equals(null, null));
        assertFalse(StringUtil.equals(null, ""));
        assertFalse(StringUtil.equals("a", null));
        assertTrue(StringUtil.equals("", ""));
        assertTrue(StringUtil.equals("a", "a"));
        assertFalse(StringUtil.equals("a", "A"));
        assertFalse(StringUtil.equals("a", "a "));
        assertFalse(StringUtil.equals(" ", ""));
    }

    @Test
    public void equalsIgnoreCase_foldsAsciiOnlyAndDoesNotTrim() {
        assertTrue(StringUtil.equalsIgnoreCase(null, null));
        assertFalse(StringUtil.equalsIgnoreCase(null, "a"));
        assertFalse(StringUtil.equalsIgnoreCase("A", null));
        assertTrue(StringUtil.equalsIgnoreCase("AbC", "aBc"));
        assertFalse(StringUtil.equalsIgnoreCase("a", "a "));
        assertFalse(StringUtil.equalsIgnoreCase("a", "ab"));
        assertTrue(StringUtil.equals("A", "A"));
        assertFalse(StringUtil.equals("A", "a"));
    }

    @Test
    public void defaultIfBlank_usesIsBlankAndKeepsNonBlankText() {
        assertEquals("fallback", StringUtil.defaultIfBlank(null, "fallback"));
        assertEquals("fallback", StringUtil.defaultIfBlank("", "fallback"));
        assertEquals("fallback", StringUtil.defaultIfBlank(" \t", "fallback"));
        assertNull(StringUtil.defaultIfBlank(" ", null));
        assertEquals(" a ", StringUtil.defaultIfBlank(" a ", "fallback"));
        assertEquals("\u00A0", StringUtil.defaultIfBlank("\u00A0", "fallback"));
    }

    @Test
    public void repeat_boundaries() {
        assertEquals("", StringUtil.repeat(null, 3));
        assertEquals("", StringUtil.repeat("", 3));
        assertEquals("", StringUtil.repeat("ab", 0));
        assertEquals("", StringUtil.repeat("ab", -1));
        assertEquals("ab", StringUtil.repeat("ab", 1));
        assertEquals("ababab", StringUtil.repeat("ab", 3));
        assertEquals("你好你好", StringUtil.repeat("你好", 2));
    }

    @Test(expected = IllegalArgumentException.class)
    public void repeat_rejectsLengthOverflow() {
        StringUtil.repeat("aa", Integer.MAX_VALUE);
    }

    @Test
    public void join_nullDelimiterPartsAndElements() {
        assertEquals("", StringUtil.join(",", (String[]) null));
        assertEquals("", StringUtil.join(","));
        assertEquals("a", StringUtil.join(",", "a"));
        assertEquals("a,b,c", StringUtil.join(",", "a", "b", "c"));
        assertEquals("ab", StringUtil.join(null, "a", "b"));
        assertEquals("a,,b", StringUtil.join(",", "a", null, "b"));
        assertEquals(",", StringUtil.join(",", new String[]{null, null}));
        assertEquals("a-b", StringUtil.join(new StringBuilder("-"), "a", "b"));
    }

    @Test
    public void trimToEmpty_nullAndWhitespaceEdges() {
        assertEquals("", StringUtil.trimToEmpty(null));
        assertEquals("", StringUtil.trimToEmpty(""));
        assertEquals("", StringUtil.trimToEmpty(" \t\n\r\f"));
        assertEquals("", StringUtil.trimToEmpty("\u3000"));
        assertEquals("\u00A0", StringUtil.trimToEmpty("\u00A0"));
        assertEquals("a b", StringUtil.trimToEmpty(" \u3000a b\t"));
        String exact = "a";
        assertTrue(StringUtil.trimToEmpty(exact) == exact);
    }

    @Test
    public void startsWith_nullAndEmptyPrefix() {
        assertFalse(StringUtil.startsWith(null, "a"));
        assertFalse(StringUtil.startsWith("a", null));
        assertFalse(StringUtil.startsWith(null, null));
        assertTrue(StringUtil.startsWith("", ""));
        assertTrue(StringUtil.startsWith("abc", ""));
        assertTrue(StringUtil.startsWith("abc", "ab"));
        assertFalse(StringUtil.startsWith("abc", "ab "));
        assertFalse(StringUtil.startsWith(" abc", "ab"));
        assertFalse(StringUtil.startsWith("Abc", "ab"));
    }

    @Test
    public void endsWith_nullAndEmptySuffix() {
        assertFalse(StringUtil.endsWith(null, "a"));
        assertFalse(StringUtil.endsWith("a", null));
        assertFalse(StringUtil.endsWith(null, null));
        assertTrue(StringUtil.endsWith("", ""));
        assertTrue(StringUtil.endsWith("abc", ""));
        assertTrue(StringUtil.endsWith("abc", "bc"));
        assertFalse(StringUtil.endsWith("abc", " bc"));
        assertFalse(StringUtil.endsWith("abc ", "bc"));
        assertFalse(StringUtil.endsWith("abC", "bc"));
    }

    @Test
    public void contains_nullAndEmptySearch() {
        assertFalse(StringUtil.contains(null, "a"));
        assertFalse(StringUtil.contains("a", null));
        assertFalse(StringUtil.contains(null, null));
        assertTrue(StringUtil.contains("", ""));
        assertTrue(StringUtil.contains("abc", ""));
        assertTrue(StringUtil.contains("abc", "b"));
        assertFalse(StringUtil.contains("abc", "B"));
        assertFalse(StringUtil.contains("abc", " b"));
        assertFalse(StringUtil.contains("ab c", "bc"));
    }

    @Test
    public void containsIgnoreCase_onlyFoldsAsciiAndDoesNotTrim() {
        assertFalse(StringUtil.containsIgnoreCase(null, "a"));
        assertFalse(StringUtil.containsIgnoreCase("a", null));
        assertFalse(StringUtil.containsIgnoreCase(null, null));
        assertFalse(StringUtil.containsIgnoreCase(null, ""));
        assertTrue(StringUtil.containsIgnoreCase("", ""));
        assertTrue(StringUtil.containsIgnoreCase("abc", ""));
        assertTrue(StringUtil.containsIgnoreCase("AbC", "bc"));
        assertTrue(StringUtil.containsIgnoreCase("abc", "B"));
        assertTrue(StringUtil.containsIgnoreCase("aBcD", "Bc"));
        assertFalse(StringUtil.containsIgnoreCase("aBcD", "BD"));
        assertFalse(StringUtil.containsIgnoreCase("abc", " b"));
        assertFalse(StringUtil.containsIgnoreCase("a", " A"));
        assertTrue(StringUtil.containsIgnoreCase(" abc", "ABC"));
        assertFalse(StringUtil.containsIgnoreCase("abc", "ABCD"));
        assertFalse(StringUtil.containsIgnoreCase("İ", "i"));
        assertFalse(StringUtil.containsIgnoreCase("i", "İ"));
        assertFalse(StringUtil.containsIgnoreCase("Ω", "ω"));
        assertFalse(StringUtil.containsIgnoreCase("ß", "ss"));
        assertFalse(StringUtil.contains("abc", "B"));
    }

    @Test
    public void startsWithIgnoreCase_onlyFoldsAsciiAndDoesNotTrim() {
        assertFalse(StringUtil.startsWithIgnoreCase(null, "a"));
        assertFalse(StringUtil.startsWithIgnoreCase("a", null));
        assertFalse(StringUtil.startsWithIgnoreCase(null, ""));
        assertTrue(StringUtil.startsWithIgnoreCase("", ""));
        assertTrue(StringUtil.startsWithIgnoreCase("abc", ""));
        assertTrue(StringUtil.startsWithIgnoreCase("AbC", "ab"));
        assertTrue(StringUtil.startsWithIgnoreCase("abc", "ABC"));
        assertFalse(StringUtil.startsWithIgnoreCase("abc", "ab "));
        assertFalse(StringUtil.startsWithIgnoreCase(" abc", "ab"));
        assertFalse(StringUtil.startsWithIgnoreCase("abc", "abcd"));
        assertFalse(StringUtil.startsWithIgnoreCase("İstanbul", "i"));
        assertFalse(StringUtil.startsWith("Abc", "ab"));
    }

    @Test
    public void endsWithIgnoreCase_onlyFoldsAsciiAndDoesNotTrim() {
        assertFalse(StringUtil.endsWithIgnoreCase(null, "a"));
        assertFalse(StringUtil.endsWithIgnoreCase("a", null));
        assertFalse(StringUtil.endsWithIgnoreCase(null, null));
        assertFalse(StringUtil.endsWithIgnoreCase(null, ""));
        assertTrue(StringUtil.endsWithIgnoreCase("", ""));
        assertTrue(StringUtil.endsWithIgnoreCase("abc", ""));
        assertTrue(StringUtil.endsWithIgnoreCase("AbC", "bc"));
        assertTrue(StringUtil.endsWithIgnoreCase("abc", "BC"));
        assertFalse(StringUtil.endsWithIgnoreCase("abc", " bc"));
        assertFalse(StringUtil.endsWithIgnoreCase("abc ", "bc"));
        assertFalse(StringUtil.endsWithIgnoreCase("abc", "abcd"));
        assertFalse(StringUtil.endsWithIgnoreCase("abcİ", "i"));
        assertTrue(StringUtil.endsWithIgnoreCase("abcİ", "İ"));
        assertTrue(StringUtil.endsWithIgnoreCase("abcI", "i"));
        assertFalse(StringUtil.endsWithIgnoreCase("Ω", "ω"));
        assertFalse(StringUtil.endsWith("abC", "bc"));
        assertTrue(StringUtil.endsWith("abc", "bc"));
        assertFalse(StringUtil.startsWithIgnoreCase("Abc", "bc"));
    }

    @Test
    public void indexOfIgnoreCase_returnsFirstAsciiMatchWithoutTrimming() {
        assertEquals(-1, StringUtil.indexOfIgnoreCase(null, "a"));
        assertEquals(-1, StringUtil.indexOfIgnoreCase("a", null));
        assertEquals(-1, StringUtil.indexOfIgnoreCase(null, null));
        assertEquals(-1, StringUtil.indexOfIgnoreCase(null, ""));
        assertEquals(0, StringUtil.indexOfIgnoreCase("", ""));
        assertEquals(0, StringUtil.indexOfIgnoreCase("abc", ""));
        assertEquals(1, StringUtil.indexOfIgnoreCase("AbC", "bc"));
        assertEquals(1, StringUtil.indexOfIgnoreCase("abc", "BC"));
        assertEquals(0, StringUtil.indexOfIgnoreCase("aAaA", "aa"));
        assertEquals(1, StringUtil.indexOfIgnoreCase("xAa", "aa"));
        assertEquals(2, StringUtil.indexOfIgnoreCase("xxAbCxxAbC", "abc"));
        assertEquals(1, StringUtil.indexOfIgnoreCase(" abc", "ab"));
        assertEquals(0, StringUtil.indexOfIgnoreCase(" abc", " ab"));
        assertEquals(-1, StringUtil.indexOfIgnoreCase("abc", "bc "));
        assertEquals(1, StringUtil.indexOfIgnoreCase("abc ", "bc"));
        assertEquals(-1, StringUtil.indexOfIgnoreCase("abc", "abcd"));
        assertEquals(-1, StringUtil.indexOfIgnoreCase("İ", "i"));
        assertEquals(-1, StringUtil.indexOfIgnoreCase("i", "İ"));
        assertEquals(0, StringUtil.indexOfIgnoreCase("I", "i"));
        assertEquals(-1, StringUtil.indexOfIgnoreCase("Ω", "ω"));
        assertEquals(-1, StringUtil.indexOfIgnoreCase("ß", "ss"));
        assertTrue(StringUtil.containsIgnoreCase("AbC", "bc"));
        assertFalse(StringUtil.startsWithIgnoreCase("xAbC", "ab"));
    }

    @Test
    public void lastIndexOfIgnoreCase_returnsLastAsciiMatchWithoutTrimming() {
        assertEquals(-1, StringUtil.lastIndexOfIgnoreCase(null, "a"));
        assertEquals(-1, StringUtil.lastIndexOfIgnoreCase("a", null));
        assertEquals(-1, StringUtil.lastIndexOfIgnoreCase(null, null));
        assertEquals(-1, StringUtil.lastIndexOfIgnoreCase(null, ""));
        assertEquals(0, StringUtil.lastIndexOfIgnoreCase("", ""));
        assertEquals(3, StringUtil.lastIndexOfIgnoreCase("abc", ""));
        assertEquals(1, StringUtil.lastIndexOfIgnoreCase("AbC", "bc"));
        assertEquals(1, StringUtil.lastIndexOfIgnoreCase("abc", "BC"));
        assertEquals(2, StringUtil.lastIndexOfIgnoreCase("aAaA", "aa"));
        assertEquals(1, StringUtil.lastIndexOfIgnoreCase("xAa", "aa"));
        assertEquals(7, StringUtil.lastIndexOfIgnoreCase("xxAbCxxAbC", "abc"));
        assertEquals(1, StringUtil.lastIndexOfIgnoreCase(" abc", "ab"));
        assertEquals(0, StringUtil.lastIndexOfIgnoreCase(" abc", " ab"));
        assertEquals(-1, StringUtil.lastIndexOfIgnoreCase("abc", "bc "));
        assertEquals(1, StringUtil.lastIndexOfIgnoreCase("abc ", "bc"));
        assertEquals(-1, StringUtil.lastIndexOfIgnoreCase("abc", "abcd"));
        assertEquals(-1, StringUtil.lastIndexOfIgnoreCase("İ", "i"));
        assertEquals(-1, StringUtil.lastIndexOfIgnoreCase("i", "İ"));
        assertEquals(0, StringUtil.lastIndexOfIgnoreCase("I", "i"));
        assertEquals(-1, StringUtil.lastIndexOfIgnoreCase("Ω", "ω"));
        assertEquals(-1, StringUtil.lastIndexOfIgnoreCase("ß", "ss"));
        assertEquals(0, StringUtil.indexOfIgnoreCase("aAaA", "aa"));
        assertEquals(2, StringUtil.indexOfIgnoreCase("xxAbCxxAbC", "abc"));
        assertEquals(0, StringUtil.indexOfIgnoreCase("abc", ""));
    }

    @Test
    public void padStart_nullReturnsNullAndPadsOnlyWhenShorter() {
        assertNull(StringUtil.padStart(null, 4, '0'));
        assertNull(StringUtil.padStart(null, 0, '0'));
        assertNull(StringUtil.padStart(null, -1, '0'));
        String same = "abc";
        assertSame(same, StringUtil.padStart(same, 3, '0'));
        assertSame(same, StringUtil.padStart(same, 0, '0'));
        assertSame(same, StringUtil.padStart(same, 2, 'x'));
        assertEquals("00abc", StringUtil.padStart("abc", 5, '0'));
        assertEquals("abc", StringUtil.padStart("abc", 5, '0').substring(2));
        assertEquals("xx", StringUtil.padStart("", 2, 'x'));
        assertSame("", StringUtil.padStart("", 0, 'x'));
        assertEquals("00 a", StringUtil.padStart(" a", 4, '0'));
        assertEquals("a ", StringUtil.padStart("a ", 2, '0'));
        assertEquals("0007", StringUtil.padStart("7", 4, '0'));
        try {
            StringUtil.padStart("abc", -1, '0');
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            assertEquals("abc", StringUtil.padStart("abc", 3, '0'));
        }
    }

    @Test
    public void padEnd_nullReturnsNullAndPadsOnlyWhenShorter() {
        assertNull(StringUtil.padEnd(null, 4, '0'));
        assertNull(StringUtil.padEnd(null, 0, '0'));
        assertNull(StringUtil.padEnd(null, -1, '0'));
        String same = "abc";
        assertSame(same, StringUtil.padEnd(same, 3, '0'));
        assertSame(same, StringUtil.padEnd(same, 0, '0'));
        assertSame(same, StringUtil.padEnd(same, 2, 'x'));
        assertEquals("abc00", StringUtil.padEnd("abc", 5, '0'));
        assertEquals("abc", StringUtil.padEnd("abc", 5, '0').substring(0, 3));
        assertEquals("xx", StringUtil.padEnd("", 2, 'x'));
        assertSame("", StringUtil.padEnd("", 0, 'x'));
        assertEquals(" a00", StringUtil.padEnd(" a", 4, '0'));
        assertEquals("a ", StringUtil.padEnd("a ", 2, '0'));
        assertSame("a ", StringUtil.padEnd("a ", 2, '0'));
        assertEquals("7000", StringUtil.padEnd("7", 4, '0'));
        assertEquals("00abc", StringUtil.padStart("abc", 5, '0'));
        try {
            StringUtil.padEnd("abc", -1, '0');
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            assertEquals("abc00", StringUtil.padEnd("abc", 5, '0'));
            assertSame(same, StringUtil.padEnd(same, 3, '0'));
        }
    }
}
