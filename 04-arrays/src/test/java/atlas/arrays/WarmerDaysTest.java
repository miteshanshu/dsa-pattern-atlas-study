package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;
import org.junit.jupiter.api.Test;

class WarmerDaysTest {
  @Test
  void allOfficialExamples() {
    assertArrayEquals(
        new int[] {1, 1, 4, 2, 1, 1, 0, 0},
        WarmerDays.firstWarmer(new int[] {73, 74, 75, 71, 69, 72, 76, 73}));
    assertArrayEquals(new int[] {1, 1, 1, 0}, WarmerDays.firstWarmer(new int[] {30, 40, 50, 60}));
    assertArrayEquals(
        new int[] {1, 1, 0},
        new atlas.arrays.adapters.warmerdays.Solution().dailyTemperatures(new int[] {30, 60, 90}));
  }

  @Test
  void equalityIsNotWarmerAndMissingAnswersStayZero() {
    assertArrayEquals(new int[] {3, 2, 1, 0}, WarmerDays.firstWarmer(new int[] {5, 5, 5, 6}));
    assertArrayEquals(new int[] {0, 0, 0}, WarmerDays.firstWarmer(new int[] {6, 5, 4}));
    assertArrayEquals(new int[] {0, 0, 0}, WarmerDays.firstWarmer(new int[] {5, 5, 5}));
    assertArrayEquals(new int[0], WarmerDays.firstWarmer(new int[0]));
    assertArrayEquals(new int[] {0}, WarmerDays.firstWarmer(new int[] {7}));
    assertArrayEquals(
        new int[] {1, 0, 0},
        WarmerDays.firstWarmer(
            new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE}));
  }

  @Test
  void exhaustiveTernaryInputsThroughLengthEight() {
    int count = 1;
    for (int n = 0; n <= 8; n++) {
      for (int code = 0; code < count; code++) {
        int[] a = new int[n];
        int digits = code;
        for (int i = 0; i < n; i++) {
          a[i] = digits % 3 - 1;
          digits /= 3;
        }
        assertArrayEquals(WarmerDays.firstWarmerBrute(a), WarmerDays.firstWarmer(a));
      }
      count *= 3;
    }
  }

  @Test
  void seededFullIntAndCallerOwnership() {
    Random random = new Random(73942L);
    for (int t = 0; t < 700; t++) {
      int[] a = new int[random.nextInt(120)];
      for (int i = 0; i < a.length; i++) a[i] = random.nextInt();
      int[] before = a.clone();
      int[] result = WarmerDays.firstWarmer(a);
      assertArrayEquals(WarmerDays.firstWarmerBrute(a), result);
      assertArrayEquals(before, a);
      if (a.length > 0) {
        result[0] = -9;
        assertArrayEquals(before, a);
      }
    }
  }

  @Test
  void maximumOfficialUnresolvedStackAndDrain() {
    int[] a = new int[100_000];
    java.util.Arrays.fill(a, 30);
    a[a.length - 1] = 100;
    int[] result = WarmerDays.firstWarmer(a);
    for (int i = 0; i < a.length - 1; i++) assertEquals(a.length - i - 1, result[i]);
    assertEquals(0, result[result.length - 1]);
  }

  @Test
  void nullIsRejectedByBothMethods() {
    assertThrows(NullPointerException.class, () -> WarmerDays.firstWarmer(null));
    assertThrows(NullPointerException.class, () -> WarmerDays.firstWarmerBrute(null));
  }
}
