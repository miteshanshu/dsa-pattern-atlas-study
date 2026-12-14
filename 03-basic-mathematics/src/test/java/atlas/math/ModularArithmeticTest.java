package atlas.math;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ModularArithmeticTest {
  @Test
  void negativeRemaindersNeedCanonicalNormalization() {
    assertEquals(-2, -7 % 5);
    assertEquals(3, ModularArithmetic.normalize(-7, 5));
    assertEquals(3, ModularArithmetic.normalize(-12, 5));
    assertEquals(2, ModularArithmetic.normalize(Long.MIN_VALUE, 5));
  }

  @Test
  void signedExtremesAndAllBoundaryModuliMatchBigInteger() {
    for (long value : new long[] {Long.MIN_VALUE, Long.MIN_VALUE + 1, -1, 0, 1, Long.MAX_VALUE})
      for (int modulus : new int[] {1, 2, 3, 97, 1_000_000_007, Integer.MAX_VALUE})
        assertEquals(
            BigInteger.valueOf(value).mod(BigInteger.valueOf(modulus)).intValueExact(),
            ModularArithmetic.normalize(value, modulus));
  }

  @Test
  void normalizationIsCanonicalCongruentAndIdempotent() {
    Random random = new Random(111);
    for (int trial = 0; trial < 3000; trial++) {
      long value = random.nextLong();
      int modulus = 1 + random.nextInt(Integer.MAX_VALUE);
      int residue = ModularArithmetic.normalize(value, modulus);
      assertTrue(residue >= 0 && residue < modulus);
      assertEquals(residue, ModularArithmetic.normalize(residue, modulus));
      assertEquals(
          BigInteger.ZERO,
          BigInteger.valueOf(value)
              .subtract(BigInteger.valueOf(residue))
              .remainder(BigInteger.valueOf(modulus)));
    }
  }

  @Test
  void additionNormalizesBeforeAnOtherwiseOverflowingSum() {
    assertEquals(
        ModularBaselines.add(Long.MAX_VALUE, Long.MAX_VALUE, 97),
        ModularArithmetic.add(Long.MAX_VALUE, Long.MAX_VALUE, 97));
    assertEquals(
        Integer.MAX_VALUE - 2,
        ModularArithmetic.add(Integer.MAX_VALUE - 1, Integer.MAX_VALUE - 1, Integer.MAX_VALUE));
    assertEquals(6, ModularArithmetic.add(-4, 3, 7));
  }

  @Test
  void multiplicationWidensBeforeTheResidueProduct() {
    assertEquals(1, ModularArithmetic.multiply(1_000_000_006, 1_000_000_006, 1_000_000_007));
    assertEquals(
        1,
        ModularArithmetic.multiply(
            Integer.MAX_VALUE - 1, Integer.MAX_VALUE - 1, Integer.MAX_VALUE));
    assertEquals(2, ModularArithmetic.multiply(-7, -6, 5));
  }

  @Test
  void allOperationsMatchExactFullResultBaselines() {
    Random random = new Random(1103);
    for (int trial = 0; trial < 5000; trial++) {
      long a = random.nextLong(), b = random.nextLong();
      int modulus = 1 + random.nextInt(Integer.MAX_VALUE);
      assertEquals(ModularBaselines.normalize(a, modulus), ModularArithmetic.normalize(a, modulus));
      assertEquals(ModularBaselines.add(a, b, modulus), ModularArithmetic.add(a, b, modulus));
      assertEquals(
          ModularBaselines.multiply(a, b, modulus), ModularArithmetic.multiply(a, b, modulus));
    }
  }

  @Test
  void additionAndMultiplicationRemainDistributiveOnResidues() {
    Random random = new Random(112);
    for (int trial = 0; trial < 1000; trial++) {
      long a = random.nextLong(), b = random.nextLong(), c = random.nextLong();
      int m = 1 + random.nextInt(Integer.MAX_VALUE);
      assertEquals(
          ModularArithmetic.multiply(a, ModularArithmetic.add(b, c, m), m),
          ModularArithmetic.add(
              ModularArithmetic.multiply(a, b, m), ModularArithmetic.multiply(a, c, m), m));
    }
  }

  @Test
  void modulusOneHasOneCanonicalResidue() {
    assertEquals(0, ModularArithmetic.normalize(Long.MIN_VALUE, 1));
    assertEquals(0, ModularArithmetic.add(Long.MAX_VALUE, Long.MAX_VALUE, 1));
    assertEquals(0, ModularArithmetic.multiply(Long.MIN_VALUE, Long.MAX_VALUE, 1));
  }

  @Test
  void nonpositiveModuliAreRejectedEverywhere() {
    for (int m : new int[] {0, -1, Integer.MIN_VALUE}) {
      assertThrows(IllegalArgumentException.class, () -> ModularArithmetic.normalize(1, m));
      assertThrows(IllegalArgumentException.class, () -> ModularArithmetic.add(1, 2, m));
      assertThrows(IllegalArgumentException.class, () -> ModularArithmetic.multiply(1, 2, m));
      assertThrows(IllegalArgumentException.class, () -> ModularBaselines.normalize(1, m));
      assertThrows(IllegalArgumentException.class, () -> ModularBaselines.add(1, 2, m));
      assertThrows(IllegalArgumentException.class, () -> ModularBaselines.multiply(1, 2, m));
    }
  }
}
