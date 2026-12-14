# Two Heaps and Lazy Deletion

[Repository root](../README.md) | [Sliding Window](../10-sliding-window/README.md)

![Diagram: Two Heaps and Lazy Deletion pattern](../10-sliding-window/diagrams/two-heaps-lazy-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Lower half: max-heap"] --> B
 B["Upper half: min-heap"] --> C
 C["Leaving value: write it in a table"] --> D
 D["Discard stale tops, then balance"] --> E
 E["Read the median at the edge"]
```

</details>

[Editable diagram](../10-sliding-window/diagrams/two-heaps-lazy-pattern.mmd).

## When this pattern fits

Use it when a window or a stream needs the middle value, or another value by rank, and values must leave in arbitrary order. A heap cannot remove an inner value cheaply, so the removal is delayed. The lesson that applies is [Sliding Window Median](../10-sliding-window/notes/19-sliding-window-median.md). The row also maps this technique to a later heap-chapter row, 20.14, and that guide is not finished: this page is reviewed for row 10.19 only.

## The rule

Split the live values into a lower half in a max-heap and an upper half in a min-heap, with the lower half holding the extra value when the count is odd. Add a value to the half it belongs to. To remove a value, note which half holds it, lower the live size of that half and add the value to a table of pending removals. Discard any top whose value is pending. Then move one value across the edge if the live sizes are off. The median is the top of the lower half, or the mean of both tops. The [proof page](../10-sliding-window/explanations/sliding-median-proof.md) gives the invariants and the [ledger](../10-sliding-window/worked-examples/sliding-median-ledger.md) a full trace.

## Template implementation

This is the complete tested class, copied as written. It has no package line, so it can be dropped into a scratch folder and compiled alone.

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;

/** Sliding window medians with a max-heap for the lower half, a min-heap for the upper half and lazy deletion. */
public final class TwoHeapsLazyMedian {
    private TwoHeapsLazyMedian() { }

    /** Every window median, plus how much lazy work the run did. */
    public record Trace(List<Double> medians, int discarded, int moves, int maxEntries) {
        public Trace {
            medians = List.copyOf(medians);
            if (discarded < 0 || moves < 0 || maxEntries < 0) throw new IllegalArgumentException("trace shape");
        }
    }

    private static final class Halves {
        final PriorityQueue<Integer> lo = new PriorityQueue<>(Collections.reverseOrder());
        final PriorityQueue<Integer> hi = new PriorityQueue<>();
        final Map<Integer, Integer> delayed = new HashMap<>();
        int loSize, hiSize, discarded, moves, maxEntries;

        void add(int num) {
            if (lo.isEmpty() || num <= lo.peek()) { lo.add(num); loSize++; } else { hi.add(num); hiSize++; }
            balance();
            maxEntries = Math.max(maxEntries, lo.size() + hi.size());
        }

        void remove(int num) {
            delayed.merge(num, 1, Integer::sum);
            if (num <= lo.peek()) {
                loSize--;
                if (num == lo.peek()) prune(lo);
            } else {
                hiSize--;
                if (num == hi.peek()) prune(hi);
            }
            balance();
        }

        void balance() {
            if (loSize > hiSize + 1) {
                hi.add(lo.poll()); loSize--; hiSize++; moves++;
                prune(lo);
            } else if (loSize < hiSize) {
                lo.add(hi.poll()); hiSize--; loSize++; moves++;
                prune(hi);
            }
        }

        void prune(PriorityQueue<Integer> heap) {
            while (!heap.isEmpty()) {
                int top = heap.peek();
                Integer owed = delayed.get(top);
                if (owed == null) break;
                heap.poll();
                discarded++;
                if (owed == 1) delayed.remove(top); else delayed.put(top, owed - 1);
            }
        }

        double median(int k) {
            return (k & 1) == 1 ? lo.peek() : ((long) lo.peek() + hi.peek()) / 2.0;
        }
    }

    /** Medians of every window of length k, with counters for the lazy work. */
    public static Trace trace(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        if (k < 1 || k > nums.length) throw new IllegalArgumentException("k must be between 1 and nums.length");
        Halves h = new Halves();
        List<Double> out = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            h.add(nums[i]);
            if (i >= k) h.remove(nums[i - k]);
            if (i >= k - 1) out.add(h.median(k));
        }
        return new Trace(out, h.discarded, h.moves, h.maxEntries);
    }

    public static double[] medians(int[] nums, int k) {
        return trace(nums, k).medians().stream().mapToDouble(Double::doubleValue).toArray();
    }
}
```

## Limits

A heap can hold stale entries, so the space is O(n) in the worst case and the time is O(n log n). It needs a total order on the values. The table counts copies, so duplicates work, but a value that is removed must have been added. It does not answer a query by an arbitrary rank without a change to the sizes. The [comparison page](../10-sliding-window/comparisons/sliding-median-heaps-versus-ordered-sets.md) sets it beside the ordered-set version, which has no stale entries.
