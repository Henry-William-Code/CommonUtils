package com.henry.common.utils.uuid;

import org.junit.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class UuidUtilTest {

    @Test
    public void random_usesLowercaseHyphenatedText() {
        Set<String> seen = new HashSet<String>();
        for (int i = 0; i < 20; i++) {
            String value = UuidUtil.random();
            assertTrue(UuidUtil.isValid(value));
            assertTrue(value.equals(value.toLowerCase()));
            assertTrue(value.length() == 36);
            assertTrue(seen.add(value));
        }
    }

    @Test
    public void isValid_requiresHyphensAndHex() {
        assertFalse(UuidUtil.isValid(null));
        assertFalse(UuidUtil.isValid(""));
        assertFalse(UuidUtil.isValid("550e8400e29b41d4a716446655440000"));
        assertFalse(UuidUtil.isValid("550e8400-e29b-41d4-a716-44665544000"));
        assertFalse(UuidUtil.isValid("550e8400-e29b-41d4-a716-446655440000-extra"));
        assertFalse(UuidUtil.isValid("550e8400-e29b-41d4-a716-44665544000g"));
        assertTrue(UuidUtil.isValid("550e8400-e29b-41d4-a716-446655440000"));
        assertTrue(UuidUtil.isValid("550E8400-E29B-41D4-A716-446655440000"));
    }

    @Test
    public void normalize_acceptsHyphenatedOr32HexAndKeepsIsValidUnchanged() {
        String lower = "550e8400-e29b-41d4-a716-446655440000";
        String upper = "550E8400-E29B-41D4-A716-446655440000";
        String plain = "550e8400e29b41d4a716446655440000";
        String plainUpper = "550E8400E29B41D4A716446655440000";
        assertEquals(lower, UuidUtil.normalize(lower));
        assertEquals(lower, UuidUtil.normalize(upper));
        assertEquals(lower, UuidUtil.normalize(plain));
        assertEquals(lower, UuidUtil.normalize(plainUpper));
        assertTrue(UuidUtil.isValid(UuidUtil.normalize(plainUpper)));
        assertEquals(36, UuidUtil.normalize(upper).length());
        assertFalse(UuidUtil.isValid(plain));
        assertFalse(UuidUtil.isValid(plainUpper));
        assertTrue(UuidUtil.isValid(upper));
        assertTrue(UuidUtil.isValid(lower));
        String generated = UuidUtil.random();
        assertEquals(generated, UuidUtil.normalize(generated));
        assertIllegalUuid(null);
        assertIllegalUuid("");
        assertIllegalUuid(" ");
        assertIllegalUuid(" \t\n");
        assertIllegalUuid("550e8400-e29b-41d4-a716-446655440000 ");
        assertIllegalUuid(" 550e8400-e29b-41d4-a716-446655440000");
        assertIllegalUuid("550e8400-e29b-41d4-a716-44665544000");
        assertIllegalUuid("550e8400e29b41d4a71644665544000");
        assertIllegalUuid("550e8400e29b41d4a7164466554400000");
        assertIllegalUuid("550e8400-e29b41d4-a716-446655440000");
        assertIllegalUuid("550e8400e29b41d4a71644665544000g");
        assertIllegalUuid("{550e8400-e29b-41d4-a716-446655440000}");
        assertFalse(UuidUtil.isValid(null));
        assertFalse(UuidUtil.isValid(plain));
    }

    @Test
    public void toCompact_returns32LowerHexWithoutChangingIsValidOrNormalize() {
        String lower = "550e8400-e29b-41d4-a716-446655440000";
        String upper = "550E8400-E29B-41D4-A716-446655440000";
        String plain = "550e8400e29b41d4a716446655440000";
        String plainUpper = "550E8400E29B41D4A716446655440000";
        String compact = "550e8400e29b41d4a716446655440000";
        assertEquals(compact, UuidUtil.toCompact(lower));
        assertEquals(compact, UuidUtil.toCompact(upper));
        assertEquals(compact, UuidUtil.toCompact(plain));
        assertEquals(compact, UuidUtil.toCompact(plainUpper));
        assertEquals(32, UuidUtil.toCompact(upper).length());
        assertEquals(-1, UuidUtil.toCompact(upper).indexOf('-'));
        assertEquals(lower, UuidUtil.normalize(upper));
        assertEquals(lower, UuidUtil.normalize(plainUpper));
        assertFalse(UuidUtil.isValid(plain));
        assertFalse(UuidUtil.isValid(plainUpper));
        assertTrue(UuidUtil.isValid(upper));
        assertTrue(UuidUtil.isValid(UuidUtil.normalize(plain)));
        assertEquals(compact, UuidUtil.toCompact(UuidUtil.normalize(plainUpper)));
        String generated = UuidUtil.random();
        assertEquals(32, UuidUtil.toCompact(generated).length());
        assertTrue(UuidUtil.isValid(generated));
        assertIllegalCompact(null);
        assertIllegalCompact("");
        assertIllegalCompact(" ");
        assertIllegalCompact(" \t\n");
        assertIllegalCompact("550e8400-e29b-41d4-a716-446655440000 ");
        assertIllegalCompact(" 550e8400-e29b-41d4-a716-446655440000");
        assertIllegalCompact("550e8400-e29b-41d4-a716-44665544000");
        assertIllegalCompact("550e8400e29b41d4a71644665544000");
        assertIllegalCompact("550e8400e29b41d4a7164466554400000");
        assertIllegalCompact("550e8400-e29b41d4-a716-446655440000");
        assertIllegalCompact("550e8400e29b41d4a71644665544000g");
        assertIllegalCompact("{550e8400-e29b-41d4-a716-446655440000}");
        assertFalse(UuidUtil.isValid(null));
        assertFalse(UuidUtil.isValid("550e8400e29b41d4a716446655440000"));
    }

    private static void assertIllegalCompact(String text) {
        try {
            UuidUtil.toCompact(text);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 非法文本不返回残缺的 32 位结果。
        }
    }

    private static void assertIllegalUuid(String text) {
        try {
            UuidUtil.normalize(text);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 非法文本不返回残缺 UUID。
        }
    }
}
