package atlas.arrays;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/** Transfers the unresolved-index stack idea to the first strictly warmer future day. */
public final class WarmerDays {
  private WarmerDays() {}

  /** Full-int temperatures are allowed. The result is fresh and the input is unchanged. */
  public static int[] firstWarmer(int[] temperatures) {
    Objects.requireNonNull(temperatures, "temperatures");
    int[] waits = new int[temperatures.length];
    Deque<Integer> pending = new ArrayDeque<>();
    for (int day = 0; day < temperatures.length; day++) {
      while (!pending.isEmpty() && temperatures[day] > temperatures[pending.peek()]) {
        int earlier = pending.pop();
        waits[earlier] = day - earlier;
      }
      pending.push(day);
    }
    return waits;
  }

  /** Repeated future scans, a separate O(n squared) correctness baseline. */
  public static int[] firstWarmerBrute(int[] temperatures) {
    Objects.requireNonNull(temperatures, "temperatures");
    int[] waits = new int[temperatures.length];
    for (int day = 0; day < temperatures.length; day++) {
      for (int later = day + 1; later < temperatures.length; later++) {
        if (temperatures[later] > temperatures[day]) {
          waits[day] = later - day;
          break;
        }
      }
    }
    return waits;
  }
}
