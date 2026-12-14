package com.henry.common.utils.ipv6;

/**
 * IPv6 文本。
 * 只处理地址本身，不处理方括号、端口、网卡区域或 CIDR。
 * 不修改 {@code IpUtil}。已发布的 1.0.11 没有这个类。
 */
public class Ipv6Util {

    private Ipv6Util() {
    }

    /**
     * 判断文本是不是 IPv6 地址。
     * 接受 8 组 1 到 4 位十六进制，也接受恰好一处 {@code ::} 压缩。
     * 末尾可以用点分十进制表示最后 32 位，例如 {@code ::ffff:192.0.2.1}。这一段遵守 {@code IpUtil.isIpv4} 的规则，不接受前导零。
     * 十六进制不区分大小写。不 trim。
     * null、空串、前后空格、方括号、区域标识 {@code %}、端口、CIDR、两处 {@code ::}、空组或组数不对时返回 false，不抛异常。
     *
     * @param text 允许为 null
     * @return 合法 IPv6 时返回 true
     */
    public static boolean isIpv6(String text) {
        return parse(text) != null;
    }

    /**
     * 判断文本是不是 IPv6 回环地址 {@code ::1}。
     * 必须先通过 {@link #isIpv6(String)}。压缩形式和全写形式都算，例如 {@code 0:0:0:0:0:0:0:1}。
     * {@code ::2}、{@code ::}、IPv4 {@code 127.0.0.1}、{@code ::ffff:127.0.0.1}、null 和非法文本返回 false，不抛异常。
     * 不修改 {@link #isIpv6(String)} 和 {@link #normalize(String)}。
     *
     * @param text 允许为 null
     * @return IPv6 回环地址时返回 true
     */
    public static boolean isLoopback(String text) {
        int[] parts = parse(text);
        if (parts == null || parts[7] != 1) {
            return false;
        }
        for (int i = 0; i < 7; i++) {
            if (parts[i] != 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * 判断文本是不是未指定 IPv6 地址 {@code ::}。
     * 必须先通过 {@link #isIpv6(String)}。全写的 8 个 0 也算。
     * {@code ::1}、IPv4 {@code 0.0.0.0}、null 和非法文本返回 false，不抛异常。
     * 不修改 {@link #isIpv6(String)} 和 {@link #isLoopback(String)}。
     *
     * @param text 允许为 null
     * @return 未指定地址时返回 true
     */
    public static boolean isUnspecified(String text) {
        int[] parts = parse(text);
        if (parts == null) {
            return false;
        }
        for (int i = 0; i < parts.length; i++) {
            if (parts[i] != 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * 把合法 IPv6 规范成 RFC 5952 的小写压缩形式。
     * 去掉每组前导零。连续至少两个 0 的最长一段写成 {@code ::}；长度相同时取最左边的一段。
     * 输入里的点分十进制会改写成两个十六进制组，输出不再保留点分形式。
     * {@link #isIpv6(String)} 为 false 时抛出 {@link IllegalArgumentException}，不返回残缺结果。
     *
     * @param text IPv6 文本，不能为非法文本
     * @return 小写压缩形式
     */
    public static String normalize(String text) {
        int[] parts = parse(text);
        if (parts == null) {
            throw new IllegalArgumentException("ipv6 is invalid");
        }
        int start = -1;
        int bestStart = -1;
        int bestLength = 0;
        for (int i = 0; i <= parts.length; i++) {
            if (i < parts.length && parts[i] == 0) {
                if (start < 0) {
                    start = i;
                }
                continue;
            }
            if (start >= 0) {
                int length = i - start;
                if (length > bestLength) {
                    bestStart = start;
                    bestLength = length;
                }
                start = -1;
            }
        }
        if (bestLength < 2) {
            bestStart = -1;
        }
        StringBuilder out = new StringBuilder(39);
        if (bestStart < 0) {
            appendRange(out, parts, 0, parts.length);
            return out.toString();
        }
        appendRange(out, parts, 0, bestStart);
        out.append("::");
        appendRange(out, parts, bestStart + bestLength, parts.length);
        return out.toString();
    }

    private static void appendRange(StringBuilder out, int[] parts, int from, int to) {
        for (int i = from; i < to; i++) {
            if (out.length() > 0 && out.charAt(out.length() - 1) != ':') {
                out.append(':');
            }
            out.append(Integer.toString(parts[i], 16));
        }
    }

    private static int[] parse(String text) {
        if (text == null || text.length() == 0) {
            return null;
        }
        int compressedAt = text.indexOf("::");
        if (compressedAt >= 0 && text.indexOf("::", compressedAt + 2) >= 0) {
            return null;
        }
        String head;
        String tail;
        boolean compressed;
        if (compressedAt < 0) {
            compressed = false;
            head = text;
            tail = "";
        } else {
            compressed = true;
            head = text.substring(0, compressedAt);
            tail = text.substring(compressedAt + 2);
        }
        boolean dottedOnHead = head.indexOf('.') >= 0;
        if (dottedOnHead && (compressed || tail.length() > 0)) {
            return null;
        }
        int[] headParts = parsePieces(head, dottedOnHead);
        int[] tailParts = parsePieces(tail, tail.indexOf('.') >= 0);
        if (headParts == null || tailParts == null) {
            return null;
        }
        int count = headParts.length + tailParts.length;
        if (compressed) {
            if (count > 7) {
                return null;
            }
        } else if (count != 8) {
            return null;
        }
        int[] parts = new int[8];
        System.arraycopy(headParts, 0, parts, 0, headParts.length);
        System.arraycopy(tailParts, 0, parts, 8 - tailParts.length, tailParts.length);
        return parts;
    }

    private static int[] parsePieces(String text, boolean allowDottedTail) {
        if (text.length() == 0) {
            return new int[0];
        }
        int colons = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ':') {
                colons++;
            }
        }
        String[] pieces = new String[colons + 1];
        int piece = 0;
        int start = 0;
        for (int i = 0; i <= text.length(); i++) {
            if (i == text.length() || text.charAt(i) == ':') {
                pieces[piece++] = text.substring(start, i);
                start = i + 1;
            }
        }
        int extra = 0;
        if (allowDottedTail) {
            extra = 1;
        }
        int[] values = new int[pieces.length + extra];
        int index = 0;
        for (int i = 0; i < pieces.length; i++) {
            String current = pieces[i];
            if (current.length() == 0) {
                return null;
            }
            boolean last = i == pieces.length - 1;
            if (current.indexOf('.') >= 0) {
                if (!last || !allowDottedTail) {
                    return null;
                }
                long ipv4 = parseIpv4(current);
                if (ipv4 < 0L) {
                    return null;
                }
                values[index++] = (int) ((ipv4 >>> 16) & 0xffffL);
                values[index++] = (int) (ipv4 & 0xffffL);
                continue;
            }
            if (current.length() > 4) {
                return null;
            }
            int value = 0;
            for (int j = 0; j < current.length(); j++) {
                int digit = hexDigit(current.charAt(j));
                if (digit < 0) {
                    return null;
                }
                value = (value << 4) | digit;
            }
            values[index++] = value;
        }
        if (index != values.length) {
            return null;
        }
        return values;
    }

    private static long parseIpv4(String text) {
        int partIndex = 0;
        int value = 0;
        int digits = 0;
        boolean leadingZero = false;
        long result = 0L;
        for (int i = 0; i <= text.length(); i++) {
            boolean boundary = i == text.length();
            char current = boundary ? '.' : text.charAt(i);
            if (current == '.') {
                if (digits == 0 || partIndex == 4) {
                    return -1;
                }
                result = (result << 8) | value;
                partIndex++;
                value = 0;
                digits = 0;
                leadingZero = false;
                continue;
            }
            if (current < '0' || current > '9') {
                return -1;
            }
            if (digits == 0 && current == '0') {
                leadingZero = true;
            } else if (leadingZero) {
                return -1;
            }
            digits++;
            if (digits > 3) {
                return -1;
            }
            value = value * 10 + (current - '0');
            if (value > 255) {
                return -1;
            }
        }
        if (partIndex != 4) {
            return -1;
        }
        return result;
    }

    private static int hexDigit(char current) {
        if (current >= '0' && current <= '9') {
            return current - '0';
        }
        if (current >= 'a' && current <= 'f') {
            return current - 'a' + 10;
        }
        if (current >= 'A' && current <= 'F') {
            return current - 'A' + 10;
        }
        return -1;
    }
}
