# Exponential bracketing followed by lower bound

[Lesson](../06-searching-algorithms/notes/12-search-in-infinite-sorted-array.md) · [Repository](../README.md)

![Diagram: Exponential bracketing followed by lower bound](diagrams/exponential-bracketing-then-lower-bound.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
A["Clue: sorted indexed source, unknown bound"] --> B["Predicate: END or value at least target"]
 B --> C["Expand while false; exclude proven prefix"]
 C --> D["First true remains in low..high"]
 D --> E["True mid keeps left half including mid"]
 E --> F["False mid discards through mid"]
 F --> G["Converged lower bound, then equality check"]
```

</details>

## Recognition and preconditions

Use this when indexed access is available, order is stable and monotone, but no useful upper index is supplied. The target induces a false-then-true predicate: a present value below target is false, while a value at least target or END is true. A finite true position must exist in the searchable domain. This condition is stronger than merely calling a collection infinite.

## Template implementation

The full compiled [UnknownSizeSearch](../06-searching-algorithms/src/main/java/atlas/searching/UnknownSizeSearch.java) is the template. lowerBound returns the first true position. firstIndexOf additionally checks equality. linearLowerBound is the baseline. trace exposes the actual expansion and binary probes without changing the search decisions. checkedArray is an optional O(n) snapshot/validation stage, not part of the O(log(p+2)) core bound.

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;

/** Stable nondecreasing indexed data of hidden finite length, at most MAX_VALUE. */
public final class UnknownSizeSearch {
    private UnknownSizeSearch() { }
    /** Present for 0 <= index < length; empty thereafter, including MAX_VALUE. */
    @FunctionalInterface public interface Reader { OptionalInt read(int index); }
    public record Probe(String phase, int low, int high, int index,
                        OptionalInt value) {
        public Probe { Objects.requireNonNull(value, "value"); }
    }
    public record Trace(int insertionIndex, List<Probe> probes) {
        public Trace { probes = List.copyOf(probes); }
    }

    /** First value >= target, or the hidden length. No whole-input validation. */
    public static int lowerBound(Reader reader, int target) {
        return search(reader, target, null);
    }
    public static Trace trace(Reader reader, int target) {
        List<Probe> probes = new ArrayList<>();
        int result = search(reader, target, probes);
        return new Trace(result, probes);
    }
    public static int firstIndexOf(Reader reader, int target) {
        int index = lowerBound(reader, target);
        OptionalInt value = read(reader, index);
        return value.isPresent() && value.getAsInt() == target ? index : -1;
    }
    private static int search(Reader reader, int target, List<Probe> probes) {
        Objects.requireNonNull(reader, "reader");
        int low = 0, high = 0;
        OptionalInt value = read(reader, 0);
        record(probes, "expand", low, high, high, value);
        if (atLeast(value, target)) return 0;
        low = 1; high = 1;
        while (true) {
            value = read(reader, high);
            record(probes, "expand", low, high, high, value);
            if (atLeast(value, target)) break;
            if (high == Integer.MAX_VALUE)
                throw new IllegalArgumentException("reader exceeds index domain");
            low = high + 1;
            high = high > Integer.MAX_VALUE / 2 ? Integer.MAX_VALUE : high * 2;
        }
        while (low < high) {
            int mid = low + (high - low) / 2;
            value = read(reader, mid);
            record(probes, "binary", low, high, mid, value);
            if (atLeast(value, target)) high = mid;
            else low = mid + 1;
        }
        return low;
    }
    /** O(p+1) reads, constant auxiliary space. */
    public static int linearLowerBound(Reader reader, int target) {
        Objects.requireNonNull(reader, "reader");
        for (long i = 0; i <= Integer.MAX_VALUE; i++)
            if (atLeast(read(reader, (int) i), target)) return (int) i;
        throw new IllegalArgumentException("reader exceeds index domain");
    }
    /** Defensive copy and complete order validation cost O(n) before any search. */
    public static Reader checkedArray(int[] values) {
        Objects.requireNonNull(values, "values");
        int[] copy = values.clone();
        for (int i = 1; i < copy.length; i++)
            if (copy[i - 1] > copy[i]) throw new IllegalArgumentException("not sorted");
        return index -> {
            if (index < 0) throw new IndexOutOfBoundsException(index);
            return index < copy.length ? OptionalInt.of(copy[index]) : OptionalInt.empty();
        };
    }
    private static boolean atLeast(OptionalInt value, int target) {
        return value.isEmpty() || value.getAsInt() >= target;
    }
    private static OptionalInt read(Reader reader, int index) {
        return Objects.requireNonNull(reader.read(index), "reader result");
    }
    private static void record(List<Probe> probes, String phase, int low,
                               int high, int index, OptionalInt value) {
        if (probes != null) probes.add(new Probe(phase, low, high, index, value));
    }
}
```

## Why both stages work

During expansion, an observed false at high proves every earlier index is false by order. The next low may therefore become high+1. Doubling moves the upper probe far enough to reach a finite true position in logarithmically many reads. Saturation preserves nonnegative indices at the machine limit.

After expansion, the first true position is in the inclusive interval low..high. Binary search keeps mid when true and discards through mid when false. low<high makes mid strictly smaller than high, so either assignment shrinks the interval. The returned index is the lower bound even across duplicates.

For values -1,0,3,5,9,12 and target 9, probes 0,1,2 are false and 4 is true. Search 3..4 probes 3 as false and returns 4. For target 2, probe 2 is true; the candidate is 2 and the exact-match check rejects value 3.

## Costs and variants

O(log(p+2)) reads and O(1) immediate working space assume indexed reads of constant cost. A trace needs logarithmic records. A genuinely infinite monotone function with an eventual crossing can use the same conceptual pattern, but this implementation deliberately uses bounded Java indices and a finite hidden reader. Galloping from a known nearby cursor is another variant, not implemented by pretending the source always starts at 0.

## Failure conditions and alternatives

An unsorted reader destroys the predicate. Missing entries followed by later present entries make END invalid. Mutable data can make the two phases disagree. A forward-only stream may need linear work to reach a probe. A sentinel colliding with data cannot distinguish END. Known length usually needs ordinary binary search, while linear scanning can be simpler for very small p. Interpolation uses distribution assumptions absent here.

## Practice and related patterns

Run the [local hidden-reader exercise and official second-phase tasks](../problem-sets/unknown-size-search-practice.md). Compare [known length and reader costs](../comparisons/unknown-size-bracketing-versus-known-length.md), then explain the [termination contract](../explanations/unknown-size-reader-and-termination.md). Later dedicated source rows remain unfinished.
