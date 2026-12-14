# Solution: Minimum Penalty for a Shop (2483)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 2483: given a 0-indexed string `customers` of the characters N and Y, where Y means customers come at that hour and N means none come. If the shop closes at hour `j`, with `0 <= j <= n`, the penalty grows by 1 for every hour the shop is open and no customers come, and by 1 for every hour the shop is closed and customers come. Return the earliest hour at which the shop must be closed to incur the minimum penalty. A shop that closes at hour `j` is closed at hour `j`. Official limits: `1 <= customers.length <= 10^5` and `customers` consists of Y and N only.

![Diagram: Solution: Minimum Penalty for a Shop (2483)](../diagrams/suffix-sum-solution-2483.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Suffix counts of busy hours"] --> B
 B["Walk the closing hour from 0 to n"] --> C
 C["Penalty: quiet before plus busy from"] --> D
 D["Keep the first smallest penalty"]
```

</details>

[Editable diagram](../diagrams/suffix-sum-solution-2483.mmd).

## Approach

Closing at hour `j` costs the quiet hours before `j` plus the busy hours from `j` on. The busy hours from `j` on are a suffix count, so the class builds the suffix counts of the flag "customers come" once. Then it walks `j` from 0 to `n`, keeps a running count of quiet hours before `j`, and keeps the first hour whose penalty is strictly smaller than every earlier one. Because a tie does not replace the answer, the earliest hour wins.

## Native code

```java
/** Standalone solution: the penalty of closing at hour j is the quiet hours before j plus the busy hours from j on. */
public final class ShopClosing {
    public int bestClosingTime(String customers) {
        int n = customers.length();
        int[] busyFrom = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) busyFrom[i] = busyFrom[i + 1] + (customers.charAt(i) == 'Y' ? 1 : 0);
        int quietBefore = 0, bestPenalty = Integer.MAX_VALUE, bestHour = 0;
        for (int hour = 0; hour <= n; hour++) {
            int penalty = quietBefore + busyFrom[hour];
            if (penalty < bestPenalty) {
                bestPenalty = penalty;
                bestHour = hour;
            }
            if (hour < n && customers.charAt(hour) == 'N') quietBefore++;
        }
        return bestHour;
    }
}
```

## Complexity

Time O(n) for the counts and O(n) for the walk. Space O(n) for the counts. The penalty is at most 100000, so `int` is enough.

## What was tested

The native class returns 2 on the first official example. The main class returns 2, 0 and 4 on the three official examples. In `SuffixSumPracticeTest` the main class and the standalone class both match the loop oracle on 3000 random strings of length 1 to 14, and the one-hour string `N` closes at hour 0. A separate harness compares the native class with its own direct loop on 30000 random cases (seed 1023) and printed `ok 30000 seed 1023`. The saved official data has no Java method template, so the method name is my own choice and the class was not run against an online judge.

## Mistakes to avoid

Walking `j` only to `n - 1`, which misses the hour `n` where the shop never closes. Replacing the answer on a tie, which returns the latest hour. Counting a busy hour before `j` as a penalty. Counting a quiet hour from `j` on as a penalty. Recomputing both counts for every hour, which makes the walk O(n squared).

## A dry run on YYNY

Official example 1 answers 2. The suffix counts of busy hours are 3, 2, 1, 1 and 0. The quiet hours before each closing hour are 0, 0, 0, 1 and 1.

- Close at 0: 0 + 3 = 3. This is the first penalty, so the best is hour 0 with 3.
- Close at 1: 0 + 2 = 2. This is smaller, so the best is hour 1.
- Close at 2: 0 + 1 = 1. Smaller again, so the best is hour 2.
- Close at 3: 1 + 1 = 2. Not smaller.
- Close at 4: 1 + 0 = 1. Equal to the best, not smaller, so hour 2 stays.

The answer is 2. On `NNNNN` hour 0 has penalty 0 and nothing is smaller. On `YYYY` the penalties are 4, 3, 2, 1 and 0, so the answer is 4.

## Why the first smallest wins

The walk visits the hours in increasing order. The test `penalty < bestPenalty` is strict, so a later hour with the same penalty never replaces the answer. The first hour that reaches the smallest value stays, and that is the earliest hour with that value.
