# Bottom-Up Heap Construction

![Diagram: heap-construction](../07-sorting-algorithms/diagrams/heap-construction.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Relative indices 0 to n-1 form a complete tree"] --> B["Indices n/2 to n-1 are leaves"]
 B --> C["Start at last internal node n/2-1"]
 C --> D["Both child subtrees already satisfy heap order"]
 D --> E["Sink the root through the larger child"]
 E --> F["Move to the previous root; finish at zero"]
```

</details>

Build from children toward parents when all initial values are already available. The recognition clue is a batch of values needing fast repeated extrema, not a requirement that every prefix be a heap as values arrive.

## Preconditions and why it works

The array represents a complete binary tree. To sink a root, both child subtrees must already be heaps. Reverse index order supplies that precondition because children always have larger indices. Induction over the visited roots establishes the full heap. Heap order constrains parent-child pairs, not unrelated siblings or a full traversal order.

The template is the reverse-root loop and guarded iterative sink in [HeapBoundary](../07-sorting-algorithms/src/main/java/atlas/sorting/HeapBoundary.java). For an owning queue, [ExtremumFrontier](../07-sorting-algorithms/src/main/java/atlas/sorting/ExtremumFrontier.java) clones values before building. Caller changes cannot then invalidate it.

## Work through a batch

For `[4,1,7,3,2]`, leaves 2, 3, 4 need no work. Root 1 compares children 3 and 2, then moves 1 below 3. Root 0 compares 3 and 7, then moves 4 below 7. Result `[7,3,4,1,2]` is a max heap. The pair 4 and 1 need not have a sorted relative position. The construction loop ends after root 0; running beyond it is an index error.

## Baseline and optimisation

Repeated insertion also makes a heap: append each next key and swim it toward its parent. Each new prefix is a heap, which is appropriate for streaming arrivals. Its worst-case batch cost is O(n log n). Bottom-up construction uses the fact that most nodes are near leaves. Height-weighted total repair distance is O(n), not n log n. The detailed sum is in the [lesson](../07-sorting-algorithms/notes/06-heap-sort.md).

For a collection that must remain externally ordered at every step, delaying all ordering until the batch ends is not valid. Use the online insertion invariant instead. When only a tiny fixed batch exists, a repeated scan may be simpler; the pattern is about preserving useful partial order, not inserting a heap everywhere.

## Template implementation, complete owning queue

This class supports both min and max orientations, clones construction input and returns detached snapshots. Poll is O(log n) worst case; peek is O(1). Offer is O(log n) heap repair plus occasional O(n) resize, with amortized O(log n) total under geometric growth. Snapshot is O(n). Storage is O(n), unlike the in-place sort. The int-index capacity bound is not a promise that the runtime can allocate that array.

```java
package atlas.sorting;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;

/** Owns its integer storage. Only the root is globally ordered. Not thread-safe. */
public final class ExtremumFrontier {
    public enum Order { MIN, MAX }
    private int[] heap;
    private int size;
    private final Order order;
    public ExtremumFrontier(int[] values, Order order) {
        Objects.requireNonNull(values); this.order = Objects.requireNonNull(order);
        heap = Arrays.copyOf(values, Math.max(1, values.length)); size = values.length;
        for (int r = size / 2 - 1; r >= 0; r--) sink(r);
    }
    public int size() { return size; }
    public int peek() { requireValue(); return heap[0]; }
    public int poll() {
        requireValue(); int result = heap[0]; heap[0] = heap[--size];
        if (size > 0) sink(0);
        return result;
    }
    public void offer(int value) {
        if (size == heap.length) {
            int capacity = Math.toIntExact(Math.min(Integer.MAX_VALUE, Math.max((long) size + 1, 2L * size)));
            if (capacity == size) throw new IllegalStateException("size exhausted");
            heap = Arrays.copyOf(heap, capacity);
        }
        int at = size++; heap[at] = value;
        while (at > 0) {
            int parent = (at - 1) / 2;
            if (!before(heap[at], heap[parent])) break;
            swap(at, parent); at = parent;
        }
    }
    public int[] snapshot() { return Arrays.copyOf(heap, size); }
    private boolean before(int x, int y) {
        return order == Order.MIN ? Integer.compare(x, y) < 0 : Integer.compare(x, y) > 0;
    }
    private void sink(int at) {
        while (at < size / 2) {
            int child = 2 * at + 1;
            if (child + 1 < size && before(heap[child + 1], heap[child])) child++;
            if (!before(heap[child], heap[at])) break;
            swap(at, child); at = child;
        }
    }
    private void swap(int i, int j) { int t = heap[i]; heap[i] = heap[j]; heap[j] = t; }
    private void requireValue() { if (size == 0) throw new NoSuchElementException("empty frontier"); }
}
```

## Failure conditions, variants and checks

Changing a stored key in place can break heap order, which is why this integer queue owns its array. Generic mutable records need an update-key operation or reinsertion discipline. A max comparator must not subtract full signed keys. Min and max change only the preferred-child relation. Heap construction is unrelated to allocation on the JVM heap.

Check empty input, one child, duplicate extrema, negative values and both signed int extremes. Explain why each child root is ready when its parent is processed. Compare [shrinking extraction](shrinking-root-extraction.md), [quick partitioning](four-region-partitioning.md) and [merge sort](../07-sorting-algorithms/notes/04-merge-sort.md). [1046](../solutions/stone-reduction-1046.md) needs an online max frontier; [215](../solutions/bounded-selection-215.md) maintains a bounded min frontier instead of constructing a full sort.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
