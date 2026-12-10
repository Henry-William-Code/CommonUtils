package com.henry.common.utils.e164;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class E164UtilTest {

    @Test
    public void isValid_requiresPlusAndEightToFifteenDigits() {
        assertTrue(E164Util.isValid("+12345678"));
        assertTrue(E164Util.isValid("+123456789012345"));
        assertEquals("12345678", E164Util.digits("+12345678"));
        assertEquals("123456789012345", E164Util.digits("+123456789012345"));
        assertFalse(E164Util.isValid(null));
        assertFalse(E164Util.isValid(""));
        assertFalse(E164Util.isValid("12345678"));
        assertFalse(E164Util.isValid("+1234567"));
        assertFalse(E164Util.isValid("+1234567890123456"));
        assertFalse(E164Util.isValid("+012345678"));
        assertFalse(E164Util.isValid("+12345678 "));
        assertFalse(E164Util.isValid(" +12345678"));
        assertFalse(E164Util.isValid("+123-45678"));
        assertFalse(E164Util.isValid("+1 (234) 5678"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void digits_rejectsInvalidText() {
        E164Util.digits("+012345678");
    }
}
