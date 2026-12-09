package com.henry.common.utils.base58;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

public class Base58UtilTest {

    @Test
    public void encode_preservesLeadingZerosAndUsesBitcoinAlphabet() {
        assertEquals("", Base58Util.encode(null));
        assertEquals("", Base58Util.encode(new byte[0]));
        assertEquals("1", Base58Util.encode(new byte[] {0}));
        assertEquals("11", Base58Util.encode(new byte[] {0, 0}));
        assertEquals("12", Base58Util.encode(new byte[] {0, 1}));
        assertEquals("5Q", Base58Util.encode(new byte[] {(byte) 0xff}));
    }

    @Test
    public void decode_roundTripsAndRejectsLookalikeCharacters() {
        assertEquals(0, Base58Util.decode(null).length);
        assertEquals(0, Base58Util.decode("").length);
        assertEquals(0, Base58Util.decode(" \t").length);
        assertArrayEquals(new byte[] {0, 1}, Base58Util.decode("12"));
        assertArrayEquals(new byte[] {0, 0}, Base58Util.decode("11"));
        assertArrayEquals(new byte[] {(byte) 0xff}, Base58Util.decode("5Q"));
        byte[] data = new byte[] {0, 1, 2, (byte) 0xff, 9};
        assertArrayEquals(data, Base58Util.decode(Base58Util.encode(data)));
    }

    @Test(expected = IllegalArgumentException.class)
    public void decode_rejectsZeroDigit() {
        Base58Util.decode("0");
    }

    @Test(expected = IllegalArgumentException.class)
    public void decode_rejectsEmbeddedSpace() {
        Base58Util.decode("1 2");
    }
}
