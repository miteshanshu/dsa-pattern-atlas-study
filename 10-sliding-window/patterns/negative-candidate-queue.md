# Candidate queue: expiry without value dominance

[Chapter](../README.md) | [Repository](../../README.md)

## Recognition and preconditions

The clues are a fixed contiguous window, a predicate checked independently on each item and an answer asking for the earliest qualifying position. In this lesson the predicate is value < 0. The same proof works for a stable predicate such as even or above a fixed threshold. It does not automatically work when an item's qualification depends on a changing window mean or another item entering later.

Windows advance in one direction. Their left and right endpoints never move backwards. This makes lifetimes FIFO. A negative at position i enters when i arrives and expires when left > i. If a < b, position a cannot expire after b. A deque is a convenient implementation, but only queue operations are needed.

## One invariant, with three parts

After expiry and insertion for right, candidates contains exactly the negative positions in [max(0, right - k + 1), right], in strictly increasing index order. The word exactly matters. A queue containing some useful positions is not enough to prove its front is always correct.

Initially there are no encountered positions. Expiry removes only indices below the new left boundary. Because the queue is ordered, every expired candidate is at the front. Nonexpired negative indices stay in the same order. The arriving index is larger than all earlier indices, so appending it preserves order. It is appended precisely when negative, preserving the exact membership claim.

For a complete window, the front therefore has the smallest qualifying original index. Empty means that no qualifying index exists. Each full window is emitted when its right endpoint arrives, so no candidate window is skipped or repeated. This proves the values and the output count together.

## An earlier negative is not dominated

Take [-2, -9, 4], k = 3. Replacing -2 with the more-negative -9 would change the answer immediately. Keeping only -2 also fails when it leaves and -9 is still active. Both positions must remain until their own expiry. Values need not be sorted. What is monotone here is index order, not the numeric sequence of stored values.

The complete [template](../native/first-negative-template/FirstMatch.java) uses addLast to append, peekFirst to inspect and removeFirst to expire. ArrayDeque.remove(Object) searches linearly and is not needed. push and pop use stack conventions at the front and can reverse the intended order. Guard an empty queue before unboxing peekFirst, because an empty peek returns null.

## Timing and dry run

With [4, -2, -9, 0] and k = 3, right 2 leaves [1, 2] active and emits 1. At right 3, left 1 still includes index 1, so [1, 2] emits 1 again. At right 4 in the longer [ledger](../worked-examples/first-negative-ledger.md), left 2 finally expires 1 and exposes 2. Expiring on front <= left would be one step too early. The exact rule is front < left, or equivalently front <= right - k.

This implementation expires before adding and emits after adding. Another correct layout can emit the old window first, then update for the new window. Mixing the two layouts loses the first or last answer. Compare boundaries and represented windows, not just similar-looking lines.

## Complexity and alternatives

Direct scanning repeats eligibility checks across overlapping windows. The queue checks each incoming item once and never searches its middle. Every negative gets one enqueue and at most one dequeue. Total time is O(n) amortized, with O(k) candidate storage and O(n - k + 1) output. A single ArrayDeque resize can take more than constant time; the total bound is the useful claim.

Use the [forward cursor](negative-array-cursor.md) if retained random-access input is available and constant working storage matters. Use the [online version](negative-online-stream.md) when values disappear after arrival. Use a monotonic deque only when a different answer, such as maximum, has a valid dominance argument. Use frequency buckets for bounded-domain value rank, not positional order.

## Revision and practice

Explain why removing only expired candidates preserves a future answer even when it is not at the front today. Give an array where the stored negative values increase and another where they decrease. The proof must work for both. Trace duplicate negatives by index. Apply the first section of the [practice route](../problem-sets/first-negative-practice.md), then use the maximum question to identify which proof step changes.

## Template implementation

This complete standalone class uses earliest original indices. It rejects null and nonpositive widths, returns no answers when a positive width does not fit, and uses index -1 only for a complete no-match window. The returned array is detached. Compile it with Java 17. It has no repository imports.

```java
import java.util.ArrayDeque;

public final class FirstMatch {
    private FirstMatch() { }
    public static int[] negativePositions(int[] input, int width) {
        if (input == null) throw new NullPointerException("input");
        if (width <= 0) throw new IllegalArgumentException("width must be positive");
        if (width > input.length) return new int[0];
        int[] positions = new int[input.length - width + 1];
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < input.length; i++) {
            while (!queue.isEmpty() && queue.peekFirst() <= i - width) queue.removeFirst();
            if (input[i] < 0) queue.addLast(i);
            if (i >= width - 1) positions[i - width + 1] = queue.isEmpty() ? -1 : queue.peekFirst();
        }
        return positions;
    }
}
```

The class keeps every live qualifying position, not only the current answer. Input values are never changed. The separate value adapter maps missing to zero only because zero cannot satisfy the negative predicate.

## Visual explanation

![Diagram: Candidate queue: expiry without value dominance](../diagrams/negative-candidate-queue.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["right 4, width 3, left 2"] --> B["Old negative positions: 1, 2"]
 B --> C["Expire 1 because 1 is less than left"]
 C --> D["Keep position 2, value -9"]
 D --> E["Incoming value 5 is not appended"]
 E --> F["Front 2 is earliest active negative"]
```

</details>
