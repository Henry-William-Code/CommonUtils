package com.henry.common.utils.rect;

import com.henry.common.utils.interval.IntervalUtil;

import java.math.BigInteger;

/**
 * 半开矩形 {@code [left, right) × [top, bottom)}。
 * 与 {@link IntervalUtil} 的一维区间不同。已发布的 1.0.12 没有这个类。
 */
public class RectUtil {

    private RectUtil() {
    }

    /**
     * 判断点是否落在半开矩形内。
     * x 含 left、不含 right；y 含 top、不含 bottom。宽或高为 0 时矩形为空，返回 false。
     * right 小于 left，或 bottom 小于 top 时抛出 {@link IllegalArgumentException}，不交换边界。
     *
     * @param x      点的横坐标
     * @param y      点的纵坐标
     * @param left   左边界，包含
     * @param top    上边界，包含
     * @param right  右边界，不包含
     * @param bottom 下边界，不包含
     * @return 点在矩形内时返回 true
     */
    public static boolean contains(long x, long y, long left, long top, long right, long bottom) {
        return IntervalUtil.contains(x, left, right) && IntervalUtil.contains(y, top, bottom);
    }

    /**
     * 判断两个半开矩形是否有公共点。
     * 只在边相接时不算相交。空矩形不与任何矩形相交。
     * 任一边的右界小于左界，或下界小于上界时抛出 {@link IllegalArgumentException}，不交换边界。
     * 不修改 {@link #contains(long, long, long, long, long, long)}。
     *
     * @param left        左边界，包含
     * @param top         上边界，包含
     * @param right       右边界，不包含
     * @param bottom      下边界，不包含
     * @param otherLeft   另一矩形的左边界，包含
     * @param otherTop    另一矩形的上边界，包含
     * @param otherRight  另一矩形的右边界，不包含
     * @param otherBottom 另一矩形的下边界，不包含
     * @return 有公共点时返回 true
     */
    public static boolean intersects(long left, long top, long right, long bottom,
            long otherLeft, long otherTop, long otherRight, long otherBottom) {
        return IntervalUtil.overlaps(left, right, otherLeft, otherRight)
                && IntervalUtil.overlaps(top, bottom, otherTop, otherBottom);
    }

    /**
     * 返回半开矩形的宽度，也就是 right - left。
     * 左右相等时返回 0。right 小于 left 时抛出 {@link IllegalArgumentException}，不交换边界。
     * 差值无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #contains(long, long, long, long, long, long)}。
     *
     * @param left  左边界，包含
     * @param right 右边界，不包含
     * @return 宽度
     */
    public static long width(long left, long right) {
        return IntervalUtil.length(left, right);
    }

    /**
     * 返回半开矩形的高度，也就是 bottom - top。
     * 上下相等时返回 0。bottom 小于 top 时抛出 {@link IllegalArgumentException}，不交换边界。
     * 差值无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #width(long, long)} 和 {@link #contains(long, long, long, long, long, long)}。
     *
     * @param top    上边界，包含
     * @param bottom 下边界，不包含
     * @return 高度
     */
    public static long height(long top, long bottom) {
        return IntervalUtil.length(top, bottom);
    }

    /**
     * 判断内矩形是否落在外矩形里。
     * 水平和垂直方向都按 {@link IntervalUtil#containsInterval(long, long, long, long)} 判断。
     * 任一边的右边界小于左边界，或下边界小于上边界时抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #contains(long, long, long, long, long, long)} 和 {@link #height(long, long)}。
     *
     * @param outerLeft   外左边界，包含
     * @param outerTop    外上边界，包含
     * @param outerRight  外右边界，不包含
     * @param outerBottom 外下边界，不包含
     * @param innerLeft   内左边界，包含
     * @param innerTop    内上边界，包含
     * @param innerRight  内右边界，不包含
     * @param innerBottom 内下边界，不包含
     * @return 内矩形落在外矩形里时返回 true
     */
    public static boolean containsRect(long outerLeft, long outerTop, long outerRight, long outerBottom,
            long innerLeft, long innerTop, long innerRight, long innerBottom) {
        return IntervalUtil.containsInterval(outerLeft, outerRight, innerLeft, innerRight)
                && IntervalUtil.containsInterval(outerTop, outerBottom, innerTop, innerBottom);
    }

    /**
     * 返回半开矩形的面积，也就是宽乘高。
     * 宽或高为 0 时返回 0。任一边反向时抛出 {@link IllegalArgumentException}。
     * 乘积无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #width(long, long)}、{@link #height(long, long)} 和 {@link #containsRect}。
     *
     * @param left   左边界，包含
     * @param top    上边界，包含
     * @param right  右边界，不包含
     * @param bottom 下边界，不包含
     * @return 面积
     */
    public static long area(long left, long top, long right, long bottom) {
        long rectWidth = width(left, right);
        long rectHeight = height(top, bottom);
        BigInteger product = BigInteger.valueOf(rectWidth).multiply(BigInteger.valueOf(rectHeight));
        if (product.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            throw new ArithmeticException("long overflow");
        }
        return product.longValue();
    }

    /**
     * 返回半开矩形的周长，也就是 {@code 2 * (width + height)}。
     * 宽和高都为 0 时返回 0。任一边反向时抛出 {@link IllegalArgumentException}。
     * 结果无法用 long 表示时抛出 {@link ArithmeticException}。
     * 不修改 {@link #area(long, long, long, long)} 和 {@link #width(long, long)}。
     *
     * @param left   左边界，包含
     * @param top    上边界，包含
     * @param right  右边界，不包含
     * @param bottom 下边界，不包含
     * @return 周长
     */
    public static long perimeter(long left, long top, long right, long bottom) {
        long rectWidth = width(left, right);
        long rectHeight = height(top, bottom);
        BigInteger result = BigInteger.valueOf(rectWidth).add(BigInteger.valueOf(rectHeight))
                .multiply(BigInteger.valueOf(2L));
        if (result.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            throw new ArithmeticException("long overflow");
        }
        return result.longValue();
    }
}
