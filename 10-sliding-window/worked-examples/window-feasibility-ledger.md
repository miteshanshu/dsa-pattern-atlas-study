# Window Feasibility Ledger

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The array and the budget

The costs are `2 1 3 1 1 2 4` and the budget is 5. Every row below was printed from a run of `WindowFeasibility.trace`, and the totals are pinned in `WindowFeasibilityTest`. A window of length `L` that starts at `s` is written as `s..s+L-1`.

![Diagram: Window Feasibility Ledger](../diagrams/window-feasibility-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Range 0 to 7, guess 4"] --> B
 B["No window of 4 fits: range 0 to 3"] --> C
 C["Guess 2: yes, range 2 to 3"] --> D
 D["Guess 3: yes, answer 3"]
```

</details>

[Editable diagram](../diagrams/window-feasibility-ledger.mmd).

## Prefix sums

`pre = 0 2 3 6 7 8 10 14`. The cost of the window that starts at `s` with length `L` is `pre[s + L] - pre[s]`.

## Question by question

| question | lo | hi | length asked | window costs | fits | next range |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | 0 | 7 | 4 | 7, 6, 7, 8 | no | 0 to 3 |
| 2 | 0 | 3 | 2 | 3, 4, 4, 2, 3, 6 | yes | 2 to 3 |
| 3 | 2 | 3 | 3 | 6, 5, 5, 4, 7 | yes | 3 to 3 |

## What each question does

**Question 1.** The range is 0 to 7, so the first guess is `0 + (7 - 0 + 1) / 2 = 4`. The four windows of length 4 are `0..3`, `1..4`, `2..5` and `3..6`. Their costs are 7, 6, 7 and 8. All are above 5, so no window of length 4 fits, and no longer window can fit either. The upper limit drops to 3.

**Question 2.** The range is 0 to 3, so the guess is `0 + (3 - 0 + 1) / 2 = 2`. The windows of length 2 cost 3, 4, 4, 2, 3 and 6. The first one is already at most 5, so the answer is yes, and the lower limit rises to 2. A scan can stop at the first window that fits.

**Question 3.** The range is 2 to 3, so the guess is `2 + (3 - 2 + 1) / 2 = 3`. The windows of length 3 cost 6, 5, 5, 4 and 7. The second one, `1..3`, costs 5, so the answer is yes. The lower limit rises to 3, which equals the upper limit, and the search stops.

## Totals

The answer is 3 and three questions were asked: `4, 2, 3`. The two-edge pass returns 3 as well, and so does the oracle. For `n = 7` the search can ask at most `floor(log2(7)) + 1 = 3` questions, and it asked 3.

## Why the first answer matters

The first answer cuts the range from 0 to 7 down to 0 to 3 at the cost of one scan. That is the point of the search. Asking about every length from 1 to 7 would have cost seven scans.

## What to do with your own array

Pick a short array of costs and a budget. Write the prefix sums. Start with the range 0 to `n`, ask about the upper middle, and write the costs of every window of that length. Move `lo` up on yes and `hi` down by one on no. Stop when they meet, and check the result with a plain loop over all windows.
