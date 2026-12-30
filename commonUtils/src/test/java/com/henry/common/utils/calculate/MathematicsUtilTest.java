package com.henry.common.utils.calculate;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class MathematicsUtilTest {

    @Test
    public void power_keepsPublishedBehavior() {
        assertEquals(0, MathematicsUtil.power(2, 0));
        assertEquals(2, MathematicsUtil.power(2, 1));
        assertEquals(1024, MathematicsUtil.power(2, 10));
        assertEquals(0, MathematicsUtil.power(5, -1));
    }

    @Test
    public void clamp_insideAndEdges() {
        assertEquals(5, MathematicsUtil.clamp(5, 0, 10));
        assertEquals(0, MathematicsUtil.clamp(-1, 0, 10));
        assertEquals(10, MathematicsUtil.clamp(11, 0, 10));
        assertEquals(0, MathematicsUtil.clamp(0, 0, 10));
        assertEquals(10, MathematicsUtil.clamp(10, 0, 10));
        assertEquals(Integer.MIN_VALUE, MathematicsUtil.clamp(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE));
        assertEquals(Integer.MAX_VALUE, MathematicsUtil.clamp(Integer.MAX_VALUE, 0, Integer.MAX_VALUE));
    }

    @Test(expected = IllegalArgumentException.class)
    public void clamp_rejectsReversedBounds() {
        MathematicsUtil.clamp(1, 5, 3);
    }

    @Test
    public void clampLong_insideAndEdges() {
        assertEquals(5L, MathematicsUtil.clamp(5L, 0L, 10L));
        assertEquals(0L, MathematicsUtil.clamp(-1L, 0L, 10L));
        assertEquals(10L, MathematicsUtil.clamp(11L, 0L, 10L));
        assertEquals(0L, MathematicsUtil.clamp(0L, 0L, 10L));
        assertEquals(10L, MathematicsUtil.clamp(10L, 0L, 10L));
        assertEquals(Long.MIN_VALUE, MathematicsUtil.clamp(Long.MIN_VALUE, Long.MIN_VALUE, Long.MAX_VALUE));
        assertEquals(Long.MAX_VALUE, MathematicsUtil.clamp(Long.MAX_VALUE, 0L, Long.MAX_VALUE));
    }

    @Test(expected = IllegalArgumentException.class)
    public void clampLong_rejectsReversedBounds() {
        MathematicsUtil.clamp(1L, 5L, 3L);
    }

    @Test
    public void isInRange_isInclusiveAndDoesNotSwapBounds() {
        assertTrue(MathematicsUtil.isInRange(5, 0, 10));
        assertTrue(MathematicsUtil.isInRange(0, 0, 10));
        assertTrue(MathematicsUtil.isInRange(10, 0, 10));
        assertFalse(MathematicsUtil.isInRange(-1, 0, 10));
        assertFalse(MathematicsUtil.isInRange(11, 0, 10));
        assertEquals(0, MathematicsUtil.clamp(-1, 0, 10));
    }

    @Test(expected = IllegalArgumentException.class)
    public void isInRange_rejectsReversedBounds() {
        MathematicsUtil.isInRange(1, 5, 3);
    }

    @Test
    public void isInRangeLong_isInclusive() {
        assertTrue(MathematicsUtil.isInRange(5L, 0L, 10L));
        assertTrue(MathematicsUtil.isInRange(Long.MIN_VALUE, Long.MIN_VALUE, Long.MAX_VALUE));
        assertFalse(MathematicsUtil.isInRange(11L, 0L, 10L));
        assertTrue(MathematicsUtil.isInRange(0, 0, 10));
    }

    @Test(expected = IllegalArgumentException.class)
    public void isInRangeLong_rejectsReversedBounds() {
        MathematicsUtil.isInRange(1L, 5L, 3L);
    }

    @Test
    public void gcd_signsAndZero() {
        assertEquals(4, MathematicsUtil.gcd(12, 8));
        assertEquals(4, MathematicsUtil.gcd(-12, 8));
        assertEquals(4, MathematicsUtil.gcd(12, -8));
        assertEquals(4, MathematicsUtil.gcd(-12, -8));
        assertEquals(5, MathematicsUtil.gcd(0, 5));
        assertEquals(5, MathematicsUtil.gcd(5, 0));
        assertEquals(0, MathematicsUtil.gcd(0, 0));
        assertEquals(1, MathematicsUtil.gcd(17, 13));
    }

    @Test(expected = IllegalArgumentException.class)
    public void gcd_rejectsMinValue() {
        MathematicsUtil.gcd(Integer.MIN_VALUE, 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void gcd_rejectsMinValueOnSecondArgument() {
        MathematicsUtil.gcd(1, Integer.MIN_VALUE);
    }

    @Test
    public void lcm_signsAndZero() {
        assertEquals(12, MathematicsUtil.lcm(4, 6));
        assertEquals(12, MathematicsUtil.lcm(-4, 6));
        assertEquals(12, MathematicsUtil.lcm(4, -6));
        assertEquals(0, MathematicsUtil.lcm(0, 5));
        assertEquals(0, MathematicsUtil.lcm(5, 0));
        assertEquals(0, MathematicsUtil.lcm(0, 0));
        assertEquals(15, MathematicsUtil.lcm(3, 5));
    }

    @Test(expected = IllegalArgumentException.class)
    public void lcm_rejectsOverflow() {
        MathematicsUtil.lcm(Integer.MAX_VALUE, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void lcm_rejectsMinValueEvenWhenOtherIsZero() {
        MathematicsUtil.lcm(0, Integer.MIN_VALUE);
    }

    @Test
    public void abs_longKeepsSignAndZero() {
        assertEquals(0L, MathematicsUtil.abs(0L));
        assertEquals(1L, MathematicsUtil.abs(1L));
        assertEquals(1L, MathematicsUtil.abs(-1L));
        assertEquals(Long.MAX_VALUE, MathematicsUtil.abs(Long.MAX_VALUE));
        assertEquals(Long.MAX_VALUE, MathematicsUtil.abs(-Long.MAX_VALUE));
    }

    @Test(expected = IllegalArgumentException.class)
    public void abs_rejectsLongMinValue() {
        MathematicsUtil.abs(Long.MIN_VALUE);
    }

    @Test
    public void signum_longIncludesMinValue() {
        assertEquals(0, MathematicsUtil.signum(0L));
        assertEquals(1, MathematicsUtil.signum(1L));
        assertEquals(-1, MathematicsUtil.signum(-1L));
        assertEquals(1, MathematicsUtil.signum(Long.MAX_VALUE));
        assertEquals(-1, MathematicsUtil.signum(Long.MIN_VALUE));
    }

    @Test
    public void isPowerOfTwo_onlyPositivePowers() {
        assertTrue(MathematicsUtil.isPowerOfTwo(1L));
        assertTrue(MathematicsUtil.isPowerOfTwo(2L));
        assertTrue(MathematicsUtil.isPowerOfTwo(4L));
        assertTrue(MathematicsUtil.isPowerOfTwo(1L << 62));
        assertFalse(MathematicsUtil.isPowerOfTwo(0L));
        assertFalse(MathematicsUtil.isPowerOfTwo(-1L));
        assertFalse(MathematicsUtil.isPowerOfTwo(-2L));
        assertFalse(MathematicsUtil.isPowerOfTwo(3L));
        assertFalse(MathematicsUtil.isPowerOfTwo(Long.MAX_VALUE));
        assertFalse(MathematicsUtil.isPowerOfTwo(Long.MIN_VALUE));
    }

    @Test
    public void nextPowerOfTwo_roundsUpAndKeepsExistingPowers() {
        assertEquals(1L, MathematicsUtil.nextPowerOfTwo(1L));
        assertEquals(2L, MathematicsUtil.nextPowerOfTwo(2L));
        assertEquals(4L, MathematicsUtil.nextPowerOfTwo(3L));
        assertEquals(8L, MathematicsUtil.nextPowerOfTwo(6L));
        assertEquals(8L, MathematicsUtil.nextPowerOfTwo(8L));
        assertEquals(16L, MathematicsUtil.nextPowerOfTwo(9L));
        assertEquals(1L << 62, MathematicsUtil.nextPowerOfTwo(1L << 62));
        assertEquals(1L << 62, MathematicsUtil.nextPowerOfTwo((1L << 62) - 1L));
        for (int value = 1; value <= 1024; value++) {
            long result = MathematicsUtil.nextPowerOfTwo(value);
            assertTrue(result >= value);
            assertTrue(MathematicsUtil.isPowerOfTwo(result));
            if (MathematicsUtil.isPowerOfTwo(value)) {
                assertEquals(value, result);
            } else {
                assertTrue(result / 2L < value);
            }
        }
        assertTrue(MathematicsUtil.isPowerOfTwo(8L));
        assertFalse(MathematicsUtil.isPowerOfTwo(3L));
        assertFalse(MathematicsUtil.isPowerOfTwo(0L));
        assertEquals(2, MathematicsUtil.gcd(4, 6));
        assertEquals(5, MathematicsUtil.clamp(5, 0, 10));
        assertEquals(12, MathematicsUtil.lcm(4, 6));
    }

    @Test(expected = IllegalArgumentException.class)
    public void nextPowerOfTwo_rejectsNonPositive() {
        MathematicsUtil.nextPowerOfTwo(0L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void nextPowerOfTwo_rejectsNegative() {
        MathematicsUtil.nextPowerOfTwo(-1L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void nextPowerOfTwo_rejectsMinValue() {
        MathematicsUtil.nextPowerOfTwo(Long.MIN_VALUE);
    }

    @Test(expected = IllegalArgumentException.class)
    public void nextPowerOfTwo_rejectsValueAboveTwoToThe62() {
        MathematicsUtil.nextPowerOfTwo((1L << 62) + 1L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void nextPowerOfTwo_rejectsMaxValue() {
        MathematicsUtil.nextPowerOfTwo(Long.MAX_VALUE);
    }

    @Test
    public void isPrime_rejectsNonPrimesAndAcceptsPrimes() {
        assertFalse(MathematicsUtil.isPrime(Integer.MIN_VALUE));
        assertFalse(MathematicsUtil.isPrime(-11));
        assertFalse(MathematicsUtil.isPrime(-1));
        assertFalse(MathematicsUtil.isPrime(0));
        assertFalse(MathematicsUtil.isPrime(1));
        assertTrue(MathematicsUtil.isPrime(2));
        assertTrue(MathematicsUtil.isPrime(3));
        assertFalse(MathematicsUtil.isPrime(4));
        assertTrue(MathematicsUtil.isPrime(5));
        assertFalse(MathematicsUtil.isPrime(9));
        assertFalse(MathematicsUtil.isPrime(25));
        assertFalse(MathematicsUtil.isPrime(35));
        assertFalse(MathematicsUtil.isPrime(49));
        assertFalse(MathematicsUtil.isPrime(121));
        assertTrue(MathematicsUtil.isPrime(97));
        assertFalse(MathematicsUtil.isPrime(100));
        assertTrue(MathematicsUtil.isPrime(2147483647));
        assertFalse(MathematicsUtil.isPrime(2147483646));
        assertFalse(MathematicsUtil.isPrime(2147483645));
        assertTrue(MathematicsUtil.isPowerOfTwo(8L));
        assertFalse(MathematicsUtil.isPowerOfTwo(0L));
        assertEquals(8L, MathematicsUtil.nextPowerOfTwo(8L));
        assertEquals(1, MathematicsUtil.gcd(1, 1));
    }

    @Test
    public void floorMod_matchesFloorDivision() {
        assertEquals(2L, MathematicsUtil.floorMod(5L, 3L));
        assertEquals(1L, MathematicsUtil.floorMod(-5L, 3L));
        assertEquals(-1L, MathematicsUtil.floorMod(5L, -3L));
        assertEquals(-2L, MathematicsUtil.floorMod(-5L, -3L));
        assertEquals(0L, MathematicsUtil.floorMod(0L, 1L));
        assertEquals(0L, MathematicsUtil.floorMod(0L, -1L));
        assertEquals(0L, MathematicsUtil.floorMod(6L, 3L));
        assertEquals(-2, -5 % 3);
        assertTrue(MathematicsUtil.isPrime(2));
    }

    @Test(expected = IllegalArgumentException.class)
    public void floorMod_rejectsZeroDivisor() {
        MathematicsUtil.floorMod(1L, 0L);
    }

    @Test(expected = ArithmeticException.class)
    public void floorMod_rejectsMinValueDividedByNegativeOne() {
        MathematicsUtil.floorMod(Long.MIN_VALUE, -1L);
    }

    @Test
    public void ceilDiv_roundsTowardPositiveInfinity() {
        assertEquals(2L, MathematicsUtil.ceilDiv(5L, 3L));
        assertEquals(-1L, MathematicsUtil.ceilDiv(-5L, 3L));
        assertEquals(-1L, MathematicsUtil.ceilDiv(5L, -3L));
        assertEquals(2L, MathematicsUtil.ceilDiv(-5L, -3L));
        assertEquals(2L, MathematicsUtil.ceilDiv(6L, 3L));
        assertEquals(0L, MathematicsUtil.ceilDiv(0L, 5L));
        assertEquals(1L, MathematicsUtil.floorMod(-5L, 3L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void ceilDiv_rejectsZeroDivisor() {
        MathematicsUtil.ceilDiv(1L, 0L);
    }

    @Test(expected = ArithmeticException.class)
    public void ceilDiv_rejectsMinValueDividedByNegativeOne() {
        MathematicsUtil.ceilDiv(Long.MIN_VALUE, -1L);
    }

    @Test
    public void floorDiv_roundsTowardNegativeInfinity() {
        assertEquals(1L, MathematicsUtil.floorDiv(5L, 3L));
        assertEquals(-2L, MathematicsUtil.floorDiv(-5L, 3L));
        assertEquals(-2L, MathematicsUtil.floorDiv(5L, -3L));
        assertEquals(1L, MathematicsUtil.floorDiv(-5L, -3L));
        assertEquals(2L, MathematicsUtil.floorDiv(6L, 3L));
        assertEquals(-2L, MathematicsUtil.floorDiv(-6L, 3L));
        assertEquals(0L, MathematicsUtil.floorDiv(0L, 5L));
        assertEquals(-1L, MathematicsUtil.ceilDiv(-5L, 3L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void floorDiv_rejectsZeroDivisor() {
        MathematicsUtil.floorDiv(1L, 0L);
    }

    @Test(expected = ArithmeticException.class)
    public void floorDiv_rejectsMinValueDividedByNegativeOne() {
        MathematicsUtil.floorDiv(Long.MIN_VALUE, -1L);
    }

    @Test
    public void addExact_returnsTheSum() {
        assertEquals(3L, MathematicsUtil.addExact(1L, 2L));
        assertEquals(0L, MathematicsUtil.addExact(-1L, 1L));
        assertEquals(Long.MAX_VALUE, MathematicsUtil.addExact(Long.MAX_VALUE, 0L));
        assertEquals(Long.MIN_VALUE + 1L, MathematicsUtil.addExact(Long.MIN_VALUE, 1L));
        assertEquals(-1, MathematicsUtil.signum(Long.MIN_VALUE));
    }

    @Test(expected = ArithmeticException.class)
    public void addExact_rejectsMaxPlusOne() {
        MathematicsUtil.addExact(Long.MAX_VALUE, 1L);
    }

    @Test(expected = ArithmeticException.class)
    public void addExact_rejectsMinMinusOne() {
        MathematicsUtil.addExact(Long.MIN_VALUE, -1L);
    }

    @Test
    public void subtractExact_returnsTheDifference() {
        assertEquals(2L, MathematicsUtil.subtractExact(5L, 3L));
        assertEquals(0L, MathematicsUtil.subtractExact(0L, 0L));
        assertEquals(Long.MIN_VALUE, MathematicsUtil.subtractExact(Long.MIN_VALUE, 0L));
        assertEquals(Long.MAX_VALUE - 1L, MathematicsUtil.subtractExact(Long.MAX_VALUE, 1L));
        assertEquals(3L, MathematicsUtil.addExact(1L, 2L));
    }

    @Test(expected = ArithmeticException.class)
    public void subtractExact_rejectsMinMinusOne() {
        MathematicsUtil.subtractExact(Long.MIN_VALUE, 1L);
    }

    @Test(expected = ArithmeticException.class)
    public void subtractExact_rejectsMaxMinusNegativeOne() {
        MathematicsUtil.subtractExact(Long.MAX_VALUE, -1L);
    }

    @Test(expected = ArithmeticException.class)
    public void subtractExact_rejectsZeroMinusMin() {
        MathematicsUtil.subtractExact(0L, Long.MIN_VALUE);
    }

    @Test
    public void multiplyExact_returnsTheProduct() {
        assertEquals(6L, MathematicsUtil.multiplyExact(2L, 3L));
        assertEquals(1L, MathematicsUtil.multiplyExact(-1L, -1L));
        assertEquals(0L, MathematicsUtil.multiplyExact(0L, Long.MIN_VALUE));
        assertEquals(2L, MathematicsUtil.subtractExact(5L, 3L));
    }

    @Test(expected = ArithmeticException.class)
    public void multiplyExact_rejectsMaxTimesTwo() {
        MathematicsUtil.multiplyExact(Long.MAX_VALUE, 2L);
    }

    @Test(expected = ArithmeticException.class)
    public void multiplyExact_rejectsMinTimesNegativeOne() {
        MathematicsUtil.multiplyExact(Long.MIN_VALUE, -1L);
    }

    @Test
    public void negateExact_returnsTheOpposite() {
        assertEquals(0L, MathematicsUtil.negateExact(0L));
        assertEquals(5L, MathematicsUtil.negateExact(-5L));
        assertEquals(-Long.MAX_VALUE, MathematicsUtil.negateExact(Long.MAX_VALUE));
        assertEquals(6L, MathematicsUtil.multiplyExact(2L, 3L));
    }

    @Test(expected = ArithmeticException.class)
    public void negateExact_rejectsMinValue() {
        MathematicsUtil.negateExact(Long.MIN_VALUE);
    }

    @Test
    public void divides_usesExactRemainder() {
        assertTrue(MathematicsUtil.divides(2L, 4L));
        assertTrue(MathematicsUtil.divides(-2L, 4L));
        assertFalse(MathematicsUtil.divides(3L, 4L));
        assertTrue(MathematicsUtil.divides(1L, 0L));
        assertTrue(MathematicsUtil.divides(-1L, Long.MIN_VALUE));
        assertEquals(0L, MathematicsUtil.negateExact(0L));
    }

    @Test(expected = IllegalArgumentException.class)
    public void divides_rejectsZeroDivisor() {
        MathematicsUtil.divides(0L, 1L);
    }

    @Test
    public void isSquare_acceptsPerfectSquares() {
        assertTrue(MathematicsUtil.isSquare(0L));
        assertTrue(MathematicsUtil.isSquare(1L));
        assertTrue(MathematicsUtil.isSquare(4L));
        assertTrue(MathematicsUtil.isSquare(9L));
        assertTrue(MathematicsUtil.isSquare(9223372030926249001L));
        assertFalse(MathematicsUtil.isSquare(2L));
        assertFalse(MathematicsUtil.isSquare(-1L));
        assertFalse(MathematicsUtil.isSquare(Long.MAX_VALUE));
        assertTrue(MathematicsUtil.divides(2L, 4L));
    }

    @Test
    public void absDiff_returnsTheNonNegativeDistance() {
        assertEquals(3L, MathematicsUtil.absDiff(5L, 2L));
        assertEquals(3L, MathematicsUtil.absDiff(2L, 5L));
        assertEquals(0L, MathematicsUtil.absDiff(-4L, -4L));
        assertEquals(Long.MAX_VALUE, MathematicsUtil.absDiff(Long.MIN_VALUE, -1L));
        assertTrue(MathematicsUtil.isSquare(9L));
    }

    @Test(expected = ArithmeticException.class)
    public void absDiff_rejectsMinAndMax() {
        MathematicsUtil.absDiff(Long.MIN_VALUE, Long.MAX_VALUE);
    }

    @Test(expected = ArithmeticException.class)
    public void absDiff_rejectsMinAndZero() {
        MathematicsUtil.absDiff(Long.MIN_VALUE, 0L);
    }

    @Test
    public void midpoint_floorsTowardNegativeInfinity() {
        assertEquals(1L, MathematicsUtil.midpoint(1L, 2L));
        assertEquals(2L, MathematicsUtil.midpoint(1L, 3L));
        assertEquals(-3L, MathematicsUtil.midpoint(-3L, -2L));
        assertEquals(-1L, MathematicsUtil.midpoint(Long.MIN_VALUE, Long.MAX_VALUE));
        assertEquals(Long.MIN_VALUE, MathematicsUtil.midpoint(Long.MIN_VALUE, Long.MIN_VALUE));
        assertEquals(0L, MathematicsUtil.midpoint(-1L, 1L));
        assertEquals(3L, MathematicsUtil.absDiff(5L, 2L));
    }

    @Test
    public void isCube_acceptsPerfectCubes() {
        assertTrue(MathematicsUtil.isCube(0L));
        assertTrue(MathematicsUtil.isCube(1L));
        assertTrue(MathematicsUtil.isCube(-1L));
        assertTrue(MathematicsUtil.isCube(8L));
        assertTrue(MathematicsUtil.isCube(-8L));
        assertTrue(MathematicsUtil.isCube(27L));
        assertTrue(MathematicsUtil.isCube(Long.MIN_VALUE));
        assertFalse(MathematicsUtil.isCube(9L));
        assertFalse(MathematicsUtil.isCube(-9L));
        assertFalse(MathematicsUtil.isCube(Long.MAX_VALUE));
        assertTrue(MathematicsUtil.isSquare(9L));
    }
}
