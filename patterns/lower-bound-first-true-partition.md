# Search the false-to-true transition

[Main guide](../06-searching-algorithms/notes/05-lower-bound.md)

The mapped technique is First Position Satisfying a Monotonic Condition. I start by naming the ordered candidate domain and writing one boolean test. The domain contains elements `[from,to)`. The answer is a coordinate in `[from,to]`. Confusing those two ranges is the source of many sentinel reads.


![Diagram: Search the false-to-true transition](diagrams/lower-bound-first-true-partition.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Ordered finite domain"] --> B["Stable predicate: false prefix then true suffix"]
 B --> C["Known false positions before low"]
 C --> D["Unknown elements from low to high exclusive"]
 D --> E["Known true positions from high onward"]
 E --> F["Probe only real candidates, never endpoint sentinel"]
 F --> G["At convergence: unknown elements empty"]
 G --> H["Shared coordinate is first true or to"]
```

</details>

## Preconditions and recognition

For every candidate i and later candidate j, a true predicate at i must imply true at j. Empty prefixes and suffixes are allowed. The callback must describe the same relation across calls. A network API whose answer changes during the search, a random callback or a predicate with true-false-true gaps does not satisfy the contract. Side effects such as a call counter are fine only when they do not change the boolean result.

A sorted array is one way to obtain this order. A sequence of good versions followed by bad versions is another. With positive spells and potions sorted by strength, the product-at-least-threshold condition is false then true. Positivity matters: multiplying by a negative value reverses the order. Recognition needs that algebra, not only the word threshold.

## Template implementation

The complete [compiled LowerBound class](../06-searching-algorithms/src/main/java/atlas/searching/LowerBound.java) below includes the general `firstTrue` template and array specialisations. Its nonnegative endpoint contract permits a maximum-int exclusive endpoint without constructing endpoint plus one.

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.IntPredicate;

/** First true boundary. Selected arrays must be nondecreasing; callbacks must be stable F* T*. */
public final class LowerBound {
    private LowerBound() { }
    public record Step(int low, int high, int middle, boolean accepted) { }
    public record Trace(int index, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }
    /** Returns an absolute index in [from,to], including the exclusive to sentinel. */
    public static int iterative(int[] values, int from, int to, int target) {
        range(values, from, to);
        return firstTrue(from, to, i -> values[i] >= target);
    }
    public static int recursive(int[] values, int from, int to, int target) {
        range(values, from, to);
        return recurse(values, from, to, target);
    }
    public static int linear(int[] values, int from, int to, int target) {
        range(values, from, to);
        int i = from;
        while (i < to && values[i] < target) i++;
        return i;
    }
    /** Order validation is O(to-from), not part of a logarithmic claim. */
    public static int checked(int[] values, int from, int to, int target) {
        range(values, from, to);
        for (int i = from; i < to - 1; i++) {
            if (values[i] > values[i + 1])
                throw new IllegalArgumentException("range must be nondecreasing");
        }
        return firstTrue(from, to, i -> values[i] >= target);
    }
    /** Requires 0 <= from <= to. Never evaluates predicate at the to sentinel. */
    public static int firstTrue(int from, int to, IntPredicate predicate) {
        Objects.requireNonNull(predicate, "predicate");
        if (from < 0 || to < from) throw new IllegalArgumentException("invalid nonnegative interval");
        int low = from, high = to;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (predicate.test(middle)) high = middle;
            else low = middle + 1;
        }
        return low;
    }
    public static Trace inspect(int[] values, int from, int to, int target) {
        range(values, from, to);
        List<Step> steps = new ArrayList<>();
        int low = from, high = to;
        while (low < high) {
            int middle = low + (high - low) / 2;
            boolean accepted = values[middle] >= target;
            steps.add(new Step(low, high, middle, accepted));
            if (accepted) high = middle;
            else low = middle + 1;
        }
        return new Trace(low, steps);
    }
    private static int recurse(int[] values, int low, int high, int target) {
        if (low == high) return low;
        int middle = low + (high - low) / 2;
        if (values[middle] >= target) return recurse(values, low, middle, target);
        return recurse(values, middle + 1, high, target);
    }
    private static void range(int[] values, int from, int to) {
        Objects.requireNonNull(values, "values");
        Objects.checkFromToIndex(from, to, values.length);
    }
}
```

## Prove the excluded regions

Before each iteration, candidates before low fail and candidates at or after high pass, restricted to the original domain. The unknown elements are between them. On true, later positions cannot improve on middle, so high becomes middle. On false, monotonicity rules out every earlier position as well, so low becomes middle plus one. At termination the two excluded regions meet at the unique first-true boundary, or to if the true region is empty.

The virtual sentinel is a proof device and a result. The callback is never asked about it. `firstTrue(4,4,predicate)` returns four with no calls. For an all-false range it returns to, not minus one. A caller wanting membership must check the boundary is in range and then inspect equality separately.

## Worked boundary and failure modes

For values `[1,3,3,3,8,12]` and target three, booleans are false, true, true, true, true, true. Midpoints three and one both pass, so high moves to three then one. Midpoint zero fails, so low moves to one. The answer is one, not the first equal midpoint three. The [full trace](../worked-examples/lower-bound-boundary-convergence.md) also follows an all-false run.

Changing `>=` to `>` asks a different question, the first strict successor. Searching a decreasing true-prefix predicate requires reversing the meaning or changing the template. An equality predicate on sorted duplicates is generally false, then true, then false, so it is not the template's predicate. Search `>=` first and check equality afterward.

## Costs, alternatives and questions

Each probe halves unknown element count. The ordinary loop uses logarithmic predicate calls and constant auxiliary state. Multiply by callback cost. Verifying every callback answer to establish monotonicity costs linear calls and can cost more than the search. Do not pretend a few probes validate the whole input.

A scan is safer when no monotonic order exists. An equality search can stop early if any match is acceptable. Two pointers may answer many sorted queries together; sorting or batching has its own costs and coordinate requirements. A continuous root search has approximation and continuity questions absent from this finite boolean template. Related [practice](../problem-sets/lower-bound-practice.md) and [comparison](../comparisons/lower-bound-equality-and-predicate-search.md) keep these contracts separate.

For revision, prove middle is never the exclusive endpoint, show both branches shrink a singleton and explain why a returned to does not mean that predicate(to) was evaluated. If an API guarantees at least one true candidate, state that stronger fact rather than adding an unnecessary sentinel read.
