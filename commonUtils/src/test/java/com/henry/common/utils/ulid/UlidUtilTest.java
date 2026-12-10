package com.henry.common.utils.ulid;

import org.junit.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class UlidUtilTest {

    @Test
    public void random_usesCanonicalCrockfordText() {
        Set<String> seen = new HashSet<String>();
        for (int i = 0; i < 20; i++) {
            String value = UlidUtil.random();
            assertTrue(UlidUtil.isValid(value));
            assertTrue(value.length() == 26);
            assertTrue(value.equals(value.toUpperCase()));
            assertTrue(value.charAt(0) >= '0' && value.charAt(0) <= '7');
            assertTrue(seen.add(value));
        }
    }

    @Test
    public void isValid_rejectsLengthCaseAliasesAndHighTimestamp() {
        assertTrue(UlidUtil.isValid("00000000000000000000000000"));
        assertTrue(UlidUtil.isValid("01aryz6s410000000000000000"));
        assertTrue(UlidUtil.isValid("01aryz6s410000000000000000".toLowerCase()));
        assertFalse(UlidUtil.isValid(null));
        assertFalse(UlidUtil.isValid(""));
        assertFalse(UlidUtil.isValid("0000000000000000000000000"));
        assertFalse(UlidUtil.isValid("000000000000000000000000000"));
        assertFalse(UlidUtil.isValid("80000000000000000000000000"));
        assertFalse(UlidUtil.isValid("I0000000000000000000000000"));
        assertFalse(UlidUtil.isValid("L0000000000000000000000000"));
        assertFalse(UlidUtil.isValid("O0000000000000000000000000"));
        assertFalse(UlidUtil.isValid("U0000000000000000000000000"));
        assertFalse(UlidUtil.isValid(" 00000000000000000000000000"));
        assertFalse(UlidUtil.isValid("00000000-0000-0000-0000-000000"));
    }
}
