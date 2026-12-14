# Deque Versus Other Window Minimum Methods

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Four ways to get the same answers

- **Rescan each window.** Time O(nk). Extra space O(1). Needs nothing.
- **Heap with lazy deletion.** Time O(n log n). Extra space O(n). Needs stale entries skipped by index.
- **Block prefix and suffix minima.** Time O(n). Extra space O(n). Needs a fixed `k`.
- **Monotonic deque.** Time O(n). Extra space O(k). Needs a sliding order.

![Diagram: Deque Versus Other Window Minimum Methods](../diagrams/min-window-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Need window minimum"] --> B
 B["Tiny k or tiny input: rescan"] --> C
 C["Window only slides: deque"] --> D
 D["Removals in the middle: heap"]
```

</details>

[Editable diagram](../diagrams/min-window-methods.mmd).

## Rescan

Simple and right for small `k`. It is also the oracle in the tests. At `n = 100000` and `k = 50000` it does about 2.5 billion comparisons.

## Heap with lazy deletion

Push each `(value, index)` into a min heap. Before reading the top, pop entries whose index is before the window start. Each push and pop costs O(log n). It is the right tool when elements can leave the window in any order, which the deque cannot handle.

## Block prefix and suffix minima

Cut the array into blocks of length `k`. Each window spans at most two blocks, so its minimum is the smaller of a suffix minimum of one block and a prefix minimum of the next. Linear time, but it needs two extra arrays and a fixed `k`.

## When I reach for the deque

The window only slides forward, I need the extreme at every step, and I want O(k) space. Two deques side by side answer questions that need both the maximum and the minimum, such as Continuous Subarrays.

## Where each method stops working

A variable window works with the deque as long as the left edge only moves forward. The block method needs a fixed `k`. The heap handles any removal order but pays a logarithm.

## A decision list

1. Is `k` tiny? Rescan.
2. Can items leave in any order? Heap.
3. Is the window fixed and I want no heap? Block method or deque.
4. Does the left edge only move forward and I need an extreme? Deque.
