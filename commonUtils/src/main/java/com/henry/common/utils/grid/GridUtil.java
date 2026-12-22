package com.henry.common.utils.grid;

/**
 * 把一维下标拆成网格的行和列。行宽必须为正，下标从 0 开始。
 * 已发布的 1.0.13 没有这个类。不使用 Android API。
 */
public class GridUtil {

    private GridUtil() {
    }

    /**
     * 返回下标所在的列，范围是 0 到 width - 1。
     * {@code column(0, 3)} 是 0，{@code column(4, 3)} 是 1。
     * index 小于 0，或 width 小于等于 0 时抛出 {@link IllegalArgumentException}。
     *
     * @param index 一维下标，不能为负
     * @param width 每行列数，必须为正
     * @return 列号
     */
    public static int column(int index, int width) {
        check(index, width);
        return index % width;
    }

    /**
     * 返回下标所在的行，从 0 开始。
     * {@code row(0, 3)} 是 0，{@code row(4, 3)} 是 1，{@code row(3, 3)} 是 1。
     * index 小于 0，或 width 小于等于 0 时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #column(int, int)}。
     *
     * @param index 一维下标，不能为负
     * @param width 每行列数，必须为正
     * @return 行号
     */
    public static int row(int index, int width) {
        check(index, width);
        return index / width;
    }

    private static void check(int index, int width) {
        if (index < 0) {
            throw new IllegalArgumentException("index is negative");
        }
        if (width <= 0) {
            throw new IllegalArgumentException("width is invalid");
        }
    }
}
