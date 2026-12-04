package com.henry.common.utils.duration;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class DurationUtilTest {

    @Test
    public void format_emitsOnlyNonZeroUnits() {
        assertEquals("0ms", DurationUtil.format(0L));
        assertEquals("1ms", DurationUtil.format(1L));
        assertEquals("1s", DurationUtil.format(1000L));
        assertEquals("1m", DurationUtil.format(60000L));
        assertEquals("1h", DurationUtil.format(3600000L));
        assertEquals("1d", DurationUtil.format(86400000L));
        assertEquals("1d1h1m1s1ms", DurationUtil.format(90061001L));
        assertEquals("1s500ms", DurationUtil.format(1500L));
        assertEquals("-1s500ms", DurationUtil.format(-1500L));
        assertEquals("-1d1h1m1s1ms", DurationUtil.format(-90061001L));
        assertEquals("-1d", DurationUtil.format(-86400000L));
        assertEquals("1m1ms", DurationUtil.format(60001L));
        assertEquals("1m1s", DurationUtil.format(61000L));
        assertEquals("2m", DurationUtil.format(120000L));
        assertEquals("106751991167d7h12m55s807ms", DurationUtil.format(Long.MAX_VALUE));
        assertEquals("-106751991167d7h12m55s807ms", DurationUtil.format(Long.MIN_VALUE + 1L));
        assertFalse(DurationUtil.format(90061001L).contains(" "));
        assertFalse(DurationUtil.format(90061001L).contains("+"));
        assertTrue(DurationUtil.format(-1L).startsWith("-"));
    }

    @Test(expected = ArithmeticException.class)
    public void format_rejectsLongMinValue() {
        DurationUtil.format(Long.MIN_VALUE);
    }

    @Test
    public void parse_acceptsSignsCaseZeroUnitsAndRoundTrips() {
        assertEquals(0L, DurationUtil.parse("0ms"));
        assertEquals(0L, DurationUtil.parse("0s"));
        assertEquals(0L, DurationUtil.parse("0d"));
        assertEquals(0L, DurationUtil.parse("0h"));
        assertEquals(0L, DurationUtil.parse("0m"));
        assertEquals(0L, DurationUtil.parse("+0ms"));
        assertEquals(0L, DurationUtil.parse("-0ms"));
        assertEquals(0L, DurationUtil.parse("-0d"));
        assertEquals(0L, DurationUtil.parse("0d0h0m0s0ms"));
        assertEquals(3600000L, DurationUtil.parse("1h"));
        assertEquals(3600000L, DurationUtil.parse("1h0m"));
        assertEquals(3600000L, DurationUtil.parse("1h0m0s"));
        assertEquals(3600000L, DurationUtil.parse("1H"));
        assertEquals(3600000L, DurationUtil.parse("+1h"));
        assertEquals(-3600000L, DurationUtil.parse("-1h"));
        assertEquals(-3600000L, DurationUtil.parse(" \t-1h\n"));
        assertEquals(90061001L, DurationUtil.parse("1d1h1m1s1ms"));
        assertEquals(90061001L, DurationUtil.parse("1D1H1M1S1MS"));
        assertEquals(90061001L, DurationUtil.parse(" 1d1h1m1s1ms "));
        assertEquals(1L, DurationUtil.parse("1ms"));
        assertEquals(1L, DurationUtil.parse("1MS"));
        assertEquals(1L, DurationUtil.parse("1Ms"));
        assertEquals(1L, DurationUtil.parse("1mS"));
        assertEquals(60000L, DurationUtil.parse("1m"));
        assertEquals(60000L, DurationUtil.parse("1M"));
        assertEquals(60001L, DurationUtil.parse("1m1ms"));
        assertEquals(61000L, DurationUtil.parse("1m1s"));
        assertEquals(120000L, DurationUtil.parse("1m60s"));
        assertEquals(7200000L, DurationUtil.parse("1h60m"));
        assertEquals(86400001L, DurationUtil.parse("1d0h0m0s1ms"));
        assertEquals(60000L, DurationUtil.parse("0h1m"));
        assertEquals(Long.MAX_VALUE, DurationUtil.parse("106751991167d7h12m55s807ms"));
        assertEquals(Long.MAX_VALUE, DurationUtil.parse("9223372036854775807ms"));
        assertEquals(Long.MIN_VALUE + 1L, DurationUtil.parse("-9223372036854775807ms"));
        assertEquals(Long.MIN_VALUE + 1L, DurationUtil.parse("-106751991167d7h12m55s807ms"));
        long[] samples = new long[] {
                0L, 1L, -1L, 999L, -999L, 1000L, -1500L, 59999L, 60000L, 60001L, 61000L,
                3600000L, -3600000L, 86400000L, -86400000L, 90061001L, -90061001L,
                86400000L + 3600000L, Long.MAX_VALUE, Long.MIN_VALUE + 1L,
                7L * 86400000L + 3L * 3600000L + 2L * 60000L + 1000L + 5L
        };
        for (int i = 0; i < samples.length; i++) {
            assertEquals(samples[i], DurationUtil.parse(DurationUtil.format(samples[i])));
        }
    }

    @Test
    public void parse_rejectsBlankUnorderedDuplicateAndOverflow() {
        assertIllegal(null);
        assertIllegal("");
        assertIllegal(" ");
        assertIllegal(" \t");
        assertIllegal("+");
        assertIllegal("-");
        assertIllegal("1");
        assertIllegal("1.5h");
        assertIllegal("1w");
        assertIllegal("1y");
        assertIllegal("1mo");
        assertIllegal("01h");
        assertIllegal("00ms");
        assertIllegal("1h 1m");
        assertIllegal("1h\t1m");
        assertIllegal("1 h");
        assertIllegal("++1h");
        assertIllegal("+-1h");
        assertIllegal("1h+1m");
        assertIllegal("1s1m");
        assertIllegal("1ms1m");
        assertIllegal("1h1d");
        assertIllegal("1m1m");
        assertIllegal("1d1d");
        assertIllegal("1ms1s");
        assertIllegal("d1");
        assertIllegal("1mss");
        assertIllegal("\u00A01h");
        assertIllegal("9223372036854775808ms");
        assertIllegal("-9223372036854775808ms");
        assertIllegal("106751991168d");
        assertIllegal("106751991167d7h12m55s808ms");
        assertIllegal("-106751991167d7h12m55s808ms");
        assertEquals(3600000L, DurationUtil.parse("1h0m"));
        assertEquals("1h", DurationUtil.format(DurationUtil.parse("1h0m")));
    }

    private static void assertIllegal(String text) {
        try {
            DurationUtil.parse(text);
            fail("expected IllegalArgumentException for " + text);
        } catch (IllegalArgumentException expected) {
            // 非法文本必须整段拒绝。
        }
    }
}
