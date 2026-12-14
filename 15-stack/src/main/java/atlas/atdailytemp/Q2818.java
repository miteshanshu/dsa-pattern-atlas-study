package atlas.atdailytemp;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * 2818. Apply Operations to Maximize Score.
 *
 * <p>Every subarray picks the element with the highest prime score, so an element can be chosen exactly as many times
 * as there are subarrays in which it is that element: the next element with a strictly higher prime score bounds it on
 * the left and the next one with a higher or equal prime score bounds it on the right, so the count is the two
 * distances multiplied. The largest values are then taken first, each as many times as it is reachable, up to k.
 */
public final class Q2818 {
    public static final long MOD = 1_000_000_007L;

    private Q2818() {
    }

    public static int[] primeScores(int[] nums) {
        int[] scores = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int value = nums[i];
            int distinct = 0;
            for (int factor = 2; (long) factor * factor <= value; factor++) {
                if (value % factor == 0) {
                    distinct++;
                    while (value % factor == 0) {
                        value /= factor;
                    }
                }
            }
            if (value > 1) {
                distinct++;
            }
            scores[i] = distinct;
        }
        return scores;
    }

    public static int maxScore(int[] nums, int k) {
        int n = nums.length;
        int[] scores = primeScores(nums);
        int[] left = new int[n];
        int[] right = new int[n];
        Deque<Integer> bound = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!bound.isEmpty() && scores[bound.peek()] < scores[i]) {
                bound.pop();
            }
            left[i] = bound.isEmpty() ? -1 : bound.peek();
            bound.push(i);
        }
        bound.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!bound.isEmpty() && scores[bound.peek()] <= scores[i]) {
                bound.pop();
            }
            right[i] = bound.isEmpty() ? n : bound.peek();
            bound.push(i);
        }
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> nums[a] != nums[b] ? Integer.compare(nums[b], nums[a]) : Integer.compare(a, b));
        long answer = 1;
        int remaining = k;
        for (int index : order) {
            if (remaining <= 0) {
                break;
            }
            long reachable = (long) (index - left[index]) * (right[index] - index);
            long uses = Math.min(reachable, remaining);
            answer = answer * power(nums[index], uses) % MOD;
            remaining -= (int) uses;
        }
        return (int) answer;
    }

    public static long power(long base, long exponent) {
        long result = 1;
        long value = base % MOD;
        while (exponent > 0) {
            if ((exponent & 1L) == 1L) {
                result = result * value % MOD;
            }
            value = value * value % MOD;
            exponent >>= 1;
        }
        return result;
    }
}
