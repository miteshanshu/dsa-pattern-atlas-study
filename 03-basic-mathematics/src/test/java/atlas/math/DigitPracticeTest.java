package atlas.math;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DigitPracticeTest {
  @Test
  void firstOfficialEvenDigitsExample() {
    assertEquals(2, DigitPractice.findNumbers(new int[] {12, 345, 2, 6, 7896}));
  }

  @Test
  void secondOfficialEvenDigitsExample() {
    assertEquals(1, DigitPractice.findNumbers(new int[] {555, 901, 482, 1771}));
  }

  @Test
  void zeroAndWiderValuesHaveAnExplicitExtension() {
    assertEquals(3, DigitPractice.findNumbers(new int[] {0, 10, 99, 100000}));
    assertEquals(1, DigitPractice.findNumbers(new int[] {Integer.MAX_VALUE}));
    assertEquals(0, DigitPractice.findNumbers(new int[] {}));
  }

  @Test
  void arraysAreNotChanged() {
    int[] a = {12, 345, 2, 6, 7896};
    int[] before = a.clone();
    DigitPractice.findNumbers(a);
    assertArrayEquals(before, a);
  }

  @Test
  void invalidArrayInputsAreRejected() {
    assertThrows(NullPointerException.class, () -> DigitPractice.findNumbers(null));
    assertThrows(
        IllegalArgumentException.class, () -> DigitPractice.findNumbers(new int[] {12, -3}));
  }

  @Test
  void reversalUsesTheJudgeOverflowSentinel() {
    assertEquals(321, DigitPractice.reverse(123));
    assertEquals(-321, DigitPractice.reverse(-123));
    assertEquals(21, DigitPractice.reverse(120));
    assertEquals(0, DigitPractice.reverse(1534236469));
  }

  @Test
  void reversalHandlesBothIntBoundaries() {
    assertEquals(0, DigitPractice.reverse(Integer.MIN_VALUE));
    assertEquals(0, DigitPractice.reverse(Integer.MAX_VALUE));
    assertEquals(2147483641, DigitPractice.reverse(1463847412));
    assertEquals(-2147483641, DigitPractice.reverse(-1463847412));
  }

  @Test
  void reversalHandlesZeroAndSignWithoutAbsoluteValue() {
    assertEquals(0, DigitPractice.reverse(0));
    assertEquals(-1, DigitPractice.reverse(-1000));
    assertEquals(1, DigitPractice.reverse(1000));
  }

  @Test
  void reversalAgreesWithWiderIndependentOracle() {
    var random = new java.util.Random(316);
    for (int i = 0; i < 10000; i++) {
      int input = random.nextInt();
      long magnitude = Math.abs((long) input);
      long expected =
          Long.parseLong(new StringBuilder(Long.toString(magnitude)).reverse().toString());
      if (input < 0) expected = -expected;
      int result =
          expected < Integer.MIN_VALUE || expected > Integer.MAX_VALUE ? 0 : (int) expected;
      assertEquals(result, DigitPractice.reverse(input));
    }
  }

  @Test
  void reversalOneStepBoundaryWitnesses() {
    assertEquals(0, DigitPractice.reverse(1563847412));
    assertEquals(0, DigitPractice.reverse(-1563847412));
  }

  @Test
  void palindromeAdapterRetainsTheSignedIntContract() {
    assertTrue(DigitPractice.isPalindrome(121));
    assertFalse(DigitPractice.isPalindrome(-121));
    assertFalse(DigitPractice.isPalindrome(10));
    assertTrue(DigitPractice.isPalindrome(0));
  }

  @Test
  void currentArmstrongJudgeExamplesUseDigitCountNotFixedCubes() {
    assertTrue(DigitPractice.armstrongNumber(153));
    assertTrue(DigitPractice.armstrongNumber(1634));
    assertFalse(DigitPractice.armstrongNumber(100));
  }

  @Test
  void armstrongJudgeUpperAndLowerBoundaries() {
    assertTrue(DigitPractice.armstrongNumber(1));
    assertTrue(DigitPractice.armstrongNumber(548834));
    assertFalse(DigitPractice.armstrongNumber(999999));
  }
}
