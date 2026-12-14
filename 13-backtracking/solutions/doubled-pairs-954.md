# 954 Array Of Doubled Pairs

[Backtracking](../README.md) | [Repository root](../README.md)

## The problem

Given an array of even length with values from -100000 to 100000, decide whether it can be split into pairs where one value is twice the other.

Example 1: 3, 1, 3 and 6 give false.
Example 2: 2, 1, 2 and 6 give false.
Example 3: 4, -2, 2 and -4 give true.

![Diagram: 954 Array Of Doubled Pairs](../diagrams/subsets-with-duplicates-solution-954.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count every value"] --> B
 B["Visit from the smallest size"] --> C
 C["Each value needs its double"] --> D
 D["Consume as many copies"] --> E
 E["A zero needs an even count"] --> F
 F["A missing double fails"]
```

</details>

## Hints

<details>
<summary>Hint 1</summary>

Every value must be used exactly once, so the count of each value is the thing to track.

</details>

<details>
<summary>Hint 2</summary>

In a pair, the smaller absolute value is the one that is doubled: if y is twice x then the size of y is twice the size of x.

</details>

<details>
<summary>Hint 3</summary>

So visit the values from the smallest absolute value upward, and let each value consume copies of its double.

</details>

<details>
<summary>Hint 4</summary>

A value that appears k times needs k copies of its double to be left when it is visited.

</details>

<details>
<summary>Hint 5</summary>

Zero is its own double, so the copies of zero must pair among themselves, which needs an even count.

</details>

<details>
<summary>Hint 6</summary>

Negative values work the same way, because the double of a negative value has twice its size.

</details>

<details>
<summary>Hint 7</summary>

If the double of a value is missing, or has too few copies left, the answer is false.

</details>

<details>
<summary>Hint 8</summary>

Sort the values by absolute value once, and then a single pass is enough.

</details>

<details>
<summary>Hint 9</summary>

The counts need a map or an array, and the number of values is up to 30000.

</details>

## The solution

```java
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** Exact judge adapter: count the values, visit them from the smallest absolute value, and let each value consume as many copies of its double as it has. */
class Solution {
    public boolean canReorderDoubled(int[] arr) {
        Map<Integer, Integer> times = new TreeMap<>();
        for (int value : arr) times.merge(value, 1, Integer::sum);
        List<Integer> values = new ArrayList<>(times.keySet());
        values.sort(Comparator.comparingInt(Math::abs));
        for (int value : values) {
            int have = times.get(value);
            if (have == 0) continue;
            if (value == 0) {
                if (have % 2 != 0) return false;
                times.put(0, 0);
                continue;
            }
            Integer partner = times.get(2 * value);
            if (partner == null || partner < have) return false;
            times.put(2 * value, partner - have);
            times.put(value, 0);
        }
        return true;
    }
}
```

## Why it is correct

In every pair one value is twice the other, so the larger absolute value is the double of the smaller. Visiting the values from the smallest absolute value upward means that, when a value is visited, its double has not been consumed by anything else except copies of the value itself. Consuming as many copies of the double as the value has is therefore forced: no other partner can take them, because any partner of the double would have twice its size. A value with too few copies of its double left can never be paired, and the answer is false. Zero pairs only with zero, so its count must be even.

## Cost

Sorting the distinct values costs O(d log d) for d distinct values, and the pass is O(d), so the time is O(n log n) with n the length of the array. The space is the counts, which is O(d).

## The honest edges

This is a matching problem, not a subset enumeration. The technique of the row appears as the sorting by size and the counts of the copies, and the page says so plainly. The test checks it against a search over every matching on small arrays, and the full size of 30000 is not checked against an oracle.
