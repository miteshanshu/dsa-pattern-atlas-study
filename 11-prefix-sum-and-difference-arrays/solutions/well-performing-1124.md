# Solution: Longest Well-Performing Interval (1124)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1124: given an array `hours`, a day is tiring if and only if the number of hours worked is strictly greater than 8. A well-performing interval is an interval of days for which the number of tiring days is strictly larger than the number of non-tiring days. Return the length of the longest well-performing interval. Official limits: `1 <= hours.length <= 10^4` and `0 <= hours[i] <= 16`. Examples: `[9,9,6,0,6,6,9]` answers 3 and `[6,6,6]` answers 0.

![Diagram: Solution: Longest Well-Performing Interval (1124)](../diagrams/subarray-longest-solution-1124.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each day is +1 or -1"] --> B
 B["Earliest index of each prefix"] --> C
 C["Positive prefix: whole prefix wins"] --> D
 D["Else look up prefix minus 1"]
```

</details>

[Editable diagram](../diagrams/subarray-longest-solution-1124.mmd).

## Approach

Turn each day into +1 when it is tiring and -1 otherwise. An interval is well-performing exactly when its sum is at least 1, which is when the earlier prefix is at most the current prefix minus 1. Keep the earliest index of each prefix value. While the current prefix is positive, the whole prefix from the start is well-performing and the answer is the position itself. Otherwise look up the earliest index of the prefix one below: because consecutive prefixes differ by exactly one, the first time the walk reaches any lower value it passes through this one, so that single lookup gives the earliest usable boundary. The prefix stays between -n and n, so an offset array replaces the map.

## Native code

```java
import java.util.Arrays;

/** Standalone solution: a +1/-1 walk with the earliest index of each prefix value, kept in an offset array. */
public final class WellPerformingIntervals {
    public int longestWPI(int[] hours) {
        int n = hours.length, off = n + 1;
        int[] first = new int[2 * n + 3];
        Arrays.fill(first, -1);
        first[off] = 0;
        int prefix = 0, best = 0;
        for (int i = 1; i <= n; i++) {
            prefix += hours[i - 1] > 8 ? 1 : -1;
            if (prefix > 0) {
                best = i;
            } else if (first[prefix - 1 + off] >= 0) {
                best = Math.max(best, i - first[prefix - 1 + off]);
            }
            if (first[prefix + off] < 0) first[prefix + off] = i;
        }
        return best;
    }
}
```

## Complexity

Time O(n). Space O(n) for the offset array. All values are `int`, since the prefix is at most n in either direction.

## What was tested

The native class returns 3 and 0 on the two official examples. In `LongestSubarrayPracticeTest` it matches the main class and a loop over every interval on 3000 random arrays of length 1 to 13 with hours from 0 to 16, 10000 nines give 10000, and 10000 sixes give 0. A separate harness compares the native class with its own interval loop on 30000 random cases (seed 1027) and printed `ok 30000 seed 1027`. The saved official data has no Java method template, so the method names are my own choice and the classes were not run against an online judge.

## Mistakes to avoid

Looking up the current prefix instead of the prefix one below, which allows intervals whose balance is 0, although "strictly larger" forbids them. Treating more than 8 hours as 8 or more. Overwriting the earliest index of a prefix when it repeats. Forgetting the branch where the whole prefix is well-performing.

## A dry run on 9 9 6 0 6 6 9

Official example 1 answers 3. The walk is `1 2 1 0 -1 -2 -1`.

- Days 1 to 3: the prefix is 1, 2, 1, all positive, so the whole prefix is well-performing and the best reaches 3. That is the interval `9 9 6`.
- Day 4: the prefix is 0, and the earliest index of prefix -1 is not known yet.
- Days 5 and 6: the prefix is -1 and -2, and the needed earlier prefixes -2 and -3 are not known yet.
- Day 7: the prefix is -1, and the earliest prefix -2 is at index 6, which gives the interval of length 1, just the day 9.

The best stays 3. On `6 6 6` the prefix only falls, no lookup succeeds, and the answer is 0.

## Why prefix minus one is enough

The walk moves by exactly one at each step, so the first time it reaches a value it has passed through every value between. The earliest index with prefix at most `pre - 1` is therefore the earliest index with prefix exactly `pre - 1`: any lower value was reached later, never earlier. One lookup in the earliest-index array answers the whole range below.
