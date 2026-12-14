package atlas.greedy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Takes the best candidate the current budget can reach, one round at a time.
 *
 * <p>A round may take any one remaining task whose cost the budget already covers, and taking a task adds its gain
 * to the budget, so the set of candidates only grows. Taking the largest gain among the affordable tasks is the
 * greedy choice: a larger gain leaves at least as much budget as any smaller one, every task stays available, and
 * so no later round can be worse off. The heap holds the affordable gains while the tasks are sorted by cost, which
 * makes each round a pop; the scan reading looks through the affordable tasks each round and picks the same one.</p>
 *
 * <p>Trying every affordable sequence of rounds is the check on the answer.</p>
 */
public final class BestCandidate {

    private BestCandidate() {
    }

    /** The largest budget reachable in the given number of rounds, taking the best affordable task each round. */
    public static long maxBudget(int rounds, long start, int[] need, int[] gain) {
        int n = need.length;
        Integer[] byCost = new Integer[n];
        for (int i = 0; i < n; i++) {
            byCost[i] = i;
        }
        Arrays.sort(byCost, (one, other) -> Integer.compare(need[one], need[other]));
        PriorityQueue<Integer> affordable = new PriorityQueue<>(Comparator.reverseOrder());
        int next = 0;
        long budget = start;
        for (int round = 0; round < rounds; round++) {
            while (next < n && need[byCost[next]] <= budget) {
                affordable.add(gain[byCost[next]]);
                next++;
            }
            if (affordable.isEmpty()) {
                break;
            }
            budget += affordable.poll();
        }
        return budget;
    }

    /** The same budget, picking the best affordable task by scanning the affordable set instead of a heap. */
    public static long maxBudgetByScan(int rounds, long start, int[] need, int[] gain) {
        int n = need.length;
        boolean[] taken = new boolean[n];
        long budget = start;
        for (int round = 0; round < rounds; round++) {
            int best = -1;
            for (int i = 0; i < n; i++) {
                if (taken[i] || need[i] > budget) {
                    continue;
                }
                if (best < 0 || gain[i] > gain[best] || (gain[i] == gain[best] && i < best)) {
                    best = i;
                }
            }
            if (best < 0) {
                break;
            }
            taken[best] = true;
            budget += gain[best];
        }
        return budget;
    }

    /** The largest budget reachable, by trying every affordable sequence of rounds. */
    public static long brute(int rounds, long start, int[] need, int[] gain) {
        return best(rounds, 0, start, need, gain, new boolean[need.length]);
    }

    private static long best(int rounds, int round, long budget, int[] need, int[] gain, boolean[] taken) {
        long out = budget;
        if (round == rounds) {
            return out;
        }
        for (int i = 0; i < need.length; i++) {
            if (taken[i] || need[i] > budget) {
                continue;
            }
            taken[i] = true;
            out = Math.max(out, best(rounds, round + 1, budget + gain[i], need, gain, taken));
            taken[i] = false;
        }
        return out;
    }
}
