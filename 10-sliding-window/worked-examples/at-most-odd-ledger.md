# At Most K Odd Ledger

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The array and the budget

The array is `1 1 2 1 1` and the budget is `k = 2`. Every number below is printed by `AtMostOddWindowDemo`, and the same numbers are pinned in `AtMostOddWindowTest`.

![Diagram: At Most K Odd Ledger](../diagrams/at-most-odd-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["right 0 to 2: no shrink, add 1, 2, 3"] --> B
 B["right 3: odds hit 3, left moves to 1"] --> C
 C["right 4: odds hit 3, left moves to 2"] --> D
 D["Total 12, two shrinks"]
```

</details>

[Editable diagram](../diagrams/at-most-odd-ledger.mmd).

## Step by step

| right | value | odds before shrink | left after | odds after | added | total |
| --- | --- | --- | --- | --- | --- | --- |
| 0 | 1 | 1 | 0 | 1 | 1 | 1 |
| 1 | 1 | 2 | 0 | 2 | 2 | 3 |
| 2 | 2 | 2 | 0 | 2 | 3 | 6 |
| 3 | 1 | 3 | 1 | 2 | 3 | 9 |
| 4 | 1 | 3 | 2 | 2 | 3 | 12 |

At right 3 the window `[0, 3]` has three odd values, so the loop removes index 0, which is odd. The count drops to 2 and `left` becomes 1. At right 4 the window `[1, 4]` has three odd values again, so the loop removes index 1 and `left` becomes 2. The window `[2, 4]` is `2 1 1`.

## Which subarrays each step counts

- Right 0: `[1]`.
- Right 1: `[1]` and `[1 1]`.
- Right 2: `[2]`, `[1 2]` and `[1 1 2]`.
- Right 3: `[1]`, `[2 1]` and `[1 2 1]`. The start at index 0 would give `[1 1 2 1]` with three odd values, so it is not counted.
- Right 4: `[1]`, `[1 1]` and `[2 1 1]`. The start at index 1 would give `[1 2 1 1]`, also with three odd values.

That is 12 subarrays, and the three missing ones are the ones the first lines of the note named.

## The same array with k = 1

The steps add 1, 1, 2, 2, 1 and the total is 7. The left edge is 0, 1, 1, 2, 4, so the loop removes 4 times. At right 4 the window `[2, 4]` is `2 1 1` with two odd values, so the loop removes index 2, which is even and does not help, and then index 3, which is odd and does. That is the case where one right end needs more than one removal.

## Exactly two from the two totals

`atMost(2) = 12` and `atMost(1) = 7`, so exactly two odd values gives 5. The five subarrays are `[1 1]` at indices 0 to 1, `[1 1 2]`, `[1 2 1]`, `[1 1]` at indices 3 to 4 and `[2 1 1]`.

## Check by the bookkeeping identity

The loop removed 2 times at `k = 2`, and the final `left` is 2. At `k = 1` it removed 4 times and the final `left` is 4. The two numbers agree in both runs.

## What to do with your own array

Pick a short array and a budget. Fill one row per right end. Write the odd count before shrinking, move `left` until the count fits, then write the width. Add the widths. Then count the valid subarrays by hand for a check.
