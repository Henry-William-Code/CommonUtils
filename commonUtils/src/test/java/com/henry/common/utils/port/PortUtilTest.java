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
}
