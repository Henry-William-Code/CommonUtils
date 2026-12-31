package com.henry.common.utils.stats;

import java.math.BigInteger;
import java.util.Arrays;

/**
 * int 数组的中位数和众数。不修改入参。
 * 已发布的 1.0.13 没有这个类。不使用 Android API。
 */
public class StatsUtil {

    private StatsUtil() {
    }

    /**
     * 返回中位数。
     * 先复制再排序。长度为奇数时返回正中间的值。长度为偶数时返回较小的那个中间值，不做平均。
     * {@code median(new int[] {3, 1, 2})} 是 2。{@code median(new int[] {4, 1, 3, 2})} 是 2。
     * data 为 null 或长度为 0 时抛出 {@link IllegalArgumentException}。不修改 data。
     *
     * @param data 原数组，不能为 null 或空
     * @return 中位数
     */
    public static int median(int[] data) {
        int[] sorted = copy(data);
        Arrays.sort(sorted);
        return sorted[(sorted.length - 1) / 2];
    }

    /**
     * 返回出现次数最多的值。
     * 次数相同时返回较小的那个值。{@code mode(new int[] {1, 2, 2, 3})} 是 2。
     * {@code mode(new int[] {2, 1, 2, 1})} 是 1。
     * data 为 null 或长度为 0 时抛出 {@link IllegalArgumentException}。不修改 data。
     * 不修改 {@link #median(int[])}。
     *
     * @param data 原数组，不能为 null 或空
     * @return 众数
     */
    public static int mode(int[] data) {
        copy(data);
        int bestValue = data[0];
        int bestCount = 0;
        for (int i = 0; i < data.length; i++) {
            int count = 0;
            for (int j = 0; j < data.length; j++) {
                if (data[j] == data[i]) {
                    count++;
                }
            }
            if (count > bestCount || (count == bestCount && data[i] < bestValue)) {
                bestCount = count;
                bestValue = data[i];
            }
        }
        return bestValue;
    }

    /**
     * 返回算术平均数，按向负无穷取整。
     * {@code mean(new int[] {1, 2, 3})} 是 2。{@code mean(new int[] {1, 2})} 是 1。
     * {@code mean(new int[] {-3, -2})} 是 -3。
     * data 为 null 或长度为 0 时抛出 {@link IllegalArgumentException}。不修改 data。
     * 不修改 {@link #median(int[])} 和 {@link #mode(int[])}。
     *
     * @param data 原数组，不能为 null 或空
     * @return 向负无穷取整后的平均数
     */
    public static int mean(int[] data) {
        copy(data);
        BigInteger sum = BigInteger.ZERO;
        for (int i = 0; i < data.length; i++) {
            sum = sum.add(BigInteger.valueOf(data[i]));
        }
        BigInteger[] divided = sum.divideAndRemainder(BigInteger.valueOf(data.length));
        if (divided[1].signum() < 0) {
            return divided[0].subtract(BigInteger.ONE).intValue();
        }
        return divided[0].intValue();
    }

    /**
     * 返回最大值减最小值。
     * 单元素返回 0。{@code span(new int[] {3, 1, 2})} 是 2。
     * {@code span(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE})} 是 4294967295。
     * data 为 null 或长度为 0 时抛出 {@link IllegalArgumentException}。不修改 data。
     * 不修改 {@link #mean(int[])} 和 {@link #median(int[])}。
     *
     * @param data 原数组，不能为 null 或空
     * @return 最大值与最小值的差
     */
    public static long span(int[] data) {
        copy(data);
        int min = data[0];
        int max = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] < min) {
                min = data[i];
            }
            if (data[i] > max) {
                max = data[i];
            }
        }
        return (long) max - (long) min;
    }

    private static int[] copy(int[] data) {
        if (data == null || data.length == 0) {
            throw new IllegalArgumentException("array is empty");
        }
        int[] copy = new int[data.length];
        System.arraycopy(data, 0, copy, 0, data.length);
        return copy;
    }
}
