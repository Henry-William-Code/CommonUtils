package com.henry.common.utils.temperature;

import java.math.BigInteger;

/**
 * 整数摄氏与华氏的精确换算。不能整除时拒绝，不四舍五入。
 * 已发布的 1.0.12 没有这个类。不使用 Android API。
 */
public class TemperatureUtil {

    private static final BigInteger FIVE = BigInteger.valueOf(5L);
    private static final BigInteger NINE = BigInteger.valueOf(9L);
    private static final BigInteger THIRTY_TWO = BigInteger.valueOf(32L);
    private static final BigInteger LONG_MIN = BigInteger.valueOf(Long.MIN_VALUE);
    private static final BigInteger LONG_MAX = BigInteger.valueOf(Long.MAX_VALUE);

    private TemperatureUtil() {
    }

    /**
     * 把整数摄氏度精确换成华氏度。
     * {@code celsiusToFahrenheit(0)} 是 32，{@code celsiusToFahrenheit(5)} 是 41，{@code celsiusToFahrenheit(-40)} 是 -40。
     * {@code celsiusToFahrenheit(1)} 得到 33.8，不能用整数表示，抛出 {@link IllegalArgumentException}。
     * 结果超出 long 时同样抛出 {@link IllegalArgumentException}。不四舍五入。
     *
     * @param celsius 摄氏度
     * @return 整数华氏度
     */
    public static long celsiusToFahrenheit(long celsius) {
        BigInteger[] divided = BigInteger.valueOf(celsius).multiply(NINE).divideAndRemainder(FIVE);
        if (divided[1].signum() != 0) {
            throw new IllegalArgumentException("temperature is not exact");
        }
        return toLong(divided[0].add(THIRTY_TWO));
    }

    /**
     * 把整数华氏度精确换成摄氏度。
     * {@code fahrenheitToCelsius(32)} 是 0，{@code fahrenheitToCelsius(41)} 是 5，{@code fahrenheitToCelsius(-40)} 是 -40。
     * {@code fahrenheitToCelsius(33)} 不能整除，抛出 {@link IllegalArgumentException}。
     * 不修改 {@link #celsiusToFahrenheit(long)}。
     *
     * @param fahrenheit 华氏度
     * @return 整数摄氏度
     */
    public static long fahrenheitToCelsius(long fahrenheit) {
        BigInteger shifted = BigInteger.valueOf(fahrenheit).subtract(THIRTY_TWO);
        BigInteger[] divided = shifted.multiply(FIVE).divideAndRemainder(NINE);
        if (divided[1].signum() != 0) {
            throw new IllegalArgumentException("temperature is not exact");
        }
        return toLong(divided[0]);
    }

    private static long toLong(BigInteger value) {
        if (value.compareTo(LONG_MIN) < 0 || value.compareTo(LONG_MAX) > 0) {
            throw new IllegalArgumentException("temperature is out of range");
        }
        return value.longValue();
    }
}
