# Heap Sort

![Diagram: 06-heap-sort](../diagrams/06-heap-sort.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 4, 1, 7, 3, 2"] --> B["Build max heap: 7, 3, 4, 1, 2"]
 B --> C["Exchange root with last active slot"]
 C --> D["Shrink heap; suffix now contains 7"]
 D --> E["Sink replacement: heap becomes 4, 3, 2, 1"]
 E --> F["Repeat until active heap has one value"]
 F --> G["Result: 1, 2, 3, 4, 7"]
```

</details>

Heap sort repeatedly fixes the largest remaining value at the right edge. A max heap makes that value available at the root. After moving it out, only the replacement root may break heap order.

The useful boundary is between an active heap prefix and a finished sorted suffix. The prefix is not sorted. It only obeys parent-at-least-child order. That weaker rule is enough to expose the next maximum without scanning the whole prefix again.

Read [arrays](../../04-arrays/README.md), [complexity](../../02-time-and-space-complexity/README.md), [selection sort](02-selection-sort.md) and [quick sort](05-quick-sort.md) first. The source maps **Heap Construction** and **Repeated Root Extraction** here. Both have dedicated guides. Later heap, nearly-sorted and k-way entries remain separate source obligations.

## Recognise the requirement

I consider heap sort when a complete ordering is needed, the input may be rearranged, constant auxiliary workspace matters and a worst-case O(n log n) time bound is useful. Equal-key stability is not available. A stable merge sort is a better fit when equal records must keep their original order.

If new items arrive between requests for the current maximum, use a priority queue instead of sorting the entire input repeatedly. If only k largest values are needed, a bounded min heap may avoid full sorting. Those are related frontier patterns, not the same operation as in-place heap sort.

## Start with repeated scanning

Selection sort scans the remaining prefix for a maximum and exchanges it into the last open slot. It uses O(1) workspace but performs Theta(n squared) comparisons. Heap sort preserves just enough order between extractions to find the maximum at index zero. Bottom-up construction is linear. Each later repair follows one tree path rather than scanning every active value.

## Array shape and the local repair

Use zero-based indices relative to the selected range. Children of r are 2 r+1 and 2 r+2. The parent of a positive index r is (r-1)/2. Leaves begin at floor(size/2), so they already satisfy heap order.

Sink assumes both child subtrees are heaps. Compare the children and choose the larger one. If the parent is at least that child, it is at least both, so stop. Otherwise exchange with that child. The promoted value dominates both child roots. Only the displaced parent's new subtree can still fail. Moving strictly downward proves termination.

The loop checks `root < size/2` before computing a child. That is exactly the condition for a left child in a complete array tree, and it prevents overflowing `2*root+1` for large valid int indices. Keys use `Integer.compare`, never subtraction.

## Build and drain are different invariants

Build visits roots from `n/2-1` down to zero. When a root is visited, both children have larger indices and their subtrees are already heaps. Sink therefore establishes the next larger heap. The last visit establishes a heap over the entire range.

During extraction, the active prefix is a max heap. The suffix is ascending, and every active value is no larger than any suffix value. Exchange the root with the final active slot, shrink the boundary, then sink only within the new active size. The removed root is the greatest remaining value, so it belongs immediately before the previous suffix. Repair restores the prefix invariant without touching that suffix. Eventually the whole range is sorted.

## Runnable Java 17 implementation

`sort` mutates the input. `sortRange` mutates only `[lo,hi)`, using indices relative to lo for the tree. Empty and singleton ranges are valid. Null or malformed range metadata is rejected before writes. Work separates build comparisons/swaps from drain comparisons/swaps. A comparison is one key comparison; a swap excludes self-exchanges. These are structural counts, not wall-clock measurements.

```java
package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** An active max-heap prefix shrinks while a sorted suffix grows. */
public final class HeapBoundary {
    private HeapBoundary() { }
    public record Work(long buildComparisons, long buildSwaps,
                       long drainComparisons, long drainSwaps) { }
    public record Frame(String phase, int active, List<Integer> values) {
        public Frame { values = List.copyOf(values); }
    }
    public record Trace(Work work, List<Frame> frames) {
        public Trace { frames = List.copyOf(frames); }
    }
    private static final class Counter {
        long comparisons, swaps;
        int compare(int a, int b) { comparisons++; return Integer.compare(a, b); }
        void swap(int[] a, int i, int j) {
            if (i != j) { int t = a[i]; a[i] = a[j]; a[j] = t; swaps++; }
        }
    }
    public static Work sort(int[] a) {
        Objects.requireNonNull(a); return sortRange(a, 0, a.length);
    }
    public static Work sortRange(int[] a, int lo, int hi) {
        check(a, lo, hi); return drive(a, lo, hi, null);
    }
    public static Trace trace(int[] a) {
        Objects.requireNonNull(a);
        if (a.length > 64) throw new IllegalArgumentException("trace limit is 64");
        List<Frame> frames = new ArrayList<>();
        Work w = drive(a, 0, a.length, frames);
        return new Trace(w, frames);
    }
    /** Both children must already root heaps. Indices are relative to lo. */
    private static void sink(int[] a, int lo, int root, int size, Counter c) {
        // A node has a child exactly when root < size/2. This also guards 2*root+1.
        while (root < size / 2) {
            int child = 2 * root + 1;
            if (child + 1 < size && c.compare(a[lo + child], a[lo + child + 1]) < 0)
                child++;
            if (c.compare(a[lo + root], a[lo + child]) >= 0) return;
            c.swap(a, lo + root, lo + child); root = child;
        }
    }
    private static Work drive(int[] a, int lo, int hi, List<Frame> frames) {
        int n = hi - lo; Counter build = new Counter(), drain = new Counter();
        for (int root = n / 2 - 1; root >= 0; root--) sink(a, lo, root, n, build);
        frame(a, n, "built", frames);
        for (int active = n; active > 1;) {
            drain.swap(a, lo, lo + --active);
            sink(a, lo, 0, active, drain);
            frame(a, active, "extracted", frames);
        }
        return new Work(build.comparisons, build.swaps, drain.comparisons, drain.swaps);
    }
    private static void frame(int[] a, int active, String phase, List<Frame> frames) {
        if (frames != null) frames.add(new Frame(phase, active, Arrays.stream(a).boxed().toList()));
    }
    private static void check(int[] a, int lo, int hi) {
        Objects.requireNonNull(a);
        if (lo < 0 || hi < lo || hi > a.length) throw new IllegalArgumentException("invalid range");
    }
}
```

## Dry run

Start with `[4,1,7,3,2]`. Sink root 1, exchanging 1 with 3, to get `[4,3,7,1,2]`. Sink root 0, exchanging 4 with 7, to get `[7,3,4,1,2]`. Construction used four key comparisons and two exchanges.

| Active after extraction | Array after repair | Finished suffix |
| --- | --- | --- |
| 4 | `[4,3,2,1,7]` | `[7]` |
| 3 | `[3,1,2,4,7]` | `[4,7]` |
| 2 | `[2,1,3,4,7]` | `[3,4,7]` |
| 1 | `[1,2,3,4,7]` | `[2,3,4,7]` |

The drain used five comparisons and six exchanges, including the four root-to-boundary exchanges. Run `HeapBoundaryDemo` for detached frames and the [boundary ledger](../../worked-examples/heap-boundary-ledger.md) for the proof obligations at each state.

## Derive the cost instead of multiplying two loose bounds

Construction is Theta(n). A node h levels above the leaves can move down at most h levels. There are at most about n/2^(h+1) nodes at that height. Summing n times h/2^(h+1) over heights gives O(n), and the linear count of visited internal nodes supplies the lower bound for this construction. Saying n nodes each take log n gives a true but loose O(n log n) upper bound, not the tight construction bound.

Drain has n-1 root removals, each O(log active), so worst-case time is O(n log n). Distinct-key worst cases attain Theta(n log n). This early-stop sink has a Theta(n) all-equal execution: each repair immediately stops after comparing at most two equal keys. Do not claim Theta(n log n) for every input. Even equal inputs still perform n-1 boundary exchanges.

Ordinary sort uses O(1) extra workspace and no recursion. It is in place but not stable. The optional trace retains n full-length immutable snapshots, O(n squared) values, and rejects more than 64 elements. That diagnostic allocation is not the sort's workspace bound.

## Edge cases and mistakes

One child is enough to require a sink; do not unconditionally read the right child. The extraction boundary must shrink before repair or the finished maximum can re-enter the heap. Choose the larger child in a max heap, not whichever child first exceeds the parent. Do not describe the heap prefix as sorted. A range's tree starts at relative zero, not at absolute array index zero.

Equal records can cross during the root-to-end exchange. Even `[2a,2b]` becomes `[2b,2a]`. Integer sort cannot observe those identities, but the record example disproves stability. Null elements and inconsistent comparators are outside this integer API; signed extrema and duplicates are valid.

Tests compare every subrange of ternary arrays through length 8 against `Arrays.sort`, check heap/suffix/permutation after every trace frame, measure construction/drain work, exercise signed extrema, reject invalid metadata without writes and use 100003 values. A separate frontier test compares 100000 mixed operations for each orientation with a TreeMap multiset. Practice tests use independent full-sort and exhaustive-schedule oracles.

## Practice, revision and interview checks

Use [heap practice](../../problem-sets/heap-frontier-practice.md), [construction](../../patterns/bottom-up-heap-construction.md), [root extraction](../../patterns/shrinking-root-extraction.md) and [heap versus full sorting](../../comparisons/heap-sort-and-priority-frontiers.md). Practice includes verified Easy 1046, Medium 215 and Hard 502. These ask for dynamic extrema, bounded rank and capital-feasible greediness respectively.

Before moving on, derive why leaves need no repair, why the larger child must be selected, why bottom-up build is linear and why the sorted suffix is safe. Explain why a min heap sorted in place by root-to-end extraction gives descending order. Explain what changes when only k maxima are required. Finally, name which of constant space, stability and worst-case time each alternative actually supplies.

[Sorting chapter](../README.md) | [Repository root](../../README.md)
