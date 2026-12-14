# Repeated Root Extraction

![Diagram: root-extraction](../07-sorting-algorithms/diagrams/root-extraction.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Max heap over active prefix"] --> B["Root is the greatest active value"]
 B --> C["Exchange root with last active element"]
 C --> D["Reduce active size by one"]
 D --> E["Repair only the replacement root"]
 E --> F["Heap restored; ascending suffix is one longer"]
```

</details>

Use repeated root extraction when the next answer is always the current extremum and removing it leaves a smaller instance. The current greatest value can be selected repeatedly without globally sorting the still-active values.

## Two forms that must not be confused

In-place heap sort exchanges the root into a suffix of the same array and shrinks a logical boundary. It does not allocate a new queue. An owning priority queue returns the root, places its last live value at the root and shrinks its size. Both repair one path. Only the sort keeps an ordered suffix inside its input. An iterator over a heap is not a sorted drain.

## Template implementation, tested range drive

The active prefix must already be a max heap, and its children must remain heaps after the root replacement. [Construction](bottom-up-heap-construction.md) establishes that state. The exact compiled drive method is:

```java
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
```

This method belongs to the linked library; its private counter, sink, swap and frame helpers are supplied there. [HeapBoundary](../07-sorting-algorithms/src/main/java/atlas/sorting/HeapBoundary.java) supplies the complete offset-aware implementation, counters and validation. `sink` must never examine the finished suffix.

## Why the result is safe

At each step the old root dominates every active value by transitivity along tree paths. It can be fixed immediately before all previously removed maxima. Moving the boundary first excludes it from repair. Sink changes only active values and re-establishes heap order. The new suffix remains ascending and dominates the active prefix. Size decreases, so extraction terminates.

For heap `[7,3,4,1,2]`, moving 7 to the end leaves `[2,3,4,1 | 7]`. The larger child 4 is promoted, producing `[4,3,2,1 | 7]`. The next extraction produces `[3,1,2 | 4,7]`. The [worked ledger](../worked-examples/heap-boundary-ledger.md) follows every boundary.

## Cost and useful partial drains

One removal costs O(log active) time, with O(1) iterative repair state. A full drain is worst-case O(n log n). Build then extract k maxima costs O(n + k log n) time and can avoid a full sort. Storing those k outputs separately costs O(k) output space; keeping them in the input suffix does not. A max heap produces largest-first values when returned, but ascending order when fixed from right to left.

A dynamic priority queue may accept new values between polls. Its output is an order of current extrema, not necessarily a globally descending sequence if later arrivals are larger. [Stone reduction](../solutions/stone-reduction-1046.md) needs that dynamic behavior. [Bounded selection](../solutions/bounded-selection-215.md) discards values outside a retained frontier instead of extracting all of them.

## Failure conditions and alternatives

A median is not available merely from a max root. Arbitrary rank and arbitrary key deletion need more state or different structures. Monotonic changes of a sorted eligibility boundary are separate from heap repair, as [IPO](../solutions/capital-frontier-502.md) demonstrates. Greedy project choice needs an exchange argument, not merely a heap.

Do not poll an empty queue. Do not assume stable order among ties. Do not skip the larger-child comparison. Compare full sorting when all answers will be consumed, a sorted list for repeated indexed ranks, and quickselect for one batch rank. Practice the Easy/Medium/Hard [frontier set](../problem-sets/heap-frontier-practice.md), then explain why the heap prefix can be unsorted while every extracted maximum is correct.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
