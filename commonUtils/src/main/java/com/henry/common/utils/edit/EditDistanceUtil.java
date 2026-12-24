package com.henry.common.utils.edit;

/**
 * 按 UTF-16 码元计算 Levenshtein 编辑距离。插入、删除、替换的代价都是 1。
 * 已发布的 1.0.13 没有这个类。不使用 Android API。
 */
public class EditDistanceUtil {

    private EditDistanceUtil() {
    }

    /**
     * 返回把 left 改成 right 的最少编辑次数。
     * {@code distance("kitten", "sitting")} 是 3。空串到 {@code abc} 是 3。相同文本是 0。
     * 任一边为 null 时抛出 {@link IllegalArgumentException}。
     *
     * @param left  左文本，不能为 null
     * @param right 右文本，不能为 null
     * @return 编辑距离
     */
    public static int distance(String left, String right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("text is null");
        }
        int rows = left.length();
        int columns = right.length();
        int[] previous = new int[columns + 1];
        int[] current = new int[columns + 1];
        for (int column = 0; column <= columns; column++) {
            previous[column] = column;
        }
        for (int row = 1; row <= rows; row++) {
            current[0] = row;
            char leftChar = left.charAt(row - 1);
            for (int column = 1; column <= columns; column++) {
                int replace = previous[column - 1] + (leftChar == right.charAt(column - 1) ? 0 : 1);
                int delete = previous[column] + 1;
                int insert = current[column - 1] + 1;
                int best = replace;
                if (delete < best) {
                    best = delete;
                }
                if (insert < best) {
                    best = insert;
                }
                current[column] = best;
            }
            int[] swap = previous;
            previous = current;
            current = swap;
        }
        return previous[columns];
    }

    /**
     * 判断编辑距离是否不超过 max。
     * {@code within("a", "a", 0)} 返回 true。{@code within("a", "b", 0)} 返回 false。
     * max 小于 0 时抛出 {@link IllegalArgumentException}。null 文本同样抛出。
     * 不修改 {@link #distance(String, String)}。
     *
     * @param left  左文本，不能为 null
     * @param right 右文本，不能为 null
     * @param max   允许的最大距离，不能为负
     * @return 距离不超过 max 时返回 true
     */
    public static boolean within(String left, String right, int max) {
        if (max < 0) {
            throw new IllegalArgumentException("max is negative");
        }
        return distance(left, right) <= max;
    }
}
