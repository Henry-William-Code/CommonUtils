package com.henry.common.utils.bic;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class BicUtilTest {

    @Test
    public void isValid_acceptsEightOrElevenCharactersAndInternalSpaces() {
        assertTrue(BicUtil.isValid("DEUTDEFF"));
        assertTrue(BicUtil.isValid("deutdeff"));
        assertTrue(BicUtil.isValid("DeutDeFf"));
        assertTrue(BicUtil.isValid("DEUT DE FF"));
        assertTrue(BicUtil.isValid("deut de ff"));
        assertTrue(BicUtil.isValid("DEUT  DEFF"));
        assertTrue(BicUtil.isValid("D EUTDEFF"));
        assertTrue(BicUtil.isValid("DEUTDEFF500"));
        assertTrue(BicUtil.isValid("deut de ff 500"));
        assertTrue(BicUtil.isValid("DEUTDEFFXXX"));
        assertTrue(BicUtil.isValid("DEUT DE FF XXX"));
        assertTrue(BicUtil.isValid("CHASUS33"));
        assertTrue(BicUtil.isValid("BARCGB22"));
        assertTrue(BicUtil.isValid("BNPAFRPP"));
        assertTrue(BicUtil.isValid("BNPAFRPPXXX"));
        assertTrue(BicUtil.isValid("DEUTDE2F"));
        assertTrue(BicUtil.isValid("DEUTDEA0"));
        assertTrue(BicUtil.isValid("DEUTDEA1"));
        assertTrue(BicUtil.isValid("DEUTDFFF"));
        assertTrue(BicUtil.isValid("DEUTDEFF50A"));
        assertEquals(8, BicUtil.normalize("deut de ff").length());
        assertEquals(11, BicUtil.normalize("DEUTDEFFXXX").length());
    }

    @Test
    public void isValid_rejectsNullBlankEdgesIllegalStructureAndIban() {
        assertFalse(BicUtil.isValid(null));
        assertFalse(BicUtil.isValid(""));
        assertFalse(BicUtil.isValid(" "));
        assertFalse(BicUtil.isValid("   "));
        assertFalse(BicUtil.isValid("\t"));
        assertFalse(BicUtil.isValid(" DEUTDEFF"));
        assertFalse(BicUtil.isValid("DEUTDEFF "));
        assertFalse(BicUtil.isValid(" DEUT DE FF"));
        assertFalse(BicUtil.isValid("DEUT DE FF "));
        assertFalse(BicUtil.isValid("\tDEUTDEFF"));
        assertFalse(BicUtil.isValid("DEUTDEFF\n"));
        assertFalse(BicUtil.isValid("DEUT\tDEFF"));
        assertFalse(BicUtil.isValid("DEUT\nDEFF"));
        assertFalse(BicUtil.isValid("DEUT\u00A0DEFF"));
        assertFalse(BicUtil.isValid("DEUTDEFF!"));
        assertFalse(BicUtil.isValid("1234DEFF"));
        assertFalse(BicUtil.isValid("DEUT12FF"));
        assertFalse(BicUtil.isValid("DEUTDE0F"));
        assertFalse(BicUtil.isValid("DEUTDE1F"));
        assertFalse(BicUtil.isValid("deutde0f"));
        assertFalse(BicUtil.isValid("DEUTDEFFX"));
        assertFalse(BicUtil.isValid("DEUTDEFFXX"));
        assertFalse(BicUtil.isValid("DEUTDEF"));
        assertFalse(BicUtil.isValid("DEUTDEFFXXXX"));
        assertFalse(BicUtil.isValid("GB82WEST12345698765432"));
        assertFalse(BicUtil.isValid("GB82 WEST 1234 5698 7654 32"));
    }

    @Test
    public void normalize_returnsUppercaseWithoutSpacesAndKeepsLength() {
        assertEquals("DEUTDEFF", BicUtil.normalize("DEUT DE FF"));
        assertEquals("DEUTDEFF", BicUtil.normalize("deut de ff"));
        assertEquals("DEUTDEFF", BicUtil.normalize("DEUT  DEFF"));
        assertEquals("DEUTDEFF500", BicUtil.normalize("deut de ff 500"));
        assertEquals("DEUTDEFFXXX", BicUtil.normalize("deut de ff xxx"));
        assertEquals("DEUTDEFF", BicUtil.normalize("DEUTDEFF"));
        assertEquals("DEUTDEA0", BicUtil.normalize("deutdea0"));
        assertEquals("CHASUS33", BicUtil.normalize("chas us 33"));
        assertTrue(BicUtil.isValid("DEUTDEFF"));
        assertIllegal(null);
        assertIllegal("");
        assertIllegal(" ");
        assertIllegal("   ");
        assertIllegal(" DEUTDEFF");
        assertIllegal("DEUTDEFF ");
        assertIllegal("DEUT\tDEFF");
        assertIllegal("DEUT\u00A0DEFF");
        assertIllegal("DEUTDE0F");
        assertIllegal("DEUTDE1F");
        assertIllegal("1234DEFF");
        assertIllegal("DEUTDEFFX");
        assertIllegal("GB82WEST12345698765432");
        assertFalse(BicUtil.isValid("DEUTDE0F"));
        assertFalse(BicUtil.isValid(null));
    }

    private static void assertIllegal(String text) {
        try {
            BicUtil.normalize(text);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            assertFalse(BicUtil.isValid(text));
        }
    }
}
