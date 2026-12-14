package com.henry.common.utils.email;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class EmailUtilTest {

    @Test
    public void isValid_acceptsPracticalAsciiMailbox() {
        assertTrue(EmailUtil.isValid("a@b.c"));
        assertTrue(EmailUtil.isValid("A@B.C"));
        assertTrue(EmailUtil.isValid("user.name+tag@example.com"));
        assertTrue(EmailUtil.isValid("a_b%c@d-e.f.co"));
        assertTrue(EmailUtil.isValid("a+@b.com"));
        assertTrue(EmailUtil.isValid("-a@b.com"));
        assertTrue(EmailUtil.isValid("a@-b.c"));
        assertTrue(EmailUtil.isValid("a@b-.c"));
        assertTrue(EmailUtil.isValid("a@b.-c"));
        assertEquals("b.c", EmailUtil.domain("a@b.c"));
        assertEquals("B.C", EmailUtil.domain("A@B.C"));
        assertEquals("X-Y.Z", EmailUtil.domain("A+B@X-Y.Z"));
        assertEquals("example.com", EmailUtil.domain("user.name+tag@example.com"));
    }

    @Test
    public void isValid_rejectsNullEmptyWhitespaceAndMissingAt() {
        assertFalse(EmailUtil.isValid(null));
        assertFalse(EmailUtil.isValid(""));
        assertFalse(EmailUtil.isValid(" "));
        assertFalse(EmailUtil.isValid("a@b.c "));
        assertFalse(EmailUtil.isValid(" a@b.c"));
        assertFalse(EmailUtil.isValid("a@b. c"));
        assertFalse(EmailUtil.isValid("a@b.c\n"));
        assertFalse(EmailUtil.isValid("a@b.c\r"));
        assertFalse(EmailUtil.isValid("a@b\nc.com"));
        assertFalse(EmailUtil.isValid("ab.com"));
        assertFalse(EmailUtil.isValid("@b.com"));
        assertFalse(EmailUtil.isValid("a@"));
        assertFalse(EmailUtil.isValid("a@@b.com"));
        assertFalse(EmailUtil.isValid("a@b@c.com"));
        assertEquals("", EmailUtil.domain(null));
        assertEquals("", EmailUtil.domain(""));
        assertEquals("", EmailUtil.domain(" a@b.c"));
        assertEquals("", EmailUtil.domain("not-an-email"));
        assertEquals("", EmailUtil.domain("a@"));
    }

    @Test
    public void isValid_rejectsDotsDisplayNameQuotesCommentsAndIpLiteral() {
        assertFalse(EmailUtil.isValid(".a@b.com"));
        assertFalse(EmailUtil.isValid("a.@b.com"));
        assertFalse(EmailUtil.isValid("a..b@c.com"));
        assertFalse(EmailUtil.isValid("a@.b.com"));
        assertFalse(EmailUtil.isValid("a@b.com."));
        assertFalse(EmailUtil.isValid("a@b..com"));
        assertFalse(EmailUtil.isValid("a@localhost"));
        assertFalse(EmailUtil.isValid("a@b"));
        assertFalse(EmailUtil.isValid("Name <a@b.com>"));
        assertFalse(EmailUtil.isValid("\"a\"@b.com"));
        assertFalse(EmailUtil.isValid("a(b)@c.com"));
        assertFalse(EmailUtil.isValid("a@[127.0.0.1]"));
        assertTrue(EmailUtil.isValid("a@127.0.0.1"));
        assertEquals("127.0.0.1", EmailUtil.domain("a@127.0.0.1"));
        assertFalse(EmailUtil.isValid("用户@例子.中国"));
        assertFalse(EmailUtil.isValid("a＠b.com"));
        assertEquals("", EmailUtil.domain("a@localhost"));
        assertEquals("", EmailUtil.domain("Name <a@b.com>"));
        assertEquals("", EmailUtil.domain("a@b.com."));
    }

    @Test
    public void local_returnsOriginalLocalPartOnlyWhenValid() {
        assertEquals("User+tag", EmailUtil.local("User+tag@Example.COM"));
        assertEquals("A", EmailUtil.local("A@B.C"));
        assertEquals("a_b%c", EmailUtil.local("a_b%c@d-e.f.co"));
        assertEquals("a", EmailUtil.local("a@b.c"));
        assertEquals("", EmailUtil.local(null));
        assertEquals("", EmailUtil.local(""));
        assertEquals("", EmailUtil.local(" a@b.c"));
        assertEquals("", EmailUtil.local("a@b.c "));
        assertEquals("", EmailUtil.local("not-an-email"));
        assertEquals("", EmailUtil.local("a@"));
        assertEquals("", EmailUtil.local("@b.c"));
        assertEquals("", EmailUtil.local("a@localhost"));
        assertEquals("", EmailUtil.local("Name <a@b.com>"));
        assertEquals("", EmailUtil.local("a@b.com."));
        assertEquals("Example.COM", EmailUtil.domain("User+tag@Example.COM"));
        assertTrue(EmailUtil.isValid("User+tag@Example.COM"));
        assertFalse(EmailUtil.isValid(" a@b.c"));
        assertFalse(EmailUtil.isValid(null));
    }

    @Test
    public void normalize_lowercasesOnlyTheDomain() {
        assertEquals("", EmailUtil.normalize(null));
        assertEquals("", EmailUtil.normalize("not-an-email"));
        String exact = "User@example.com";
        assertEquals("User@example.com", EmailUtil.normalize("User@Example.COM"));
        assertTrue(EmailUtil.normalize(exact) == exact);
        assertEquals("Example.COM", EmailUtil.domain("User@Example.COM"));
        assertEquals("User", EmailUtil.local("User@Example.COM"));
        assertTrue(EmailUtil.isValid("User@Example.COM"));
    }
}
