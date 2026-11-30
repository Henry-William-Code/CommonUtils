package com.henry.common.utils.idn;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class IdnUtilTest {

    @Test
    public void toAscii_encodesUnicodeAndKeepsAsciiCase() {
        assertEquals("", IdnUtil.toAscii(null));
        assertEquals("", IdnUtil.toAscii(""));
        assertEquals("example.com", IdnUtil.toAscii("example.com"));
        assertEquals("Example.COM", IdnUtil.toAscii("Example.COM"));
        assertEquals("xn--fiqs8s.cn", IdnUtil.toAscii("中国.cn"));
        assertEquals("xn--fiqs8s.CN", IdnUtil.toAscii("中国.CN"));
        assertEquals("xn--fsqu00a.xn--0zwm56d", IdnUtil.toAscii("例子.测试"));
        assertEquals("xn--fsqu00a.xn--0zwm56d", IdnUtil.toAscii("例子。测试"));
        assertEquals("xn--fsqu00a.xn--0zwm56d", IdnUtil.toAscii("例子．测试"));
        assertEquals("a.b", IdnUtil.toAscii("a\uFF61b"));
        assertEquals("xn--fiqs8s.cn.", IdnUtil.toAscii("中国.cn."));
        assertEquals("example.com.", IdnUtil.toAscii("example.com."));
        assertEquals(".", IdnUtil.toAscii("."));
        assertEquals("XN--FIQS8S", IdnUtil.toAscii("XN--FIQS8S"));
        assertEquals("xn--fiqs8s", IdnUtil.toAscii("xn--fiqs8s"));
        assertEquals("xn--bcher-kva.Example", IdnUtil.toAscii("Bücher.Example"));
        assertEquals("strasse.de", IdnUtil.toAscii("straße.de"));
        assertEquals("ex_ample.com", IdnUtil.toAscii("ex_ample.com"));
        assertEquals("-example.com", IdnUtil.toAscii("-example.com"));
        assertEquals(" ", IdnUtil.toAscii(" "));
        assertEquals("xn--http://-m43k486d.cn", IdnUtil.toAscii("http://中国.cn"));
        assertEquals("xn--fiqs8s.cn/path", IdnUtil.toAscii("中国.cn/path"));
        StringBuilder label = new StringBuilder();
        for (int i = 0; i < 63; i++) {
            label.append('a');
        }
        assertEquals(label.toString(), IdnUtil.toAscii(label.toString()));
    }

    @Test
    public void toUnicode_decodesPunycodeAndPreservesTrailingDot() {
        assertEquals("", IdnUtil.toUnicode(null));
        assertEquals("", IdnUtil.toUnicode(""));
        assertEquals("中国.cn", IdnUtil.toUnicode("xn--fiqs8s.cn"));
        assertEquals("中国.CN", IdnUtil.toUnicode("XN--FIQS8S.CN"));
        assertEquals("例子.测试", IdnUtil.toUnicode("xn--fsqu00a.xn--0zwm56d"));
        assertEquals("例子.测试", IdnUtil.toUnicode("例子。测试"));
        assertEquals("中国.cn.", IdnUtil.toUnicode("xn--fiqs8s.cn."));
        assertEquals("中国.cn.", IdnUtil.toUnicode("中国.cn."));
        assertEquals("example.com.", IdnUtil.toUnicode("example.com."));
        assertEquals(".", IdnUtil.toUnicode("."));
        assertEquals("Example.COM", IdnUtil.toUnicode("Example.COM"));
        assertEquals("中国", IdnUtil.toUnicode("XN--FIQS8S"));
        assertEquals("XN--FIQS8S", IdnUtil.toAscii("XN--FIQS8S"));
        assertEquals("straße.de", IdnUtil.toUnicode("straße.de"));
        assertEquals("strasse.de", IdnUtil.toUnicode(IdnUtil.toAscii("straße.de")));
        assertEquals("xn--", IdnUtil.toUnicode("xn--"));
        assertEquals("xn--zzzz", IdnUtil.toAscii("xn--zzzz"));
        assertEquals("xn--zzzz", IdnUtil.toUnicode("xn--zzzz"));
        assertEquals("中国.cn", IdnUtil.toUnicode(IdnUtil.toAscii("中国.cn")));
        assertEquals("例子.测试", IdnUtil.toUnicode(IdnUtil.toAscii("例子.测试")));
    }

    @Test
    public void toAsciiAndToUnicode_rejectEmptyLabelsAndOverlongLabels() {
        assertIllegal("example..com");
        assertIllegal("a..b");
        assertIllegal(".example.com");
        assertIllegal(".中国");
        assertIllegal("..");
        StringBuilder label = new StringBuilder();
        for (int i = 0; i < 64; i++) {
            label.append('a');
        }
        assertIllegal(label.toString());
        assertIllegal("\uD83D\uDE00.com");
    }

    private static void assertIllegal(String domain) {
        try {
            IdnUtil.toAscii(domain);
            fail("expected IllegalArgumentException from toAscii");
        } catch (IllegalArgumentException expected) {
            // 非法输入不截断。
        }
        try {
            String unicode = IdnUtil.toUnicode(domain);
            fail("expected IllegalArgumentException from toUnicode, got " + unicode);
        } catch (IllegalArgumentException expected) {
            // toUnicode 不静默返回原文。
        }
    }
}
