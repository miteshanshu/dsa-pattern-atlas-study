# Solution: Find Two Non-overlapping Sub-arrays Each With Target Sum (1477)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1477: given an array of integers `arr` and an integer `target`, find two non-overlapping sub-arrays of `arr` each with a sum equal to target; there can be multiple answers, so find one where the sum of the lengths of the two sub-arrays is minimum. Return the minimum sum of the lengths of the two required sub-arrays, or -1 if you cannot find such two sub-arrays. Official limits: `1 <= arr.length <= 10^5`, `1 <= arr[i] <= 1000` and `1 <= target <= 10^8`. Examples: `[3,2,2,4,3]` with target 3 answers 2, `[7,3,4,7]` with target 7 answers 2 and `[4,3,2,6,2,3,4]` with target 6 answers -1.

![Diagram: Solution: Find Two Non-overlapping Sub-arrays Each With Target Sum (1477)](../diagrams/subarray-sum-solution-1477.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Map each prefix to its latest index"] --> B
 B["Shortest match ends here"] --> C
 C["Best match inside each prefix length"] --> D
 D["Pair each end with the best before it"]
```

</details>

[Editable diagram](../diagrams/subarray-sum-solution-1477.mmd).

## Approach

Two non-overlapping matches are wanted with the smallest total length. Keep a map from each prefix value to its latest boundary, so the shortest matching subarray that ends at position `i` starts at the latest boundary with prefix `pre[i] - target`. Keep an array `best` where `best[i]` is the shortest matching subarray anywhere in the first `i` values. At each end `i` with a match from boundary `j`, pair its length with `best[j]`, which is the best match that lies fully before it, and keep the smallest such sum.

## Native code

```java
import java.util.HashMap;
import java.util.Map;

/** Standalone solution: the latest index of each prefix, and the shortest target window found within each prefix length. */
public final class TwoTargetWindows {
    public int minSumOfLengths(int[] arr, int target) {
        int n = arr.length, none = Integer.MAX_VALUE;
        int[] best = new int[n + 1];
        best[0] = none;
        Map<Long, Integer> last = new HashMap<>();
        last.put(0L, 0);
        long prefix = 0;
        int answer = none;
        for (int i = 1; i <= n; i++) {
            prefix += arr[i - 1];
            best[i] = best[i - 1];
            Integer j = last.get(prefix - target);
            if (j != null) {
                int length = i - j;
                best[i] = Math.min(best[i], length);
                if (best[j] != none) answer = Math.min(answer, best[j] + length);
            }
            last.put(prefix, i);
        }
        return answer == none ? -1 : answer;
    }
}
```

## Complexity

Time O(n) expected. Space O(n) for the map and the `best` array. The prefix is a `long`, and lengths are `int` since the array has at most 100000 values.

## What was tested

The native class returns 2, 2 and -1 on the three official examples. In `SubarraySumPracticeTest` it matches the main class and a check that tries every pair of windows, on 3000 random arrays of length 1 to 10 with values from 1 to 5 and targets from 1 to 8, and 100000 ones with target 50000 give 100000 and with target 1 give 2. A separate harness compares the native class with its own pair check on 30000 random cases (seed 1026) and printed `ok 30000 seed 1026`. The saved official data has no Java method template, so the method names are my own choice and the classes were not run against an online judge.

## Mistakes to avoid

Keeping the earliest boundary of each prefix, which gives the longest matching subarray that ends at a position, not the shortest. Pairing with `best[i]` instead of `best[j]`, which lets the two subarrays overlap. Forgetting that each subarray must be non-empty. Returning 0 when there are no two subarrays, instead of -1.

## A dry run on 7 3 4 7 with target 7

Official example 2 answers 2. The map starts with prefix 0 at boundary 0, and `best` starts with "none".

- Position 1, value 7: prefix 7, boundary for 0 is 0, so a match of length 1 ends here. `best` is `none, 1`. No pair yet.
- Position 2, value 3: prefix 10, no boundary for 3. `best` is `none, 1, 1`.
- Position 3, value 4: prefix 14, boundary for 7 is 1, so `3 4` has length 2. `best` stays 1 at position 3. Pairing: `best[1] + 2 = 1 + 2 = 3`.
- Position 4, value 7: prefix 21, boundary for 14 is 3, so `7` has length 1. `best[3]` is 1, so the pair is `1 + 1 = 2`.

The answer is 2: the first `7` and the last `7`.

## Why the latest boundary and the best array are enough

Among the matches that end at one position, the shortest starts at the latest boundary with the needed prefix, and a later boundary also leaves a `best` value that is no smaller, so the latest boundary is the best choice for both halves of the pair. Every valid pair has one subarray that ends last, and when the walk reaches that end it pairs the subarray with the best match that lies fully before its start. So the smallest total is seen.
