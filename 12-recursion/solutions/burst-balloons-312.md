# Solution: Burst Balloons (312)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 312](../diagrams/repeated-states-solution-312.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["State: an open interval (l, r)"] --> B
 B["Nothing inside: return 0"] --> C
 C["Table has it: return it"] --> D
 D["Try each k as the last to burst"] --> E
 E["Store the best, ask (0, n + 1)"]
```

</details>

## Problem and contract

[Problem 312](https://leetcode.com/problems/burst-balloons/) gives balloons with numbers on them. Bursting balloon i gives nums[i - 1] times nums[i] times nums[i + 1] coins, where a missing neighbour counts as 1. The task is the most coins from bursting all of them. Official examples: 3 1 5 8 gives 167 and 1 5 gives 10. Official constraints: 1 to 300 balloons and values from 0 to 100.

## Approach

Put a 1 at each end of the array. A call is given two positions l and r and returns the most coins from bursting every balloon strictly between them, when l and r are still there. With nothing between them it returns 0. Otherwise it tries each balloon k between them as the last one to burst. At that moment its neighbours are l and r, so it gives the value at l times the value at k times the value at r, and the balloons on the two sides are independent: the best of the interval (l, k) and the best of the interval (k, r). The call returns the best over k, and the answers are stored. By induction on the width of the interval, a call returns the best over all orders, since every order has a last balloon. The first call is (0, n + 1). The depth is at most about 300.

## Native code

```java
/** Standalone solution: the state is an open interval (l, r) of the padded array, and a call returns the most coins from bursting every balloon strictly between l and r. It tries each balloon k as the last one to burst, when its neighbours are the walls l and r, and each interval is solved once. */
public final class BurstBalloons {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] a = new int[n + 2];
        a[0] = 1;
        a[n + 1] = 1;
        System.arraycopy(nums, 0, a, 1, n);
        int[][] memo = new int[n + 2][n + 2];
        for (int[] row : memo) java.util.Arrays.fill(row, -1);
        return best(a, 0, n + 1, memo);
    }

    private int best(int[] a, int l, int r, int[][] memo) {
        if (r - l < 2) return 0;
        if (memo[l][r] >= 0) return memo[l][r];
        int top = 0;
        for (int k = l + 1; k < r; k++) {
            top = Math.max(top, a[l] * a[k] * a[r] + best(a, l, k, memo) + best(a, k, r, memo));
        }
        return memo[l][r] = top;
    }
}
```

## Complexity

Time O(n cubed) for `n` balloons, which is 4545100 steps at 300. Space O(n squared) for the table and O(n) for the calls.

## What was tested

The official examples above, one balloon of 7, three zeros, 300 ones that give 300, 800 random arrays of 1 to 7 balloons against every order of bursting, and two arrays of 300 balloons against a bottom-up table that shares the idea, in the module tests, plus 6000 random arrays of 1 to 7 balloons from a separate harness (seed 1056) against every order. No online verdict is claimed.

## Mistakes to avoid

- Choosing the first balloon to burst, which makes the two sides depend on each other.
- Forgetting the 1 at each end.
- Using the neighbours of the original array and not the walls l and r.
- Starting an interval at 0 and 0 and so asking for a state that does not exist.
- Using 0 as the empty mark, since the answer 0 is real for zeros.
