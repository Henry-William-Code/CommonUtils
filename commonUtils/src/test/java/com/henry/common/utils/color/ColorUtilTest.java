package com.henry.common.utils.color;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class ColorUtilTest {

    @Test
    public void parse_expandsShortFormsAndKeepsOpaqueBlack() {
        assertEquals(0xFF00FF88, ColorUtil.parse("#0F8"));
        assertEquals(0xFF00FF88, ColorUtil.parse("#0f8"));
        assertEquals(0x8800FF88, ColorUtil.parse("#80F8"));
        assertEquals(0x8800FF88, ColorUtil.parse("#80f8"));
        assertEquals(0xFF000000, ColorUtil.parse("#000"));
        assertEquals(0xFFFFFFFF, ColorUtil.parse("#FFF"));
        assertEquals(0xFFFFFFFF, ColorUtil.parse("#fff"));
        assertEquals(0xFFFF0000, ColorUtil.parse("#F00"));
        assertEquals(0x88FF0000, ColorUtil.parse("#8F00"));
        assertEquals(0xFF000000, ColorUtil.parse("#000000"));
        assertEquals(0xFF00FF00, ColorUtil.parse("#00FF00"));
        assertEquals(0xFF00FF00, ColorUtil.parse("#00ff00"));
        assertEquals(0x80FF00FF, ColorUtil.parse("#80FF00FF"));
        assertEquals(0x00ABCDEF, ColorUtil.parse("#00abcdef"));
        assertEquals(0xFF000000, ColorUtil.parse("#FF000000"));
        assertEquals(0, ColorUtil.parse("#00000000"));
        assertEquals(0xFF000000, ColorUtil.parse("#000"));
    }

    @Test
    public void toHex_alwaysWritesEightUppercaseDigits() {
        assertEquals("#00000000", ColorUtil.toHex(0));
        assertEquals("#FF000000", ColorUtil.toHex(0xFF000000));
        assertEquals("#FF00FF88", ColorUtil.toHex(0xFF00FF88));
        assertEquals("#00ABCDEF", ColorUtil.toHex(0x00ABCDEF));
        assertEquals("#FFFFFFFF", ColorUtil.toHex(-1));
        assertEquals("#FF000000", ColorUtil.toHex(ColorUtil.parse("#000")));
        assertEquals("#FF00FF88", ColorUtil.toHex(ColorUtil.parse("#0F8")));
        assertEquals("#8800FF88", ColorUtil.toHex(ColorUtil.parse("#80f8")));
        assertEquals(9, ColorUtil.toHex(0x00abcdef).length());
    }

    @Test
    public void parseAndToHex_roundTripEverySample() {
        int[] samples = new int[] {
                0,
                1,
                -1,
                255,
                0xFF000000,
                0x00FF00FF,
                0x80000000,
                0x01020304,
                0xFF00FF88,
                Integer.MIN_VALUE,
                Integer.MAX_VALUE
        };
        for (int i = 0; i < samples.length; i++) {
            assertEquals(samples[i], ColorUtil.parse(ColorUtil.toHex(samples[i])));
        }
        for (int i = 0; i < 256; i++) {
            assertEquals(i, ColorUtil.parse(ColorUtil.toHex(i)));
            assertEquals(i << 24, ColorUtil.parse(ColorUtil.toHex(i << 24)));
        }
    }

    @Test
    public void parse_rejectsNullEmptyPrefixLengthAndNonHex() {
        String[] invalid = new String[] {
                null,
                "",
                " ",
                "  ",
                "#",
                "#F",
                "#FF",
                "#FFFFF",
                "#FFFFFFF",
                "#FFFFFFFFF",
                "FFF",
                "#FFF ",
                " #FFF",
                "0xFFF",
                "0xFFFFFF",
                "0XFFFFFF",
                "#GGG",
                "#gg0000",
                "#12GG56",
                "red",
                "black",
                "rgb(0,0,0)",
                "argb(255,0,0,0)",
                "#0xFFF",
                "\uFF03FFF",
                "#FF FFFF",
                "#FF\nFFFF"
        };
        for (int i = 0; i < invalid.length; i++) {
            try {
                ColorUtil.parse(invalid[i]);
                fail("expected IllegalArgumentException for " + invalid[i]);
            } catch (IllegalArgumentException expected) {
                // 非法颜色不返回 0，也不截断。
            }
        }
    }

    @Test
    public void toRgbHex_dropsAlphaAndKeepsToHex() {
        assertEquals("#000000", ColorUtil.toRgbHex(0));
        assertEquals("#000000", ColorUtil.toRgbHex(0xFF000000));
        assertEquals("#000000", ColorUtil.toRgbHex(Integer.MIN_VALUE));
        assertEquals("#FFFFFF", ColorUtil.toRgbHex(0xFFFFFFFF));
        assertEquals("#FFFFFF", ColorUtil.toRgbHex(0x00FFFFFF));
        assertEquals("#FF00AA", ColorUtil.toRgbHex(0x80FF00AA));
        assertEquals("#ABCDEF", ColorUtil.toRgbHex(0x00ABCDEF));
        assertEquals("#ABCDEF", ColorUtil.toRgbHex(0xFFABCDEF));
        assertEquals("#000001", ColorUtil.toRgbHex(0x00000001));
        assertEquals("#000001", ColorUtil.toRgbHex(0x01000001));
        assertEquals(7, ColorUtil.toRgbHex(0x80FF00AA).length());
        assertEquals(0xFFFF00AA, ColorUtil.parse(ColorUtil.toRgbHex(0x80FF00AA)));
        assertEquals(0xFF000000, ColorUtil.parse(ColorUtil.toRgbHex(0)));
        assertEquals(0xFFFFFFFF, ColorUtil.parse(ColorUtil.toRgbHex(0x00FFFFFF)));
        assertEquals("#80FF00AA", ColorUtil.toHex(0x80FF00AA));
        assertEquals("#00000000", ColorUtil.toHex(0));
        assertEquals(0xFF00FF88, ColorUtil.parse("#0F8"));
    }

    @Test
    public void alpha_readsTheHighByte() {
        assertEquals(0, ColorUtil.alpha(0));
        assertEquals(128, ColorUtil.alpha(0x80FFFFFF));
        assertEquals(255, ColorUtil.alpha(0xFF000000));
        assertEquals(1, ColorUtil.alpha(0x01000000));
        assertEquals("#80FFFFFF", ColorUtil.toHex(0x80FFFFFF));
        assertEquals("#FFFFFF", ColorUtil.toRgbHex(0x80FFFFFF));
    }

    @Test
    public void red_readsTheSecondByte() {
        assertEquals(0, ColorUtil.red(0));
        assertEquals(255, ColorUtil.red(0x00FF0000));
        assertEquals(255, ColorUtil.red(0x80FF00AA));
        assertEquals(1, ColorUtil.red(0x00010000));
        assertEquals(128, ColorUtil.alpha(0x80FF00AA));
    }

    @Test
    public void green_readsTheThirdByte() {
        assertEquals(0, ColorUtil.green(0));
        assertEquals(255, ColorUtil.green(0x0000FF00));
        assertEquals(16, ColorUtil.green(0x800010AA));
        assertEquals(255, ColorUtil.red(0x00FF0000));
    }

    @Test
    public void blue_readsTheLowByte() {
        assertEquals(0, ColorUtil.blue(0));
        assertEquals(255, ColorUtil.blue(0x000000FF));
        assertEquals(170, ColorUtil.blue(0x80FF00AA));
        assertEquals(0, ColorUtil.blue(0x00FF0000));
        assertEquals(255, ColorUtil.green(0x0000FF00));
    }

    @Test
    public void opaque_setsOnlyAlpha() {
        assertEquals(0xFF000000, ColorUtil.opaque(0));
        assertEquals(0xFFABCDEF, ColorUtil.opaque(0x80ABCDEF));
        assertEquals(0xFF0000FF, ColorUtil.opaque(0xFF0000FF));
        assertEquals(170, ColorUtil.blue(ColorUtil.opaque(0x000000AA)));
        assertEquals(255, ColorUtil.alpha(ColorUtil.opaque(0x00ABCDEF)));
    }

    @Test
    public void withAlpha_replacesOnlyAlpha() {
        assertEquals(0x00ABCDEF, ColorUtil.withAlpha(0x80ABCDEF, 0));
        assertEquals(0xFFABCDEF, ColorUtil.withAlpha(0x80ABCDEF, 255));
        assertEquals(0x80000000, ColorUtil.withAlpha(0, 128));
        assertEquals(170, ColorUtil.blue(ColorUtil.withAlpha(0x000000AA, 16)));
        assertEquals(0xFFABCDEF, ColorUtil.opaque(ColorUtil.withAlpha(0x80ABCDEF, 0)));
    }

    @Test(expected = IllegalArgumentException.class)
    public void withAlpha_rejectsOutOfRange() {
        ColorUtil.withAlpha(0, 256);
    }

    @Test
    public void grayscale_keepsAlphaAndUsesIntegerLuma() {
        assertEquals(0, ColorUtil.grayscale(0));
        assertEquals(0xFF4C4C4C, ColorUtil.grayscale(0xFFFF0000));
        assertEquals(0x80FFFFFF, ColorUtil.grayscale(0x80FFFFFF));
        assertEquals(255, ColorUtil.red(0xFFFF0000));
        assertEquals(0x00ABCDEF, ColorUtil.withAlpha(0x80ABCDEF, 0));
    }

    @Test
    public void invert_flipsRgbAndKeepsAlpha() {
        assertEquals(0x00FFFFFF, ColorUtil.invert(0));
        assertEquals(0x8000FFFF, ColorUtil.invert(0x80FF0000));
        assertEquals(0xFF000000, ColorUtil.invert(0xFFFFFFFF));
        assertEquals(255, ColorUtil.red(0xFFFF0000));
        assertEquals(0, ColorUtil.grayscale(0));
    }

    @Test
    public void withRed_replacesOnlyRed() {
        assertEquals(0x8001CDEF, ColorUtil.withRed(0x80ABCDEF, 1));
        assertEquals(0x00FF0000, ColorUtil.withRed(0, 255));
        assertEquals(1, ColorUtil.red(ColorUtil.withRed(0x80ABCDEF, 1)));
        assertEquals(0xCD, ColorUtil.green(ColorUtil.withRed(0x80ABCDEF, 1)));
        assertEquals(0x00FFFFFF, ColorUtil.invert(0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void withRed_rejectsOutOfRange() {
        ColorUtil.withRed(0, 256);
    }

    @Test
    public void withGreen_replacesOnlyGreen() {
        assertEquals(0x80AB01EF, ColorUtil.withGreen(0x80ABCDEF, 1));
        assertEquals(0x0000FF00, ColorUtil.withGreen(0, 255));
        assertEquals(1, ColorUtil.green(ColorUtil.withGreen(0x80ABCDEF, 1)));
        assertEquals(0xAB, ColorUtil.red(ColorUtil.withGreen(0x80ABCDEF, 1)));
        assertEquals(0x8001CDEF, ColorUtil.withRed(0x80ABCDEF, 1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void withGreen_rejectsOutOfRange() {
        ColorUtil.withGreen(0, -1);
    }

    @Test
    public void withBlue_replacesOnlyBlue() {
        assertEquals(0x80ABCD01, ColorUtil.withBlue(0x80ABCDEF, 1));
        assertEquals(0x000000FF, ColorUtil.withBlue(0, 255));
        assertEquals(1, ColorUtil.blue(ColorUtil.withBlue(0x80ABCDEF, 1)));
        assertEquals(0xCD, ColorUtil.green(ColorUtil.withBlue(0x80ABCDEF, 1)));
        assertEquals(0x80AB01EF, ColorUtil.withGreen(0x80ABCDEF, 1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void withBlue_rejectsOutOfRange() {
        ColorUtil.withBlue(0, 256);
    }

    @Test
    public void of_packsArgbComponents() {
        assertEquals(0x80ABCDEF, ColorUtil.of(128, 171, 205, 239));
        assertEquals(0x00000000, ColorUtil.of(0, 0, 0, 0));
        assertEquals(0xFFFFFFFF, ColorUtil.of(255, 255, 255, 255));
        assertEquals(128, ColorUtil.alpha(ColorUtil.of(128, 171, 205, 239)));
        assertEquals(171, ColorUtil.red(ColorUtil.of(128, 171, 205, 239)));
        assertEquals(0x80ABCD01, ColorUtil.withBlue(0x80ABCDEF, 1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void of_rejectsOutOfRange() {
        ColorUtil.of(0, 0, 0, 256);
    }

    @Test
    public void isOpaque_checksAlpha255() {
        assertTrue(ColorUtil.isOpaque(0xFFABCDEF));
        assertFalse(ColorUtil.isOpaque(0x80ABCDEF));
        assertFalse(ColorUtil.isOpaque(0x00ABCDEF));
        assertEquals(255, ColorUtil.alpha(0xFFABCDEF));
        assertEquals(0x80ABCDEF, ColorUtil.of(128, 171, 205, 239));
    }

    @Test
    public void isTransparent_checksAlphaZero() {
        assertTrue(ColorUtil.isTransparent(0x00ABCDEF));
        assertTrue(ColorUtil.isTransparent(0x00000000));
        assertFalse(ColorUtil.isTransparent(0x80ABCDEF));
        assertFalse(ColorUtil.isTransparent(0xFFABCDEF));
        assertEquals(0, ColorUtil.alpha(0x00ABCDEF));
        assertTrue(ColorUtil.isOpaque(0xFFABCDEF));
    }
}
