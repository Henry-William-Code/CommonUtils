package com.henry.common.utils.mac;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class MacUtilTest {

    @Test
    public void isValid_acceptsColonDashOrPlainHex() {
        assertTrue(MacUtil.isValid("aa:bb:cc:dd:ee:ff"));
        assertTrue(MacUtil.isValid("AA-BB-CC-DD-EE-FF"));
        assertTrue(MacUtil.isValid("aabbccddeeff"));
        assertTrue(MacUtil.isValid("Aa:Bb:Cc:Dd:Ee:Ff"));
        assertFalse(MacUtil.isValid(null));
        assertFalse(MacUtil.isValid(""));
        assertFalse(MacUtil.isValid(" \t"));
        assertFalse(MacUtil.isValid(" aa:bb:cc:dd:ee:ff"));
        assertFalse(MacUtil.isValid("aa:bb:cc:dd:ee:ff "));
        assertFalse(MacUtil.isValid("aa:bb:cc:dd:ee"));
        assertFalse(MacUtil.isValid("aa:bb:cc:dd:ee:ff:11"));
        assertFalse(MacUtil.isValid("aa::bb:cc:dd:ee:ff"));
        assertFalse(MacUtil.isValid("aa:bb-cc:dd:ee:ff"));
        assertFalse(MacUtil.isValid("aa:bb:cc:dd:ee:fg"));
        assertFalse(MacUtil.isValid("aabbccddee"));
        assertFalse(MacUtil.isValid("aabbccddeeff00"));
    }

    @Test
    public void normalize_usesLowercaseColons() {
        assertEquals("aa:bb:cc:dd:ee:ff", MacUtil.normalize("AA-BB-CC-DD-EE-FF"));
        assertEquals("aa:bb:cc:dd:ee:ff", MacUtil.normalize("aabbccddeeff"));
        assertEquals("aa:bb:cc:dd:ee:ff", MacUtil.normalize("aa:bb:cc:dd:ee:ff"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void normalize_rejectsInvalidText() {
        MacUtil.normalize("aa:bb:cc:dd:ee:ff ");
    }

    @Test
    public void isMulticast_readsTheGroupBit() {
        assertTrue(MacUtil.isMulticast("ff:ff:ff:ff:ff:ff"));
        assertTrue(MacUtil.isMulticast("FF-FF-FF-FF-FF-FF"));
        assertTrue(MacUtil.isMulticast("ffffffffffff"));
        assertTrue(MacUtil.isMulticast("01:00:5e:00:00:01"));
        assertTrue(MacUtil.isMulticast("01:00:5E:00:00:01"));
        assertTrue(MacUtil.isMulticast("33:33:00:00:00:01"));
        assertTrue(MacUtil.isMulticast("03:00:00:00:00:00"));
        assertTrue(MacUtil.isMulticast("ab:bb:cc:dd:ee:ff"));
        assertFalse(MacUtil.isMulticast("00:00:00:00:00:00"));
        assertFalse(MacUtil.isMulticast("00:11:22:33:44:55"));
        assertFalse(MacUtil.isMulticast("02:00:00:00:00:00"));
        assertFalse(MacUtil.isMulticast("aa:bb:cc:dd:ee:ff"));
        assertFalse(MacUtil.isMulticast("FE:FF:FF:FF:FF:FF"));
        assertFalse(MacUtil.isMulticast(null));
        assertFalse(MacUtil.isMulticast(""));
        assertFalse(MacUtil.isMulticast(" \t"));
        assertFalse(MacUtil.isMulticast(" ff:ff:ff:ff:ff:ff"));
        assertFalse(MacUtil.isMulticast("ff:ff:ff:ff:ff:ff "));
        assertFalse(MacUtil.isMulticast("ff:ff:ff:ff:ff"));
        assertFalse(MacUtil.isMulticast("ff:ff:ff:ff:ff:ff:ff"));
        assertFalse(MacUtil.isMulticast("ff:ff:ff:ff:ff:fg"));
        assertFalse(MacUtil.isMulticast("ff:ff:ff:ff:ff-ff"));
        assertTrue(MacUtil.isValid("02:00:00:00:00:00"));
        assertTrue(MacUtil.isValid("ff:ff:ff:ff:ff:ff"));
        assertEquals("01:00:5e:00:00:01", MacUtil.normalize("01-00-5E-00-00-01"));
        assertEquals("aa:bb:cc:dd:ee:ff", MacUtil.normalize("AA:BB:CC:DD:EE:FF"));
    }

    @Test
    public void isLocallyAdministered_usesTheSecondBit() {
        assertTrue(MacUtil.isLocallyAdministered("02:00:00:00:00:00"));
        assertTrue(MacUtil.isLocallyAdministered("02-00-00-00-00-00"));
        assertTrue(MacUtil.isLocallyAdministered("03:00:00:00:00:00"));
        assertTrue(MacUtil.isLocallyAdministered("ff:ff:ff:ff:ff:ff"));
        assertFalse(MacUtil.isLocallyAdministered("01:00:00:00:00:00"));
        assertFalse(MacUtil.isLocallyAdministered("00:00:00:00:00:00"));
        assertFalse(MacUtil.isLocallyAdministered(null));
        assertFalse(MacUtil.isLocallyAdministered(""));
        assertFalse(MacUtil.isLocallyAdministered(" 02:00:00:00:00:00"));
        assertTrue(MacUtil.isMulticast("01:00:00:00:00:00"));
        assertFalse(MacUtil.isMulticast("02:00:00:00:00:00"));
    }
}
