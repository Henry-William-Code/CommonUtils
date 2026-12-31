package com.henry.common.utils.port;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PortUtilTest {

    @Test
    public void isValid_acceptsThePortRange() {
        assertTrue(PortUtil.isValid(0));
        assertTrue(PortUtil.isValid(65535));
        assertFalse(PortUtil.isValid(-1));
        assertFalse(PortUtil.isValid(65536));
        assertTrue(PortUtil.isWellKnown(80));
    }

    @Test
    public void isWellKnown_requiresAValidLowPort() {
        assertTrue(PortUtil.isWellKnown(0));
        assertTrue(PortUtil.isWellKnown(1023));
        assertFalse(PortUtil.isWellKnown(1024));
        assertFalse(PortUtil.isWellKnown(-1));
        assertFalse(PortUtil.isWellKnown(65536));
        assertTrue(PortUtil.isValid(1024));
    }

    @Test
    public void isRegistered_acceptsTheRegisteredRange() {
        assertTrue(PortUtil.isRegistered(1024));
        assertTrue(PortUtil.isRegistered(49151));
        assertFalse(PortUtil.isRegistered(1023));
        assertFalse(PortUtil.isRegistered(49152));
        assertFalse(PortUtil.isRegistered(-1));
        assertFalse(PortUtil.isRegistered(65536));
        assertTrue(PortUtil.isWellKnown(80));
    }

    @Test
    public void isDynamic_acceptsTheDynamicRange() {
        assertTrue(PortUtil.isDynamic(49152));
        assertTrue(PortUtil.isDynamic(65535));
        assertFalse(PortUtil.isDynamic(49151));
        assertFalse(PortUtil.isDynamic(65536));
        assertFalse(PortUtil.isDynamic(-1));
        assertTrue(PortUtil.isRegistered(49151));
    }
}
