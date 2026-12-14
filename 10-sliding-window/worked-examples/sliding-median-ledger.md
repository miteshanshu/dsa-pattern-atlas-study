# Sliding Median Ledger

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The array and the window

The array is `1 3 -1 -3 5 3 6 7` and the window size is `k = 3`. Every state below was printed from the live fields of `TwoHeapsLazyMedian` after each step, and the totals are pinned in `SlidingMedianTest`. Each heap is listed from its top outward, without the inner order of the rest.

![Diagram: Sliding Median Ledger](../diagrams/sliding-median-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Fill: 1, 3, -1 gives median 1"] --> B
 B["Slide twice: medians -1 and -1"] --> C
 C["Slide again: a stale entry appears"] --> D
 D["Medians 3, 5, 6, four discards in all"]
```

</details>

[Editable diagram](../diagrams/sliding-median-ledger.mmd).

## Step by step

Lower is the max-heap `lo`, upper is the min-heap `hi`. The window columns show the live values after the step.

| step | add | remove | lower | upper | owed | median |
| --- | --- | --- | --- | --- | --- | --- |
| 0 | 1 | none | 1 | empty | none | none yet |
| 1 | 3 | none | 1 | 3 | none | none yet |
| 2 | -1 | none | 1, -1 | 3 | none | 1 |
| 3 | -3 | 1 | -1, -3 | 3 | none | -1 |
| 4 | 5 | 3 | -1, -3 | 5 | none | -1 |
| 5 | 3 | -1 | 3, -3 | 5 | none | 3 |
| 6 | 6 | -3 | 5, 3, -3 | 6 | -3 once | 5 |
| 7 | 7 | 5 | 6, 3, -3 | 7 | -3 once | 6 |

## What each step does

**Step 2** is the first full window. The halves hold the live sizes 2 and 1, and the top of the lower half is 1, which is the median of `1 3 -1`.

**Step 3.** The new `-3` goes to the lower half, which makes the live sizes 3 and 1. One value crosses: the top of the lower half, 1, moves to the upper half. Then the removal of the old 1 finds it in the upper half, because 1 is above the new top of the lower half, -1. The old 1 is at the top of the upper heap, so it is discarded at once. That is the first discard.

**Step 4.** The new 5 goes up. The old 3 leaves the upper heap from its top, a second discard.

**Step 5.** The new 3 goes to the upper half, since it is above -1. The old -1 is the top of the lower half, so it is discarded and the lower half is short. One value crosses from the upper half, so the lower half now holds 3 and -3. That is the third discard and the second move.

**Step 6** is the lazy case. The new 6 goes to the upper half. The old value -3 is in the lower half, but it is not the top, because 3 is above it. The code writes "-3 owed once" and lowers the live size of the lower half to 1. The entry stays inside the heap. The upper half now has 2 live values, so one value crosses: the smallest of the upper half, 5, moves to the lower half. The lower heap now has three physical entries, 5, 3 and the stale -3, and the median is its top, 5.

**Step 7.** The new 7 joins the upper half. The old 5 is the top of the lower half and leaves it, so the lower half is short and one value crosses: 6, the smallest of the upper half, becomes the top of the lower half. The stale -3 is still at the bottom. The median is 6.

## Totals

The six medians are 1, -1, -1, 3, 5 and 6. The heap class discarded 4 entries, moved 4 values across the edge and held at most 5 entries at once, one more than the sample window plus its new value. Only one stale entry, the -3, is left at the end. The ordered-set class moved 4 values and held at most 4 distinct keys. Both match a sorted-window check.

## Check by the entry identity

At the end the lower heap holds 3 entries and the upper heap holds 1. The owed table holds one count. So the live values are `3 + 1 - 1 = 3`, which is `k`.

## What to do with your own array

Pick a short array and a window size of 3 or 4. Draw the two halves after each add, then after each remove. Mark a removed value that is not on top as owed, and cross it out when it reaches the top. Read the median at the edge. Then sort each window by hand for a check.
