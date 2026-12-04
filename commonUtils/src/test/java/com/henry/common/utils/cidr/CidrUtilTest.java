package com.henry.common.utils.cidr;

import com.henry.common.utils.ip.IpUtil;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class CidrUtilTest {

    @Test
    public void isValid_acceptsIpv4CidrIncludingNonZeroHostBits() {
        assertTrue(CidrUtil.isValid("0.0.0.0/0"));
        assertTrue(CidrUtil.isValid("255.255.255.255/32"));
        assertTrue(CidrUtil.isValid("192.168.1.10/24"));
        assertTrue(CidrUtil.isValid("192.168.1.0/24"));
        assertTrue(CidrUtil.isValid("10.0.0.1/8"));
        assertTrue(CidrUtil.isValid("10.0.0.1/32"));
        assertTrue(CidrUtil.isValid("172.16.5.9/12"));
        assertTrue(CidrUtil.isValid("100.64.0.0/10"));
        assertTrue(CidrUtil.isValid("0.0.0.0/1"));
        assertTrue(CidrUtil.isValid("128.0.0.0/1"));
        assertTrue(IpUtil.isIpv4("192.168.1.10"));
        assertEquals(0L, IpUtil.toLong("0.0.0.0"));
    }

    @Test
    public void isValid_rejectsNullBlankPrefixAndNonIpv4() {
        assertFalse(CidrUtil.isValid(null));
        assertFalse(CidrUtil.isValid(""));
        assertFalse(CidrUtil.isValid("192.168.1.1"));
        assertFalse(CidrUtil.isValid("192.168.1.1/"));
        assertFalse(CidrUtil.isValid("/24"));
        assertFalse(CidrUtil.isValid("192.168.1.1/24/32"));
        assertFalse(CidrUtil.isValid("192.168.1.1//24"));
        assertFalse(CidrUtil.isValid("192.168.001.1/24"));
        assertFalse(CidrUtil.isValid("192.168.1.1/024"));
        assertFalse(CidrUtil.isValid("192.168.1.1/00"));
        assertFalse(CidrUtil.isValid("192.168.1.1/01"));
        assertFalse(CidrUtil.isValid("192.168.1.1/032"));
        assertFalse(CidrUtil.isValid("192.168.1.1/33"));
        assertFalse(CidrUtil.isValid("192.168.1.1/-1"));
        assertFalse(CidrUtil.isValid("192.168.1.1/+8"));
        assertFalse(CidrUtil.isValid("192.168.1.1/8.0"));
        assertFalse(CidrUtil.isValid("192.168.1.1/ 8"));
        assertFalse(CidrUtil.isValid("192.168.1.1/8 "));
        assertFalse(CidrUtil.isValid(" 192.168.1.1/8"));
        assertFalse(CidrUtil.isValid("192.168.1.1 /8"));
        assertFalse(CidrUtil.isValid("192.168.1.1/8 "));
        assertFalse(CidrUtil.isValid("::1/128"));
        assertFalse(CidrUtil.isValid("192.168.1.1/32 "));
        assertFalse(CidrUtil.isValid("0/0"));
        assertFalse(CidrUtil.isValid("192.168.1.256/24"));
        assertFalse(CidrUtil.isValid("192.168.1.1/+0"));
        assertFalse(CidrUtil.isValid("192.168.1.1/1e1"));
        assertTrue(CidrUtil.isValid("192.168.1.1/0"));
        assertTrue(CidrUtil.isValid("192.168.1.1/32"));
        assertFalse(IpUtil.isIpv4("192.168.1.1/24"));
    }

    @Test
    public void contains_usesPrefixMaskAndKeepsHostBits() {
        assertTrue(CidrUtil.contains("192.168.1.10/24", "192.168.1.0"));
        assertTrue(CidrUtil.contains("192.168.1.10/24", "192.168.1.10"));
        assertTrue(CidrUtil.contains("192.168.1.10/24", "192.168.1.255"));
        assertFalse(CidrUtil.contains("192.168.1.10/24", "192.168.0.255"));
        assertFalse(CidrUtil.contains("192.168.1.10/24", "192.168.2.0"));
        assertTrue(CidrUtil.contains("0.0.0.0/0", "0.0.0.0"));
        assertTrue(CidrUtil.contains("0.0.0.0/0", "255.255.255.255"));
        assertTrue(CidrUtil.contains("0.0.0.0/0", "1.2.3.4"));
        assertTrue(CidrUtil.contains("255.255.255.255/0", "0.0.0.0"));
        assertTrue(CidrUtil.contains("10.0.0.1/32", "10.0.0.1"));
        assertFalse(CidrUtil.contains("10.0.0.1/32", "10.0.0.0"));
        assertFalse(CidrUtil.contains("10.0.0.1/32", "10.0.0.2"));
        assertTrue(CidrUtil.contains("0.0.0.0/32", "0.0.0.0"));
        assertFalse(CidrUtil.contains("0.0.0.0/32", "0.0.0.1"));
        assertTrue(CidrUtil.contains("192.168.1.0/31", "192.168.1.0"));
        assertTrue(CidrUtil.contains("192.168.1.0/31", "192.168.1.1"));
        assertFalse(CidrUtil.contains("192.168.1.0/31", "192.168.1.2"));
        assertTrue(CidrUtil.contains("192.168.1.1/31", "192.168.1.0"));
        assertTrue(CidrUtil.contains("192.168.1.1/31", "192.168.1.1"));
        assertTrue(CidrUtil.contains("10.1.2.3/8", "10.0.0.0"));
        assertTrue(CidrUtil.contains("10.1.2.3/8", "10.255.255.255"));
        assertFalse(CidrUtil.contains("10.1.2.3/8", "11.0.0.0"));
        assertTrue(CidrUtil.contains("172.16.5.9/16", "172.16.0.0"));
        assertTrue(CidrUtil.contains("172.16.5.9/16", "172.16.255.255"));
        assertFalse(CidrUtil.contains("172.16.5.9/16", "172.17.0.0"));
        assertTrue(CidrUtil.contains("172.16.5.1/12", "172.16.0.0"));
        assertTrue(CidrUtil.contains("172.16.5.1/12", "172.31.255.255"));
        assertFalse(CidrUtil.contains("172.16.5.1/12", "172.32.0.0"));
        assertFalse(CidrUtil.contains("172.16.5.1/12", "172.15.255.255"));
        assertTrue(CidrUtil.contains("0.0.0.0/1", "0.0.0.0"));
        assertTrue(CidrUtil.contains("0.0.0.0/1", "127.255.255.255"));
        assertFalse(CidrUtil.contains("0.0.0.0/1", "128.0.0.0"));
        assertTrue(CidrUtil.contains("128.0.0.0/1", "128.0.0.0"));
        assertTrue(CidrUtil.contains("128.0.0.0/1", "255.255.255.255"));
        assertFalse(CidrUtil.contains("128.0.0.0/1", "127.255.255.255"));
        assertTrue(CidrUtil.contains("100.64.0.0/10", "100.64.0.0"));
        assertTrue(CidrUtil.contains("100.64.0.0/10", "100.127.255.255"));
        assertFalse(CidrUtil.contains("100.64.0.0/10", "100.63.255.255"));
        assertFalse(CidrUtil.contains("100.64.0.0/10", "100.128.0.0"));
    }

    @Test
    public void contains_returnsFalseForIllegalInputWithoutThrowing() {
        assertFalse(CidrUtil.contains(null, "1.2.3.4"));
        assertFalse(CidrUtil.contains("10.0.0.0/8", null));
        assertFalse(CidrUtil.contains(null, null));
        assertFalse(CidrUtil.contains("10.0.0.0/33", "10.0.0.1"));
        assertFalse(CidrUtil.contains("10.0.0.0/08", "10.0.0.1"));
        assertFalse(CidrUtil.contains("10.00.0.0/8", "10.0.0.1"));
        assertFalse(CidrUtil.contains("10.0.0.0/8", "10.0.0.01"));
        assertFalse(CidrUtil.contains("10.0.0.0/8", " 10.0.0.1"));
        assertFalse(CidrUtil.contains("10.0.0.0/8", "::ffff:10.0.0.1"));
        assertFalse(CidrUtil.contains("not-a-cidr", "10.0.0.1"));
        assertFalse(CidrUtil.contains("10.0.0.0/8/1", "10.0.0.1"));
        assertTrue(IpUtil.isIpv4("10.0.0.1"));
        assertTrue(IpUtil.isPrivate("10.0.0.1"));
    }
}
