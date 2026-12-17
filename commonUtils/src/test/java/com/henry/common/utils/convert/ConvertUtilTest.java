package com.henry.common.utils.convert;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ConvertUtilTest {

    @Test
    public void parseInt_parsesTrimmedDecimalAndKeepsSign() {
        assertEquals(12, ConvertUtil.parseInt("12", -1));
        assertEquals(12, ConvertUtil.parseInt("  12\t", -1));
        assertEquals(12, ConvertUtil.parseInt("+12", -1));
        assertEquals(-12, ConvertUtil.parseInt("-12", 0));
        assertEquals(7, ConvertUtil.parseInt("007", -1));
        assertEquals(0, ConvertUtil.parseInt("-0", -1));
        assertEquals(Integer.MAX_VALUE, ConvertUtil.parseInt("2147483647", 0));
        assertEquals(Integer.MIN_VALUE, ConvertUtil.parseInt("-2147483648", 0));
    }

    @Test
    public void parseInt_returnsDefaultForBlankFormatAndOverflow() {
        assertEquals(9, ConvertUtil.parseInt(null, 9));
        assertEquals(9, ConvertUtil.parseInt("", 9));
        assertEquals(9, ConvertUtil.parseInt(" \t\n", 9));
        assertEquals(9, ConvertUtil.parseInt("\u3000", 9));
        assertEquals(9, ConvertUtil.parseInt("\u00A0", 9));
        assertEquals(9, ConvertUtil.parseInt("12.0", 9));
        assertEquals(9, ConvertUtil.parseInt("1 2", 9));
        assertEquals(9, ConvertUtil.parseInt("0x10", 9));
        assertEquals(9, ConvertUtil.parseInt("+", 9));
        assertEquals(9, ConvertUtil.parseInt("-", 9));
        assertEquals(9, ConvertUtil.parseInt("2147483648", 9));
        assertEquals(9, ConvertUtil.parseInt("-2147483649", 9));
        assertEquals(9, ConvertUtil.parseInt("１２", 9));
    }

    @Test
    public void parseLong_coversRangeAndSameFailures() {
        assertEquals(12L, ConvertUtil.parseLong("  +12 ", -1L));
        assertEquals(Long.MAX_VALUE, ConvertUtil.parseLong("9223372036854775807", 0L));
        assertEquals(Long.MIN_VALUE, ConvertUtil.parseLong("-9223372036854775808", 0L));
        assertEquals(3L, ConvertUtil.parseLong(null, 3L));
        assertEquals(3L, ConvertUtil.parseLong("  ", 3L));
        assertEquals(3L, ConvertUtil.parseLong("9223372036854775808", 3L));
        assertEquals(3L, ConvertUtil.parseLong("-9223372036854775809", 3L));
        assertEquals(3L, ConvertUtil.parseLong("12a", 3L));
        assertEquals(0L, ConvertUtil.parseLong("0", 3L));
    }

    @Test
    public void parseBoolean_acceptsOnlyTrueAndFalse() {
        assertTrue(ConvertUtil.parseBoolean("true", false));
        assertTrue(ConvertUtil.parseBoolean(" TRUE ", false));
        assertFalse(ConvertUtil.parseBoolean("false", true));
        assertFalse(ConvertUtil.parseBoolean("FaLsE", true));
        assertTrue(ConvertUtil.parseBoolean(null, true));
        assertFalse(ConvertUtil.parseBoolean("", false));
        assertFalse(ConvertUtil.parseBoolean(" \t", false));
        assertTrue(ConvertUtil.parseBoolean("yes", true));
        assertFalse(ConvertUtil.parseBoolean("1", false));
        assertFalse(ConvertUtil.parseBoolean("0", false));
        assertTrue(ConvertUtil.parseBoolean("tr ue", true));
        assertTrue(ConvertUtil.parseBoolean("真", true));
    }

    @Test
    public void parseDouble_acceptsFiniteDecimalAndExponent() {
        assertEquals(12.5, ConvertUtil.parseDouble("12.5", -1), 0);
        assertEquals(1.25, ConvertUtil.parseDouble(" +1.25 ", -1), 0);
        assertEquals(-0.5, ConvertUtil.parseDouble("-.5", 9), 0);
        assertEquals(150, ConvertUtil.parseDouble("1.5e2", -1), 0);
        assertEquals(0.015, ConvertUtil.parseDouble("1.5E-2", -1), 0);
        assertEquals(0, ConvertUtil.parseDouble("1e-400", 9), 0);
    }

    @Test
    public void parseDouble_returnsDefaultForBlankIllegalAndNonFinite() {
        assertEquals(9, ConvertUtil.parseDouble(null, 9), 0);
        assertEquals(9, ConvertUtil.parseDouble("", 9), 0);
        assertEquals(9, ConvertUtil.parseDouble(" \t", 9), 0);
        assertEquals(9, ConvertUtil.parseDouble("1,5", 9), 0);
        assertEquals(9, ConvertUtil.parseDouble("1.2.3", 9), 0);
        assertEquals(9, ConvertUtil.parseDouble("0x1.0p1", 9), 0);
        assertEquals(9, ConvertUtil.parseDouble("NaN", 9), 0);
        assertEquals(9, ConvertUtil.parseDouble("+Infinity", 9), 0);
        assertEquals(9, ConvertUtil.parseDouble("-infinity", 9), 0);
        assertEquals(9, ConvertUtil.parseDouble("1e309", 9), 0);
        assertEquals(9, ConvertUtil.parseDouble("１.５", 9), 0);
        assertEquals(9, ConvertUtil.parseDouble("1 .5", 9), 0);
    }

    @Test
    public void parseFloat_acceptsFiniteValuesAndRejectsOverflow() {
        assertEquals(1.5f, ConvertUtil.parseFloat(" 1.5 ", -1f), 0f);
        assertEquals(150f, ConvertUtil.parseFloat("1.5e2", -1f), 0f);
        assertEquals(-1f, ConvertUtil.parseFloat(null, -1f), 0f);
        assertEquals(-1f, ConvertUtil.parseFloat("NaN", -1f), 0f);
        assertEquals(-1f, ConvertUtil.parseFloat("1e39", -1f), 0f);
        assertEquals(-1f, ConvertUtil.parseFloat("0x1.0p1", -1f), 0f);
        assertEquals(12.5, ConvertUtil.parseDouble("12.5", -1), 0);
    }

    @Test
    public void isInt_matchesParseIntRulesWithoutDefault() {
        assertFalse(ConvertUtil.isInt(null));
        assertFalse(ConvertUtil.isInt(""));
        assertFalse(ConvertUtil.isInt(" \t"));
        assertTrue(ConvertUtil.isInt("  +12\t"));
        assertTrue(ConvertUtil.isInt("-12"));
        assertTrue(ConvertUtil.isInt(String.valueOf(Integer.MIN_VALUE)));
        assertTrue(ConvertUtil.isInt(String.valueOf(Integer.MAX_VALUE)));
        assertFalse(ConvertUtil.isInt("2147483648"));
        assertFalse(ConvertUtil.isInt("-2147483649"));
        assertFalse(ConvertUtil.isInt("1.0"));
        assertFalse(ConvertUtil.isInt("0x10"));
        assertFalse(ConvertUtil.isInt("1 2"));
        assertFalse(ConvertUtil.isInt("+"));
    }

    @Test
    public void isLong_matchesParseLongRulesWithoutDefault() {
        assertFalse(ConvertUtil.isLong(null));
        assertFalse(ConvertUtil.isLong(""));
        assertFalse(ConvertUtil.isLong(" \t"));
        assertTrue(ConvertUtil.isLong("  +12\t"));
        assertTrue(ConvertUtil.isLong("-12"));
        assertTrue(ConvertUtil.isLong("2147483648"));
        assertFalse(ConvertUtil.isInt("2147483648"));
        assertTrue(ConvertUtil.isLong(String.valueOf(Long.MIN_VALUE)));
        assertTrue(ConvertUtil.isLong(String.valueOf(Long.MAX_VALUE)));
        assertFalse(ConvertUtil.isLong("9223372036854775808"));
        assertFalse(ConvertUtil.isLong("-9223372036854775809"));
        assertFalse(ConvertUtil.isLong("1.0"));
        assertFalse(ConvertUtil.isLong("0x10"));
        assertFalse(ConvertUtil.isLong("+"));
    }

    @Test
    public void isDouble_matchesParseDoubleRulesWithoutDefault() {
        assertFalse(ConvertUtil.isDouble(null));
        assertFalse(ConvertUtil.isDouble(""));
        assertFalse(ConvertUtil.isDouble(" \t"));
        assertTrue(ConvertUtil.isDouble("  +12\t"));
        assertTrue(ConvertUtil.isDouble("-12"));
        assertTrue(ConvertUtil.isDouble("12.5"));
        assertTrue(ConvertUtil.isDouble(" +1.25 "));
        assertTrue(ConvertUtil.isDouble("-.5"));
        assertTrue(ConvertUtil.isDouble("1.5e2"));
        assertTrue(ConvertUtil.isDouble("1.5E-2"));
        assertTrue(ConvertUtil.isDouble("1e+2"));
        assertTrue(ConvertUtil.isDouble("  -0.0 "));
        assertTrue(ConvertUtil.isDouble("1e-400"));
        assertFalse(ConvertUtil.isDouble("NaN"));
        assertFalse(ConvertUtil.isDouble("+Infinity"));
        assertFalse(ConvertUtil.isDouble("-infinity"));
        assertFalse(ConvertUtil.isDouble("Infinity"));
        assertFalse(ConvertUtil.isDouble("1e309"));
        assertFalse(ConvertUtil.isDouble("1,5"));
        assertFalse(ConvertUtil.isDouble("1,000"));
        assertFalse(ConvertUtil.isDouble("1.2.3"));
        assertFalse(ConvertUtil.isDouble("0x1.0p1"));
        assertFalse(ConvertUtil.isDouble("１.５"));
        assertFalse(ConvertUtil.isDouble("1 .5"));
        assertFalse(ConvertUtil.isDouble("."));
        assertFalse(ConvertUtil.isDouble("+"));
        assertFalse(ConvertUtil.isDouble("1e"));
        assertFalse(ConvertUtil.isInt("1.5"));
        assertFalse(ConvertUtil.isLong("1.5"));
        assertTrue(ConvertUtil.isDouble("1.5"));
        assertEquals(9, ConvertUtil.parseDouble("NaN", 9), 0);
        assertEquals(150, ConvertUtil.parseDouble("1.5e2", -1), 0);
        assertEquals(0, ConvertUtil.parseDouble("1e-400", 9), 0);
    }

    @Test
    public void isFloat_matchesParseFloatRulesWithoutDefault() {
        assertFalse(ConvertUtil.isFloat(null));
        assertFalse(ConvertUtil.isFloat(""));
        assertFalse(ConvertUtil.isFloat(" \t"));
        assertTrue(ConvertUtil.isFloat("  +12\t"));
        assertTrue(ConvertUtil.isFloat("-12"));
        assertTrue(ConvertUtil.isFloat("12.5"));
        assertTrue(ConvertUtil.isFloat(" +1.25 "));
        assertTrue(ConvertUtil.isFloat("-.5"));
        assertTrue(ConvertUtil.isFloat("1.5e2"));
        assertTrue(ConvertUtil.isFloat("1.5E-2"));
        assertTrue(ConvertUtil.isFloat("1e+2"));
        assertTrue(ConvertUtil.isFloat("  -0.0 "));
        assertTrue(ConvertUtil.isFloat("1e-50"));
        assertTrue(ConvertUtil.isFloat("1e-400"));
        assertTrue(ConvertUtil.isFloat(String.valueOf(Float.MAX_VALUE)));
        assertTrue(ConvertUtil.isFloat(String.valueOf(-Float.MAX_VALUE)));
        assertTrue(ConvertUtil.isFloat("1e38"));
        assertFalse(ConvertUtil.isFloat("NaN"));
        assertFalse(ConvertUtil.isFloat("+Infinity"));
        assertFalse(ConvertUtil.isFloat("-infinity"));
        assertFalse(ConvertUtil.isFloat("Infinity"));
        assertFalse(ConvertUtil.isFloat("1e39"));
        assertFalse(ConvertUtil.isFloat("-1e39"));
        assertFalse(ConvertUtil.isFloat("1e+39"));
        assertFalse(ConvertUtil.isFloat("1e309"));
        assertFalse(ConvertUtil.isFloat("1,5"));
        assertFalse(ConvertUtil.isFloat("1,000"));
        assertFalse(ConvertUtil.isFloat("1.2.3"));
        assertFalse(ConvertUtil.isFloat("0x1.0p1"));
        assertFalse(ConvertUtil.isFloat("１.５"));
        assertFalse(ConvertUtil.isFloat("1 .5"));
        assertFalse(ConvertUtil.isFloat("."));
        assertFalse(ConvertUtil.isFloat("+"));
        assertFalse(ConvertUtil.isFloat("1e"));
        assertTrue(ConvertUtil.isDouble("1e39"));
        assertFalse(ConvertUtil.isFloat("1e39"));
        assertEquals(-1f, ConvertUtil.parseFloat("1e39", -1f), 0f);
        assertEquals(-1f, ConvertUtil.parseFloat("NaN", -1f), 0f);
        assertEquals(0f, ConvertUtil.parseFloat("1e-50", -1f), 0f);
        assertTrue(ConvertUtil.isDouble("1.5"));
    }

    @Test
    public void isBoolean_matchesParseBooleanWordsOnly() {
        assertFalse(ConvertUtil.isBoolean(null));
        assertFalse(ConvertUtil.isBoolean(""));
        assertFalse(ConvertUtil.isBoolean(" \t"));
        assertFalse(ConvertUtil.isBoolean("\n"));
        assertTrue(ConvertUtil.isBoolean("true"));
        assertTrue(ConvertUtil.isBoolean("TRUE"));
        assertTrue(ConvertUtil.isBoolean("False"));
        assertTrue(ConvertUtil.isBoolean("FaLsE"));
        assertTrue(ConvertUtil.isBoolean(" false "));
        assertTrue(ConvertUtil.isBoolean("true "));
        assertTrue(ConvertUtil.isBoolean("\tTRUE\n"));
        assertFalse(ConvertUtil.isBoolean("1"));
        assertFalse(ConvertUtil.isBoolean("0"));
        assertFalse(ConvertUtil.isBoolean("yes"));
        assertFalse(ConvertUtil.isBoolean("no"));
        assertFalse(ConvertUtil.isBoolean("YES"));
        assertFalse(ConvertUtil.isBoolean("truee"));
        assertFalse(ConvertUtil.isBoolean("tr ue"));
        assertFalse(ConvertUtil.isBoolean("真"));
        assertFalse(ConvertUtil.isBoolean("\u00A0true"));
        assertFalse(ConvertUtil.isBoolean("\u00A0"));
        assertTrue(ConvertUtil.parseBoolean(" TRUE ", false));
        assertTrue(ConvertUtil.parseBoolean("yes", true));
        assertFalse(ConvertUtil.parseBoolean("1", false));
        assertTrue(ConvertUtil.parseBoolean("0", true));
        assertFalse(ConvertUtil.parseBoolean("0", false));
        assertTrue(ConvertUtil.parseBoolean(null, true));
        assertFalse(ConvertUtil.isBoolean("yes"));
    }

    @Test
    public void isShort_matchesIntRulesInsideShortRange() {
        assertFalse(ConvertUtil.isShort(null));
        assertFalse(ConvertUtil.isShort(""));
        assertFalse(ConvertUtil.isShort(" \t"));
        assertTrue(ConvertUtil.isShort("  +12\t"));
        assertTrue(ConvertUtil.isShort("-12"));
        assertTrue(ConvertUtil.isShort(String.valueOf(Short.MIN_VALUE)));
        assertTrue(ConvertUtil.isShort(String.valueOf(Short.MAX_VALUE)));
        assertFalse(ConvertUtil.isShort("32768"));
        assertFalse(ConvertUtil.isShort("-32769"));
        assertTrue(ConvertUtil.isInt("32768"));
        assertFalse(ConvertUtil.isShort("1.0"));
        assertFalse(ConvertUtil.isShort("+"));
    }

    @Test
    public void isByte_matchesDecimalRulesInsideByteRange() {
        assertFalse(ConvertUtil.isByte(null));
        assertFalse(ConvertUtil.isByte(""));
        assertTrue(ConvertUtil.isByte("  +12\t"));
        assertTrue(ConvertUtil.isByte("-128"));
        assertTrue(ConvertUtil.isByte("127"));
        assertFalse(ConvertUtil.isByte("128"));
        assertFalse(ConvertUtil.isByte("-129"));
        assertTrue(ConvertUtil.isShort("128"));
        assertFalse(ConvertUtil.isByte("1.0"));
    }
}