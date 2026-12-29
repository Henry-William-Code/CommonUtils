package com.henry.common.utils.base64url;

import org.junit.Test;

import java.nio.charset.StandardCharsets;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

public class Base64UrlUtilTest {

    @Test
    public void encode_usesUrlAlphabetAndPadding() {
        assertEquals("", Base64UrlUtil.encode(null));
        assertEquals("", Base64UrlUtil.encode(new byte[0]));
        assertEquals("TQ==", Base64UrlUtil.encode("M".getBytes(StandardCharsets.US_ASCII)));
        assertEquals("TWE=", Base64UrlUtil.encode("Ma".getBytes(StandardCharsets.US_ASCII)));
        assertEquals("TWFu", Base64UrlUtil.encode("Man".getBytes(StandardCharsets.US_ASCII)));
        assertEquals("-_8=", Base64UrlUtil.encode(new byte[] {(byte) 0xfb, (byte) 0xff}));
        byte[] original = new byte[] {1, 2, 3};
        assertEquals("AQID", Base64UrlUtil.encode(original));
        assertEquals(1, original[0]);
    }

    @Test
    public void decode_acceptsPaddedAndUnpaddedText() {
        assertArrayEquals(new byte[0], Base64UrlUtil.decode(""));
        assertArrayEquals("Man".getBytes(StandardCharsets.US_ASCII), Base64UrlUtil.decode("TWFu"));
        assertArrayEquals("M".getBytes(StandardCharsets.US_ASCII), Base64UrlUtil.decode("TQ=="));
        assertArrayEquals("M".getBytes(StandardCharsets.US_ASCII), Base64UrlUtil.decode("TQ"));
        assertArrayEquals(new byte[] {(byte) 0xfb, (byte) 0xff}, Base64UrlUtil.decode("-_8="));
        assertEquals("TWFu", Base64UrlUtil.encode(Base64UrlUtil.decode("TWFu")));
    }

    @Test(expected = IllegalArgumentException.class)
    public void decode_rejectsNull() {
        Base64UrlUtil.decode(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void decode_rejectsStandardAlphabet() {
        Base64UrlUtil.decode("+/8=");
    }

    @Test(expected = IllegalArgumentException.class)
    public void decode_rejectsBadLength() {
        Base64UrlUtil.decode("A");
    }
}
