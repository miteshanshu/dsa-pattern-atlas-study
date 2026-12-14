package atlas.basics;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class FundamentalsTest {
  private static ByteArrayInputStream text(String s) {
    return new ByteArrayInputStream(s.getBytes(StandardCharsets.US_ASCII));
  }

  @Test
  void parityHandlesSignedValues() {
    assertTrue(NumericPatterns.even(0));
    assertTrue(NumericPatterns.even(-4));
    assertFalse(NumericPatterns.even(-3));
  }

  @Test
  void wideningAndCheckedOverflowAreDifferentContracts() {
    assertEquals(2_500_000_000L, NumericPatterns.widenedProduct(50_000, 50_000));
    assertThrows(ArithmeticException.class, () -> NumericPatterns.checkedProduct(50_000, 50_000));
    assertEquals(-6, NumericPatterns.checkedProduct(-2, 3));
  }

  @Test
  void bitFlagsValidateTheirIndices() {
    assertEquals(10, NumericPatterns.setFlag(2, 3));
    assertEquals(Integer.MIN_VALUE, NumericPatterns.setFlag(0, 31));
    assertThrows(IllegalArgumentException.class, () -> NumericPatterns.setFlag(0, 32));
    assertThrows(IllegalArgumentException.class, () -> NumericPatterns.setFlag(0, -1));
  }

  @Test
  void comparisonIncludesEqualityAndExtremes() {
    assertEquals(0, NumericPatterns.compareToThreshold(7, 7));
    assertTrue(NumericPatterns.compareToThreshold(Integer.MIN_VALUE, Integer.MAX_VALUE) < 0);
  }

  @Test
  void digitReductionHandlesZero() {
    assertEquals(0, NumericPatterns.digitSum(0));
    assertEquals(11, NumericPatterns.digitSum(38));
    assertThrows(IllegalArgumentException.class, () -> NumericPatterns.digitSum(-1));
  }

  @Test
  void clampingKeepsContract() {
    assertEquals(3, NumericPatterns.clamped(1, 3, 8));
    assertEquals(8, NumericPatterns.clamped(9, 3, 8));
    assertEquals(5, NumericPatterns.clamped(5, 3, 8));
    assertThrows(IllegalArgumentException.class, () -> NumericPatterns.clamped(0, 8, 3));
  }

  @Test
  void traversalUsesLongAndDoesNotMutate() {
    int[] v = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    assertEquals(4_294_967_294L, TraversalPatterns.sum(v));
    assertEquals(0, TraversalPatterns.sum(new int[0]));
    assertArrayEquals(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE}, v);
    assertThrows(NullPointerException.class, () -> TraversalPatterns.sum(null));
  }

  @Test
  void incrementsReturnNewArrayAndRejectOverflow() {
    int[] v = {1, 2};
    assertArrayEquals(new int[] {2, 3}, TraversalPatterns.incremented(v));
    assertArrayEquals(new int[] {1, 2}, v);
    assertThrows(
        ArithmeticException.class,
        () -> TraversalPatterns.incremented(new int[] {Integer.MAX_VALUE}));
  }

  @Test
  void diagonalOutputMatchesCoordinates() {
    assertEquals("*..\n.*.\n..*\n", TraversalPatterns.diagonalPattern(3));
    assertEquals("", TraversalPatterns.diagonalPattern(0));
    assertThrows(IllegalArgumentException.class, () -> TraversalPatterns.diagonalPattern(-1));
  }

  @Test
  void enumerationCountsIndicesNotOnlyValues() {
    assertEquals(3, TraversalPatterns.pairCount(new int[] {2, 2, 2}, 4));
    assertEquals(0, TraversalPatterns.pairCount(new int[0], 0));
    assertEquals(
        0, TraversalPatterns.pairCount(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE}, -2));
  }

  @Test
  void pairPointersHandleBoundariesAndDuplicates() {
    assertTrue(TraversalPatterns.sortedPairExists(new int[] {1, 2, 4, 6}, 8));
    assertTrue(TraversalPatterns.sortedPairExists(new int[] {2, 2}, 4));
    assertFalse(TraversalPatterns.sortedPairExists(new int[] {4}, 8));
    assertFalse(TraversalPatterns.sortedPairExists(new int[0], 0));
  }

  @Test
  void sortedPointersMatchEnumerationOnRandomSortedInputs() {
    Random r = new Random(11);
    for (int z = 0; z < 1000; z++) {
      int[] a = r.ints(r.nextInt(25), -20, 21).sorted().toArray();
      int target = r.nextInt(81) - 40;
      assertEquals(
          TraversalPatterns.pairCount(a, target) > 0,
          TraversalPatterns.sortedPairExists(a, target));
    }
  }

  @Test
  void matrixTraversalValidatesShape() {
    assertEquals(10, TraversalPatterns.matrixSum(new int[][] {{1, 2}, {3, 4}}));
    assertEquals(0, TraversalPatterns.matrixSum(new int[0][]));
    assertEquals(0, TraversalPatterns.matrixSum(new int[][] {{}, {}}));
    assertThrows(
        IllegalArgumentException.class,
        () -> TraversalPatterns.matrixSum(new int[][] {{1}, {2, 3}}));
  }

  @Test
  void inputAcceptsBothIntLimits() throws IOException {
    FastInput in = new FastInput(text("+2147483647 -2147483648 0"));
    assertEquals(Integer.MAX_VALUE, in.nextInt());
    assertEquals(Integer.MIN_VALUE, in.nextInt());
    assertEquals(0, in.nextInt());
    assertNull(in.nextInt());
  }

  @Test
  void inputRejectsOutOfRangeAndMalformedTokens() {
    for (String s : List.of("2147483648", "-2147483649", "+", "--1", "1a"))
      assertThrows(IllegalArgumentException.class, () -> new FastInput(text(s)).nextInt());
  }

  @Test
  void inputSkipsWhitespaceAndCrossesBufferBoundary() throws IOException {
    FastInput in = new FastInput(text(" ".repeat(8191) + "12345\n-7"));
    assertEquals(12345, in.nextInt());
    assertEquals(-7, in.nextInt());
    assertNull(in.nextInt());
  }

  @Test
  void independentTestCasesResetTheAccumulator() throws IOException {
    assertArrayEquals(new long[] {6, 0, -3}, FastInput.caseSums(text("3 3 1 2 3 0 2 -1 -2")));
    assertArrayEquals(new long[0], FastInput.caseSums(text("0")));
  }

  @Test
  void testCaseParserRejectsIncompleteCases() {
    for (String s : List.of("", "-1", "1 -1", "1 2 8"))
      assertThrows(IllegalArgumentException.class, () -> FastInput.caseSums(text(s)));
  }

  @Test
  void directionUpdatesDoNotMoveTheRobot() {
    assertEquals(new SimulationPatterns.Position(0, 1, 3), SimulationPatterns.walk("GL"));
    assertEquals(new SimulationPatterns.Position(0, 0, 0), SimulationPatterns.walk("RRRR"));
    assertEquals(new SimulationPatterns.Position(0, 0, 0), SimulationPatterns.walk(""));
    assertThrows(IllegalArgumentException.class, () -> SimulationPatterns.walk("X"));
  }

  @Test
  void eventProcessingSortsWithoutMutatingTheCaller() {
    List<SimulationPatterns.Event> events =
        List.of(new SimulationPatterns.Event(9, -2), new SimulationPatterns.Event(1, 5));
    assertEquals(13, SimulationPatterns.balanceAfter(events, 10));
    assertEquals(9, events.get(0).time());
  }

  @Test
  void eventsPreserveTieOrderForCheckedArithmetic() {
    List<SimulationPatterns.Event> events =
        List.of(new SimulationPatterns.Event(1, 1), new SimulationPatterns.Event(1, -1));
    assertThrows(
        ArithmeticException.class, () -> SimulationPatterns.balanceAfter(events, Long.MAX_VALUE));
  }

  @Test
  void stateUpdatesValidateCommandsAndOverflow() {
    assertEquals(11, SimulationPatterns.energyAfter("++-", 10));
    assertEquals(4, SimulationPatterns.energyAfter("", 4));
    assertThrows(
        ArithmeticException.class, () -> SimulationPatterns.energyAfter("+", Long.MAX_VALUE));
    assertThrows(IllegalArgumentException.class, () -> SimulationPatterns.energyAfter("G", 0));
  }
}
