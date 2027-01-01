package com.henry.common.utils.checksum;

import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

import static org.junit.Assert.assertEquals;

public class Fletcher16UtilTest {

    @Test
    public void checksum_nullAndEmptyAreZeroAndKnownVectorMatches() {
        assertEquals(0, Fletcher16Util.checksum(null));
        assertEquals(0, Fletcher16Util.checksum(new byte[0]));
        byte[] original = "abcde".getBytes(StandardCharsets.US_ASCII);
        byte[] copy = Arrays.copyOf(original, original.length);
        assertEquals(0xC8F0, Fletcher16Util.checksum(original));
        assertEquals(copy[0], original[0]);
        assertEquals(0x1EDE, Fletcher16Util.checksum("123456789".getBytes(StandardCharsets.US_ASCII)));
        assertEquals(0xFFFF, Crc16Util.checksum(null));
    }

    @Test
    public void checksumUtf8_matchesBytesAndTreatsBlankTextAsZero() {
        assertEquals(0, Fletcher16Util.checksumUtf8(null));
        assertEquals(0, Fletcher16Util.checksumUtf8(""));
        assertEquals(Fletcher16Util.checksum("你".getBytes(StandardCharsets.UTF_8)),
                Fletcher16Util.checksumUtf8("你"));
        assertEquals(0xC8F0, Fletcher16Util.checksumUtf8("abcde"));
    }
}
