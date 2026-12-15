package com.henry.common.utils.temperature;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TemperatureUtilTest {

    @Test
    public void conversions_areExactBothWays() {
        assertEquals(32L, TemperatureUtil.celsiusToFahrenheit(0L));
        assertEquals(41L, TemperatureUtil.celsiusToFahrenheit(5L));
        assertEquals(212L, TemperatureUtil.celsiusToFahrenheit(100L));
        assertEquals(-40L, TemperatureUtil.celsiusToFahrenheit(-40L));
        assertEquals(0L, TemperatureUtil.fahrenheitToCelsius(32L));
        assertEquals(5L, TemperatureUtil.fahrenheitToCelsius(41L));
        assertEquals(-40L, TemperatureUtil.fahrenheitToCelsius(-40L));
        assertEquals(5L, TemperatureUtil.fahrenheitToCelsius(TemperatureUtil.celsiusToFahrenheit(5L)));
    }

    @Test(expected = IllegalArgumentException.class)
    public void celsiusToFahrenheit_rejectsNonExact() {
        TemperatureUtil.celsiusToFahrenheit(1L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void fahrenheitToCelsius_rejectsNonExact() {
        TemperatureUtil.fahrenheitToCelsius(33L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void celsiusToFahrenheit_rejectsOverflow() {
        TemperatureUtil.celsiusToFahrenheit(9223372036854775805L);
    }
}
