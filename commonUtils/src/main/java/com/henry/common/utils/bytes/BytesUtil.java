package com.henry.common.utils.bytes;

/**
 * byte 数组的空判断和拼接。
 * 不处理流，也不代替 {@code ArrayUtil} 的 int 或 Object 数组方法。
 * 不使用 Android API。
 */
public class BytesUtil {

    private BytesUtil() {
    }

    /**
     * 判断 byte 数组是否没有内容。
     * data 为 null 或长度为 0 时返回 true。
     *
     * @param data 允许为 null
     * @return 没有内容时返回 true
     */
    public static boolean isEmpty(byte[] data) {
        return data == null || data.length == 0;
    }

    /**
     * 拼接两个 byte 数组，返回新数组。
     * 任一侧为 null 时按空数组处理。不修改传入的数组。
     * 两侧都是 null 时返回长度为 0 的新数组，不返回 null。
     * 两段长度之和超出 int 时抛出 {@link IllegalArgumentException}。
     *
     * @param left  左段，允许为 null
     * @param right 右段，允许为 null
     * @return 新的拼接结果
     */
    public static byte[] concat(byte[] left, byte[] right) {
        int leftLength = left == null ? 0 : left.length;
        int rightLength = right == null ? 0 : right.length;
        if (leftLength > Integer.MAX_VALUE - rightLength) {
            throw new IllegalArgumentException("concat length overflows");
        }
        byte[] out = new byte[leftLength + rightLength];
        if (leftLength > 0) {
            System.arraycopy(left, 0, out, 0, leftLength);
        }
        if (rightLength > 0) {
            System.arraycopy(right, 0, out, leftLength, rightLength);
        }
        return out;
    }

