package atlas.basics;

import java.util.*;

public final class AtlasPractice {
  private AtlasPractice() {}

  /** Count all set bits of a 32-bit pattern; positive values match the source problem. */
  public static int setBitCount(int value) {
    int count = 0;
    while (value != 0) {
      value &= value - 1;
      count++;
    }
    return count;
  }

  public static int richestWealth(int[][] accounts) {
    Objects.requireNonNull(accounts, "accounts");
    if (accounts.length == 0 || accounts[0] == null || accounts[0].length == 0)
      throw new IllegalArgumentException("Nonempty rectangular matrix required");
    int columns = accounts[0].length, best = Integer.MIN_VALUE;
    for (int[] row : accounts) {
      if (row == null || row.length != columns)
        throw new IllegalArgumentException("Nonempty rectangular matrix required");
      int total = 0;
      for (int amount : row) total = Math.addExact(total, amount);
      best = Math.max(best, total);
    }
    return best;
  }

  public static int highestAltitude(int[] gain) {
    Objects.requireNonNull(gain, "gain");
    int current = 0, best = 0;
    for (int change : gain) {
      current = Math.addExact(current, change);
      best = Math.max(best, current);
    }
    return best;
  }

  public static int[] twoSumBrute(int[] values, int target) {
    Objects.requireNonNull(values, "values");
    for (int i = 0; i < values.length; i++)
      for (int j = i + 1; j < values.length; j++)
        if ((long) values[i] + values[j] == target) return new int[] {i, j};
    return new int[0];
  }

  public static int[] twoSumHash(int[] values, int target) {
    Objects.requireNonNull(values, "values");
    Map<Integer, Integer> previous = new HashMap<>();
    for (int i = 0; i < values.length; i++) {
      long needed = (long) target - values[i];
      if (needed >= Integer.MIN_VALUE && needed <= Integer.MAX_VALUE) {
        Integer index = previous.get((int) needed);
        if (index != null) return new int[] {index, i};
      }
      previous.putIfAbsent(values[i], i);
    }
    return new int[0];
  }

  private record Indexed(int value, int index) {}

  public static int[] twoSumSorted(int[] values, int target) {
    Objects.requireNonNull(values, "values");
    Indexed[] copy = new Indexed[values.length];
    for (int i = 0; i < values.length; i++) copy[i] = new Indexed(values[i], i);
    Arrays.sort(copy, Comparator.comparingInt(Indexed::value));
    int left = 0, right = copy.length - 1;
    while (left < right) {
      long sum = (long) copy[left].value() + copy[right].value();
      if (sum == target) return new int[] {copy[left].index(), copy[right].index()};
      if (sum < target) left++;
      else right--;
    }
    return new int[0];
  }

  /** In-place prefix sum; overflow can leave a partly updated array. */
  public static int[] prefixInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int i = 1; i < values.length; i++) values[i] = Math.addExact(values[i - 1], values[i]);
    return values;
  }

  public static List<String> fizzBuzz(int n) {
    if (n < 0 || n > 10_000) throw new IllegalArgumentException("Expected n from 0 through 10000");
    List<String> out = new ArrayList<>(n);
    for (int i = 1; i <= n; i++) {
      String word = "";
      if (i % 3 == 0) word += "Fizz";
      if (i % 5 == 0) word += "Buzz";
      out.add(word.isEmpty() ? Integer.toString(i) : word);
    }
    return out;
  }

  public static int digitalRootReduction(int n) {
    if (n < 0) throw new IllegalArgumentException("Expected a nonnegative input");
    while (n >= 10) n = NumericPatterns.digitSum(n);
    return n;
  }

  public static int digitalRootFormula(int n) {
    if (n < 0) throw new IllegalArgumentException("Expected a nonnegative input");
    return n == 0 ? 0 : 1 + (n - 1) % 9;
  }

  /** Four complete instruction blocks suffice to test cancellation of direction rotations. */
  public static boolean boundedByFourBlocks(String commands) {
    Objects.requireNonNull(commands, "commands");
    int x = 0, y = 0, d = 0;
    int[][] delta = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
    for (int block = 0; block < 4; block++)
      for (int i = 0; i < commands.length(); i++)
        switch (commands.charAt(i)) {
          case 'L' -> d = (d + 3) % 4;
          case 'R' -> d = (d + 1) % 4;
          case 'G' -> {
            x = Math.addExact(x, delta[d][0]);
            y = Math.addExact(y, delta[d][1]);
          }
          default -> throw new IllegalArgumentException("Expected G, L or R");
        }
    return x == 0 && y == 0;
  }
}
