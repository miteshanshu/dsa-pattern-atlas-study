[Queue](../README.md) | [Repository root](../../README.md)

# Sliding Window Maximum

## The row and what it asks

A window of fixed width slides across an array, and after every shift the question is the largest value inside the window. The answer has to come out in one pass, so a fresh scan of the window is too slow when the array is long.

The row keeps a double-ended line of indexes whose values fall from front to back. The front is therefore the largest value of the current window, and both ends of the line are used: the back drops values the new arrival has made irrelevant, and the front drops values that have left the window.

## The guide this row reuses

The technique already has a guide, [Monotonic Deque](../../patterns/monotonic-deque-window.md), written for the earlier sliding-window rows. This row adds its own lesson and its own two problems to the same idea rather than writing a second guide.

## The three rules

- Offer the new index and drop every value behind it that is not larger, because those values can never be the answer again while the new one is in the window.
- Expire the index that has left the window, which can only be the front, because indexes are added in increasing order.
- Read the front as the answer once the window is full.

## The lesson

The array is `1 3 -1 -3 5 3 6 7` with a window of three, which is the official example of the problem this row covers.

- The first two values keep their indexes, and `3` drops `1` from the back because it is larger and newer.
- The window fills at the third value, and the front answers `3`, then `3` again.
- The `5` drops `-1` and `-3` and the front answers `5`, twice.
- The last two values each drop their predecessor, and the answers finish `6` and `7`.

The answers read `3 3 5 5 6 7`, and the counters read eight offers, seven drops from the back, no expiry from the front and a peak of three indexes.

## A second sweep, where the front expires

The array `5 4 3 2 1` with a window of two never drops anything from the back, because every value is smaller than the one before it. Instead the front expires three times, once for each index that leaves the window, and the answers are `5 4 3 2`.

The two sweeps together show both ends of the line doing their own job: the back removes values that a newer, larger value has beaten, and the front removes values that the window has passed.

## What the answer has to keep true

- Every answer is the largest value of its window, which the scanning oracle confirms on hundreds of random arrays.
- The number of answers is the length of the array minus the width plus one.
- The line holds indexes, not values, so an index can be tested against the window's left edge.
- A width of zero, or a width wider than the array, is refused rather than answered.

## Where this goes next

The next row asks the same question the other way round, the smallest value in every window, and the only change is which way the line is ordered.


![Diagram: three rules of the line](../diagrams/11-sliding-window-maximum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A window of fixed width"]
 A --> B["Keep indexes in decreasing order"]
 B --> C["The front is the answer"]
```

</details>
