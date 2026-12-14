# Find one minimum, then make one exchange

[Sorting Algorithms](../README.md) | [Repository](../../README.md)

![Diagram: Find one minimum, then make one exchange](../diagrams/02-selection-sort.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["4 2 3 1
Unfixed range starts at 0"] --> B["Scan indices 1, 2, 3
Remember minimum index 3"]
 B --> C["Swap indices 0 and 3
1 | 2 3 4"]
 C --> D["Scan suffix starting at 1
Minimum already at 1: no swap"]
 D --> E["Scan suffix starting at 2
Minimum already at 2: no swap"]
 E --> F["1 2 3 4
6 key comparisons, 1 swap"]
```

</details>

[Editable diagram](../diagrams/02-selection-sort.mmd) | [SVG](../diagrams/02-selection-sort.svg)

I do not move a value every time I see a smaller one. I remember the smallest value's index while scanning the whole remaining range. Only after the scan do I exchange it with the first unfixed position. That difference keeps the number of distant swaps small.

The PDF maps **Minimum Selection** and **In-place Swapping** to this row. [Minimum selection](../../patterns/minimum-selection-scan.md) proves which value belongs next. [In-place swapping](../../patterns/distant-swap-placement.md) explains what the exchange preserves, what it can break, and why fewer swaps do not imply fewer comparisons. Both guides are separate because finding a destination and moving values are different jobs.

## Recognition, scope and prerequisites

Use this model when repeatedly fixing the next smallest value, tracing a small comparison sort, or comparing data movement with scan cost. The sorted region grows from the left. I must be allowed to reorder the input. Read [array indexing](../../04-arrays/README.md), [loops](../../01-programming-fundamentals/README.md), [cost analysis](../../02-time-and-space-complexity/README.md) and [adjacent bubble passes](01-bubble-sort.md) first.

Minimum selection alone does not make this a good general-purpose sorter. Each next minimum still needs a linear scan. A large task asking for O(n log n) or O(n) needs something else. A small number of expensive record moves may make the comparison worth considering, but array int assignments are not automatically an expensive-storage workload. These notes make no machine-time promise.

## Start with an immediate-exchange baseline

For every i, compare each later value with values[i] and exchange immediately whenever it is smaller. Once the scan finishes, values[i] is the suffix minimum. Repeating fixes a sorted prefix and preserves the multiset. This is a valid simple exchange sort, not the one-exchange-per-pass selection implementation.

On [4,3,2,1], this baseline performs six comparisons and six swaps. Ordinary minimum selection performs the same six comparisons but only two swaps. The baseline is quadratic in both comparisons and worst-case swaps. Both use constant auxiliary state.

## Delay the exchange until the minimum is known

1. Let i mark the first unfixed index. Repeat while i < n-1.
2. Start minimum at i, so the candidate always names an actual suffix element.
3. Scan j from i+1 through n-1. On a strict smaller key, replace minimum with j.
4. After the scan, exchange i and minimum only when their indices differ.
5. Advance i. The remaining final singleton needs no scan.

Do not initialise the candidate key to zero. Positive suffixes may have no value below zero. Do not search the already fixed prefix. Do not exchange inside this minimum-finding loop. Keep strict `<` to select the first occurrence of a tied minimum. This tie rule by itself does not make distant swapping stable.

## Why it works and terminates

At the start of pass i, the prefix [0,i) is nondecreasing and every prefix value is at most every suffix value. The input's multiset is unchanged. Initially the prefix is empty, so the ordering conditions hold.

Before inner scan position j, minimum names a minimum of [i,j). Comparing the next value either keeps that minimum or replaces it with a smaller one. When j reaches n, minimum names a minimum of the entire remaining suffix. Exchanging it into i appends a value no smaller than the fixed prefix and no larger than any remaining suffix value. A swap preserves the values and their occurrence counts. Thus the outer invariant holds for i+1.

Every scan increments j and every completed pass increments i. Both are bounded by n. After n-1 passes the last suffix value is no smaller than the entire prefix, so the whole array is sorted. Empty and singleton arrays run no pass and do no element reads.

## Detailed dry run

For [4,2,3,1], pass i=0 starts minimum=0. j=1 sees 2<4, so minimum=1. j=2 sees 3<2 is false. j=3 sees 1<2, so minimum=3. Only now exchange positions 0 and 3, producing [1,2,3,4]. That pass made three comparisons and one swap.

Pass i=1 compares 3 and 4 with 2. minimum stays 1; no swap. Pass i=2 compares 4 with 3. minimum stays 2; no swap. Total is six comparisons, one swap, two array writes and three passes. Even though the first pass happened to finish sorting, later scans still run. See the [complete pass ledger](../../worked-examples/selection-prefix-ledger.md) and run the [demo](../src/main/java/atlas/sorting/MinimumSelectionDemo.java).

## Complete original Java 17 implementation

sort mutates the supplied array and returns counters. exchangeOnDiscovery is the baseline. swapItems exposes identity changes, while stableItems deliberately changes the movement rule. All reject null arrays. Item methods validate every entry before any writes. Integer comparisons use `<`, never subtraction, so signed extremes are safe.

```java
package atlas.sorting;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Ascending minimum selection. Counts key comparisons, real swaps and array writes. */
public final class MinimumSelection {
    private MinimumSelection() { }
    public static final int TRACE_LIMIT = 64;
    public record Stats(long comparisons, long swaps, long writes, int passes) { }
    public record Item(int key, String label) { }
    public record Pass(int fixedIndex, int minimumIndex, List<Integer> before,
                       List<Integer> after, long comparisons, boolean swapped) {
        public Pass { before = List.copyOf(before); after = List.copyOf(after); }
    }
    public record Trace(Stats stats, List<Pass> passes) {
        public Trace { passes = List.copyOf(passes); }
    }

    /** Immediate exchange baseline, not one-swap-per-pass selection. */
    public static Stats exchangeOnDiscovery(int[] values) {
        Objects.requireNonNull(values, "values");
        long comparisons = 0, swaps = 0;
        int passes = 0;
        for (int i = 0; i < values.length - 1; i++) {
            passes++;
            for (int j = i + 1; j < values.length; j++) {
                comparisons++;
                if (values[j] < values[i]) { exchange(values, i, j); swaps++; }
            }
        }
        return new Stats(comparisons, swaps, 2L * swaps, passes);
    }

    /** All int keys allowed. O(n^2) time on every order, O(1) auxiliary space. */
    public static Stats sort(int[] values) {
        Objects.requireNonNull(values, "values");
        return run(values, null);
    }

    /** One before/after snapshot per pass, O(n^2) retained output, not O(1). */
    public static Trace trace(int[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length > TRACE_LIMIT) throw new IllegalArgumentException("trace limit");
        List<Pass> passes = new ArrayList<>();
        return new Trace(run(values, passes), passes);
    }

    private static Stats run(int[] values, List<Pass> trace) {
        long comparisons = 0, swaps = 0;
        int passes = 0;
        for (int i = 0; i < values.length - 1; i++) {
            List<Integer> before = trace == null ? null : snapshot(values);
            int minimum = i;
            for (int j = i + 1; j < values.length; j++) {
                comparisons++;
                if (values[j] < values[minimum]) minimum = j;
            }
            boolean swapped = minimum != i;
            if (swapped) { exchange(values, i, minimum); swaps++; }
            passes++;
            if (trace != null) trace.add(new Pass(i, minimum, before, snapshot(values),
                    values.length - i - 1L, swapped));
        }
        return new Stats(comparisons, swaps, 2L * swaps, passes);
    }

    /** Strict ties keep the first minimum, but distant swapping is still unstable. */
    public static Stats swapItems(Item[] values) {
        checkItems(values);
        long comparisons = 0, swaps = 0;
        int passes = 0;
        for (int i = 0; i < values.length - 1; i++) {
            int minimum = i;
            for (int j = i + 1; j < values.length; j++) {
                comparisons++;
                if (values[j].key() < values[minimum].key()) minimum = j;
            }
            if (minimum != i) {
                Item item = values[i]; values[i] = values[minimum]; values[minimum] = item;
                swaps++;
            }
            passes++;
        }
        return new Stats(comparisons, swaps, 2L * swaps, passes);
    }

    /** Stable selection moves the first minimum across the intervening range by shifts. */
    public static Stats stableItems(Item[] values) {
        checkItems(values);
        long comparisons = 0, writes = 0;
        int passes = 0;
        for (int i = 0; i < values.length - 1; i++) {
            int minimum = i;
            for (int j = i + 1; j < values.length; j++) {
                comparisons++;
                if (values[j].key() < values[minimum].key()) minimum = j;
            }
            if (minimum != i) {
                Item selected = values[minimum];
                for (int j = minimum; j > i; j--) { values[j] = values[j - 1]; writes++; }
                values[i] = selected; writes++;
            }
            passes++;
        }
        return new Stats(comparisons, 0, writes, passes);
    }

    /** Small uninstrumented template; callers supply a nonnull array. */
    public static void sortWithoutCounters(int[] values) {
        for (int i = 0; i < values.length - 1; i++) {
            int minimum = i;
            for (int j = i + 1; j < values.length; j++) {
                if (values[j] < values[minimum]) minimum = j;
            }
            exchangeIfDifferent(values, i, minimum);
        }
    }

    /** Both indices must be in range; equal indices need no array writes. */
    public static void exchangeIfDifferent(int[] values, int i, int minimum) {
        if (minimum != i) {
            int old = values[i];
            values[i] = values[minimum];
            values[minimum] = old;
        }
    }

    private static void checkItems(Item[] values) {
        Objects.requireNonNull(values, "values");
        for (Item value : values) Objects.requireNonNull(value, "item");
    }
    private static List<Integer> snapshot(int[] values) {
        List<Integer> copy = new ArrayList<>(values.length);
        for (int value : values) copy.add(value);
        return copy;
    }
    private static void exchange(int[] values, int a, int b) {
        int old = values[a]; values[a] = values[b]; values[b] = old;
    }
}
```

## Exact work, including the costs hidden by a trace

The inner loop performs (n-1)+(n-2)+...+1 = n(n-1)/2 key comparisons. This is exact on sorted, reversed, duplicate-heavy and arbitrary input. Best, average and worst asymptotic time are all Theta(n^2) for this implementation. A guarded swap may occur at most once per pass, so there are at most max(0,n-1) swaps and twice as many array-slot writes. A temporary local assignment is not an array write in this cost model.

[2,3,4,1] needs three swaps, reaching the n-1 bound. [4,3,2,1] needs only two, so reversed input does not maximise guarded swaps. Sorted and all-equal arrays need no writes, but still need every comparison. Use long before multiplying n(n-1); n=65537 already gives 2147516416 comparisons, beyond int. That formula boundary is checked without running a billion-comparison experiment.

Ordinary sorting uses O(1) auxiliary space. trace stores a full before/after snapshot for each outer pass, so it needs Theta(n^2) retained integer entries and copying work, plus its quadratic scans. It is capped at 64 values and rejects larger arrays before writes. Pass lists and both snapshot lists are immutable copies. This is pass-level tracing, not a claimed record of every inner comparison. The ledger expands the scan decisions separately.

stableItems also uses constant auxiliary state, but may shift a quadratic number of slots. It uses zero swaps because it does not exchange pairs. Its writes equal the number of shifts plus one selected-item placement for each displaced pass. Those shifts equal strict inversion count when the first minimum is selected. The ordinary swapping version does not have that inversion-to-swap equality.

## Equal values and failure conditions

[2A,2B,1C] becomes [1C,2B,2A] after one distant exchange. Strict ties never swapped A directly with B, yet their order reversed. Stable selection instead removes 1C, shifts 2A and 2B one slot right and inserts 1C, producing [1C,2A,2B]. The stable variant trades away the linear-write bound. [Movement comparison](../../comparisons/selection-scans-swaps-and-stability.md) works through both.

A no-swap pass is not a valid early-stop certificate. [1,3,2] has its first minimum already at the front, but the suffix is unsorted. Bubble's no-adjacent-swap proof does not apply to selection's one candidate exchange. Sorting also destroys original positions unless I keep a copy, as in Height Checker.

## Practice and revision

[Practice](../../problem-sets/selection-sort-practice.md) gives verified Easy 1051, Medium 215 and Hard 41 contracts, increasing hints and separate original solutions. Only the Easy solution uses selection sort directly. Medium uses its bounded key domain; Hard uses value-to-index placement. These are deliberate failure checks for assuming every task mentioning selection or swapping needs selection sort. No online acceptance or personal solve is claimed.

Before moving on, explain both invariants, why the final singleton is automatic, why a no-swap pass cannot stop, and why the identity counterexample defeats stability. Derive comparisons, swaps and array writes separately. What changes if stable order is mandatory? What if only a kth value is wanted? What if the array cannot be mutated? Answer from the contract before choosing a pattern.

## Related material and evidence

[Adjacent exchanges](../../patterns/adjacent-exchange-repair.md) preserve order differently. [Repeated passes](../../patterns/repeated-sorting-passes.md) settle a suffix rather than this prefix. [Arrays](../../04-arrays/README.md) explain indexed storage. The later insertion, heap and partition-based source rows remain unfinished; mentioning alternatives here does not complete them.

Research ledger records academic invariants, independent stability analysis, community swap/write distinctions and exact native practice contracts. It also qualifies different loop counts and rejects a printed comparison-formula typo instead of copying it.
