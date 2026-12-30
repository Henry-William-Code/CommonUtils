package com.henry.common.utils.calculate;

import java.math.BigInteger;

/**
 * =============================================
 * 时间：2021-06-28 19:21 </br>
 * 作者：龚鹏</br>
 * 描述：数学相关的计算类
 * ============================================
 */
public class MathematicsUtil {



    /**
     * 数学中次幂计算
     *
     * @param number 被计算的数据
     * @param times  次幂的大小
     * @return
     */
    public static int power(int number, int times) {
        if (times < 1) {
            return 0;
        } else if (times == 1) {
            return number;
        } else {
            return number * power(number, times - 1);
        }
    }

    /**
     * 把 value 限制在闭区间 [min, max] 内。
     * min 大于 max 时抛出 {@link IllegalArgumentException}，不会交换两个边界。
     *
     * @param value 原值
     * @param min   下界，包含
     * @param max   上界，包含
     * @return value 小于 min 时返回 min，大于 max 时返回 max，否则返回 value
     */
    public static int clamp(int value, int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("min is greater than max");
        }
        if (value < min) {
            return min;
        }
        if (value > max) {
            return max;
        }
        return value;
    }

    /**
     * 把 long 限制在闭区间 [min, max] 内。
     * 规则与 {@link #clamp(int, int, int)} 相同：min 大于 max 时抛出 {@link IllegalArgumentException}，不会交换边界。
     * 只做比较，因此 {@link Long#MIN_VALUE} 和 {@link Long#MAX_VALUE} 都可以作为原值或边界。
     *
     * @param value 原值
     * @param min   下界，包含
     * @param max   上界，包含
     * @return value 小于 min 时返回 min，大于 max 时返回 max，否则返回 value
     */
    public static long clamp(long value, long min, long max) {
        if (min > max) {
            throw new IllegalArgumentException("min is greater than max");
        }
        if (value < min) {
            return min;
        }
        if (value > max) {
            return max;
        }
        return value;
    }

    /**
     * 判断整数是否落在闭区间 [min, max] 内。
     * min 大于 max 时抛出 {@link IllegalArgumentException}，不会交换两个边界。
     * value 小于 min 或大于 max 时返回 false，否则返回 true。
     * 不修改 {@link #clamp(int, int, int)}。
     *
     * @param value 原值
     * @param min   下界，包含
     * @param max   上界，包含
     * @return 落在闭区间内时返回 true
     */
    public static boolean isInRange(int value, int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("min is greater than max");
        }
        return value >= min && value <= max;
    }

    /**
     * 判断 long 是否落在闭区间 [min, max] 内。
     * 规则与 {@link #isInRange(int, int, int)} 相同：min 大于 max 时抛出 {@link IllegalArgumentException}，不会交换边界。
     *
     * @param value 原值
     * @param min   下界，包含
     * @param max   上界，包含
     * @return 落在闭区间内时返回 true
     */
    public static boolean isInRange(long value, long min, long max) {
        if (min > max) {
            throw new IllegalArgumentException("min is greater than max");
        }
        return value >= min && value <= max;
    }

    /**
     * 返回 long 的绝对值。
     * value 为 {@link Long#MIN_VALUE} 时抛出 {@link IllegalArgumentException}，因为该绝对值无法用 long 表示。
     * 不修改 {@link #isInRange(long, long, long)}。
     *
     * @param value 原值
     * @return 非负绝对值
     */
    public static long abs(long value) {
        if (value == Long.MIN_VALUE) {
            throw new IllegalArgumentException("absolute value overflows");
        }
        return value < 0L ? -value : value;
    }

    /**
     * 返回两个 long 的和。
     * 结果超出 long 时抛出 {@link ArithmeticException}。
     * {@code addExact(Long.MAX_VALUE, 1)} 和 {@code addExact(Long.MIN_VALUE, -1)} 都会溢出。
     * 不调用 {@code Math.addExact}。不修改 {@link #abs(long)} 和 {@link #signum(long)}。
     *
     * @param left  左加数
     * @param right 右加数
     * @return 精确的和
     */
    public static long addExact(long left, long right) {
        long sum = left + right;
        if (((left ^ sum) & (right ^ sum)) < 0L) {
            throw new ArithmeticException("long overflow");
        }
        return sum;
    }

    /**
     * 返回 {@code left - right} 的精确差。
     * 结果超出 long 时抛出 {@link ArithmeticException}。
     * {@code subtractExact(Long.MIN_VALUE, 1)} 和 {@code subtractExact(Long.MAX_VALUE, -1)} 都会溢出。
     * {@code subtractExact(0, Long.MIN_VALUE)} 也会溢出。
     * 不调用 {@code Math.subtractExact}。不修改 {@link #addExact(long, long)}。
     *
     * @param left  被减数
     * @param right 减数
     * @return 精确的差
     */
    public static long subtractExact(long left, long right) {
        long difference = left - right;
        if (((left ^ right) & (left ^ difference)) < 0L) {
            throw new ArithmeticException("long overflow");
        }
        return difference;
    }

    /**
     * 返回两个 long 的精确积。
     * 结果超出 long 时抛出 {@link ArithmeticException}。
     * {@code multiplyExact(Long.MAX_VALUE, 2)} 和 {@code multiplyExact(Long.MIN_VALUE, -1)} 都会溢出。
     * 任一乘数为 0 时返回 0，包括 {@code Long.MIN_VALUE}。
     * 不调用 {@code Math.multiplyExact}。不修改 {@link #subtractExact(long, long)}。
     *
     * @param left  左乘数
     * @param right 右乘数
     * @return 精确的积
     */
    public static long multiplyExact(long left, long right) {
        BigInteger product = BigInteger.valueOf(left).multiply(BigInteger.valueOf(right));
        if (product.compareTo(BigInteger.valueOf(Long.MIN_VALUE)) < 0
                || product.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            throw new ArithmeticException("long overflow");
        }
        return product.longValue();
    }

    /**
     * 返回 value 的相反数。
     * {@code negateExact(0)} 是 0，{@code negateExact(-5)} 是 5。
     * {@link Long#MIN_VALUE} 的相反数无法用 long 表示，抛出 {@link ArithmeticException}。
     * 不调用 {@code Math.negateExact}。不修改 {@link #abs(long)}：绝对值溢出仍抛出 {@link IllegalArgumentException}。
     *
     * @param value 原值
     * @return 相反数
     */
    public static long negateExact(long value) {
        if (value == Long.MIN_VALUE) {
            throw new ArithmeticException("long overflow");
        }
        return -value;
    }

    /**
     * 判断 divisor 能否整除 dividend。
     * {@code divides(2, 4)} 和 {@code divides(-2, 4)} 返回 true，{@code divides(3, 4)} 返回 false。
     * {@code divides(1, 0)} 返回 true。{@code divides(-1, Long.MIN_VALUE)} 返回 true。
     * divisor 为 0 时抛出 {@link IllegalArgumentException}。
     * 不使用会在 {@code Long.MIN_VALUE / -1} 上抛异常的 {@code %}。
     * 不修改 {@link #negateExact(long)}。
     *
     * @param divisor  除数，不能为 0
     * @param dividend 被除数
     * @return 能整除时返回 true
     */
    public static boolean divides(long divisor, long dividend) {
        if (divisor == 0L) {
            throw new IllegalArgumentException("divisor is zero");
        }
        return BigInteger.valueOf(dividend).remainder(BigInteger.valueOf(divisor).abs()).signum() == 0;
    }

    /**
     * 判断 value 是不是完全平方数。
     * 0 和 1 返回 true。负数返回 false。{@code isSquare(4)} 返回 true，{@code isSquare(2)} 返回 false。
     * {@code Long.MAX_VALUE} 返回 false。不抛异常。
     * 不修改 {@link #divides(long, long)}。
     *
     * @param value 原值
     * @return 完全平方数时返回 true
     */
    public static boolean isSquare(long value) {
        if (value < 0L) {
            return false;
        }
        if (value < 2L) {
            return true;
        }
        long low = 1L;
        long high = 3037000499L;
        while (low <= high) {
            long mid = (low + high) >>> 1;
            if (mid <= value / mid) {
                if (mid * mid == value) {
                    return true;
                }
                low = mid + 1L;
            } else {
                high = mid - 1L;
            }
        }
        return false;
    }

    /**
     * 返回两个 long 的绝对差。
     * {@code absDiff(5, 2)} 和 {@code absDiff(2, 5)} 都是 3。
     * 差值无法用 long 表示时抛出 {@link ArithmeticException}，例如 {@code absDiff(Long.MIN_VALUE, Long.MAX_VALUE)}。
     * 不修改 {@link #isSquare(long)} 和 {@link #abs(long)}。
     *
     * @param left  左值
     * @param right 右值
     * @return 非负的绝对差
     */
    public static long absDiff(long left, long right) {
        BigInteger difference = BigInteger.valueOf(left).subtract(BigInteger.valueOf(right)).abs();
        if (difference.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            throw new ArithmeticException("long overflow");
        }
        return difference.longValue();
    }

    /**
     * 返回两个 long 的中点，按向负无穷取整。
     * {@code midpoint(1, 2)} 是 1。{@code midpoint(1, 3)} 是 2。{@code midpoint(-3, -2)} 是 -3。
     * {@code midpoint(Long.MIN_VALUE, Long.MAX_VALUE)} 是 -1。不抛异常。
     * 不修改 {@link #absDiff(long, long)} 和 {@link #floorDiv(long, long)}。
     *
     * @param left  左值
     * @param right 右值
     * @return 向负无穷取整后的中点
     */
    public static long midpoint(long left, long right) {
        BigInteger sum = BigInteger.valueOf(left).add(BigInteger.valueOf(right));
        BigInteger[] divided = sum.divideAndRemainder(BigInteger.valueOf(2L));
        if (divided[1].signum() < 0) {
            return divided[0].subtract(BigInteger.ONE).longValue();
        }
        return divided[0].longValue();
    }

    /**
     * 判断 value 是不是完全立方数。
     * 0、1 和 -1 返回 true。{@code isCube(8)} 和 {@code isCube(-8)} 返回 true。
     * {@code isCube(9)} 和 {@code isCube(-9)} 返回 false。
     * {@code Long.MIN_VALUE} 返回 true，因为 {@code -2097152} 的立方是 {@code Long.MIN_VALUE}。
     * {@code Long.MAX_VALUE} 返回 false。不抛异常。
     * 不修改 {@link #isSquare(long)} 和 {@link #midpoint(long, long)}。
     *
     * @param value 原值
     * @return 完全立方数时返回 true
     */
    public static boolean isCube(long value) {
        BigInteger target = BigInteger.valueOf(value);
        BigInteger low = BigInteger.valueOf(-2097152L);
        BigInteger high = BigInteger.valueOf(2097151L);
        while (low.compareTo(high) <= 0) {
            BigInteger mid = low.add(high).shiftRight(1);
            BigInteger cube = mid.multiply(mid).multiply(mid);
            int compared = cube.compareTo(target);
            if (compared == 0) {
                return true;
            }
            if (compared < 0) {
                low = mid.add(BigInteger.ONE);
            } else {
                high = mid.subtract(BigInteger.ONE);
            }
        }
        return false;
    }

    /**
     * 返回 long 的符号。
     * 负数返回 -1，0 返回 0，正数返回 1。{@link Long#MIN_VALUE} 返回 -1，不抛异常。
     * 不修改 {@link #abs(long)}。
     *
     * @param value 原值
     * @return -1、0 或 1
     */
    public static int signum(long value) {
        if (value > 0L) {
            return 1;
        }
        if (value < 0L) {
            return -1;
        }
        return 0;
    }

    /**
     * 判断 long 是不是 2 的非负整数次幂。
     * {@code 1} 是 {@code 2^0}，返回 true。0 和负数返回 false，不抛异常。
     * {@link Long#MIN_VALUE} 返回 false。不修改 {@link #signum(long)}。
     *
     * @param value 原值
     * @return 正的 2 的幂时返回 true
     */
    public static boolean isPowerOfTwo(long value) {
        return value > 0L && (value & (value - 1L)) == 0L;
    }

    /**
     * 计算最大公约数，结果为非负整数。
     * 负数按绝对值参与计算。gcd(0, 0) 返回 0。
     * 任一参数为 {@link Integer#MIN_VALUE} 时抛出 {@link IllegalArgumentException}，
     * 因为该值的绝对值无法用 int 表示。
     *
     * @param a 整数
     * @param b 整数
     * @return 非负的最大公约数
     */
    public static int gcd(int a, int b) {
        if (a == Integer.MIN_VALUE || b == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("gcd argument out of range");
        }
        int x = Math.abs(a);
        int y = Math.abs(b);
        while (y != 0) {
            int remainder = x % y;
            x = y;
            y = remainder;
        }
        return x;
    }

    /**
     * 计算最小公倍数，结果为非负整数。
     * 任一参数为 0 时返回 0，包括 lcm(0, 0)。负数按绝对值计算。
     * 任一参数为 {@link Integer#MIN_VALUE}，或结果大于 {@link Integer#MAX_VALUE} 时，
     * 抛出 {@link IllegalArgumentException}。
     *
     * @param a 整数
     * @param b 整数
     * @return 非负的最小公倍数
     */
    public static int lcm(int a, int b) {
        if (a == Integer.MIN_VALUE || b == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("lcm argument out of range");
        }
        if (a == 0 || b == 0) {
            return 0;
        }
        int divisor = gcd(a, b);
        long result = (Math.abs((long) a) / divisor) * Math.abs((long) b);
        if (result > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("lcm overflow");
        }
        return (int) result;
    }

    /**
     * 返回大于等于 value 的最小 2 的幂。
     * value 本身已经是 2 的幂时返回 value，因此 {@code nextPowerOfTwo(1L)} 为 1，{@code nextPowerOfTwo(8L)} 为 8。
     * value 小于或等于 0 时抛出 {@link IllegalArgumentException}，不把 0 提升成 1。
     * {@link Long#MIN_VALUE} 同样抛出 {@link IllegalArgumentException}。
     * 结果必须是正的 long。大于 {@code 2^62} 且不是 {@code 2^62} 本身时，下一个 2 的幂是 {@code 2^63}，无法用正 long 表示，
     * 抛出 {@link IllegalArgumentException}。{@code 2^62} 本身返回原值。
     * 不修改 {@link #isPowerOfTwo(long)}、{@link #clamp(int, int, int)}、{@link #gcd(int, int)} 和 {@link #lcm(int, int)}。
     *
     * @param value 正整数
     * @return 大于等于 value 的最小 2 的幂
     */
    public static long nextPowerOfTwo(long value) {
        if (value <= 0L) {
            throw new IllegalArgumentException("value must be positive");
        }
        if ((value & (value - 1L)) == 0L) {
            return value;
        }
        int shift = 64 - Long.numberOfLeadingZeros(value);
        if (shift >= 63) {
            throw new IllegalArgumentException("next power of two overflows");
        }
        return 1L << shift;
    }

    /**
     * 返回 {@code dividend} 对 {@code divisor} 的 floor 余数。
     * 结果的符号与 divisor 相同，绝对值小于 divisor 的绝对值。divisor 为正时结果大于等于 0。
     * 这与 Java 的 {@code %} 不同：{@code %} 向 0 截断，{@code floorMod(-5, 3)} 是 1，而 {@code -5 % 3} 是 -2。
     * divisor 为 0 时抛出 {@link IllegalArgumentException}。
     * {@code Long.MIN_VALUE} 除以 -1 无法用 long 表示商，抛出 {@link ArithmeticException}。
     * 不调用 {@code Math.floorMod}，也不修改 {@link #isPrime(int)}。
     *
     * @param dividend 被除数
     * @param divisor  除数，不能为 0
     * @return floor 余数
     */
    public static long floorMod(long dividend, long divisor) {
        if (divisor == 0L) {
            throw new IllegalArgumentException("divisor is zero");
        }
        if (dividend == Long.MIN_VALUE && divisor == -1L) {
            throw new ArithmeticException("long overflow");
        }
        long quotient = dividend / divisor;
        if ((dividend ^ divisor) < 0L && dividend % divisor != 0L) {
            quotient--;
        }
        return dividend - quotient * divisor;
    }

    /**
     * 返回 {@code dividend / divisor} 向正无穷取整的商。
     * {@code ceilDiv(5, 3)} 是 2，{@code ceilDiv(-5, 3)} 是 -1，{@code ceilDiv(5, -3)} 是 -1，{@code ceilDiv(-5, -3)} 是 2。
     * 能整除时等于精确商。divisor 为 0 时抛出 {@link IllegalArgumentException}。
     * {@code Long.MIN_VALUE} 除以 -1 无法用 long 表示，抛出 {@link ArithmeticException}。
     * 不调用 {@code Math.ceilDiv}，也不修改 {@link #floorMod(long, long)}。
     *
     * @param dividend 被除数
     * @param divisor  除数，不能为 0
     * @return 向正无穷取整的商
     */
    public static long ceilDiv(long dividend, long divisor) {
        if (divisor == 0L) {
            throw new IllegalArgumentException("divisor is zero");
        }
        if (dividend == Long.MIN_VALUE && divisor == -1L) {
            throw new ArithmeticException("long overflow");
        }
        long quotient = dividend / divisor;
        if ((dividend ^ divisor) >= 0L && dividend % divisor != 0L) {
            quotient++;
        }
        return quotient;
    }

    /**
     * 返回 {@code dividend / divisor} 向负无穷取整的商。
     * {@code floorDiv(5, 3)} 是 1，{@code floorDiv(-5, 3)} 是 -2，{@code floorDiv(5, -3)} 是 -2，{@code floorDiv(-5, -3)} 是 1。
     * 能整除时等于精确商。divisor 为 0 时抛出 {@link IllegalArgumentException}。
     * {@code Long.MIN_VALUE} 除以 -1 无法用 long 表示，抛出 {@link ArithmeticException}。
     * 不调用 {@code Math.floorDiv}，也不修改 {@link #ceilDiv(long, long)} 和 {@link #floorMod(long, long)}。
     *
     * @param dividend 被除数
     * @param divisor  除数，不能为 0
     * @return 向负无穷取整的商
     */
    public static long floorDiv(long dividend, long divisor) {
        if (divisor == 0L) {
            throw new IllegalArgumentException("divisor is zero");
        }
        if (dividend == Long.MIN_VALUE && divisor == -1L) {
            throw new ArithmeticException("long overflow");
        }
        long quotient = dividend / divisor;
        if ((dividend ^ divisor) < 0L && dividend % divisor != 0L) {
            quotient--;
        }
        return quotient;
    }

    /**
     * 判断 int 是不是素数。
     * 素数是大于 1、且不能被 1 和自身以外的正整数整除的整数。{@code 2} 和 {@code 3} 返回 true。
     * 小于等于 1 的数返回 false，包括 0、1、负数和 {@link Integer#MIN_VALUE}。不抛异常。
     * {@link Integer#MAX_VALUE} 是素数，返回 true。偶数和 3 的倍数在试除前排除。
     * 不修改 {@link #isPowerOfTwo(long)}、{@link #gcd(int, int)}、{@link #lcm(int, int)} 和 {@link #nextPowerOfTwo(long)}。
     *
     * @param value 原值
     * @return 素数时返回 true
     */
    public static boolean isPrime(int value) {
        if (value <= 1) {
            return false;
        }
        if (value <= 3) {
            return true;
        }
        if ((value & 1) == 0 || value % 3 == 0) {
            return false;
        }
        for (int i = 5; (long) i * (long) i <= value; i += 6) {
            if (value % i == 0 || value % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }
}
