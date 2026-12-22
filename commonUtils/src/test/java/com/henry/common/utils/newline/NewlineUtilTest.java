package com.henry.common.utils.newline;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class NewlineUtilTest {

    @Test
    public void toLf_collapsesCarriageReturn() {
        assertNull(NewlineUtil.toLf(null));
        assertEquals("", NewlineUtil.toLf(""));
        String lf = "a\nb";
        assertTrue(NewlineUtil.toLf(lf) == lf);
        assertEquals("a\nb", NewlineUtil.toLf("a\r\nb"));
        assertEquals("a\nb", NewlineUtil.toLf("a\rb"));
        assertEquals("\n\n", NewlineUtil.toLf("\r\n\n"));
        assertTrue(NewlineUtil.toCrlf("a") == "a");
    }

    @Test
    public void toCrlf_keepsExistingPairs() {
        assertNull(NewlineUtil.toCrlf(null));
        String crlf = "a\r\nb";
        assertTrue(NewlineUtil.toCrlf(crlf) == crlf);
        assertEquals("a\r\nb", NewlineUtil.toCrlf("a\nb"));
        assertEquals("a\r\nb", NewlineUtil.toCrlf("a\rb"));
        assertEquals("\r\n\r\n", NewlineUtil.toCrlf("\r\n\n"));
        assertEquals("a\nb", NewlineUtil.toLf("a\r\nb"));
    }
}
