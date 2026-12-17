package com.henry.common.utils.zone;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ZoneOffsetUtilTest {

    @Test
    public void toTotalMinutes_acceptsTheThreeForms() {
        assertEquals(0, ZoneOffsetUtil.toTotalMinutes("Z"));
        assertEquals(0, ZoneOffsetUtil.toTotalMinutes("z"));
        assertEquals(0, ZoneOffsetUtil.toTotalMinutes("+00:00"));
        assertEquals(0, ZoneOffsetUtil.toTotalMinutes("-00:00"));
        assertEquals(480, ZoneOffsetUtil.toTotalMinutes("+08:00"));
        assertEquals(480, ZoneOffsetUtil.toTotalMinutes("+0800"));
        assertEquals(480, ZoneOffsetUtil.toTotalMinutes("+08"));
        assertEquals(-330, ZoneOffsetUtil.toTotalMinutes("-05:30"));
        assertEquals(1080, ZoneOffsetUtil.toTotalMinutes("+18:00"));
        assertEquals(-1080, ZoneOffsetUtil.toTotalMinutes("-1800"));
        assertEquals("Z", ZoneOffsetUtil.format(0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void toTotalMinutes_rejectsMissingSign() {
        ZoneOffsetUtil.toTotalMinutes("08:00");
    }

    @Test(expected = IllegalArgumentException.class)
    public void toTotalMinutes_rejectsEighteenHoursOneMinute() {
        ZoneOffsetUtil.toTotalMinutes("+18:01");
    }

    @Test(expected = IllegalArgumentException.class)
    public void toTotalMinutes_rejectsLeadingSpace() {
        ZoneOffsetUtil.toTotalMinutes(" +08:00");
    }

    @Test
    public void format_usesSignedHoursAndMinutes() {
        assertEquals("+08:00", ZoneOffsetUtil.format(480));
        assertEquals("-05:30", ZoneOffsetUtil.format(-330));
        assertEquals("+18:00", ZoneOffsetUtil.format(1080));
        assertEquals(480, ZoneOffsetUtil.toTotalMinutes(ZoneOffsetUtil.format(480)));
        assertEquals(-330, ZoneOffsetUtil.toTotalMinutes(ZoneOffsetUtil.format(-330)));
    }

    @Test(expected = IllegalArgumentException.class)
    public void format_rejectsOutOfRange() {
        ZoneOffsetUtil.format(1081);
    }

    @Test(expected = IllegalArgumentException.class)
    public void format_rejectsMinInt() {
        ZoneOffsetUtil.format(Integer.MIN_VALUE);
    }
}
