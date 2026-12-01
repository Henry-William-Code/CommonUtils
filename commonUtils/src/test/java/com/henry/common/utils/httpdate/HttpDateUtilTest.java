package com.henry.common.utils.httpdate;

import org.junit.Test;

import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class HttpDateUtilTest {

    @Test
    public void format_usesFixedGmtImfFixdate() {
        assertEquals("Sun, 06 Nov 1994 08:49:37 GMT", HttpDateUtil.format(784111777000L));
        assertEquals(29, HttpDateUtil.format(784111777000L).length());
        assertEquals("Thu, 01 Jan 1970 00:00:00 GMT", HttpDateUtil.format(0L));
        assertEquals("Mon, 05 Jan 1970 00:00:00 GMT", HttpDateUtil.format(345600000L));
        assertEquals("Wed, 31 Dec 1969 23:59:59 GMT", HttpDateUtil.format(-1000L));
        assertEquals("Wed, 31 Dec 1969 23:59:59 GMT", HttpDateUtil.format(-1L));
        assertEquals(29, HttpDateUtil.format(-1L).length());
        String padded = HttpDateUtil.format(345600000L);
        assertEquals("05", padded.substring(5, 7));
        assertEquals(" GMT", padded.substring(25));
    }

    @Test
    public void parse_acceptsOnlyExactImfFixdate() {
        assertEquals(784111777000L, HttpDateUtil.parse("Sun, 06 Nov 1994 08:49:37 GMT"));
        assertEquals(0L, HttpDateUtil.parse("Thu, 01 Jan 1970 00:00:00 GMT"));
        assertEquals(-1000L, HttpDateUtil.parse("Wed, 31 Dec 1969 23:59:59 GMT"));
        assertEquals(345600000L, HttpDateUtil.parse("Mon, 05 Jan 1970 00:00:00 GMT"));
        assertEquals(784111777000L, HttpDateUtil.parse(HttpDateUtil.format(784111777000L)));
        assertEquals(-1000L, HttpDateUtil.parse(HttpDateUtil.format(-1L)));
        assertEquals("Tue, 29 Feb 2000 00:00:00 GMT",
                HttpDateUtil.format(HttpDateUtil.parse("Tue, 29 Feb 2000 00:00:00 GMT")));
    }

    @Test
    public void parse_rejectsNullEmptyFormatWeekdayAndTimezone() {
        assertIllegal(null);
        assertIllegal("");
        assertIllegal(" ");
        assertIllegal(" Sun, 06 Nov 1994 08:49:37 GMT");
        assertIllegal("Sun, 06 Nov 1994 08:49:37 GMT ");
        assertIllegal("Sun, 06 Nov 1994 08:49:37 GMT\n");
        assertIllegal("sun, 06 Nov 1994 08:49:37 GMT");
        assertIllegal("Sun, 06 nov 1994 08:49:37 GMT");
        assertIllegal("SUN, 06 NOV 1994 08:49:37 GMT");
        assertIllegal("Sun, 6 Nov 1994 08:49:37 GMT");
        assertIllegal("Sun, 06 Nov 1994 8:49:37 GMT");
        assertIllegal("Mon, 06 Nov 1994 08:49:37 GMT");
        assertIllegal("Sun, 06 Nov 1994 08:49:37 UTC");
        assertIllegal("Sun, 06 Nov 1994 08:49:37 gmt");
        assertIllegal("Sun, 06 Nov 1994 08:49:37 +0000");
        assertIllegal("Sunday, 06-Nov-94 08:49:37 GMT");
        assertIllegal("Sun Nov  6 08:49:37 1994");
        assertIllegal("Sun, 06 Nov 1994 08:49:60 GMT");
        assertIllegal("Sun, 06 Nov 1994 24:00:00 GMT");
        assertIllegal("Sun, 31 Feb 2000 00:00:00 GMT");
        assertIllegal("Tue, 31 Feb 2000 00:00:00 GMT");
        assertIllegal("Wed, 29 Feb 1900 00:00:00 GMT");
        assertIllegal("Thu, 29 Feb 1900 00:00:00 GMT");
        assertIllegal("Sun, 00 Nov 1994 08:49:37 GMT");
        assertIllegal("Sun, 06 Nov 1994 08:49:37");
        assertEquals(0L, HttpDateUtil.parse("Thu, 01 Jan 1970 00:00:00 GMT"));
    }

    @Test
    public void format_rejectsYearsThatAreNotFourDigits() {
        assertIllegalFormat(gmtMillis(10000, Calendar.JANUARY, 1, 0, 0, 0));
        assertIllegalFormat(Long.MIN_VALUE);
        assertIllegalFormat(Long.MAX_VALUE);
        long year9999 = gmtMillis(9999, Calendar.DECEMBER, 31, 23, 59, 59);
        String text = HttpDateUtil.format(year9999);
        assertEquals(29, text.length());
        assertEquals(year9999, HttpDateUtil.parse(text));
        assertEquals("31 Dec 9999", text.substring(5, 16));
    }

    private static long gmtMillis(int year, int month, int day, int hour, int minute, int second) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT"), Locale.US);
        calendar.setLenient(false);
        calendar.clear();
        calendar.setTimeZone(TimeZone.getTimeZone("GMT"));
        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.MONTH, month);
        calendar.set(Calendar.DAY_OF_MONTH, day);
        calendar.set(Calendar.HOUR_OF_DAY, hour);
        calendar.set(Calendar.MINUTE, minute);
        calendar.set(Calendar.SECOND, second);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTimeInMillis();
    }

    private static void assertIllegal(String text) {
        try {
            HttpDateUtil.parse(text);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 非法日期不返回 0。
        }
    }

    private static void assertIllegalFormat(long millis) {
        try {
            HttpDateUtil.format(millis);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 四位年份装不下时不返回更长的文本。
        }
    }
}
