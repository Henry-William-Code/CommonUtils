package com.henry.common.utils.iban;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class IbanUtilTest {

    @Test
    public void isValid_acceptsCaseInsensitiveIbanAndInternalSpaces() {
        assertTrue(IbanUtil.isValid("GB82WEST12345698765432"));
        assertTrue(IbanUtil.isValid("gb82west12345698765432"));
        assertTrue(IbanUtil.isValid("Gb82West12345698765432"));
        assertTrue(IbanUtil.isValid("GB82 WEST 1234 5698 7654 32"));
        assertTrue(IbanUtil.isValid("gb82 west 1234 5698 7654 32"));
        assertTrue(IbanUtil.isValid("GB82  WEST  1234 5698 7654 32"));
        assertTrue(IbanUtil.isValid("G B82WEST12345698765432"));
        assertTrue(IbanUtil.isValid("DE89370400440532013000"));
        assertTrue(IbanUtil.isValid("FR1420041010050500013M02606"));
        assertTrue(IbanUtil.isValid("fr1420041010050500013m02606"));
        assertTrue(IbanUtil.isValid("NO9386011117947"));
        assertEquals(15, "NO9386011117947".length());
        String longest = "ZZ64AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA";
        assertEquals(34, longest.length());
        assertTrue(IbanUtil.isValid(longest));
        assertTrue(IbanUtil.isValid("ZZ64 AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA"));
    }

    @Test
    public void isValid_rejectsNullBlankEdgesIllegalCharactersAndBadCheck() {
        assertFalse(IbanUtil.isValid(null));
        assertFalse(IbanUtil.isValid(""));
        assertFalse(IbanUtil.isValid(" "));
        assertFalse(IbanUtil.isValid("   "));
        assertFalse(IbanUtil.isValid("\t"));
        assertFalse(IbanUtil.isValid(" GB82WEST12345698765432"));
        assertFalse(IbanUtil.isValid("GB82WEST12345698765432 "));
        assertFalse(IbanUtil.isValid(" GB82 WEST 1234 5698 7654 32"));
        assertFalse(IbanUtil.isValid("GB82 WEST 1234 5698 7654 32 "));
        assertFalse(IbanUtil.isValid("\tGB82WEST12345698765432"));
        assertFalse(IbanUtil.isValid("GB82WEST12345698765432\n"));
        assertFalse(IbanUtil.isValid("GB82\tWEST12345698765432"));
        assertFalse(IbanUtil.isValid("GB82\nWEST12345698765432"));
        assertFalse(IbanUtil.isValid("GB82\u00A0WEST12345698765432"));
        assertFalse(IbanUtil.isValid("GB82WEST1234569876543!"));
        assertFalse(IbanUtil.isValid("1282WEST12345698765432"));
        assertFalse(IbanUtil.isValid("GBXXWEST12345698765432"));
        assertFalse(IbanUtil.isValid("GB82WEST12345698765433"));
        assertFalse(IbanUtil.isValid("NO938601111794"));
        assertEquals(14, "NO938601111794".length());
        assertFalse(IbanUtil.isValid("NO93 8601 1117 94"));
        String tooLong = "ZZ64AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA";
        assertEquals(35, tooLong.length());
        assertFalse(IbanUtil.isValid(tooLong));
        assertFalse(IbanUtil.isValid("GB82WEST123456"));
    }

    @Test
    public void normalize_returnsUppercaseWithoutSpacesOnlyWhenValid() {
        assertEquals("GB82WEST12345698765432", IbanUtil.normalize("GB82 WEST 1234 5698 7654 32"));
        assertEquals("GB82WEST12345698765432", IbanUtil.normalize("gb82 west 1234 5698 7654 32"));
        assertEquals("GB82WEST12345698765432", IbanUtil.normalize("GB82  WEST  1234 5698 7654 32"));
        assertEquals("FR1420041010050500013M02606", IbanUtil.normalize("fr1420041010050500013m02606"));
        assertEquals("NO9386011117947", IbanUtil.normalize("NO93 8601 1117 947"));
        assertEquals("ZZ64AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                IbanUtil.normalize("zz64aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"));
        assertTrue(IbanUtil.isValid("GB82WEST12345698765432"));
        assertIllegal(null);
        assertIllegal("");
        assertIllegal(" ");
        assertIllegal("   ");
        assertIllegal(" GB82WEST12345698765432");
        assertIllegal("GB82WEST12345698765432 ");
        assertIllegal("GB82\tWEST12345698765432");
        assertIllegal("GB82\u00A0WEST12345698765432");
        assertIllegal("GB82WEST12345698765433");
        assertIllegal("GB82WEST123456");
        assertIllegal("1282WEST12345698765432");
        assertFalse(IbanUtil.isValid("GB82WEST12345698765433"));
        assertFalse(IbanUtil.isValid(null));
    }

    private static void assertIllegal(String text) {
        try {
            IbanUtil.normalize(text);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            assertFalse(IbanUtil.isValid(text));
        }
    }
}