    /**
     * 查找 byte 数组中第一处等于 value 的下标。
     * data 为 null 或没有匹配时返回 -1。不修改 data。
     * 比较的是 8 位值，{@code (byte) 0xff} 与 {@code (byte) -1} 相同。
     *
     * @param data  允许为 null
     * @param value 要查找的字节
     * @return 第一处匹配下标；未找到时返回 -1
     */
    public static int indexOf(byte[] data, byte value) {
        if (data == null) {
            return -1;
        }
        for (int i = 0; i < data.length; i++) {
            if (data[i] == value) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 查找 pattern 在 data 中首次出现的起始下标。
     * 找不到时返回 -1。data 或 pattern 为 null 时返回 -1。
     * pattern 为空数组且 data 不是 null 时返回 0，包括 data 也是空数组。
     * 比较的是 8 位值，{@code (byte) 0xff} 与 {@code (byte) -1} 相同。不修改入参。
     * 不修改 {@link #indexOf(byte[], byte)}。
     *
     * @param data    原数组，允许为 null
     * @param pattern 要查找的字节序列，允许为 null
     * @return 首次出现的起始下标；未找到时返回 -1
     */
    public static int indexOf(byte[] data, byte[] pattern) {
        if (data == null || pattern == null) {
            return -1;
        }
        if (pattern.length == 0) {
            return 0;
        }
        if (pattern.length > data.length) {
            return -1;
        }
        int limit = data.length - pattern.length;
        for (int i = 0; i <= limit; i++) {
            boolean matched = true;
            for (int j = 0; j < pattern.length; j++) {
                if (data[i + j] != pattern[j]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 查找 pattern 在 data 中最后一次出现的起始下标。
     * 规则与 {@link #indexOf(byte[], byte[])} 对称，从后往前找。
     * data 或 pattern 为 null 时返回 -1。pattern 为空数组且 data 不是 null 时返回 {@code data.length}，
     * 包括 data 也是空数组。找不到时返回 -1。
     * 比较的是 8 位值，{@code (byte) 0xff} 与 {@code (byte) -1} 相同。不修改入参。
     * 不修改 {@link #indexOf(byte[], byte[])} 和 {@link #lastIndexOf(byte[], byte)}。
     *
     * @param data    原数组，允许为 null
     * @param pattern 要查找的字节序列，允许为 null
     * @return 最后一次出现的起始下标；未找到时返回 -1
     */
    public static int lastIndexOf(byte[] data, byte[] pattern) {
        if (data == null || pattern == null) {
            return -1;
        }
        if (pattern.length == 0) {
            return data.length;
        }
        if (pattern.length > data.length) {
            return -1;
        }
        for (int i = data.length - pattern.length; i >= 0; i--) {
            boolean matched = true;
            for (int j = 0; j < pattern.length; j++) {
                if (data[i + j] != pattern[j]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 查找 byte 数组中最后一处等于 value 的下标。
     * data 为 null 或没有匹配时返回 -1。不修改 data。
     * 比较规则与 {@link #indexOf(byte[], byte)} 相同，{@code (byte) 0xff} 与 {@code (byte) -1} 相同。
     *
     * @param data  允许为 null
     * @param value 要查找的字节
     * @return 最后一处匹配下标；未找到时返回 -1
     */
    public static int lastIndexOf(byte[] data, byte value) {
        if (data == null) {
            return -1;
        }
        for (int i = data.length - 1; i >= 0; i--) {
            if (data[i] == value) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 判断 byte 数组是否包含指定字节。
     * data 为 null 时返回 false。不修改 data。
     * 比较的是 8 位值，{@code (byte) 0xff} 与 {@code (byte) -1} 相同。
     * 查找使用 {@link #indexOf(byte[], byte)}，不修改 {@link #indexOf(byte[], byte)} 和 {@link #lastIndexOf(byte[], byte)}。
     *
     * @param data  允许为 null
     * @param value 要查找的字节
     * @return 找到时返回 true
     */
    public static boolean contains(byte[] data, byte value) {
        return indexOf(data, value) >= 0;
    }

    /**
     * 判断 data 是否包含 pattern 这一段字节。
     * data 或 pattern 为 null 时返回 false。pattern 为空数组且 data 不是 null 时返回 true，包括 data 也是空数组。
     * 其余情况等价于 {@code indexOf(data, pattern) >= 0}。比较的是 8 位值，{@code (byte) 0xff} 与 {@code (byte) -1} 相同。
     * 不修改入参。不修改 {@link #contains(byte[], byte)} 和 {@link #indexOf(byte[], byte[])}。
     * 第二个参数是数组；查找单个字节仍调用 {@link #contains(byte[], byte)}。
     *
     * @param data    原数组，允许为 null
     * @param pattern 要查找的字节序列，允许为 null
     * @return 找到该序列时返回 true
     */
    public static boolean contains(byte[] data, byte[] pattern) {
        return indexOf(data, pattern) >= 0;
    }

    /**
     * 判断 data 是否以 prefix 开头。
     * data 或 prefix 为 null 时返回 false。prefix 为空数组且 data 不是 null 时返回 true，包括 data 也是空数组。
     * prefix 比 data 长时返回 false。不修改入参。
     * 比较的是 8 位值，{@code (byte) 0xff} 与 {@code (byte) -1} 相同。
     * 不修改 {@link #indexOf(byte[], byte)}。
     *
     * @param data   原数组，允许为 null
     * @param prefix 前缀，允许为 null
     * @return 以前缀开头时返回 true
     */
    public static boolean startsWith(byte[] data, byte[] prefix) {
        if (data == null || prefix == null) {
            return false;
        }
        if (prefix.length > data.length) {
            return false;
        }
        for (int i = 0; i < prefix.length; i++) {
            if (data[i] != prefix[i]) {
                return false;
            }
        }
        return true;
    }

    /**
     * 判断 data 是否以 suffix 结尾。
     * 规则与 {@link #startsWith(byte[], byte[])} 对称。
     * data 或 suffix 为 null 时返回 false。suffix 为空数组且 data 不是 null 时返回 true，包括 data 也是空数组。
     * suffix 比 data 长时返回 false。不修改入参。
     * 比较的是 8 位值，{@code (byte) 0xff} 与 {@code (byte) -1} 相同。
     * 不修改 {@link #startsWith(byte[], byte[])}。
     *
     * @param data   原数组，允许为 null
     * @param suffix 后缀，允许为 null
     * @return 以后缀结尾时返回 true
     */
    public static boolean endsWith(byte[] data, byte[] suffix) {
        if (data == null || suffix == null) {
            return false;
        }
        if (suffix.length > data.length) {
            return false;
        }
        int offset = data.length - suffix.length;
        for (int i = 0; i < suffix.length; i++) {
            if (data[offset + i] != suffix[i]) {
                return false;
            }
        }
        return true;
    }

    /**
     * 返回 byte 数组的一段，结果是新数组。
     * 语义与 {@code ArrayUtil.subarray(int[], int, int)} 相同。
     * data 为 null 时返回 null。不修改 data。
     * 要求 {@code 0 <= startInclusive <= endExclusive <= data.length}，否则抛出 {@link IndexOutOfBoundsException}。
     * 起止相等时返回长度为 0 的新数组。endExclusive 超过长度时不补 0。
     *
     * @param data           原数组，允许为 null
     * @param startInclusive 起始下标，包含
     * @param endExclusive   结束下标，不包含
     * @return 新数组；data 为 null 时返回 null
     */
    public static byte[] subarray(byte[] data, int startInclusive, int endExclusive) {
        if (data == null) {
            return null;
        }
        if (startInclusive < 0 || endExclusive < startInclusive || endExclusive > data.length) {
            throw new IndexOutOfBoundsException("subarray range is invalid");
        }
        byte[] out = new byte[endExclusive - startInclusive];
        if (out.length > 0) {
            System.arraycopy(data, startInclusive, out, 0, out.length);
        }
        return out;
    }

    /**
     * 判断两个 byte 数组的内容是否相同。
     * 两边都为 null 时返回 true。只有一边为 null 时返回 false。同一引用返回 true。
     * 长度不同返回 false。长度相同后按每个字节比较，{@code (byte) 0xff} 与 {@code (byte) -1} 相同。
     * 这是普通相等，不是密码学比较。不修改入参。
     * 不修改 {@link #contains(byte[], byte[])} 和 {@link #indexOf(byte[], byte)}。
     *
     * @param left  左数组，允许为 null
     * @param right 右数组，允许为 null
     * @return 内容相同或同为 null 时返回 true
     */
    public static boolean equals(byte[] left, byte[] right) {
        if (left == right) {
            return true;
        }
        if (left == null || right == null) {
            return false;
        }
        if (left.length != right.length) {
            return false;
        }
        for (int i = 0; i < left.length; i++) {
            if (left[i] != right[i]) {
                return false;
            }
        }
        return true;
    }

    /**
     * 按位异或两个等长 byte 数组，返回新数组。
     * left 或 right 为 null，或两边长度不同，抛出 {@link IllegalArgumentException}。
     * 两边都是空数组时返回长度为 0 的新数组。不修改入参。
     * {@code (byte) 0xff} 与 {@code (byte) -1} 相同。不修改 {@link #equals(byte[], byte[])}。
     *
     * @param left  左数组，不能为 null
     * @param right 右数组，不能为 null
     * @return 异或结果
     */
    public static byte[] xor(byte[] left, byte[] right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("array is null");
        }
        if (left.length != right.length) {
            throw new IllegalArgumentException("array lengths differ");
        }
        byte[] out = new byte[left.length];
        for (int i = 0; i < left.length; i++) {
            out[i] = (byte) (left[i] ^ right[i]);
        }
        return out;
    }

    /**
     * 返回 byte 数组的逆序副本。
     * 不修改 data。data 为 null 时返回 null。
     * 空数组返回新的空数组，不是传入的那个引用。单元素返回只含该元素的新数组。
     * {@code (byte) 0xff} 与 {@code (byte) -1} 按原字节保留。
     * 不修改 {@link #xor(byte[], byte[])} 和 {@link #subarray(byte[], int, int)}。
     *
     * @param data 原数组，允许为 null
     * @return 逆序后的新数组；data 为 null 时返回 null
     */
    public static byte[] reverse(byte[] data) {
        if (data == null) {
            return null;
        }
        byte[] out = new byte[data.length];
        for (int i = 0; i < data.length; i++) {
            out[i] = data[data.length - 1 - i];
        }
        return out;
    }

    /**
     * 统计 byte 数组里等于 value 的元素个数。
     * data 为 null 时抛出 {@link IllegalArgumentException}。空数组返回 0。
     * {@code (byte) 0xff} 与 {@code (byte) -1} 相等。不修改 data。
     * 不修改 {@link #reverse(byte[])}。
     *
     * @param data  原数组，不能为 null
     * @param value 要统计的字节
     * @return 相等元素的个数
     */
    public static int count(byte[] data, byte value) {
        if (data == null) {
            throw new IllegalArgumentException("array is null");
        }
        int count = 0;
        for (int i = 0; i < data.length; i++) {
            if (data[i] == value) {
                count++;
            }
        }
        return count;
    }

    /**
     * 返回两个等长 byte 数组中不同字节的个数。
     * 这是普通比较，不是密码学比较。{@code (byte) 0xff} 与 {@code (byte) -1} 相同。
     * 任一边为 null，或两边长度不同时抛出 {@link IllegalArgumentException}。
     * 两边都是空数组时返回 0。不修改入参。
     * 不修改 {@link #equals(byte[], byte[])} 和 {@link #count(byte[], byte)}。
     *
     * @param left  左数组，不能为 null
     * @param right 右数组，不能为 null
     * @return 不同字节的个数
     */
    public static int hamming(byte[] left, byte[] right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("array is null");
        }
        if (left.length != right.length) {
            throw new IllegalArgumentException("array lengths differ");
        }
        int distance = 0;
        for (int i = 0; i < left.length; i++) {
            if (left[i] != right[i]) {
                distance++;
            }
        }
        return distance;
    }

    /**
     * 返回两个 byte 数组第一个不同字节的下标。
     * 完全相同（包括两个空数组）时返回 -1。一边是另一边的前缀时，返回较短数组的长度。
     * {@code mismatch(new byte[] {1, 2, 3}, new byte[] {1, 9, 3})} 是 1。
     * {@code mismatch(new byte[] {1, 2}, new byte[] {1, 2, 3})} 是 2。
     * 任一边为 null 时抛出 {@link IllegalArgumentException}。不修改入参。
     * 不修改 {@link #equals(byte[], byte[])} 和 {@link #hamming(byte[], byte[])}。
     *
     * @param left  左数组，不能为 null
     * @param right 右数组，不能为 null
     * @return 第一个不同位置；完全相同时返回 -1
     */
    public static int mismatch(byte[] left, byte[] right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("array is null");
        }
        int limit = left.length < right.length ? left.length : right.length;
        for (int i = 0; i < limit; i++) {
            if (left[i] != right[i]) {
                return i;
            }
        }
        if (left.length == right.length) {
            return -1;
        }
        return limit;
    }

    /**
     * 返回两个 byte 数组从开头起相同的字节数。
     * 任一边为空时返回 0。{@code commonPrefixLength(new byte[] {1, 2, 3}, new byte[] {1, 2, 9})} 是 2。
     * 任一边为 null 时抛出 {@link IllegalArgumentException}。不修改入参。
     * 不修改 {@link #mismatch(byte[], byte[])} 和 {@link #startsWith(byte[], byte[])}。
     *
     * @param left  左数组，不能为 null
     * @param right 右数组，不能为 null
     * @return 公共前缀长度
     */
    public static int commonPrefixLength(byte[] left, byte[] right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("array is null");
        }
        int limit = left.length < right.length ? left.length : right.length;
        int length = 0;
        while (length < limit && left[length] == right[length]) {
            length++;
        }
        return length;
    }

    /**
     * 返回两个 byte 数组从末尾起相同的字节数。
     * 任一边为空时返回 0。{@code commonSuffixLength(new byte[] {1, 2, 3}, new byte[] {9, 2, 3})} 是 2。
     * 任一边为 null 时抛出 {@link IllegalArgumentException}。不修改入参。
     * 不修改 {@link #commonPrefixLength(byte[], byte[])} 和 {@link #endsWith(byte[], byte[])}。
     *
     * @param left  左数组，不能为 null
     * @param right 右数组，不能为 null
     * @return 公共后缀长度
     */
    public static int commonSuffixLength(byte[] left, byte[] right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("array is null");
        }
        int limit = left.length < right.length ? left.length : right.length;
        int length = 0;
        while (length < limit
                && left[left.length - 1 - length] == right[right.length - 1 - length]) {
            length++;
        }
        return length;
    }
}
