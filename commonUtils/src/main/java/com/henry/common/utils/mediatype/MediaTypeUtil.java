package com.henry.common.utils.mediatype;

/**
 * HTTP Content-Type / media type 的 type/subtype 解析。
 * 只取出 type 和 subtype，不解释参数，也不做通配匹配。
 * 不加新依赖，不使用 Android API。类不能实例化。
 */
public class MediaTypeUtil {

    private MediaTypeUtil() {
    }

    /**
     * 从 Content-Type 文本中取出 type/subtype。
     * 返回小写的 {@code type/subtype}，去掉 {@code ;} 之后的参数。
     * type 和 subtype 都必须是非空的 RFC 7230 token：ASCII 字母、数字，以及 {@code !#$%&'*+-.^_`|~}。
     * {@code *} 也是 token，因此 {@code application/*} 以及 type、subtype 都写成星号的形式可以解析，但本类不做通配匹配。
     * type 与 subtype 之间必须是单个 {@code /}，斜杠两侧不能有空白。
     * subtype 之后可以结束，也可以先写可选空白再写 {@code ;}。这里的空白按 {@link Character#isWhitespace(char)} 判断，
     * 与 {@code StringUtil.isBlank} 相同；不间断空格 U+00A0 不是空白。
     * {@code ;} 之后的参数内容不校验，直接忽略。参数里再出现斜杠也不影响已经取出的 type/subtype。
     * 不 trim。整个文本以空白开头或结尾时返回空串。type 或 subtype 内部的空白不删除，直接判为非法。
     * null、空串、只含空白、缺少斜杠、type 或 subtype 为空、非法字符、斜杠两侧有空白、只有参数时返回空串。
     * 不抛异常，也不返回残缺结果。字母大小写不敏感，返回值一律小写。
     *
     * @param header Content-Type 文本，允许为 null
     * @return 小写的 type/subtype；无法解析时返回空串
     */
    public static String parse(String header) {
        if (header == null || header.length() == 0) {
            return "";
        }
        int length = header.length();
        if (Character.isWhitespace(header.charAt(0)) || Character.isWhitespace(header.charAt(length - 1))) {
            return "";
        }
        int slash = -1;
        for (int i = 0; i < length; i++) {
            char current = header.charAt(i);
            if (current == '/') {
                slash = i;
                break;
            }
            if (!isToken(current)) {
                return "";
            }
        }
        if (slash <= 0) {
            return "";
        }
        int subtypeStart = slash + 1;
        if (subtypeStart >= length || !isToken(header.charAt(subtypeStart))) {
            return "";
        }
        int subtypeEnd = subtypeStart + 1;
        while (subtypeEnd < length && isToken(header.charAt(subtypeEnd))) {
            subtypeEnd++;
        }
        if (subtypeEnd < length) {
            int cursor = subtypeEnd;
            while (cursor < length && Character.isWhitespace(header.charAt(cursor))) {
                cursor++;
            }
            if (cursor >= length || header.charAt(cursor) != ';') {
                return "";
            }
        }
        StringBuilder builder = new StringBuilder(subtypeEnd + 1);
        appendLower(builder, header, 0, slash);
        builder.append('/');
        appendLower(builder, header, subtypeStart, subtypeEnd);
        return builder.toString();
    }

    /**
     * 判断两个 Content-Type 文本解析后的 type/subtype 是否相同。
     * 两侧都先按 {@link #parse(String)} 解析。任一侧结果为空串时返回 false。
     * 只比较解析后的完整 type/subtype，不做通配符匹配。{@code text/*} 不等于 {@code text/plain}。
     * 不改变 {@link #parse(String)}。
     *
     * @param header   待比较的 Content-Type，允许为 null
     * @param expected 期望的 media type，允许为 null
     * @return 两侧都解析成功且完全相等时返回 true
     */
    public static boolean matches(String header, String expected) {
        String parsedHeader = parse(header);
        String parsedExpected = parse(expected);
        if (parsedHeader.length() == 0 || parsedExpected.length() == 0) {
            return false;
        }
        return parsedHeader.equals(parsedExpected);
    }

    private static void appendLower(StringBuilder builder, String text, int from, int to) {
        for (int i = from; i < to; i++) {
            char current = text.charAt(i);
            if (current >= 'A' && current <= 'Z') {
                current = (char) (current + ('a' - 'A'));
            }
            builder.append(current);
        }
    }

    private static boolean isToken(char current) {
        if ((current >= 'A' && current <= 'Z')
                || (current >= 'a' && current <= 'z')
                || (current >= '0' && current <= '9')) {
            return true;
        }
        switch (current) {
            case '!':
            case '#':
            case '$':
            case '%':
            case '&':
            case '\'':
            case '*':
            case '+':
            case '-':
            case '.':
            case '^':
            case '_':
            case '`':
            case '|':
            case '~':
                return true;
            default:
                return false;
        }
    }
}
