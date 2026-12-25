package com.henry.common.utils.checksum;

import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

import static org.junit.Assert.assertEquals;

public class Adler32UtilTest {

    @Test
    public void checksum_nullAndEmptyAreOneAndKnownVectorMatches() {
        assertEquals(1L, Adler32Util.checksum(null));
        assertEquals(1L, Adler32Util.checksum(new byte[0]));
        byte[] original = new byte[] {1, 2, 3};
        byte[] copy = Arrays.copyOf(original, original.length);
        long value = Adler32Util.checksum(original);
        assertEquals(copy[0], original[0]);
        assertEquals(0x091E01DEL, Adler32Util.checksum("123456789".getBytes(StandardCharsets.US_ASCII)));
        assertEquals(value, Adler32Util.checksum(new byte[] {1, 2, 3}));
        assertEquals(0L, Crc32Util.checksum(null));
    }

    @Test
    public void checksumUtf8_matchesBytesAndTreatsBlankTextAsOne() {
        assertEquals(1L, Adler32Util.checksumUtf8(null));
        assertEquals(1L, Adler32Util.checksumUtf8(""));
        assertEquals(Adler32Util.checksum("你".getBytes(StandardCharsets.UTF_8)),
                Adler32Util.checksumUtf8("你"));
        assertEquals(0x091E01DEL, Adler32Util.checksumUtf8("123456789"));
        assertEquals(0x11E60398L, Adler32Util.checksumUtf8("Wikipedia"));
    }
}
