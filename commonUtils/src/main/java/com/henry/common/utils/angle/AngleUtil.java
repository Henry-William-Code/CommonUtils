package com.henry.common.utils.angle;

/**
 * 整数角度。把任意度数折进半开区间 {@code [0, 360)}，并计算最短转向。
 * 已发布的 1.0.12 没有这个类。不使用 Android API，也不调用 {@code Math.floorMod}。
 */
public class AngleUtil {

    private AngleUtil() {
    }

    /**
     * 把角度折进 {@code [0, 360)}。
     * {@code 360} 和 {@code -360} 得到 0，{@code -1} 得到 359，{@code 720} 得到 0。
     * 使用 floor 取模，不是向 0 截断。{@link Integer#MIN_VALUE} 折成 232，不抛异常。
     *
     * @param degrees 任意整数角度
     * @return 0 到 359
     */
    public static int normalizeDegrees(int degrees) {
        int remainder = degrees % 360;
        if (remainder < 0) {
            remainder += 360;
        }
        return remainder;
    }

    /**
     * 从 from 转到 to 的最短有符号角度，范围是 {@code (-180, 180]}。
     * 朝角度增大的方向为正。{@code shortestDelta(10, 30)} 是 20，{@code shortestDelta(10, 350)} 是 -20。
     * 正好 180 度保持正 180，181 度折成 -179。两边先按整数相减再取模，因此 {@code 370} 与 {@code 10} 相同。
     * 不抛异常。不修改 {@link #normalizeDegrees(int)}。
     *
     * @param from 起始角度
     * @param to   目标角度
     * @return -179 到 180
     */
    public static int shortestDelta(int from, int to) {
        long difference = (long) to - (long) from;
        long remainder = difference % 360L;
        if (remainder < 0L) {
            remainder += 360L;
        }
        if (remainder > 180L) {
            return (int) (remainder - 360L);
        }
        return (int) remainder;
    }

    /**
     * 返回相反方向，也就是再转 180 度后折进 {@code [0, 360)}。
     * {@code opposite(0)} 是 180，{@code opposite(180)} 是 0，{@code opposite(10)} 是 190。
     * 先按 long 加 180，因此 {@link Integer#MIN_VALUE} 得到 52，不抛异常。
     * 不修改 {@link #normalizeDegrees(int)}。
     *
     * @param degrees 任意整数角度
     * @return 0 到 359
     */
    public static int opposite(int degrees) {
        long shifted = (long) degrees + 180L;
        int remainder = (int) (shifted % 360L);
        if (remainder < 0) {
            remainder += 360;
        }
        return remainder;
    }
}
