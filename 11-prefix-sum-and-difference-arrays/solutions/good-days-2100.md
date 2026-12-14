# Solution: Find Good Days to Rob the Bank (2100)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 2100](../diagrams/splitpoint-solution-2100.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count non-increasing run ending here"] --> B
 B["Count non-decreasing run starting here"] --> C
 C["Both counts at least time"] --> D
 D["Collect the good days"]
```

</details>

## Problem and contract

[Problem 2100](https://leetcode.com/problems/find-good-days-to-rob-the-bank/) gives `security[i]`, the guards on day `i`, and `time`. Day `i` is good when there are at least `time` days before and after it, the `time` days before are non-increasing, and the `time` days after are non-decreasing. It returns the good days in any order. Official examples: `[5, 3, 3, 3, 5, 6, 2]` with `time = 2` gives `[2, 3]`, `[1, 1, 1, 1, 1]` with `time = 0` gives `[0, 1, 2, 3, 4]`, and `[1, 2, 3, 4, 5, 6]` with `time = 2` gives `[]`. Official constraints: `1 <= security.length <= 10^5` and `0 <= security[i], time <= 10^5`.

## Approach

One pass from the left counts, for each day, the unbroken steps `security[j - 1] >= security[j]` that end there. One pass from the right counts the unbroken steps `security[j] <= security[j + 1]` that start there. A day is good when both counts are at least `time`. A count can never exceed the number of days on its side, so the bounds are handled without a separate test, and `time = 0` makes every day good. The days are collected in increasing order.

## Native code

```java
import java.util.ArrayList;
import java.util.List;

/** Standalone solution: a day is good when the run of non-increasing steps ending there and the run of non-decreasing steps starting there are both at least time. */
public final class GoodDaysToRob {
    public List<Integer> goodDaysToRobBank(int[] security, int time) {
        int n = security.length;
        int[] before = new int[n];
        for (int i = 1; i < n; i++) before[i] = security[i - 1] >= security[i] ? before[i - 1] + 1 : 0;
        int[] after = new int[n];
        for (int i = n - 2; i >= 0; i--) after[i] = security[i] <= security[i + 1] ? after[i + 1] + 1 : 0;
        List<Integer> days = new ArrayList<>();
        for (int i = 0; i < n; i++) if (before[i] >= time && after[i] >= time) days.add(i);
        return days;
    }
}
```

## Complexity

O(n) time and O(n) space for the two count arrays.

## What was tested

The official examples above, a full-limit input of 100000 days, and 3000 random arrays of one to twelve days with values below four and a random time up to four against a direct check of each day, in the module tests, plus 30000 random cases from a separate harness.

## Mistakes to avoid

- Counting equal neighbours as a break: both runs allow equal values, so the tests are `>=` and `<=`.
- Resetting the count to one instead of zero: a break leaves no steps.
- Adding a separate bounds test: the counts already stop at the ends.
