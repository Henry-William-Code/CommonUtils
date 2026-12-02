package com.henry.common.utils.mediatype;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class MediaTypeUtilTest {

    @Test
    public void parse_returnsLowercaseTypeAndSubtypeAndDropsParameters() {
        assertEquals("application/json", MediaTypeUtil.parse("application/json"));
        assertEquals("application/json", MediaTypeUtil.parse("Application/JSON"));
        assertEquals("application/json", MediaTypeUtil.parse("application/json; charset=UTF-8"));
        assertEquals("application/json", MediaTypeUtil.parse("application/json;charset=UTF-8"));
        assertEquals("application/json", MediaTypeUtil.parse("application/json ; charset=UTF-8"));
        assertEquals("application/json", MediaTypeUtil.parse("application/json  ;charset=UTF-8"));
        assertEquals("application/json", MediaTypeUtil.parse("application/json\t;charset=UTF-8"));
        assertEquals("application/json", MediaTypeUtil.parse("application/json\n;charset=UTF-8"));
        assertEquals("application/json", MediaTypeUtil.parse("application/json;"));
        assertEquals("application/json", MediaTypeUtil.parse("application/json ;"));
        assertEquals("text/html", MediaTypeUtil.parse("text/html;charset=utf-8"));
        assertEquals("application/vnd.api+json", MediaTypeUtil.parse("Application/VND.API+JSON"));
        assertEquals("multipart/form-data", MediaTypeUtil.parse("multipart/form-data; boundary=a/b"));
        assertEquals("*/*", MediaTypeUtil.parse("*/*"));
        assertEquals("*/*", MediaTypeUtil.parse("*/*; q=1"));
        assertEquals("application/*", MediaTypeUtil.parse("application/*"));
        assertEquals("a!#$%&'*+-.^_`|~/b", MediaTypeUtil.parse("A!#$%&'*+-.^_`|~/B"));
    }

    @Test
    public void parse_rejectsNullBlankEdgesAndMalformedType() {
        assertEquals("", MediaTypeUtil.parse(null));
        assertEquals("", MediaTypeUtil.parse(""));
        assertEquals("", MediaTypeUtil.parse(" "));
        assertEquals("", MediaTypeUtil.parse("   "));
        assertEquals("", MediaTypeUtil.parse("\t"));
        assertEquals("", MediaTypeUtil.parse("\n"));
        assertEquals("", MediaTypeUtil.parse("\u00A0"));
        assertEquals("", MediaTypeUtil.parse(" application/json"));
        assertEquals("", MediaTypeUtil.parse("application/json "));
        assertEquals("", MediaTypeUtil.parse("\tapplication/json"));
        assertEquals("", MediaTypeUtil.parse("application/json\n"));
        assertEquals("", MediaTypeUtil.parse("application/json; charset=UTF-8 "));
        assertEquals("", MediaTypeUtil.parse("application /json"));
        assertEquals("", MediaTypeUtil.parse("application/ json"));
        assertEquals("", MediaTypeUtil.parse("application / json"));
        assertEquals("", MediaTypeUtil.parse("* /*"));
        assertEquals("", MediaTypeUtil.parse("*/ *"));
        assertEquals("", MediaTypeUtil.parse("app lication/json"));
        assertEquals("", MediaTypeUtil.parse("application/json extra"));
        assertEquals("", MediaTypeUtil.parse("application/json\n charset=utf-8"));
        assertEquals("", MediaTypeUtil.parse("application/json\u00A0;charset=utf-8"));
        assertEquals("", MediaTypeUtil.parse("application"));
        assertEquals("", MediaTypeUtil.parse("/json"));
        assertEquals("", MediaTypeUtil.parse("application/"));
        assertEquals("", MediaTypeUtil.parse("application//json"));
        assertEquals("", MediaTypeUtil.parse("a/b/c"));
        assertEquals("", MediaTypeUtil.parse("a/b/c; d"));
        assertEquals("", MediaTypeUtil.parse("; charset=utf-8"));
        assertEquals("", MediaTypeUtil.parse("charset=utf-8"));
        assertEquals("", MediaTypeUtil.parse("a(b)/c"));
        assertEquals("", MediaTypeUtil.parse("ä/b"));
    }

    @Test
    public void matches_comparesParsedTypesWithoutWildcards() {
        assertTrue(MediaTypeUtil.matches("Application/JSON; charset=UTF-8", "application/json"));
        assertTrue(MediaTypeUtil.matches("TEXT/PLAIN", "text/plain"));
        assertTrue(MediaTypeUtil.matches("text/*", "TEXT/*"));
        assertTrue(MediaTypeUtil.matches("*/*", "*/*; q=1"));
        assertTrue(MediaTypeUtil.matches("application/vnd.api+json", "Application/VND.API+JSON;charset=utf-8"));
        assertFalse(MediaTypeUtil.matches("text/*", "text/plain"));
        assertFalse(MediaTypeUtil.matches("application/*", "application/json"));
        assertFalse(MediaTypeUtil.matches("*/*", "text/plain"));
        assertFalse(MediaTypeUtil.matches(null, "text/plain"));
        assertFalse(MediaTypeUtil.matches("text/plain", null));
        assertFalse(MediaTypeUtil.matches(null, null));
        assertFalse(MediaTypeUtil.matches("", ""));
        assertFalse(MediaTypeUtil.matches(" ", "text/plain"));
        assertFalse(MediaTypeUtil.matches("text/plain", "text/plain "));
        assertFalse(MediaTypeUtil.matches("application/json ", "application/json"));
        assertFalse(MediaTypeUtil.matches("application /json", "application/json"));
        assertFalse(MediaTypeUtil.matches("; charset=utf-8", "application/json"));
        assertEquals("application/json", MediaTypeUtil.parse("application/json; charset=UTF-8"));
        assertEquals("", MediaTypeUtil.parse("text/* "));
    }
}
