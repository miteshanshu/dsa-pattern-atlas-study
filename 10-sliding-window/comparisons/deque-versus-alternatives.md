# Deque Versus Other Window Maximum Methods

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Five ways to get the same answers

Each method, with its time, extra space and what it needs:

- **Rescan each window.** Time O(nk). Extra space O(1). Needs nothing.
- **Heap with lazy deletion.** Time O(n log n). Extra space O(n). Needs stale entries skipped by index.
- **Sparse table.** Time O(n log n) to build, then O(1) per window. Extra space O(n log n). Needs an array that does not change.
- **Block prefix and suffix maxima.** Time O(n). Extra space O(n). Needs a fixed `k`.
- **Monotonic deque.** Time O(n). Extra space O(k). Needs a fixed `k` and a sliding order.

![Diagram: Deque Versus Other Window Maximum Methods](../diagrams/deque-window-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Need window maximum"] --> B
 B["Arbitrary range queries? Sparse table"] --> C
 C["Window slides, fixed k: deque"] --> D
 D["Removals in the middle: heap"]
```

</details>

[Editable diagram](../diagrams/deque-window-methods.mmd).

## Rescan

It is the oracle. It is short and hard to get wrong, which is why every test compares to it. With `n = 100000` and `k = 50000` it does around two and a half billion comparisons, so it is only a checker.

## Heap with lazy deletion

Push value and index. Before answering, pop the top while its index is before the window start. This is easy to remember, but stale entries stay in the heap until they reach the top, so the heap can grow to `n` and each operation costs a logarithm. It also handles variable windows and removals in the middle, which the deque cannot.

## Sparse table

A sparse table answers any range maximum in constant time after O(n log n) preprocessing. It is the better choice when the queries are arbitrary ranges. For a fixed sliding window it spends memory and time on structure that the sliding order makes unnecessary.

## Block prefix and suffix maxima

Cut the array into blocks of length `k`. Compute a running maximum from the left inside each block and from the right inside each block. A window crosses at most one block boundary, so its maximum is the larger of one suffix value and one prefix value. It is linear and has no deque, but it needs two extra arrays and only fits a fixed length.

## When I reach for the deque

Use it when the window moves one step at a time, `k` is fixed or the left edge only moves forward, and I need the extreme of the current window. If the left edge can jump back or the rule needs a median or a k-th value, the deque does not apply. That is a heap or an ordered structure.

## Same idea outside of plain maxima

The valid window rule in 1438 keeps two deques, one for the maximum and one for the minimum, and shrinks the left edge while their gap is too large. Jump Game VI keeps a deque over running scores and takes the best of the last `k` scores. In both, the deque answers "what is the best candidate still in reach" and the problem around it changes.

## How each method behaves at the large sizes

Take `n = 100000` and `k = 50000`. The rescan does about two and a half billion comparisons. The heap holds up to `n` entries and each push or pop costs a logarithm, so it finishes, but it uses far more memory than it needs. The sparse table stores about seventeen levels of the array. The block method needs two extra arrays of length `n`. The deque holds at most `k` indices and does about `2n` index moves in total.

## When the input arrives as a stream

The deque and the heap can work online, because each step needs only the new value and what was stored. The sparse table needs the whole array first. The block method needs a full block before it can answer its windows. If the data is a stream and `k` is fixed, the deque is the natural choice.

## A decision list

- Fixed `k`, one pass, small memory: the deque.
- Any range, many queries on an array that never changes: the sparse table.
- Windows that change size or lose items from the middle: the heap with lazy deletion, or an ordered structure.
- A quick check of a result: the rescan, kept only as the oracle.
