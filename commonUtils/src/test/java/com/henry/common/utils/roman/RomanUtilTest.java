package com.henry.common.utils.roman;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class RomanUtilTest {

    @Test
    public void toRoman_usesStandardSubtractiveForm() {
        assertEquals("I", RomanUtil.toRoman(1));
        assertEquals("II", RomanUtil.toRoman(2));
        assertEquals("III", RomanUtil.toRoman(3));
        assertEquals("IV", RomanUtil.toRoman(4));
        assertEquals("V", RomanUtil.toRoman(5));
        assertEquals("VI", RomanUtil.toRoman(6));
        assertEquals("IX", RomanUtil.toRoman(9));
        assertEquals("X", RomanUtil.toRoman(10));
        assertEquals("XI", RomanUtil.toRoman(11));
        assertEquals("XIV", RomanUtil.toRoman(14));
        assertEquals("XL", RomanUtil.toRoman(40));
        assertEquals("XLIV", RomanUtil.toRoman(44));
        assertEquals("XLIX", RomanUtil.toRoman(49));
        assertEquals("L", RomanUtil.toRoman(50));
        assertEquals("XC", RomanUtil.toRoman(90));
        assertEquals("XCIX", RomanUtil.toRoman(99));
        assertEquals("C", RomanUtil.toRoman(100));
        assertEquals("CD", RomanUtil.toRoman(400));
        assertEquals("CDXLIV", RomanUtil.toRoman(444));
        assertEquals("D", RomanUtil.toRoman(500));
        assertEquals("CM", RomanUtil.toRoman(900));
        assertEquals("CMXCIX", RomanUtil.toRoman(999));
        assertEquals("M", RomanUtil.toRoman(1000));
        assertEquals("MCMXC", RomanUtil.toRoman(1990));
        assertEquals("MCMXCIV", RomanUtil.toRoman(1994));
        assertEquals("MMMDCCCLXXXVIII", RomanUtil.toRoman(3888));
        assertEquals("MMMCMXCIX", RomanUtil.toRoman(3999));
    }

    @Test
    public void toRoman_rejectsOutOfRange() {
        assertOutOfRange(0);
        assertOutOfRange(-1);
        assertOutOfRange(4000);
        assertOutOfRange(4001);
        assertOutOfRange(Integer.MIN_VALUE);
        assertOutOfRange(Integer.MAX_VALUE);
    }

    @Test
    public void parse_acceptsOnlyCanonicalUppercase() {
        assertEquals(1, RomanUtil.parse("I"));
        assertEquals(3, RomanUtil.parse("III"));
        assertEquals(4, RomanUtil.parse("IV"));
        assertEquals(8, RomanUtil.parse("VIII"));
        assertEquals(9, RomanUtil.parse("IX"));
        assertEquals(12, RomanUtil.parse("XII"));
        assertEquals(40, RomanUtil.parse("XL"));
        assertEquals(44, RomanUtil.parse("XLIV"));
        assertEquals(49, RomanUtil.parse("XLIX"));
        assertEquals(90, RomanUtil.parse("XC"));
        assertEquals(99, RomanUtil.parse("XCIX"));
        assertEquals(110, RomanUtil.parse("CX"));
        assertEquals(400, RomanUtil.parse("CD"));
        assertEquals(444, RomanUtil.parse("CDXLIV"));
        assertEquals(900, RomanUtil.parse("CM"));
        assertEquals(999, RomanUtil.parse("CMXCIX"));
        assertEquals(1009, RomanUtil.parse("MIX"));
        assertEquals(1100, RomanUtil.parse("MC"));
        assertEquals(1900, RomanUtil.parse("MCM"));
        assertEquals(1990, RomanUtil.parse("MCMXC"));
        assertEquals(1994, RomanUtil.parse("MCMXCIV"));
        assertEquals(3888, RomanUtil.parse("MMMDCCCLXXXVIII"));
        assertEquals(3999, RomanUtil.parse("MMMCMXCIX"));
        assertEquals("MCMXCIV", RomanUtil.toRoman(RomanUtil.parse("MCMXCIV")));
        assertEquals("CDXLIV", RomanUtil.toRoman(RomanUtil.parse("CDXLIV")));
    }

    @Test
    public void parse_roundTripsEveryValueInRange() {
        for (int value = 1; value <= 3999; value++) {
            String roman = RomanUtil.toRoman(value);
            assertEquals(value, RomanUtil.parse(roman));
            assertEquals(roman, RomanUtil.toRoman(RomanUtil.parse(roman)));
        }
    }

    @Test
    public void parse_rejectsEmptyLowercaseAndNonCanonical() {
        assertEmpty(null);
        assertEmpty("");
        assertInvalid(" ");
        assertInvalid("\t");
        assertInvalid("\n");
        assertInvalid(" III");
        assertInvalid("III ");
        assertInvalid("III\n");
        assertInvalid("I II");
        assertInvalid("xiv");
        assertInvalid("Xiv");
        assertInvalid("Iv");
        assertInvalid("IIII");
        assertInvalid("VIIII");
        assertInvalid("XXXX");
        assertInvalid("CCCC");
        assertInvalid("MMMM");
        assertInvalid("VV");
        assertInvalid("LL");
        assertInvalid("DD");
        assertInvalid("IL");
        assertInvalid("IC");
        assertInvalid("IM");
        assertInvalid("VX");
        assertInvalid("LC");
        assertInvalid("DM");
        assertInvalid("IIX");
        assertInvalid("IXI");
        assertInvalid("IVI");
        assertInvalid("XCX");
        assertInvalid("CDC");
        assertInvalid("DCD");
        assertInvalid("CMC");
        assertInvalid("CMCM");
        assertInvalid("VIV");
        assertInvalid("IM");
        assertInvalid("XM");
        assertInvalid("0");
        assertInvalid("1");
        assertInvalid("IVIV");
        assertInvalid("\u2160");
        assertInvalid("Ｉ");
    }

    private static void assertOutOfRange(int value) {
        try {
            RomanUtil.toRoman(value);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            assertEquals("roman is out of range", expected.getMessage());
        }
    }

    private static void assertEmpty(String text) {
        try {
            RomanUtil.parse(text);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            assertEquals("roman is empty", expected.getMessage());
        }
    }

    private static void assertInvalid(String text) {
        try {
            RomanUtil.parse(text);
            fail("expected IllegalArgumentException for " + text);
        } catch (IllegalArgumentException expected) {
            assertEquals("roman is invalid", expected.getMessage());
        }
    }
}
