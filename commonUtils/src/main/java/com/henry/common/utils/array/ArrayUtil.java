package com.henry.common.utils.array;

/**
 * 数组查找。
 * 已发布的 1.0.4 没有这个类。不使用 Android API。
 * {@code CollectionUtil.isEmpty(Object[])} 仍然可用，本类另有同名方法，两者都不修改对方。
 */
public class ArrayUtil {

    private ArrayUtil() {
    }

    /**
     * 判断 int 数组是否没有元素。
     *
     * @param data 允许为 null
     * @return data 为 null 或长度为 0 时返回 true
     */
    public static boolean isEmpty(int[] data) {
        return data == null || data.length == 0;
    }

    /**
     * 判断对象数组是否没有元素。
     * data 为 null 或长度为 0 时返回 true。含 null 元素但长度大于 0 时返回 false。
     * 不修改 {@code CollectionUtil.isEmpty(Object[])}，也不修改 {@link #isEmpty(int[])}。
     *
     * @param data 允许为 null
     * @return data 为 null 或长度为 0 时返回 true
     */
    public static boolean isEmpty(Object[] data) {
        return data == null || data.length == 0;
    }

    /**
     * 查找对象数组中第一个匹配元素的下标。
     * data 为 null 或没有匹配时返回 -1。
     * value 允许为 null；元素和 value 都为 null 时算匹配。
     * 比较使用 {@link Object#equals(Object)}，元素本身是数组时只按引用相等，不比较数组内容。
     *
     * @param data  允许为 null
     * @param value 允许为 null
     * @return 第一个匹配下标；未找到时返回 -1
     */
    public static int indexOf(Object[] data, Object value) {
        if (data == null) {
            return -1;
        }
        for (int i = 0; i < data.length; i++) {
            if (value == null ? data[i] == null : value.equals(data[i])) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 判断对象数组是否包含指定元素。规则与 {@link #indexOf(Object[], Object)} 相同。
     *
     * @param data  允许为 null
     * @param value 允许为 null
     * @return 找到时返回 true
     */
    public static boolean contains(Object[] data, Object value) {
        return indexOf(data, value) >= 0;
    }

    /**
     * 查找对象数组中最后一个匹配元素的下标。
     * data 为 null 或没有匹配时返回 -1。比较规则与 {@link #indexOf(Object[], Object)} 相同。
     *
     * @param data  允许为 null
     * @param value 允许为 null
     * @return 最后一处匹配下标；未找到时返回 -1
     */
    public static int lastIndexOf(Object[] data, Object value) {
        if (data == null) {
            return -1;
        }
        for (int i = data.length - 1; i >= 0; i--) {
            if (value == null ? data[i] == null : value.equals(data[i])) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 查找 int 数组中第一个等于 value 的下标。
     * data 为 null 或没有匹配时返回 -1。
     *
     * @param data  允许为 null
     * @param value 要查找的值
     * @return 第一个匹配下标；未找到时返回 -1
     */
    public static int indexOf(int[] data, int value) {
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
     * 判断 int 数组是否包含指定值。
     * data 为 null 时返回 false。
     *
     * @param data  允许为 null
     * @param value 要查找的值
     * @return 找到时返回 true
     */
    public static boolean contains(int[] data, int value) {
        return indexOf(data, value) >= 0;
    }

    /**
     * 查找 int 数组中最后一个等于 value 的下标。
     * data 为 null 或没有匹配时返回 -1。
     * 不修改 {@link #indexOf(int[], int)}，那个方法返回的是第一处匹配。
     *
     * @param data  允许为 null
     * @param value 要查找的值
     * @return 最后一处匹配下标；未找到时返回 -1
     */
    public static int lastIndexOf(int[] data, int value) {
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
     * 拼接两个 int 数组，返回新数组。
     * 任一侧为 null 时按空数组处理。不修改传入的数组。
     * 两侧都是 null 时返回长度为 0 的新数组，不返回 null。
     * 两段长度之和超出 int 时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #isEmpty(int[])}。
     *
     * @param left  左段，允许为 null
     * @param right 右段，允许为 null
     * @return 新的拼接结果
     */
    public static int[] concat(int[] left, int[] right) {
        int leftLength = left == null ? 0 : left.length;
        int rightLength = right == null ? 0 : right.length;
        if (leftLength > Integer.MAX_VALUE - rightLength) {
            throw new IllegalArgumentException("concat length overflows");
        }
        int[] out = new int[leftLength + rightLength];
        if (leftLength > 0) {
            System.arraycopy(left, 0, out, 0, leftLength);
        }
        if (rightLength > 0) {
            System.arraycopy(right, 0, out, leftLength, rightLength);
        }
        return out;
    }

    /**
     * 拼接两个对象数组，返回新的 {@code Object[]}。
     * 任一侧为 null 时按空数组处理。两侧都是 null 时返回长度为 0 的新数组，不返回 null。
     * 不修改传入的数组。长度之和超出 int 时抛出 {@link IllegalArgumentException}。
     * 结果始终是 {@code Object[]}，不按元素的运行时类型再包装成 {@code String[]} 或其他数组类型。
     * 两个参数都是 null 时，本方法与 {@link #concat(int[], int[])} 都匹配，调用处需要强制转换。
     * 不修改 {@link #concat(int[], int[])}。
     *
     * @param left  左段，允许为 null
     * @param right 右段，允许为 null
     * @return 新的 Object[]
     */
    public static Object[] concat(Object[] left, Object[] right) {
        int leftLength = left == null ? 0 : left.length;
        int rightLength = right == null ? 0 : right.length;
        if (leftLength > Integer.MAX_VALUE - rightLength) {
            throw new IllegalArgumentException("concat length overflows");
        }
        Object[] out = new Object[leftLength + rightLength];
        if (leftLength > 0) {
            System.arraycopy(left, 0, out, 0, leftLength);
        }
        if (rightLength > 0) {
            System.arraycopy(right, 0, out, leftLength, rightLength);
        }
        return out;
    }

    /**
     * 返回 int 数组的一段，结果是新数组。
     * data 为 null 时返回 null。不修改 data。
     * 要求 {@code 0 <= startInclusive <= endExclusive <= data.length}，否则抛出 {@link IndexOutOfBoundsException}。
     * 起止相等时返回长度为 0 的新数组。endExclusive 超过长度时不补 0。
     *
     * @param data           原数组，允许为 null
     * @param startInclusive 起始下标，包含
     * @param endExclusive   结束下标，不包含
     * @return 新数组；data 为 null 时返回 null
     */
    public static int[] subarray(int[] data, int startInclusive, int endExclusive) {
        if (data == null) {
            return null;
        }
        if (startInclusive < 0 || endExclusive < startInclusive || endExclusive > data.length) {
            throw new IndexOutOfBoundsException("subarray range is invalid");
        }
        int[] out = new int[endExclusive - startInclusive];
        if (out.length > 0) {
            System.arraycopy(data, startInclusive, out, 0, out.length);
        }
        return out;
    }

    /**
     * 返回对象数组的一段，结果是新的 {@code Object[]}。
     * 规则与 {@link #subarray(int[], int, int)} 相同。
     * data 为 null 时返回 null。不修改 data，也不补 null。
     * 要求 {@code 0 <= startInclusive <= endExclusive <= data.length}，否则抛出 {@link IndexOutOfBoundsException}。
     * 起止相等时返回长度为 0 的新数组。结果的运行时类型始终是 {@code Object[]}，即使入参是 {@code String[]}。
     * 传入 {@code null} 字面量时与 {@code int[]} 重载存在歧义，调用处需要强制转换。这与 {@link #isEmpty(Object[])} 相同。
     * 不修改 {@link #subarray(int[], int, int)}。
     *
     * @param data           原数组，允许为 null
     * @param startInclusive 起始下标，包含
     * @param endExclusive   结束下标，不包含
     * @return 新的 {@code Object[]}；data 为 null 时返回 null
     */
    public static Object[] subarray(Object[] data, int startInclusive, int endExclusive) {
        if (data == null) {
            return null;
        }
        if (startInclusive < 0 || endExclusive < startInclusive || endExclusive > data.length) {
            throw new IndexOutOfBoundsException("subarray range is invalid");
        }
        Object[] out = new Object[endExclusive - startInclusive];
        if (out.length > 0) {
            System.arraycopy(data, startInclusive, out, 0, out.length);
        }
        return out;
    }

    /**
     * 判断 int 数组是否以 prefix 开头。
     * 规则与 {@code BytesUtil.startsWith(byte[], byte[])} 对称。
     * data 或 prefix 为 null 时返回 false。prefix 为空数组且 data 不是 null 时返回 true，包括 data 也是空数组。
     * prefix 比 data 长时返回 false。不修改入参。
     * 另有 {@link #startsWith(Object[], Object[])}。两个参数都是 null 字面量时需要强制转换，本方法的比较和返回值不变。
     *
     * @param data   原数组，允许为 null
     * @param prefix 前缀，允许为 null
     * @return 以前缀开头时返回 true
     */
    public static boolean startsWith(int[] data, int[] prefix) {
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
     * 判断 int 数组是否以 suffix 结尾。
     * 规则与 {@link #startsWith(int[], int[])} 对称。
     * data 或 suffix 为 null 时返回 false。suffix 为空数组且 data 不是 null 时返回 true，包括 data 也是空数组。
     * suffix 比 data 长时返回 false。不修改入参。
     * 另有 {@link #endsWith(Object[], Object[])}。两个参数都是 null 字面量时需要强制转换，本方法的行为不变。
     * 不修改 {@link #startsWith(int[], int[])}。
     *
     * @param data   原数组，允许为 null
     * @param suffix 后缀，允许为 null
     * @return 以后缀结尾时返回 true
     */
    public static boolean endsWith(int[] data, int[] suffix) {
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
     * 判断对象数组是否以 suffix 结尾。
     * 规则与 {@link #endsWith(int[], int[])} 对称。
     * data 或 suffix 为 null 时返回 false。suffix 为空数组且 data 不是 null 时返回 true，包括 data 也是空数组。
     * suffix 比 data 长时返回 false。不修改入参。
     * 元素比较与 {@link #indexOf(Object[], Object)} 相同：两端都为 null 时算匹配，否则使用 {@link Object#equals(Object)}。
     * 元素本身是数组时只按引用相等。{@code endsWith(null, null)} 与 {@code int[]} 重载有歧义，调用处需要强制转换。
     * 不修改 {@link #endsWith(int[], int[])}。
     *
     * @param data   原数组，允许为 null
     * @param suffix 后缀，允许为 null
     * @return 以后缀结尾时返回 true
     */
    public static boolean endsWith(Object[] data, Object[] suffix) {
        if (data == null || suffix == null) {
            return false;
        }
        if (suffix.length > data.length) {
            return false;
        }
        int offset = data.length - suffix.length;
        for (int i = 0; i < suffix.length; i++) {
            Object expected = suffix[i];
            Object actual = data[offset + i];
            if (expected == null ? actual != null : !expected.equals(actual)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 判断对象数组是否以 prefix 开头。
     * 规则与 {@link #startsWith(int[], int[])} 以及 {@link #endsWith(Object[], Object[])} 对称。
     * data 或 prefix 为 null 时返回 false。prefix 为空数组且 data 不是 null 时返回 true，包括 data 也是空数组。
     * prefix 比 data 长时返回 false。不修改入参。
     * 元素比较与 {@link #endsWith(Object[], Object[])}、{@link #indexOf(Object[], Object)} 相同：
     * 两端都为 null 时算匹配，否则使用 {@link Object#equals(Object)}。
     * 元素本身是数组时只按 equals 和引用规则，不做深比较。
     * {@code startsWith(null, null)} 与 {@link #startsWith(int[], int[])}、{@link #endsWith(Object[], Object[])} 都有重载歧义，调用处需要强制转换。
     * 不修改 {@link #startsWith(int[], int[])} 和 {@link #endsWith(Object[], Object[])}。
     *
     * @param data   原数组，允许为 null
     * @param prefix 前缀，允许为 null
     * @return 以前缀开头时返回 true
     */
    public static boolean startsWith(Object[] data, Object[] prefix) {
        if (data == null || prefix == null) {
            return false;
        }
        if (prefix.length > data.length) {
            return false;
        }
        for (int i = 0; i < prefix.length; i++) {
            Object expected = prefix[i];
            Object actual = data[i];
            if (expected == null ? actual != null : !expected.equals(actual)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 判断两个 int 数组的内容是否相同。
     * 两边都为 null 时返回 true。只有一边为 null 时返回 false。同一引用返回 true。
     * 长度不同返回 false。不修改入参。
     * 不修改 {@link #reverse(int[])}。
     *
     * @param left  左数组，允许为 null
     * @param right 右数组，允许为 null
     * @return 内容相同或同为 null 时返回 true
     */
    public static boolean equals(int[] left, int[] right) {
        if (left == right) {
            return true;
        }
        if (left == null || right == null || left.length != right.length) {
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
     * 返回 int 数组中的最小值。
     * data 为 null 或长度为 0 时抛出 {@link IllegalArgumentException}。
     * 包含 {@link Integer#MIN_VALUE}。不修改 data。
     * 不修改 {@link #equals(int[], int[])}。
     *
     * @param data 原数组，不能为 null 或空
     * @return 最小元素
     */
    public static int min(int[] data) {
        if (data == null || data.length == 0) {
            throw new IllegalArgumentException("array is empty");
        }
        int minimum = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] < minimum) {
                minimum = data[i];
            }
        }
        return minimum;
    }

    /**
     * 返回 int 数组中的最大值。
     * data 为 null 或长度为 0 时抛出 {@link IllegalArgumentException}。
     * 包含 {@link Integer#MAX_VALUE}。不修改 data。
     * 不修改 {@link #min(int[])}。
     *
     * @param data 原数组，不能为 null 或空
     * @return 最大元素
     */
    public static int max(int[] data) {
        if (data == null || data.length == 0) {
            throw new IllegalArgumentException("array is empty");
        }
        int maximum = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] > maximum) {
                maximum = data[i];
            }
        }
        return maximum;
    }

    /**
     * 返回 int 数组元素之和，用 long 累加，避免 int 溢出。
     * data 为 null 或长度为 0 时抛出 {@link IllegalArgumentException}。
     * {@code Integer.MAX_VALUE} 加 1 得到 {@code 2147483648}。不修改 data。
     * 不修改 {@link #max(int[])} 和 {@link #min(int[])}。
     *
     * @param data 原数组，不能为 null 或空
     * @return 元素之和
     */
    public static long sum(int[] data) {
        if (data == null || data.length == 0) {
            throw new IllegalArgumentException("array is empty");
        }
        long total = 0L;
        for (int i = 0; i < data.length; i++) {
            total += data[i];
        }
        return total;
    }

    /**
     * 统计 int 数组里等于 value 的元素个数。
     * data 为 null 时抛出 {@link IllegalArgumentException}。空数组返回 0。
     * 不修改 data。不修改 {@link #sum(int[])}。
     *
     * @param data  原数组，不能为 null
     * @param value 要统计的值
     * @return 相等元素的个数
     */
    public static int count(int[] data, int value) {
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
     * 返回 int 数组的逆序副本。
     * 不修改 data。data 为 null 时返回 null。
     * 空数组返回新的空数组，不是传入的那个引用。单元素返回只含该元素的新数组。
     * 不修改 {@link #subarray(int[], int, int)} 和 {@link #concat(int[], int[])}。
     *
     * @param data 原数组，允许为 null
     * @return 逆序后的新数组；data 为 null 时返回 null
     */
    public static int[] reverse(int[] data) {
        if (data == null) {
            return null;
        }
        int[] out = new int[data.length];
        for (int i = 0; i < data.length; i++) {
            out[i] = data[data.length - 1 - i];
        }
        return out;
    }

    /**
     * 返回第一个最小值的下标。
     * 有多个最小值时返回最左边的那个。{@code indexOfMin(new int[] {3, 1, 1})} 是 1。
     * data 为 null 或长度为 0 时抛出 {@link IllegalArgumentException}。不修改 data。
     * 不修改 {@link #min(int[])}。
     *
     * @param data 原数组，不能为 null 或空
     * @return 最小值的下标
     */
    public static int indexOfMin(int[] data) {
        if (data == null || data.length == 0) {
            throw new IllegalArgumentException("array is empty");
        }
        int best = 0;
        for (int i = 1; i < data.length; i++) {
            if (data[i] < data[best]) {
                best = i;
            }
        }
        return best;
    }

    /**
     * 返回第一个最大值的下标。
     * 有多个最大值时返回最左边的那个。{@code indexOfMax(new int[] {1, 3, 3})} 是 1。
     * data 为 null 或长度为 0 时抛出 {@link IllegalArgumentException}。不修改 data。
     * 不修改 {@link #max(int[])} 和 {@link #indexOfMin(int[])}。
     *
     * @param data 原数组，不能为 null 或空
     * @return 最大值的下标
     */
    public static int indexOfMax(int[] data) {
        if (data == null || data.length == 0) {
            throw new IllegalArgumentException("array is empty");
        }
        int best = 0;
        for (int i = 1; i < data.length; i++) {
            if (data[i] > data[best]) {
                best = i;
            }
        }
        return best;
    }

    /**
     * 判断 int 数组是不是非递减。
     * 空数组和只有一个元素时返回 true。相等的相邻元素算有序。
     * {@code isSorted(new int[] {1, 1, 2})} 返回 true。{@code isSorted(new int[] {2, 1})} 返回 false。
     * data 为 null 时抛出 {@link IllegalArgumentException}。不修改 data。
     * 不修改 {@link #indexOfMax(int[])}。
     *
     * @param data 原数组，不能为 null
     * @return 非递减时返回 true
     */
    public static boolean isSorted(int[] data) {
        if (data == null) {
            throw new IllegalArgumentException("array is null");
        }
        for (int i = 1; i < data.length; i++) {
            if (data[i] < data[i - 1]) {
                return false;
            }
        }
        return true;
    }

    /**
     * 返回 data 的副本。
     * data 为 null 时返回 null。空数组返回新的空数组，不是传入的那个引用。
     * 修改返回值不会影响原数组。不修改 {@link #reverse(int[])} 和 {@link #isSorted(int[])}。
     *
     * @param data 原数组，允许为 null
     * @return 新数组；data 为 null 时返回 null
     */
    public static int[] copy(int[] data) {
        if (data == null) {
            return null;
        }
        int[] out = new int[data.length];
        System.arraycopy(data, 0, out, 0, data.length);
        return out;
    }
}
