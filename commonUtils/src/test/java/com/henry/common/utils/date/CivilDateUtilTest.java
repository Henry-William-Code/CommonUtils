package com.henry.common.utils.date;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class CivilDateUtilTest {

    @Test
    public void isValid_acceptsLeapDayAndRejectsOutOfRange() {
        assertTrue(CivilDateUtil.isValid(2024, 2, 29));
        assertTrue(CivilDateUtil.isValid(2000, 2, 29));
        assertTrue(CivilDateUtil.isValid(0, 2, 29));
        assertFalse(CivilDateUtil.isValid(2023, 2, 29));
        assertFalse(CivilDateUtil.isValid(1900, 2, 29));
        assertFalse(CivilDateUtil.isValid(2024, 2, 30));
        assertFalse(CivilDateUtil.isValid(2024, 13, 1));
        assertFalse(CivilDateUtil.isValid(2024, 1, 0));
        assertFalse(CivilDateUtil.isValid(2024, 4, 31));
        assertTrue(CivilDateUtil.isValid(-2000, 2, 29));
        assertEquals(29, CivilDateUtil.daysInMonth(2024, 2));
    }

    @Test
    public void daysInMonth_usesGregorianLeapYears() {
        assertEquals(29, CivilDateUtil.daysInMonth(2024, 2));
        assertEquals(28, CivilDateUtil.daysInMonth(2023, 2));
        assertEquals(28, CivilDateUtil.daysInMonth(1900, 2));
        assertEquals(29, CivilDateUtil.daysInMonth(2000, 2));
        assertEquals(31, CivilDateUtil.daysInMonth(2024, 1));
        assertEquals(30, CivilDateUtil.daysInMonth(2024, 4));
        assertTrue(CivilDateUtil.isValid(2024, 1, 31));
    }

    @Test(expected = IllegalArgumentException.class)
    public void daysInMonth_rejectsMonth13() {
        CivilDateUtil.daysInMonth(2024, 13);
    }

    @Test
    public void isLeapYear_usesGregorianRules() {
        assertTrue(CivilDateUtil.isLeapYear(2024));
        assertTrue(CivilDateUtil.isLeapYear(2000));
        assertTrue(CivilDateUtil.isLeapYear(0));
        assertTrue(CivilDateUtil.isLeapYear(-2000));
        assertFalse(CivilDateUtil.isLeapYear(2023));
        assertFalse(CivilDateUtil.isLeapYear(1900));
        assertEquals(29, CivilDateUtil.daysInMonth(2024, 2));
    }

    @Test
    public void dayOfYear_countsFromJanuaryFirst() {
        assertEquals(1, CivilDateUtil.dayOfYear(2024, 1, 1));
        assertEquals(60, CivilDateUtil.dayOfYear(2024, 2, 29));
        assertEquals(60, CivilDateUtil.dayOfYear(2023, 3, 1));
        assertEquals(366, CivilDateUtil.dayOfYear(2024, 12, 31));
        assertEquals(365, CivilDateUtil.dayOfYear(2023, 12, 31));
        assertTrue(CivilDateUtil.isLeapYear(2024));
    }

    @Test(expected = IllegalArgumentException.class)
    public void dayOfYear_rejectsInvalidDate() {
        CivilDateUtil.dayOfYear(2023, 2, 29);
    }
}
