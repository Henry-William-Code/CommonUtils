package com.henry.common.utils.mediatype;

/**
 * HTTP Content-Type / media type 的 type/subtype 解析，以及参数读取。
 * {@link #parse(String)} 和 {@link #matches(String, String)} 仍然只比较 type/subtype，不做通配匹配。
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

    /**
     * 读取 Content-Type 里第一个同名参数的值。
     * 参数名按 ASCII 大小写不敏感比较。token 值按原文返回，保留大小写；引号值去掉引号，并把反斜杠转义还原。
     * {@code charset=UTF-8} 得到 {@code UTF-8}，{@code charset="a\"b"} 得到 {@code a"b}。
     * header 必须能被 {@link #parse(String)} 接受。null、空串、首尾空白、type/subtype 非法时返回空串。
     * name 为 null、空串，或不是 RFC 7230 token 时返回空串。
     * 参数语法是可选空白、{@code ;}、可选空白，然后 {@code token "=" (token / quoted-string)}。
     * {@code =} 两侧不允许空白。token 值不能为空，也不能含 {@code /}。需要斜杠时必须写成引号值，例如 {@code boundary="a/b"}。
     * 引号值里反斜杠转义下一个任意字符；引号未闭合或反斜杠位于末尾时，整个参数区视为非法。
     * 参数区必须一直合法到结尾。找到目标之后，后面的参数仍然要合法，否则返回空串，不返回残缺值。
     * 同名参数出现多次时返回第一处。没有该参数、引号值为空、或参数区非法时都返回空串。
     * 空白规则与 {@link #parse(String)} 相同，按 {@link Character#isWhitespace(char)} 判断。不 trim 整个 header。
     * 不修改 {@link #parse(String)} 和 {@link #matches(String, String)}。
     *
     * @param header Content-Type 文本，允许为 null
     * @param name   参数名，允许为 null
     * @return 参数值；缺失、非法或空值时返回空串
     */
    public static String parameter(String header, String name) {
        if (header == null || name == null || !isTokenString(name)) {
            return "";
        }
        int start = parameterStart(header);
        if (start < 0 || start >= header.length()) {
            return "";
        }
        String found = null;
        int index = start;
        int length = header.length();
        while (index < length) {
            while (index < length && Character.isWhitespace(header.charAt(index))) {
                index++;
            }
            if (index >= length) {
                return "";
            }
            int nameStart = index;
            while (index < length && isToken(header.charAt(index))) {
                index++;
            }
            if (index == nameStart || index >= length || header.charAt(index) != '=') {
                return "";
            }
            int nameEnd = index;
            index++;
            if (index >= length) {
                return "";
            }
            String value;
            if (header.charAt(index) == '"') {
                int[] end = new int[1];
                value = readQuoted(header, index, end);
                if (value == null) {
                    return "";
                }
                index = end[0];
            } else {
                int valueStart = index;
                while (index < length && isToken(header.charAt(index))) {
                    index++;
                }
                if (index == valueStart) {
                    return "";
                }
                value = header.substring(valueStart, index);
            }
            if (found == null && equalsTokenIgnoreCase(header, nameStart, nameEnd, name)) {
                found = value;
            }
            if (index == length) {
                return found == null ? "" : found;
            }
            while (index < length && Character.isWhitespace(header.charAt(index))) {
                index++;
            }
            if (index >= length || header.charAt(index) != ';') {
                return "";
            }
            index++;
            if (index >= length) {
                return "";
            }
        }
        return found == null ? "" : found;
    }

    /**
     * @return 第一个 {@code ;} 之后的下标；没有参数时返回文本长度；{@link #parse(String)} 会拒绝时返回 -1
     */
    private static int parameterStart(String header) {
        if (header.length() == 0) {
            return -1;
        }
        int length = header.length();
        if (Character.isWhitespace(header.charAt(0)) || Character.isWhitespace(header.charAt(length - 1))) {
            return -1;
        }
        int slash = -1;
        for (int i = 0; i < length; i++) {
            char current = header.charAt(i);
            if (current == '/') {
                slash = i;
                break;
            }
            if (!isToken(current)) {
                return -1;
            }
        }
        if (slash <= 0) {
            return -1;
        }
        int subtypeStart = slash + 1;
        if (subtypeStart >= length || !isToken(header.charAt(subtypeStart))) {
            return -1;
        }
        int subtypeEnd = subtypeStart + 1;
        while (subtypeEnd < length && isToken(header.charAt(subtypeEnd))) {
            subtypeEnd++;
        }
        if (subtypeEnd == length) {
            return length;
        }
        int cursor = subtypeEnd;
        while (cursor < length && Character.isWhitespace(header.charAt(cursor))) {
            cursor++;
        }
        if (cursor >= length || header.charAt(cursor) != ';') {
            return -1;
        }
        return cursor + 1;
    }

    private static String readQuoted(String text, int quoteIndex, int[] endOut) {
        StringBuilder out = new StringBuilder();
        int index = quoteIndex + 1;
        int length = text.length();
        while (index < length) {
            char current = text.charAt(index);
            if (current == '"') {
                endOut[0] = index + 1;
                return out.toString();
            }
            if (current == '\\') {
                if (index + 1 >= length) {
                    return null;
                }
                out.append(text.charAt(index + 1));
                index += 2;
                continue;
            }
            out.append(current);
            index++;
        }
        return null;
    }

    private static boolean isTokenString(String text) {
        if (text.length() == 0) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (!isToken(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean equalsTokenIgnoreCase(String header, int start, int end, String name) {
        if (end - start != name.length()) {
            return false;
        }
        for (int i = 0; i < name.length(); i++) {
            if (toLowerAscii(header.charAt(start + i)) != toLowerAscii(name.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static char toLowerAscii(char current) {
        if (current >= 'A' && current <= 'Z') {
            return (char) (current + ('a' - 'A'));
        }
        return current;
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
