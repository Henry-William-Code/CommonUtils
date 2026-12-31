package com.henry.common.utils.checksum;

import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

import static org.junit.Assert.assertEquals;

public class Crc16UtilTest {

    @Test
    public void checksum_nullAndEmptyAreInitAndKnownVectorMatches() {
        assertEquals(0xFFFF, Crc16Util.checksum(null));
        assertEquals(0xFFFF, Crc16Util.checksum(new byte[0]));
        byte[] original = new byte[] {1, 2, 3};
        byte[] copy = Arrays.copyOf(original, original.length);
        int value = Crc16Util.checksum(original);
        assertEquals(copy[0], original[0]);
        assertEquals(0x29B1, Crc16Util.checksum("123456789".getBytes(StandardCharsets.US_ASCII)));
        assertEquals(value, Crc16Util.checksum(new byte[] {1, 2, 3}));
        assertEquals(0xADAD, Crc16Util.checksum(new byte[] {1, 2, 3}));
    }

    @Test
    public void checksumUtf8_matchesBytesAndTreatsBlankTextAsInit() {
        assertEquals(0xFFFF, Crc16Util.checksumUtf8(null));
        assertEquals(0xFFFF, Crc16Util.checksumUtf8(""));
        assertEquals(Crc16Util.checksum("你".getBytes(StandardCharsets.UTF_8)),
                Crc16Util.checksumUtf8("你"));
        assertEquals(0x29B1, Crc16Util.checksumUtf8("123456789"));
    }
}
