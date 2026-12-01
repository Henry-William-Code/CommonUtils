package com.henry.common.utils.isbn;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class IsbnUtilTest {

    @Test
    public void isValid_acceptsIsbn10AndIsbn13WithEmbeddedSeparators() {
        assertTrue(IsbnUtil.isValid("0-306-40615-2"));
        assertTrue(IsbnUtil.isValid("0306406152"));
        assertTrue(IsbnUtil.isValid("0 306 40615 2"));
        assertTrue(IsbnUtil.isValid("0-306 40615-2"));
        assertTrue(IsbnUtil.isValid("978-0-306-40615-7"));
        assertTrue(IsbnUtil.isValid("9780306406157"));
        assertTrue(IsbnUtil.isValid("978 0 306 40615 7"));
        assertTrue(IsbnUtil.isValid("978--0--306--40615--7"));
        assertTrue(IsbnUtil.isValid("0-201-53082-1"));
        assertTrue(IsbnUtil.isValid("978-0-201-53082-7"));
        assertTrue(IsbnUtil.isValid("0-8044-2957-X"));
        assertTrue(IsbnUtil.isValid("080442957X"));
        assertTrue(IsbnUtil.isValid("080442957x"));
        assertTrue(IsbnUtil.isValid("0 8044 2957 x"));
        assertTrue(IsbnUtil.isValid("9791234567896"));
        assertTrue(IsbnUtil.isValid("-9780306406157"));
        assertTrue(IsbnUtil.isValid("9780306406157-"));
    }

    @Test
    public void isValid_rejectsNullEmptyWrongLengthAndBadCheck() {
        assertFalse(IsbnUtil.isValid(null));
        assertFalse(IsbnUtil.isValid(""));
        assertFalse(IsbnUtil.isValid(" "));
        assertFalse(IsbnUtil.isValid("   "));
        assertFalse(IsbnUtil.isValid("----------"));
        assertFalse(IsbnUtil.isValid("030640615"));
        assertFalse(IsbnUtil.isValid("0-306-40615"));
        assertFalse(IsbnUtil.isValid("03064061522"));
        assertFalse(IsbnUtil.isValid("978030640615"));
        assertFalse(IsbnUtil.isValid("97803064061570"));
        assertFalse(IsbnUtil.isValid("0-306-40615-3"));
        assertFalse(IsbnUtil.isValid("978-0-306-40615-6"));
        assertFalse(IsbnUtil.isValid("978030640615X"));
        assertFalse(IsbnUtil.isValid("08044295X7"));
        assertFalse(IsbnUtil.isValid("9771234567898"));
        assertFalse(IsbnUtil.isValid("9760306406157"));
        assertFalse(IsbnUtil.isValid(" 978-0-306-40615-7"));
        assertFalse(IsbnUtil.isValid("978-0-306-40615-7 "));
        assertFalse(IsbnUtil.isValid(" 0-306-40615-2"));
        assertFalse(IsbnUtil.isValid("0-306-40615-2 "));
        assertFalse(IsbnUtil.isValid("0 8044 2957 x "));
        assertFalse(IsbnUtil.isValid("978\t0-306-40615-7"));
        assertFalse(IsbnUtil.isValid("978\n0306406157"));
        assertFalse(IsbnUtil.isValid("978\u00A00306406157"));
        assertFalse(IsbnUtil.isValid("9780306406157\n"));
        assertFalse(IsbnUtil.isValid("abcdefghij"));
        assertFalse(IsbnUtil.isValid("ISBN 9780306406157"));
        assertFalse(IsbnUtil.isValid("978-0-306-40615-7\t"));
    }

    @Test
    public void toIsbn13_convertsIsbn10AndStripsIsbn13() {
        assertEquals("9780306406157", IsbnUtil.toIsbn13("0-306-40615-2"));
        assertEquals("9780306406157", IsbnUtil.toIsbn13("0306406152"));
        assertEquals("9780306406157", IsbnUtil.toIsbn13("0 306 40615 2"));
        assertEquals("9780306406157", IsbnUtil.toIsbn13("978-0-306-40615-7"));
        assertEquals("9780306406157", IsbnUtil.toIsbn13("978 0 306 40615 7"));
        assertEquals("9780306406157", IsbnUtil.toIsbn13("9780306406157"));
        assertEquals("9780201530827", IsbnUtil.toIsbn13("0-201-53082-1"));
        assertEquals("9780201530827", IsbnUtil.toIsbn13("9780201530827"));
        assertEquals("9780804429573", IsbnUtil.toIsbn13("0-8044-2957-X"));
        assertEquals("9780804429573", IsbnUtil.toIsbn13("080442957x"));
        assertEquals("9791234567896", IsbnUtil.toIsbn13("9791234567896"));
        assertEquals(13, IsbnUtil.toIsbn13("978-0-306-40615-7").length());
        assertEquals(-1, IsbnUtil.toIsbn13("0-306-40615-2").indexOf('-'));
        assertTrue(IsbnUtil.isValid(IsbnUtil.toIsbn13("080442957X")));
        assertFalse(IsbnUtil.isValid(null));
        assertFalse(IsbnUtil.isValid(""));
        assertFalse(IsbnUtil.isValid("978-0-306-40615-6"));
        assertIllegal(null);
        assertIllegal("");
        assertIllegal(" ");
        assertIllegal("030640615");
        assertIllegal("0-306-40615-3");
        assertIllegal("978-0-306-40615-6");
        assertIllegal("9771234567898");
        assertIllegal(" 9780306406157");
        assertIllegal("9780306406157 ");
        assertIllegal("978\t0306406157");
        assertIllegal("ISBN 9780306406157");
    }

    private static void assertIllegal(String text) {
        try {
            IsbnUtil.toIsbn13(text);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 非法 ISBN 不返回残缺号码。
        }
    }
}
