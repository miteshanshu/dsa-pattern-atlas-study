# At Most Difference Ledger

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The array and the budgets

The array is `1 0 1 0 1`. The first run uses budget 2 and the second uses budget 1. Every number below is printed by `AtMostDifferenceDemo` or by `trace`, and the budget 2 numbers are pinned in `AtMostDifferenceWindowTest`.

![Diagram: At Most Difference Ledger](../diagrams/at-most-difference-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Budget 2: no shrink until right 4"] --> B
 B["Right 4: sum hits 3, left moves to 1"] --> C
 C["Budget 2 total 14, budget 1 total 10"] --> D
 D["Exactly 2 is 14 minus 10, so 4"]
```

</details>

[Editable diagram](../diagrams/at-most-difference-ledger.mmd).

## Budget 2, step by step

| right | value | sum before shrink | left after | sum after | added | total |
| --- | --- | --- | --- | --- | --- | --- |
| 0 | 1 | 1 | 0 | 1 | 1 | 1 |
| 1 | 0 | 1 | 0 | 1 | 2 | 3 |
| 2 | 1 | 2 | 0 | 2 | 3 | 6 |
| 3 | 0 | 2 | 0 | 2 | 4 | 10 |
| 4 | 1 | 3 | 1 | 2 | 4 | 14 |

At right 4 the window `[0, 4]` has sum 3, which is above 2. The loop removes index 0, a 1, so the sum is 2 and `left` becomes 1. The window `[1, 4]` is `0 1 0 1`.

## Budget 1, step by step

| right | value | sum before shrink | left after | sum after | added | total |
| --- | --- | --- | --- | --- | --- | --- |
| 0 | 1 | 1 | 0 | 1 | 1 | 1 |
| 1 | 0 | 1 | 0 | 1 | 2 | 3 |
| 2 | 1 | 2 | 1 | 1 | 2 | 5 |
| 3 | 0 | 1 | 1 | 1 | 3 | 8 |
| 4 | 1 | 2 | 3 | 1 | 2 | 10 |

At right 2 the window `[0, 2]` has sum 2, so the loop removes index 0 and `left` becomes 1. At right 4 the window `[1, 4]` has sum 2. The loop removes index 1, a 0, which does not help, and then index 2, a 1, which does. That is the case where one right end needs more than one removal, and `left` ends at 3.

## Subtract to get the exact count

`atMost(2) = 14` and `atMost(1) = 10`, so the subarrays with sum exactly 2 number 4. They are `1 0 1` at indices 0 to 2, `1 0 1 0` at indices 0 to 3, `0 1 0 1` at indices 1 to 4 and `1 0 1` at indices 2 to 4.

## Other targets on the same array

`atMost(0) = 2`, the two single zeros. So exactly 1 gives `10 - 2 = 8`. They are the three single ones, the four subarrays `1 0`, `0 1`, `1 0` and `0 1` of length two, and `0 1 0`. Exactly 0 gives 2. Budget 3 gives 15, which is every subarray, so exactly 3 gives `15 - 14 = 1`, the whole array.

## Check by the bookkeeping identity

At budget 2 the loop removed 1 value and the final `left` is 1. At budget 1 it removed 3 values and the final `left` is 3. At budget 0 it removed 5 values and the final `left` is 5. In each run the two numbers agree.

## What to do with your own array

Pick a short array of zeros and positive numbers, and a target. Fill one table for the target and one for the target minus one. Write the sum before shrinking, move `left` until the sum fits, then write the width. Add the widths in each table and subtract. Then list the subarrays with that sum by hand for a check.
