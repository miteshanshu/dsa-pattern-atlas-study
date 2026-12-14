[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Eight Values, Six Minima

## The script

The array `1 3 -1 -3 5 3 6 7` is swept with a window of three, and the line is written down after every step. The scanning oracle runs beside it and the two answers are compared at the end.

## Call by call

- Index `0`, value `1`. The line holds `0` and the window is not full.
- Index `1`, value `3`. Nothing is dropped, because `1` is smaller, and the line holds `0 1`.
- Index `2`, value `-1`. Both values are dropped, the line holds `2`, and the answer is `-1`.
- Index `3`, value `-3`. The `-1` is dropped, the line holds `3`, and the answer is `-3`.
- Index `4`, value `5`. The line holds `3 4`, the front is still `3`, and the answer is `-3`.
- Index `5`, value `3`. The line holds `3 4 5`, and the answer is `-3` for the last time.
- Index `6`, value `6`. The front `3` has left the window, so it expires, and the answer is `3`.
- Index `7`, value `7`. The line holds `5 6 7` and the answer is `3` again.

## What the counters say

- Eight offers, one per value.
- Four drops from the back: two for the `-1` and one each for the `-3` and the `3`.
- One expiry, for the index that left the window before the sixth answer.
- Six answers, which is eight values minus a width of three plus one, and a peak of three indexes.

## The second sweep

The array `1 2 3 4 5` with a window of two drops nothing and expires three times, and the answers are `1 2 3 4`.

## The two problems, traced

The scores problem asks for the smallest gap between the highest and lowest of `k` chosen scores.

- With one score the gap is zero, because the highest and the lowest are the same score.
- With the four scores of the second example and `k` of two, the sorted array is `1 4 7 9` and the best neighbouring pair is `7 9`, a gap of two.

The blocks problem asks for the fewest white blocks to recolor so that `k` black blocks appear in a row.

- For `WBBWWBBWBW` with `k` of seven, the best window of seven holds three white blocks.
- For `WBWBBBW` with `k` of two, two black blocks already sit together, so nothing is recolored.


![Diagram: eight values, six minima](../diagrams/sw-min-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Eight values, width three"]
 A --> B["Six minima come out"]
 B --> C["Four drops behind"]
```

</details>
