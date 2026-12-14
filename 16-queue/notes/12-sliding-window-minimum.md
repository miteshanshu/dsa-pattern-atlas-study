[Queue](../README.md) | [Repository root](../../README.md)

# Sliding Window Minimum

## The row and what it asks

The row before this one kept the largest value of a sliding window at the front of a line whose values fell from front to back. This row asks the opposite question, the smallest value of every window, and the answer is the same machinery with one comparison turned around.

The line now holds indexes whose values rise from front to back. The front is the smallest value still inside the window, the back drops every value the new arrival has beaten, and the front drops the index the window has left behind.

## The guide this row reuses

The technique already has a guide, [Monotonic Deque](../../patterns/monotonic-deque-window.md), written for the earlier sliding-window rows and already applied to the largest value in the row before this one. This row adds its own lesson and its own two problems to the same idea.

## The three rules

- Offer the new index and drop every value behind it that is not smaller, because those values can never be the answer while the new one is in the window.
- Expire the index that has left the window, which can only be the front, because indexes are added in increasing order.
- Read the front as the answer once the window is full.

## The lesson

The array is `1 3 -1 -3 5 3 6 7` with a window of three, the same array the previous row swept for maxima.

- The first two values keep their indexes, because each is larger than the one before it.
- The `-1` drops both of them, and the front answers `-1`.
- The `-3` drops the `-1`, and the answers are `-3` three times in a row while it stays inside the window.
- The `5` and the `3` keep their places behind the `-3`, and once the `-3` expires the front answers `3`, twice.

The answers read `-1 -3 -3 -3 3 3`, and the counters read eight offers, four drops from the back, one expiry from the front and a peak of three indexes.

## A second sweep, where nothing is dropped

The array `1 2 3 4 5` with a window of two never drops anything, because every value is larger than the one before it. The front expires three times instead, once per window, and the answers are `1 2 3 4`.

Read beside the previous row's second sweep, the two show the same rule with the comparison reversed: rising values drop nothing and expire from the front, and falling values drop everything behind them and never expire.

## What the answer has to keep true

- Every answer is the smallest value of its window, which the scanning oracle confirms on hundreds of random arrays.
- The number of answers is the length of the array minus the width plus one.
- The line holds indexes, so an index can be tested against the window's left edge.
- A width of zero, or a width wider than the array, is refused rather than answered.

## Where this goes next

The chapter's next rows leave the fixed window behind and put the queue back in charge of order: the first row of the next group reuses a circular queue to serve a stream of requests.


![Diagram: three rules of the rising line](../diagrams/12-sliding-window-minimum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A window of fixed width"]
 A --> B["Keep indexes in increasing order"]
 B --> C["The front is the answer"]
```

</details>
