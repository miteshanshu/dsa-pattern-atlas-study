# Solution: Plates Between Candles (2055)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 2055](../diagrams/prefix-count-solution-2055.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Plate prefix over the string"] --> B
 B["Nearest candle on each side"] --> C
 C["Move the query ends inward"] --> D
 D["Plates between the two candles"]
```

</details>

## Problem and contract

[Problem 2055](https://leetcode.com/problems/plates-between-candles/) gives a string of `*` plates and `|` candles and queries `[left, right]`, and asks for each query how many plates have a candle at their left and another at their right inside the substring. Official examples: `s = "**|**|***|"` with `[[2, 5], [5, 9]]` gives `[2, 3]`, and `s = "***|**|*****|**||**|*"` with `[[1, 17], [4, 5], [14, 17], [5, 11], [15, 16]]` gives `[9, 0, 0, 0, 0]`. Official constraints: `3 <= s.length <= 10^5`, `s` consists of `*` and `|`, `1 <= queries.length <= 10^5`, `queries[i].length == 2`, `0 <= left <= right < s.length`.

## Approach

One pass builds the plate prefix and the nearest candle at or before each position. A second pass from the right builds the nearest candle at or after each position. A query moves its left end to the first candle at or after it and its right end to the last candle at or before it. If both exist and the moved start is before the moved end, the answer is the plate prefix difference between them, and otherwise zero.

## Native code

```java
/** Standalone solution: plates counted by one prefix array, range ends moved inward to the nearest candles. */
public final class PlatesBetweenCandles {
    public int[] platesBetweenCandles(String s, int[][] queries) {
        int n = s.length();
        int[] plates = new int[n + 1];
        int[] leftCandle = new int[n];
        int[] rightCandle = new int[n];
        int last = -1;
        for (int i = 0; i < n; i++) {
            plates[i + 1] = plates[i] + (s.charAt(i) == '*' ? 1 : 0);
            if (s.charAt(i) == '|') last = i;
            leftCandle[i] = last;
        }
        last = -1;
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == '|') last = i;
            rightCandle[i] = last;
        }
        int[] answer = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int from = rightCandle[queries[q][0]];
            int to = leftCandle[queries[q][1]];
            if (from != -1 && to != -1 && from < to) answer[q] = plates[to + 1] - plates[from];
        }
        return answer;
    }
}
```

## Complexity

O(n + q) time for a string of n characters and q queries, and O(n) space for the three arrays.

## What was tested

The official examples above, a full-limit input of `10^5` characters and `10^5` random queries, and 1000 random strings of up to twenty characters with eight queries each against a direct check that tests every plate for a candle on each side, in the module tests, plus 30000 random cases from a separate harness.

## Mistakes to avoid

- Subtracting from the original query ends instead of the moved ends: plates outside the first and last candle would count.
- Skipping the `from < to` test: a query with candles in the wrong order would give a negative count.
- Using `plates[to]` instead of `plates[to + 1]`: the prefix has one leading cell, and the last candle's own index belongs to the range.
