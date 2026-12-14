# Balanced Ordered Sets

[Repository root](../README.md) | [Sliding Window](../10-sliding-window/README.md)

![Diagram: Balanced Ordered Sets pattern](../10-sliding-window/diagrams/balanced-ordered-sets-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Lower half: sorted map of counts"] --> B
 B["Upper half: sorted map of counts"] --> C
 C["Add and remove by key, exactly"] --> D
 D["Move one value across the edge"] --> E
 E["Read the median at the edge"]
```

</details>

[Editable diagram](../10-sliding-window/diagrams/balanced-ordered-sets-pattern.mmd).

## When this pattern fits

Use it when a window needs rank information and the language has a sorted map or a balanced set. Removal by key is exact, so no stale entries exist. The lesson that applies is [Sliding Window Median](../10-sliding-window/notes/19-sliding-window-median.md). The same idea appears in the practice solutions for [X-Sum II](../10-sliding-window/solutions/x-sum-large-3321.md) and [MK Average](../10-sliding-window/solutions/mk-average-1825.md), where the key is a pair or the parts are three instead of two.

## The rule

Keep each part as a sorted map from a value to its number of copies. Add a value to the part it belongs to and remove a leaving value from its part by key, dropping the key when its count reaches zero. Move one value across the edge when the sizes differ by more than allowed. Read the median from the last key of the lower part and the first key of the upper part. The invariants are the same as for the heaps, and the [proof page](../10-sliding-window/explanations/sliding-median-proof.md) covers both.

## Template implementation

This is the complete tested class, copied as written. It has no package line, so it can be dropped into a scratch folder and compiled alone.

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;

/** Sliding window medians with two ordered multisets, so every removal is exact and nothing is left behind. */
public final class OrderedMultisetMedian {
    private OrderedMultisetMedian() { }

    /** Every window median, plus how many elements moved between the halves and the most distinct keys held. */
    public record Trace(List<Double> medians, int moves, int maxDistinct) {
        public Trace {
            medians = List.copyOf(medians);
            if (moves < 0 || maxDistinct < 0) throw new IllegalArgumentException("trace shape");
        }
    }

    private static final class Halves {
        final TreeMap<Integer, Integer> lo = new TreeMap<>();
        final TreeMap<Integer, Integer> hi = new TreeMap<>();
        int loSize, hiSize, moves, maxDistinct;

        static void put(TreeMap<Integer, Integer> set, int num) {
            set.merge(num, 1, Integer::sum);
        }

        static void take(TreeMap<Integer, Integer> set, int num) {
            int left = set.get(num) - 1;
            if (left == 0) set.remove(num); else set.put(num, left);
        }

        void add(int num) {
            if (lo.isEmpty() || num <= lo.lastKey()) { put(lo, num); loSize++; } else { put(hi, num); hiSize++; }
            balance();
            maxDistinct = Math.max(maxDistinct, lo.size() + hi.size());
        }

        void remove(int num) {
            if (num <= lo.lastKey()) { take(lo, num); loSize--; } else { take(hi, num); hiSize--; }
            balance();
        }

        void balance() {
            if (loSize > hiSize + 1) {
                int top = lo.lastKey(); take(lo, top); put(hi, top); loSize--; hiSize++; moves++;
            } else if (loSize < hiSize) {
                int top = hi.firstKey(); take(hi, top); put(lo, top); hiSize--; loSize++; moves++;
            }
        }

        double median(int k) {
            return (k & 1) == 1 ? lo.lastKey() : ((long) lo.lastKey() + hi.firstKey()) / 2.0;
        }
    }

    /** Medians of every window of length k, with counters for the work between the halves. */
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
        return new Trace(out, h.moves, h.maxDistinct);
    }

    public static double[] medians(int[] nums, int k) {
        return trace(nums, k).medians().stream().mapToDouble(Double::doubleValue).toArray();
    }
}
```

## Limits

Each part holds at most the window size in live values, so the time is O(n log k) and the space is O(k). A sorted map is slower in practice than a heap by a constant factor. It needs a comparator that does not overflow, so never write `a - b` for integers. For a rank query by position inside a part, a plain map is not enough and a tree with subtree sizes is needed.
