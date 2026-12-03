package com.henry.common.utils.geo;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class GeoUtilTest {

    private static final double RADIUS = 6371000.0;
    private static final double DELTA = 0.001;

    @Test
    public void isValid_acceptsClosedRangesAndRejectsNonFinite() {
        assertTrue(GeoUtil.isValid(0.0, 0.0));
        assertTrue(GeoUtil.isValid(-0.0, -0.0));
        assertTrue(GeoUtil.isValid(90.0, 180.0));
        assertTrue(GeoUtil.isValid(-90.0, -180.0));
        assertTrue(GeoUtil.isValid(90.0, -180.0));
        assertTrue(GeoUtil.isValid(-90.0, 180.0));
        assertTrue(GeoUtil.isValid(39.9042, 116.4074));
        assertFalse(GeoUtil.isValid(90.0000001, 0.0));
        assertFalse(GeoUtil.isValid(-90.0000001, 0.0));
        assertFalse(GeoUtil.isValid(0.0, 180.0000001));
        assertFalse(GeoUtil.isValid(0.0, -180.0000001));
        assertFalse(GeoUtil.isValid(91.0, 0.0));
        assertFalse(GeoUtil.isValid(0.0, 181.0));
        assertFalse(GeoUtil.isValid(Double.NaN, 0.0));
        assertFalse(GeoUtil.isValid(0.0, Double.NaN));
        assertFalse(GeoUtil.isValid(Double.NaN, Double.NaN));
        assertFalse(GeoUtil.isValid(Double.POSITIVE_INFINITY, 0.0));
        assertFalse(GeoUtil.isValid(0.0, Double.POSITIVE_INFINITY));
        assertFalse(GeoUtil.isValid(Double.NEGATIVE_INFINITY, 0.0));
        assertFalse(GeoUtil.isValid(0.0, Double.NEGATIVE_INFINITY));
        assertFalse(GeoUtil.isValid(Double.NaN, Double.POSITIVE_INFINITY));
    }

    @Test
    public void distanceMeters_zeroForSamePointPolesAndAntimeridian() {
        assertEquals(0.0, GeoUtil.distanceMeters(0.0, 0.0, 0.0, 0.0), 0.0);
        assertEquals(0.0, GeoUtil.distanceMeters(0.0, 0.0, -0.0, -0.0), 0.0);
        assertEquals(0.0, GeoUtil.distanceMeters(39.9042, 116.4074, 39.9042, 116.4074), 0.0);
        assertEquals(0.0, GeoUtil.distanceMeters(90.0, 0.0, 90.0, 180.0), 0.0);
        assertEquals(0.0, GeoUtil.distanceMeters(90.0, -180.0, 90.0, 37.0), 0.0);
        assertEquals(0.0, GeoUtil.distanceMeters(-90.0, 0.0, -90.0, 180.0), 0.0);
        assertEquals(0.0, GeoUtil.distanceMeters(-90.0, 10.0, -90.0, -10.0), 0.0);
        assertEquals(0.0, GeoUtil.distanceMeters(0.0, 180.0, 0.0, -180.0), 0.0);
        assertEquals(0.0, GeoUtil.distanceMeters(12.5, -180.0, 12.5, 180.0), 0.0);
        assertEquals(RADIUS * Math.PI / 180.0, GeoUtil.distanceMeters(0.0, 0.0, 0.0, 1.0), DELTA);
        assertEquals(RADIUS * Math.PI / 180.0, GeoUtil.distanceMeters(0.0, 0.0, 1.0, 0.0), DELTA);
        assertEquals(RADIUS * Math.PI, GeoUtil.distanceMeters(0.0, 0.0, 0.0, 180.0), DELTA);
        assertEquals(RADIUS * Math.PI, GeoUtil.distanceMeters(0.0, 0.0, 0.0, -180.0), DELTA);
        assertEquals(RADIUS * Math.PI, GeoUtil.distanceMeters(90.0, 0.0, -90.0, 0.0), DELTA);
        assertEquals(RADIUS * Math.PI, GeoUtil.distanceMeters(-90.0, 10.0, 90.0, 10.0), DELTA);
        assertEquals(1067310.1709271295, GeoUtil.distanceMeters(39.9042, 116.4074, 31.2304, 121.4737), DELTA);
        assertEquals(GeoUtil.distanceMeters(10.0, 20.0, -5.0, 40.0),
                GeoUtil.distanceMeters(-5.0, 40.0, 10.0, 20.0), 0.0);
        assertTrue(GeoUtil.isValid(91.0, 0.0) == false);
    }

    @Test
    public void distanceMeters_rejectsInvalidCoordinatesWithoutChangingIsValid() {
        assertIllegal(91.0, 0.0, 0.0, 0.0);
        assertIllegal(0.0, 181.0, 0.0, 0.0);
        assertIllegal(0.0, 0.0, -90.0000001, 0.0);
        assertIllegal(0.0, 0.0, 0.0, Double.NaN);
        assertIllegal(Double.NaN, 0.0, 0.0, 0.0);
        assertIllegal(Double.POSITIVE_INFINITY, 0.0, 0.0, 0.0);
        assertIllegal(0.0, Double.NEGATIVE_INFINITY, 0.0, 0.0);
        assertIllegal(Double.NaN, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY);
        assertFalse(GeoUtil.isValid(91.0, 0.0));
        assertFalse(GeoUtil.isValid(0.0, Double.NaN));
        assertTrue(GeoUtil.isValid(0.0, 0.0));
        assertEquals(0.0, GeoUtil.distanceMeters(0.0, 0.0, 0.0, 0.0), 0.0);
    }

    private static void assertIllegal(double latitude1, double longitude1,
                                      double latitude2, double longitude2) {
        try {
            GeoUtil.distanceMeters(latitude1, longitude1, latitude2, longitude2);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            assertFalse(GeoUtil.isValid(latitude1, longitude1) && GeoUtil.isValid(latitude2, longitude2));
        }
    }
}
