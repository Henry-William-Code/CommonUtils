package com.henry.common.utils.object;

/**
 * 对象的 null 安全判断。
 * 已发布的 1.0.3 没有这个类。不使用 Android API。
 * 字符串内容比较仍使用 {@code StringUtil.equals}，本类的 equals 按 {@link Object#equals(Object)} 比较任意对象。
 */
public class ObjectUtil {

    private ObjectUtil() {
    }

    /**
     * value 为 null 时返回 defaultValue，否则返回 value。
     * defaultValue 本身可以是 null。此时 value 为 null 也会返回 null，无法区分“原值就是 null”和“使用了默认值”。
     *
     * @param value        原值，允许为 null
     * @param defaultValue 原值为 null 时返回的值，允许为 null
     * @param <T>          值类型
     * @return value 或 defaultValue
     */
    public static <T> T defaultIfNull(T value, T defaultValue) {
        return value != null ? value : defaultValue;
    }

    /**
     * 把对象转成文本。
     * value 为 null 时返回空串，否则返回 {@link String#valueOf(Object)}。
     * 不做数组内容的深度格式化，数组仍是默认的类型和身份文本。
     *
     * @param value 允许为 null
     * @return 文本；value 为 null 时返回空串
     */
    public static String toStringOrEmpty(Object value) {
        if (value == null) {
            return "";
        }
        return String.valueOf(value);
    }

    /**
     * 返回对象的哈希码。
     * value 为 null 时返回 0，否则返回 {@code value.hashCode()}。
     * 数组使用其自身的 hashCode，不计算元素内容。
     *
     * @param value 允许为 null
     * @return 哈希码；value 为 null 时返回 0
     */
    public static int hashCode(Object value) {
        return value == null ? 0 : value.hashCode();
    }

    /**
     * 比较两个对象是否相等。
     * 两者都为 null 时返回 true；只有一方为 null 时返回 false。
     * 其余情况调用 {@code left.equals(right)}，不比较数组内容。两个不同的数组对象即使元素相同也返回 false。
     *
     * @param left  允许为 null
     * @param right 允许为 null
     * @return 相等或同为 null 时返回 true
     */
    public static boolean equals(Object left, Object right) {
        if (left == right) {
            return true;
        }
        if (left == null || right == null) {
            return false;
        }
        return left.equals(right);
    }

    /**
     * 返回参数中第一个不是 null 的值。
     * values 本身为 null、没有参数，或全部元素都是 null 时返回 null。
     * 不调用元素的 equals。
     *
     * @param values 候选值，数组本身允许为 null
     * @param <T>    值类型
     * @return 第一个非 null 值；没有时返回 null
     */
    @SafeVarargs
    public static <T> T firstNonNull(T... values) {
        if (values == null) {
            return null;
        }
        for (int i = 0; i < values.length; i++) {
            if (values[i] != null) {
                return values[i];
            }
        }
        return null;
    }

