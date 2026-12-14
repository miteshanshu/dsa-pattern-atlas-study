package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class RunFrontierExamplesTest {
  @Test
  void retentionRulesGiveDifferentAnswers() {
    int[] original = {-3, -3, 0, 2, 2, 2, 7};
    int[] one = original.clone(), two = original.clone(), singles = original.clone();
    assertEquals(4, RunDeduplication.onePerRun(one));
    assertArrayEquals(new int[] {-3, 0, 2, 7}, Arrays.copyOf(one, 4));
    assertEquals(6, RunDeduplication.atMost(two, 2));
    assertArrayEquals(new int[] {-3, -3, 0, 2, 2, 7}, Arrays.copyOf(two, 6));
    assertEquals(2, RunDeduplication.singletonRuns(singles));
    assertArrayEquals(new int[] {0, 7}, Arrays.copyOf(singles, 2));
  }

  @Test
  void adjacentCollapseIsNotUnsortedGlobalUniqueness() {
    int[] values = {1, 2, 2, 1};
    assertThrows(IllegalArgumentException.class, () -> RunDeduplication.onePerRun(values));
    assertArrayEquals(new int[] {1, 2, 2, 1}, values);
  }

  @Test
  void zeroAllowanceStillChecksOrderingAndLeavesStorageAlone() {
    int[] values = {-1, -1, 2};
    assertEquals(0, RunDeduplication.atMost(values, 0));
    assertArrayEquals(new int[] {-1, -1, 2}, values);
    assertThrows(
        IllegalArgumentException.class, () -> RunDeduplication.atMost(new int[] {2, 1}, 0));
  }

  @Test
  void shiftingMustRecheckTheArrivingValue() {
    int[] values = {1, 1, 1, 1, 2};
    assertEquals(2, RunDeduplication.oneByShifting(values));
    assertArrayEquals(new int[] {1, 2}, Arrays.copyOf(values, 2));
  }

  @Test
  void outputIsNotTheWholePhysicalArray() {
    int[] values = {1, 1, 1};
    assertEquals(1, RunDeduplication.onePerRun(values));
    assertEquals(3, values.length);
    assertEquals(1, values[0]);
  }
}
