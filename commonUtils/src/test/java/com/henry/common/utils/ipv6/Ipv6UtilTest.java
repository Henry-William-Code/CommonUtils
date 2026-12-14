package com.henry.common.utils.ipv6;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class Ipv6UtilTest {

    @Test
    public void isIpv6_acceptsFullCompressedAndDottedTail() {
        assertTrue(Ipv6Util.isIpv6("::"));
        assertTrue(Ipv6Util.isIpv6("::1"));
        assertTrue(Ipv6Util.isIpv6("1::"));
        assertTrue(Ipv6Util.isIpv6("2001:db8::1"));
        assertTrue(Ipv6Util.isIpv6("2001:0db8:0000:0000:0000:0000:0000:0001"));
        assertTrue(Ipv6Util.isIpv6("FF::"));
        assertTrue(Ipv6Util.isIpv6("::ffff:192.0.2.1"));
        assertTrue(Ipv6Util.isIpv6("1:2:3:4:5:6:7:8"));
        assertFalse(Ipv6Util.isIpv6(null));
        assertFalse(Ipv6Util.isIpv6(""));
        assertFalse(Ipv6Util.isIpv6(" ::1"));
        assertFalse(Ipv6Util.isIpv6("::1 "));
        assertFalse(Ipv6Util.isIpv6("[::1]"));
        assertFalse(Ipv6Util.isIpv6("fe80::1%eth0"));
        assertFalse(Ipv6Util.isIpv6(":::1"));
        assertFalse(Ipv6Util.isIpv6("1::2::3"));
        assertFalse(Ipv6Util.isIpv6("1:"));
        assertFalse(Ipv6Util.isIpv6(":1"));
        assertFalse(Ipv6Util.isIpv6("1::2:"));
        assertFalse(Ipv6Util.isIpv6("1:2:3:4:5:6:7:8:9"));
        assertFalse(Ipv6Util.isIpv6("gg::"));
        assertFalse(Ipv6Util.isIpv6("::ffff:192.0.2.01"));
        assertFalse(Ipv6Util.isIpv6("192.0.2.1::"));
    }

    @Test
    public void normalize_usesRfc5952LowercaseCompression() {
        assertEquals("::", Ipv6Util.normalize("::"));
        assertEquals("::1", Ipv6Util.normalize("0:0:0:0:0:0:0:1"));
        assertEquals("::1", Ipv6Util.normalize("::1"));
        assertEquals("2001:db8::1", Ipv6Util.normalize("2001:0db8:0000:0000:0000:0000:0000:0001"));
        assertEquals("2001:db8::1:0:0:1", Ipv6Util.normalize("2001:db8:0:0:1:0:0:1"));
        assertEquals("ff::", Ipv6Util.normalize("FF::"));
        assertEquals("::ffff:c000:201", Ipv6Util.normalize("::ffff:192.0.2.1"));
        assertEquals("1:2:3:4:5:6:7:8", Ipv6Util.normalize("1:2:3:4:5:6:7:8"));
        assertEquals("1::", Ipv6Util.normalize("1::"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void normalize_rejectsInvalidText() {
        Ipv6Util.normalize("::1 ");
    }

    @Test
    public void isLoopback_onlyMatchesTheIpv6Loopback() {
        assertTrue(Ipv6Util.isLoopback("::1"));
        assertTrue(Ipv6Util.isLoopback("0:0:0:0:0:0:0:1"));
        assertTrue(Ipv6Util.isLoopback("::0001"));
        assertFalse(Ipv6Util.isLoopback("::2"));
        assertFalse(Ipv6Util.isLoopback("::"));
        assertFalse(Ipv6Util.isLoopback("127.0.0.1"));
        assertFalse(Ipv6Util.isLoopback("::ffff:127.0.0.1"));
        assertFalse(Ipv6Util.isLoopback(null));
        assertFalse(Ipv6Util.isLoopback(" ::1"));
        assertTrue(Ipv6Util.isIpv6("::1"));
        assertEquals("::1", Ipv6Util.normalize("0:0:0:0:0:0:0:1"));
    }

    @Test
    public void isUnspecified_onlyMatchesAllZeros() {
        assertTrue(Ipv6Util.isUnspecified("::"));
        assertTrue(Ipv6Util.isUnspecified("0:0:0:0:0:0:0:0"));
        assertTrue(Ipv6Util.isUnspecified("::0"));
        assertFalse(Ipv6Util.isUnspecified("::1"));
        assertFalse(Ipv6Util.isUnspecified("0.0.0.0"));
        assertFalse(Ipv6Util.isUnspecified(null));
        assertFalse(Ipv6Util.isUnspecified(" ::"));
        assertTrue(Ipv6Util.isLoopback("::1"));
        assertEquals("::", Ipv6Util.normalize("0:0:0:0:0:0:0:0"));
    }
}