    /**
     * 统计参数中不是 null 的个数。
     * values 本身为 null 或没有参数时返回 0。null 元素不计数。
     * 不调用元素的方法。不修改 {@link #firstNonNull(Object[])}。
     *
     * @param values 候选值，数组本身允许为 null
     * @return 非 null 元素的个数
     */
    public static int countNonNull(Object... values) {
        if (values == null) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < values.length; i++) {
            if (values[i] != null) {
                count++;
            }
        }
        return count;
    }

    /**
     * 统计参数中为 null 的个数。
     * values 本身为 null 或没有参数时返回 0。这时 null 表示数组本身，不是一个元素。
     * 要统计一个值为 null 的元素，需要写成 {@code countNull((Object) null)}，此时返回 1。
     * 不调用元素的方法。不修改 {@link #countNonNull(Object[])}。
     *
     * @param values 候选值，数组本身允许为 null
     * @return null 元素的个数
     */
    public static int countNull(Object... values) {
        if (values == null) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < values.length; i++) {
            if (values[i] == null) {
                count++;
            }
        }
        return count;
    }

    /**
     * 返回第一个 null 元素的下标。
     * 没有 null 元素时返回 -1。values 本身为 null 或没有参数时返回 -1。
     * 这时 null 表示数组本身，不是一个元素。{@code firstNullIndex((Object) null)} 返回 0。
     * 不调用元素的方法。不修改 {@link #countNull(Object[])}。
     *
     * @param values 候选值，数组本身允许为 null
     * @return 第一个 null 的下标；没有时返回 -1
     */
    public static int firstNullIndex(Object... values) {
        if (values == null) {
            return -1;
        }
        for (int i = 0; i < values.length; i++) {
            if (values[i] == null) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 判断参数是否全部不是 null。
     * 任一元素为 null 时返回 false。全部元素都不是 null 时返回 true。
     * values 本身为 null，或没有参数（空数组）时返回 true。这是空集合上的全称命题。
     * 调用 {@code allNonNull(null)} 时，这个 null 会作为数组本身传入，因此返回 true。
     * 若要传入一个值为 null 的元素，需要写成 {@code allNonNull((Object) null)}，此时返回 false。
     * 不调用元素的方法。不修改 {@link #countNonNull(Object[])} 和 {@link #firstNonNull(Object[])}。
     *
     * @param values 候选值，数组本身允许为 null
     * @return 没有 null 元素时返回 true
     */
    public static boolean allNonNull(Object... values) {
        if (values == null || values.length == 0) {
            return true;
        }
        for (int i = 0; i < values.length; i++) {
            if (values[i] == null) {
                return false;
            }
        }
        return true;
    }

    /**
     * 判断参数中是否至少有一个不是 null。
     * 任一元素不是 null 时返回 true。全部元素都是 null 时返回 false。
     * values 本身为 null，或没有参数（空数组）时返回 false。这是空集合上的存在命题。
     * 调用 {@code anyNonNull(null)} 时，这个 null 会作为数组本身传入，因此返回 false。
     * 这和 {@link #allNonNull(Object[])} 不同：{@code allNonNull(null)} 返回 true。
     * 若要传入一个值为 null 的元素，需要写成 {@code anyNonNull((Object) null)}，此时返回 false。
     * 空串和数值 0 都不是 null，会返回 true。
     * 与 {@link #countNonNull(Object[])} 的关系是：数组本身为 null 时两者都按 0 个非 null 元素处理，
     * {@code anyNonNull} 为 true 当且仅当 {@code countNonNull} 大于 0。
     * 不调用元素的方法。不修改 {@link #allNonNull(Object[])}、{@link #countNonNull(Object[])} 和 {@link #firstNonNull(Object[])}。
     *
     * @param values 候选值，数组本身允许为 null
     * @return 至少有一个非 null 元素时返回 true
     */
    public static boolean anyNonNull(Object... values) {
        if (values == null || values.length == 0) {
            return false;
        }
        for (int i = 0; i < values.length; i++) {
            if (values[i] != null) {
                return true;
            }
        }
        return false;
    }

    /**
     * 判断参数中是否至少有一个 null。
     * 任一元素为 null 时返回 true。全部元素都不是 null 时返回 false。
     * values 本身为 null，或没有参数（空数组）时返回 false。没有元素可以是 null。
     * 调用 {@code anyNull(null)} 时，这个 null 会作为数组本身传入，因此返回 false。
     * 这和 {@link #allNonNull(Object[])} 对齐：{@code allNonNull(null)} 返回 true，所以 {@code anyNull(null)} 返回 false。
     * 若要传入一个值为 null 的元素，需要写成 {@code anyNull((Object) null)}，此时返回 true。
     * {@code anyNull(1, null)} 为 true，{@code anyNull(1, 2)} 为 false。
     * 不调用元素的方法。不修改 {@link #allNonNull(Object[])} 和 {@link #anyNonNull(Object[])}。
     *
     * @param values 候选值，数组本身允许为 null
     * @return 至少有一个 null 元素时返回 true
     */
    public static boolean anyNull(Object... values) {
        if (values == null || values.length == 0) {
            return false;
        }
        for (int i = 0; i < values.length; i++) {
            if (values[i] == null) {
                return true;
            }
        }
        return false;
    }

    /**
     * 判断参数是否全部为 null。
     * 任一元素不是 null 时返回 false。全部元素都是 null 时返回 true。
     * values 本身为 null，或没有参数时返回 true。这是空集合上的全称命题，因此 {@code allNull(null)} 和 {@code allNonNull(null)} 都是 true。
     * 若要检查一个值为 null 的元素，写成 {@code allNull((Object) null)}，此时返回 true。
     * 空串和数值 0 都不是 null。不调用元素的方法。
     * 不修改 {@link #anyNull(Object[])} 和 {@link #allNonNull(Object[])}。
     *
     * @param values 候选值，数组本身允许为 null
     * @return 每个元素都是 null，或没有元素时返回 true
     */
    public static boolean allNull(Object... values) {
        if (values == null || values.length == 0) {
            return true;
        }
        for (int i = 0; i < values.length; i++) {
            if (values[i] != null) {
                return false;
            }
        }
        return true;
    }

    /**
     * 返回第一个不是 null 的参数下标。
     * values 本身为 null、没有参数，或全部是 null 时返回 -1。
     * {@code firstNonNullIndex(null, "a", "b")} 是 1。
     * 调用 {@code firstNonNullIndex(null)} 时，这个 null 会作为数组本身传入，因此返回 -1。
     * 若要检查一个值为 null 的元素，写成 {@code firstNonNullIndex((Object) null)}，此时返回 -1。
     * 不调用元素的方法。不修改 {@link #firstNonNull(Object[])} 和 {@link #firstNullIndex(Object[])}。
     *
     * @param values 候选值，数组本身允许为 null
     * @return 第一个非 null 的下标；没有时返回 -1
     */
    public static int firstNonNullIndex(Object... values) {
        if (values == null) {
            return -1;
        }
        for (int i = 0; i < values.length; i++) {
            if (values[i] != null) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 返回最后一个不是 null 的参数下标。
     * values 本身为 null、没有参数，或全部是 null 时返回 -1。
     * {@code lastNonNullIndex("a", null, "b", null)} 是 2。
     * 调用 {@code lastNonNullIndex(null)} 时，这个 null 会作为数组本身传入，因此返回 -1。
     * 若要检查一个值为 null 的元素，写成 {@code lastNonNullIndex((Object) null)}，此时返回 -1。
     * 不调用元素的方法。不修改 {@link #firstNonNullIndex(Object[])} 和 {@link #lastOrNull} 这类列表方法。
     *
     * @param values 候选值，数组本身允许为 null
     * @return 最后一个非 null 的下标；没有时返回 -1
     */
    public static int lastNonNullIndex(Object... values) {
        if (values == null) {
            return -1;
        }
        for (int i = values.length - 1; i >= 0; i--) {
            if (values[i] != null) {
                return i;
            }
        }
        return -1;
    }
}
