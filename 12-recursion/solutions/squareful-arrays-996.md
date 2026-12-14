# Solution: Number of Squareful Arrays (996)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 996](../diagrams/generate-permutations-solution-996.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the numbers"] --> B
 B["A call places the next number"] --> C
 C["Skip a copy of the previous number"] --> D
 D["Refuse a sum that is not a square"] --> E
 E["All placed: count one"]
```

</details>

## Problem and contract

[Problem 996](https://leetcode.com/problems/number-of-squareful-arrays/) defines an array as squareful if the sum of every pair of adjacent elements is a perfect square. Given an integer array `nums`, return the number of permutations of `nums` that are squareful. Two permutations are different if some index has a different number. Official examples: `[1,17,8]` gives 2, with `[1,8,17]` and `[17,8,1]`, and `[2,2,2]` gives 1. Official constraints: `1 <= nums.length <= 12` and `0 <= nums[i] <= 10^9`.

## Approach

Sort the numbers and keep a used flag for each. A call is given the last number placed and how many are placed. When all are placed it returns 1. Otherwise it tries each unused number. It skips a copy whose earlier copy is not used, so each distinct permutation is counted once. It refuses a number whose sum with the last one is not a perfect square, which cuts every permutation with that pair side by side. The sum can reach 2 times 10^9, so it is a long, and the square test takes the root of the double and corrects it by one step each way. The call returns the sum of the counts of the calls below. The depth is at most 13.

## Native code

```java
import java.util.Arrays;

/** Standalone solution: sort the numbers, then one call places the next number with a used array. A number is refused when it equals the one before it and that one is not used, and when its sum with the number just placed is not a perfect square. A full path counts one. */
public final class SquarefulArrays {
    public int numSquarefulPerms(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        return count(a, new boolean[a.length], 0, 0, new int[1]);
    }

    /** The calls made for these numbers, counted by running the search. */
    public int calls(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int[] calls = new int[1];
        count(a, new boolean[a.length], 0, 0, calls);
        return calls[0];
    }

    private int count(int[] a, boolean[] used, long last, int placed, int[] calls) {
        calls[0]++;
        if (placed == a.length) return 1;
        int total = 0;
        for (int i = 0; i < a.length; i++) {
            if (used[i]) continue;
            if (i > 0 && a[i] == a[i - 1] && !used[i - 1]) continue;
            if (placed > 0 && !square(last + a[i])) continue;
            used[i] = true;
            total += count(a, used, a[i], placed + 1, calls);
            used[i] = false;
        }
        return total;
    }

    private static boolean square(long s) {
        long r = (long) Math.sqrt((double) s);
        while (r * r > s) r--;
        while ((r + 1) * (r + 1) <= s) r++;
        return r * r == s;
    }
}
```

## Complexity

Time: at most the sum of `n! / (n - k)!` calls without a refusal, which is over a billion for 12 different numbers, and far fewer with the refusal. The measured calls are 13 for twelve copies of 2, 51 for the numbers 1 to 12, and 725 for twelve triangular numbers. A worst case that keeps many pairs squareful may take longer, and I did not search for one. Space O(n).

## What was tested

The official examples above, 500 random lists of up to 8 numbers against a test of every distinct permutation and against a table over masks of positions, in the module tests, twelve copies of 2, twelve triangular numbers against the table, plus 10000 random cases of up to 12 numbers from a separate harness (seed 1050). The table is a different method from the recursion, and the permutation test shares its idea.

## Mistakes to avoid

- Counting index orders and not distinct permutations of values.
- Adding two numbers in an int, which overflows near 2 times 10^9.
- Using a floating point root without checking the neighbors.
- Placing the first number without the skip rule for copies.
