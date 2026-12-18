package com.henry.common.utils.angle;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class AngleUtilTest {

    @Test
    public void normalizeDegrees_usesFloorModulo() {
        assertEquals(0, AngleUtil.normalizeDegrees(0));
        assertEquals(0, AngleUtil.normalizeDegrees(360));
        assertEquals(0, AngleUtil.normalizeDegrees(-360));
        assertEquals(0, AngleUtil.normalizeDegrees(720));
        assertEquals(359, AngleUtil.normalizeDegrees(-1));
        assertEquals(1, AngleUtil.normalizeDegrees(361));
        assertEquals(232, AngleUtil.normalizeDegrees(Integer.MIN_VALUE));
        assertEquals(0, AngleUtil.shortestDelta(10, 10));
    }

    @Test
    public void shortestDelta_keepsPositive180() {
        assertEquals(20, AngleUtil.shortestDelta(10, 30));
        assertEquals(-20, AngleUtil.shortestDelta(10, 350));
        assertEquals(20, AngleUtil.shortestDelta(350, 10));
        assertEquals(180, AngleUtil.shortestDelta(0, 180));
        assertEquals(-179, AngleUtil.shortestDelta(0, 181));
        assertEquals(0, AngleUtil.shortestDelta(370, 10));
        assertEquals(0, AngleUtil.shortestDelta(Integer.MIN_VALUE, Integer.MIN_VALUE));
        assertEquals(105, AngleUtil.shortestDelta(Integer.MAX_VALUE, Integer.MIN_VALUE));
        assertEquals(10, AngleUtil.normalizeDegrees(370));
    }

    @Test
    public void opposite_addsHalfTurnWithoutOverflow() {
        assertEquals(180, AngleUtil.opposite(0));
        assertEquals(0, AngleUtil.opposite(180));
        assertEquals(190, AngleUtil.opposite(10));
        assertEquals(179, AngleUtil.opposite(-1));
        assertEquals(52, AngleUtil.opposite(Integer.MIN_VALUE));
        assertEquals(0, AngleUtil.normalizeDegrees(360));
    }
}
