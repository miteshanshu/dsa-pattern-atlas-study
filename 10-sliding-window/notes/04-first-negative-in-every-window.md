# First Negative in Every Window: preserve arrival order

[Chapter](../README.md) | [Repository](../../README.md)

## Ask what first means

For [4, -2, -9] the first negative is -2, even though -9 is smaller. That one detail decides what state I need. A sorted structure answers a different question. I need the earliest position that is both inside the current window and negative.

The source maps this row to Queue / Deque. The useful connection is that positions enter and expire in the same order. The [fixed-window lesson](01-fixed-size-sliding-window.md) and [array traversal](../../04-arrays/README.md) are prerequisites. Basic queue operations are explained here, so the unfinished later Queue topic is not needed to follow the code. The earlier [maximum-average lesson](03-maximum-average-subarray.md) uses a rolling sum. This answer has no subtraction formula, so it keeps possible answers instead.

## State the contract before choosing a container

The core takes an int array and a positive width. Every complete original window [left, left + width) produces one result. indices returns its earliest negative original index, or -1 when no item qualifies. values returns the corresponding negative value or zero. Zero is safe for this value-only contract because zero is never negative. Index -1 is outside every legal array position. A missing result is not the same as an actual value of -1.

Null and a nonpositive width are rejected. A positive width larger than the array, including an empty array, produces an empty output because there is no complete window. A fitting width produces n - width + 1 answers. The input is unchanged and the returned arrays are detached. This does not permit concurrent modification while a method runs.

## Start by scanning every window

For each left endpoint, inspect positions left through left + width - 1. Stop at the first value below zero. If none qualifies, emit -1 or zero according to the output contract. Every window is checked independently, so this gives a clear correctness baseline.

Worst-case time is O((n - k + 1) * k), reached when every window contains only nonnegative values or its first negative is at the end. If k = n there is one scan of n items, not n squared work. The method uses O(1) working variables and O(n - k + 1) returned storage. Calling the entire method constant-space would hide the result array.

## Keep only the positions that can answer

A queue holds every negative position encountered that has not expired. Before handling index right, the new left boundary is right - k + 1. Remove front positions smaller than left. Add right at the back only when its value is negative. Once left is nonnegative, the front is the answer or the empty queue means no match.

This uses a deque through only addLast, peekFirst and removeFirst. It behaves as a FIFO queue. Do not use push, which inserts at the front, and do not remove earlier negatives merely because the incoming value is smaller. The [candidate proof](../patterns/negative-candidate-queue.md) explains why all qualifying positions remain useful until expiry.

## Complete independent Java template

This template compiles without repository imports. The richer [core class](../src/main/java/atlas/window/FirstNegativeWindow.java) also includes the independent baseline, a forward-cursor alternative and a value projection.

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

The expiry expression i - width is safe for valid positive int widths and nonnegative array indices. It avoids adding a width to a stored index. The main core writes the equivalent front < left test. Output happens after expiry and insertion, so the newly arriving negative may answer the new window immediately. Both details matter when k = 1.

## Follow one actual execution

For [4, -2, -9, 0, 5, -3, 7] and k = 3, the first complete queue is [1, 2]. It stores positions, whose values are [-2, -9]. The first two windows answer index 1. When left becomes 2, index 1 expires and index 2 becomes the answer. At left 3, index 2 expires just as index 5 enters, so the answer becomes index 5.

The [full ledger](../worked-examples/first-negative-ledger.md) follows all seven arrivals. The compiled demo prints the following. Each stream range has an exclusive right endpoint.

```text
[1, 1, 2, 5, 5]
[-2, -2, -9, -3, -3]
[0, 3) first=1 value=-2
[1, 4) first=1 value=-2
[2, 5) first=2 value=-9
[3, 6) first=5 value=-3
[4, 7) first=5 value=-3
```

## Why the queue is linear

Every array position is visited once. Every qualifying position enters once and leaves at most once. The total number of front removals is at most n even if one loop iteration removes several. ArrayDeque endpoint operations are amortized constant time, so the complete pass is O(n) amortized time. At most k negative positions are retained, giving O(k) working storage. The returned array needs O(n - k + 1) storage separately.

An [array cursor](../patterns/negative-array-cursor.md) can instead use O(1) working storage because the original array remains available. A true [online stream](../patterns/negative-online-stream.md) cannot reread items that were not retained. It keeps candidate positions together with their values and returns one immutable answer per completed window.

## Boundaries, mistakes and failed transfers

Width 1 emits the item itself when negative, otherwise the missing marker. Width n emits one answer. All-nonnegative arrays need an explicit missing result for every window, not an empty result array. All-negative arrays can fill the queue with k positions. Duplicate negative values still have different lifetimes. Integer.MIN_VALUE is negative without calling abs or negating it, both of which introduce an unnecessary overflow trap. Sorted input is neither needed nor created.

Storing only the current front answer loses its successor when it expires. Sorting destroys positional meaning. A minimum heap answers by value rather than arrival unless it is keyed by position, and would add cost without helping FIFO expiry. A frequency map loses arrival order. Monotonic maximum back-removal also answers a different query. The [comparison](../comparisons/negative-position-rank-and-extremum.md) gives concrete counterexamples.

## Practice, revision and interview checks

The [practice route](../problem-sets/first-negative-practice.md) has increasing hints, verified official contracts and separate original solutions. Start with current GFG First Negative in Windows of Size K. Then compare Medium 2653, where negative values are ranked, with Hard 239, where a larger later value can dominate an earlier maximum candidate. No unrelated Easy question is inserted to fill a label. These comparisons do not mark later Atlas source rows complete.

For revision, derive n - k + 1, name the two reasons an index may be absent from the queue, and explain why the front is earliest. Why is a duplicate value not a duplicate position? Can a later negative replace an earlier one before expiry? Why is the cursor constant-working-space only with retained array access? What changes when the input arrives online? Answer those questions before memorising the loop.

## Visual explanation

![Diagram: First Negative in Every Window: preserve arrival order](../diagrams/04-first-negative-in-every-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Current window: positions 0 to 2"] --> B["Values: 4, -2, -9"]
 B --> C["Negative positions in arrival order: 1, 2"]
 C --> D["Front position 1 answers -2"]
 D --> E["Smallest value -9 is a different query"]
```

</details>
