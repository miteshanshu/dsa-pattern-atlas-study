package atlas.combbound;

import java.util.ArrayList;
import java.util.List;

/**
 * Combination Sum III: every set of exactly k different numbers from 1 to 9 that adds up to n.
 * The plain form visits every subset of the nine numbers and keeps the ones of the right size and
 * sum. The bounded form chooses the next number from a start value, and stops a branch as soon as
 * the smallest or the largest sum it could still reach misses n.
 */
public final class CombinationSumIII {
    /** The largest number of numbers an answer may hold. */
    public static final int MAX_K = 9;
    /** The largest target the search accepts, which is the sum of the nine numbers. */
    public static final int MAX_N = 45;

    /** The answers of one search, with the number of calls it made and the deepest call it reached. */
    public record Result(List<List<Integer>> combinations, int calls, int depth) { }

    private CombinationSumIII() { }

    /** Every answer found by visiting all 512 subsets of the nine numbers, with no bound on the way. */
    public static Result bySubsets(int k, int n) {
        check(k, n);
        List<List<Integer>> out = new ArrayList<>();
        int calls = 0;
        for (int mask = 0; mask < (1 << MAX_K); mask++) {
            calls++;
            List<Integer> chosen = new ArrayList<>();
            int sum = 0;
            for (int value = 1; value <= MAX_K; value++) {
                if ((mask & (1 << (value - 1))) != 0) {
                    chosen.add(value);
                    sum += value;
                }
            }
            if (chosen.size() == k && sum == n) {
                out.add(chosen);
            }
        }
        return new Result(out, calls, MAX_K);
    }

    /** Every answer found by the bounded search, which stops a branch the moment n is out of reach. */
    public static Result pruned(int k, int n) {
        check(k, n);
        List<List<Integer>> out = new ArrayList<>();
        int[] state = new int[2];
        walk(k, n, 1, new ArrayList<>(), out, state, 0);
        return new Result(out, state[0], state[1]);
    }

    /** The number of answers, counted by the same bounds without building any answer. */
    public static long countPruned(int k, int n) {
        check(k, n);
        return count(k, n, 1, 0);
    }

    /** The decisions of the bounded search, one line per branch, for a small case. */
    public static List<String> trace(int k, int n) {
        check(k, n);
        List<String> lines = new ArrayList<>();
        traceWalk(k, n, 1, new ArrayList<>(), lines);
        return lines;
    }

    /** The smallest sum that {@code remaining} different numbers can reach when the smallest allowed is {@code from}. */
    static int smallestSum(int from, int remaining) {
        return remaining * from + remaining * (remaining - 1) / 2;
    }

    /** The largest sum that {@code remaining} different numbers can reach when no number may pass 9. */
    static int largestSum(int remaining) {
        return remaining * MAX_K - remaining * (remaining - 1) / 2;
    }

    private static void walk(int k, int n, int from, List<Integer> current, List<List<Integer>> out, int[] state, int depth) {
        state[0]++;
        state[1] = Math.max(state[1], depth);
        int remaining = k - current.size();
        if (remaining == 0) {
            if (n == 0) {
                out.add(new ArrayList<>(current));
            }
            return;
        }
        if (from > MAX_K || smallestSum(from, remaining) > n || largestSum(remaining) < n) {
            return;
        }
        for (int value = from; value <= MAX_K; value++) {
            if (value > n || smallestSum(value, remaining) > n) {
                break;
            }
            if (largestSum(remaining) < n) {
                break;
            }
            current.add(value);
            walk(k, n - value, value + 1, current, out, state, depth + 1);
            current.remove(current.size() - 1);
        }
    }

    private static long count(int k, int n, int from, int used) {
        int remaining = k - used;
        if (remaining == 0) {
            return n == 0 ? 1 : 0;
        }
        if (from > MAX_K || smallestSum(from, remaining) > n || largestSum(remaining) < n) {
            return 0;
        }
        long total = 0;
        for (int value = from; value <= MAX_K; value++) {
            if (value > n || smallestSum(value, remaining) > n) {
                break;
            }
            total += count(k, n - value, value + 1, used + 1);
        }
        return total;
    }

    private static void traceWalk(int k, int n, int from, List<Integer> current, List<String> lines) {
        int remaining = k - current.size();
        if (remaining == 0) {
            lines.add(n == 0 ? "answer " + current : "stop with " + n + " left and no slots");
            return;
        }
        if (from > MAX_K) {
            lines.add("stop past the last number with " + remaining + " slots open");
            return;
        }
        if (smallestSum(from, remaining) > n) {
            lines.add("stop at " + from + " with " + remaining + " slots open and " + n + " left, the smallest sum is " + smallestSum(from, remaining));
            return;
        }
        if (largestSum(remaining) < n) {
            lines.add("stop at " + from + " with " + remaining + " slots open and " + n + " left, the largest sum is " + largestSum(remaining));
            return;
        }
        for (int value = from; value <= MAX_K; value++) {
            if (value > n) {
                lines.add("stop at " + value + " with " + n + " left");
                break;
            }
            if (smallestSum(value, remaining) > n) {
                lines.add("stop at " + value + " with " + remaining + " slots open and " + n + " left, the smallest sum is " + smallestSum(value, remaining));
                break;
            }
            lines.add("take " + value + " with " + (remaining - 1) + " slots left and " + (n - value) + " to reach");
            current.add(value);
            traceWalk(k, n - value, value + 1, current, lines);
            current.remove(current.size() - 1);
        }
    }

    private static void check(int k, int n) {
        if (k < 1 || k > MAX_K) {
            throw new IllegalArgumentException("the number of numbers must be between 1 and " + MAX_K);
        }
        if (n < 1 || n > MAX_N) {
            throw new IllegalArgumentException("the target must be between 1 and " + MAX_N);
        }
    }
}
