package com.henry.common.utils.bom;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BomUtilTest {

    @Test
    public void length_recognizesStandardMarks() {
        assertEquals(0, BomUtil.length(new byte[0]));
        assertEquals(0, BomUtil.length(new byte[] {0x41}));
        assertEquals(3, BomUtil.length(new byte[] {(byte) 0xef, (byte) 0xbb, (byte) 0xbf, 0x41}));
        assertEquals(2, BomUtil.length(new byte[] {(byte) 0xff, (byte) 0xfe, 0x41}));
        assertEquals(2, BomUtil.length(new byte[] {(byte) 0xfe, (byte) 0xff}));
        assertEquals(4, BomUtil.length(new byte[] {(byte) 0xff, (byte) 0xfe, 0x00, 0x00}));
        assertEquals(4, BomUtil.length(new byte[] {0x00, 0x00, (byte) 0xfe, (byte) 0xff}));
        assertEquals("", BomUtil.charset(new byte[] {0x41}));
    }

    @Test
    public void charset_namesTheMarkAndKeepsInput() {
        byte[] utf8 = new byte[] {(byte) 0xef, (byte) 0xbb, (byte) 0xbf};
        assertEquals("UTF-8", BomUtil.charset(utf8));
        assertEquals((byte) 0xef, utf8[0]);
        assertEquals("UTF-16LE", BomUtil.charset(new byte[] {(byte) 0xff, (byte) 0xfe}));
        assertEquals("UTF-16BE", BomUtil.charset(new byte[] {(byte) 0xfe, (byte) 0xff}));
        assertEquals("UTF-32LE", BomUtil.charset(new byte[] {(byte) 0xff, (byte) 0xfe, 0x00, 0x00, 0x41}));
        assertEquals("UTF-32BE", BomUtil.charset(new byte[] {0x00, 0x00, (byte) 0xfe, (byte) 0xff}));
        assertEquals(4, BomUtil.length(new byte[] {(byte) 0xff, (byte) 0xfe, 0x00, 0x00}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void length_rejectsNull() {
        BomUtil.length(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void charset_rejectsNull() {
        BomUtil.charset(null);
    }
}
