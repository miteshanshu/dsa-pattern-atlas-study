package atlas.twopointers;

import java.util.Objects;

/** All components of a finite out-degree-at-most-one index graph. Input is never changed. */
public final class SuccessorCycles {
  private SuccessorCycles() {}

  public static int longest(int[] successor) {
    check(successor);
    int[] visitedAt = new int[successor.length];
    int clock = 0;
    int best = -1;
    for (int start = 0; start < successor.length; start++) {
      if (visitedAt[start] != 0) continue;
      int beforeWalk = clock;
      int cursor = start;
      while (cursor != -1 && visitedAt[cursor] == 0) {
        visitedAt[cursor] = ++clock;
        cursor = successor[cursor];
      }
      // A prior component's stamp is not a cycle closed by the current walk.
      if (cursor != -1 && visitedAt[cursor] > beforeWalk) {
        best = Math.max(best, clock - visitedAt[cursor] + 1);
      }
    }
    return best;
  }

  /** Independent per-start path baseline; worst-case quadratic time. */
  public static int byFreshPaths(int[] successor) {
    check(successor);
    int best = -1;
    for (int start = 0; start < successor.length; start++) {
      int[] position = new int[successor.length];
      int cursor = start;
      int count = 0;
      while (cursor != -1 && position[cursor] == 0) {
        position[cursor] = ++count;
        cursor = successor[cursor];
      }
      if (cursor != -1) best = Math.max(best, count - position[cursor] + 1);
    }
    return best;
  }

  private static void check(int[] successor) {
    Objects.requireNonNull(successor, "successor");
    for (int next : successor) {
      if (next < -1 || next >= successor.length) {
        throw new IllegalArgumentException("successor must be -1 or a valid index");
      }
    }
  }
}
