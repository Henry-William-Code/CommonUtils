package com.henry.common.utils.gtin;

import com.henry.common.utils.isbn.IsbnUtil;
import com.henry.common.utils.luhn.LuhnUtil;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class GtinUtilTest {

    @Test
    public void isValid_acceptsGtin8_12_13And14() {
        assertTrue(GtinUtil.isValid("96385074"));
        assertTrue(GtinUtil.isValid("00000000"));
        assertTrue(GtinUtil.isValid("036000291452"));
        assertTrue(GtinUtil.isValid("000000000000"));
        assertTrue(GtinUtil.isValid("4006381333931"));
        assertTrue(GtinUtil.isValid("9780306406157"));
        assertTrue(GtinUtil.isValid("0000000000000"));
        assertTrue(GtinUtil.isValid("00012345678905"));
        assertTrue(GtinUtil.isValid("00000000000000"));
        assertEquals(4, GtinUtil.checkDigit("9638507"));
        assertEquals(2, GtinUtil.checkDigit("03600029145"));
        assertEquals(1, GtinUtil.checkDigit("400638133393"));
        assertEquals(7, GtinUtil.checkDigit("978030640615"));
        assertEquals(5, GtinUtil.checkDigit("0001234567890"));
        assertEquals(0, GtinUtil.checkDigit("0000000"));
        assertTrue(GtinUtil.isValid("9638507" + GtinUtil.checkDigit("9638507")));
        assertTrue(GtinUtil.isValid("03600029145" + GtinUtil.checkDigit("03600029145")));
        assertTrue(GtinUtil.isValid("400638133393" + GtinUtil.checkDigit("400638133393")));
        assertTrue(GtinUtil.isValid("0001234567890" + GtinUtil.checkDigit("0001234567890")));
    }

    @Test
    public void isValid_rejectsWrongCheckLengthAndSeparators() {
        assertFalse(GtinUtil.isValid(null));
        assertFalse(GtinUtil.isValid(""));
        assertFalse(GtinUtil.isValid(" "));
        assertFalse(GtinUtil.isValid("96385075"));
        assertFalse(GtinUtil.isValid("96385070"));
        assertFalse(GtinUtil.isValid("9638507"));
        assertFalse(GtinUtil.isValid("963850740"));
        assertFalse(GtinUtil.isValid("9638507412"));
        assertFalse(GtinUtil.isValid(" 96385074"));
        assertFalse(GtinUtil.isValid("96385074 "));
        assertFalse(GtinUtil.isValid("9638507 4"));
        assertFalse(GtinUtil.isValid("9638-5074"));
        assertFalse(GtinUtil.isValid("9638507X"));
        assertFalse(GtinUtil.isValid("+96385074"));
        assertFalse(GtinUtil.isValid("9638507４"));
        assertFalse(GtinUtil.isValid("978-0-306-40615-7"));
        assertFalse(GtinUtil.isValid("9780306406156"));
        assertFalse(GtinUtil.isValid("036000291453"));
        assertFalse(GtinUtil.isValid("00012345678906"));
        for (int digit = 0; digit <= 9; digit++) {
            String code = "9638507" + digit;
            assertEquals(digit == 4, GtinUtil.isValid(code));
        }
    }

    @Test
    public void checkDigit_rejectsPayloadThatIsNotABody() {
        assertIllegal(null);
        assertIllegal("");
        assertIllegal(" ");
        assertIllegal("1");
        assertIllegal("963850");
        assertIllegal("96385074");
        assertIllegal("963850741");
        assertIllegal("9638507412");
        assertIllegal("00012345678905");
        assertIllegal("000123456789012");
        assertIllegal("963850a");
        assertIllegal("9638 507");
        assertIllegal("9638-507");
        assertIllegal(" 9638507");
        assertIllegal("9638507 ");
    }

    @Test
    public void rulesStayDistinctFromIsbnAndLuhn() {
        assertTrue(GtinUtil.isValid("96385074"));
        assertFalse(LuhnUtil.isValid("96385074"));
        assertTrue(LuhnUtil.isValid("18"));
        assertFalse(GtinUtil.isValid("18"));
        assertTrue(GtinUtil.isValid("0000000000000"));
        assertFalse(IsbnUtil.isValid("0000000000000"));
        assertTrue(IsbnUtil.isValid("978-0-306-40615-7"));
        assertFalse(GtinUtil.isValid("978-0-306-40615-7"));
        assertTrue(IsbnUtil.isValid("9780306406157"));
        assertTrue(GtinUtil.isValid("9780306406157"));
        assertTrue(GtinUtil.isValid("4006381333931"));
        assertFalse(IsbnUtil.isValid("4006381333931"));
        assertEquals("9780306406157", IsbnUtil.toIsbn13("0-306-40615-2"));
        assertEquals(3, LuhnUtil.checkDigit("7992739871"));
    }

    private static void assertIllegal(String payload) {
        try {
            GtinUtil.checkDigit(payload);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            assertEquals("gtin payload is invalid", expected.getMessage());
        }
    }
}
