# Keep a match, then ask whether a better endpoint exists

[Searching](../README.md) · [Repository](../../README.md)

In `[1,3,3,3,8,12]`, an ordinary search can return index three for target three. That proves presence, but not the first position. The required endpoints are one and three. Equality is useful evidence, not permission to stop.

The exact source mapping is Modified Binary Search. This note changes what happens after equality: save the matching index and continue toward the requested endpoint. It also compares that method with two insertion boundaries.


![Diagram: Keep a match, then ask whether a better endpoint exists](../diagrams/07-first-and-last-occurrence.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted selected range and target"] --> B["First search: save equality, continue left"]
 B --> C["No saved match means absent"]
 C --> D["Otherwise start last search from first"]
 D --> E["Last search: save equality, continue right"]
 E --> F["Return inclusive first and last indices"]
 F --> G["Count only after handling absence"]
```

</details>

## Recognition and the contract

Read [Binary Search](02-binary-search.md), [Lower Bound](05-lower-bound.md) and [Upper Bound](06-upper-bound.md). Look for first occurrence, last occurrence, an equal run or the number of copies of a target in sorted data. Sorted equal values form one contiguous block. That is the fact which lets an endpoint search discard half the remaining interval.

The library accepts an int array, a half-open selected range `[from,to)` and a long target. The range must be nondecreasing and stay unchanged during the call. It returns immutable `Matches(first,last)` with absolute inclusive endpoints. Absence is exactly `(-1,-1)`. The public pair constructor rejects reversed or mixed-negative endpoints and rejects Integer.MAX_VALUE as an endpoint, since no Java array can have that index. This also keeps count within int range. An empty range is absent. `count()` is zero for absence, otherwise `last-first+1`. Null throws NullPointerException. Invalid bounds throw IndexOutOfBoundsException. Search does not mutate the array. Only the selected range needs to be sorted.

A long target makes below-int and above-int comparisons explicit. No method searches for target plus one, so both int extremes and long extremes avoid increment overflow. A result index is not the same thing as an insertion position. Insertion boundaries range through to; a present last endpoint is strictly below to.

## Start with the full scan

Scan every selected index. Save the first matching index only once, and replace the last index on every match. Time is O(m), auxiliary space O(1), for selected length m. This baseline finds endpoints even without sorting, but an unsorted span may contain other values. Its span length then is not the number of matches. The Matches count convenience belongs to the sorted-input contract.

An ordinary binary search followed by walking left and right is another tempting baseline. It can find the endpoints, but all-equal input makes expansion linear. The logarithmic requirement in official 34 rules out that worst case.

## Save equality and continue left

Keep unknown candidates in `[low,high)` and saved equal to minus one until a match is seen. If the middle value is smaller, every earlier selected value is smaller, so set low to middle plus one. If the middle value is larger, every later value is larger, so set high to middle. On equality, save middle and set high to middle. The match is kept separately while the unknown interval looks strictly to its left.

The invariant is that saved is absent or a real match, and every possible improvement to it remains in the current interval. On equality, every discarded index at or to the right of middle cannot improve the saved first position. On a strict comparison, ordering proves that the discarded region cannot contain any match. Every update shortens the interval. At an empty interval, no better match remains, so saved is the first occurrence or absence.

## Continue right for the last position

The last search uses the same half-open interval, but equality saves middle and moves low to middle plus one. A saved match is now a fallback while possible later matches remain unknown. Strict greater-than moves high left; strict less-than moves low right. The same improvement invariant proves maximality and termination.

Once the first match is known, the second search can start there. No earlier index can improve the last endpoint. If no first match exists, return absence without a second search. This is an optimization of constants, not a different asymptotic bound.

## Java implementation

The [library](../src/main/java/atlas/searching/FirstLastOccurrence.java) includes direct endpoint search, a full scan, two insertion boundaries, checked order validation and an immutable trace. The [mapped pattern](../../patterns/modified-binary-search-first-last.md) gives the equality template and proof separately.

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Absolute inclusive endpoints inside a nondecreasing selected range. */
public final class FirstLastOccurrence {
    private FirstLastOccurrence() { }
    public record Matches(int first, int last) {
        public Matches {
            if (!((first == -1 && last == -1) || (first >= 0 && last >= first && last < Integer.MAX_VALUE)))
                throw new IllegalArgumentException("invalid endpoint pair");
        }
        public boolean found() { return first >= 0; }
        public int count() { return found() ? last - first + 1 : 0; }
    }
    public record Step(boolean seekingFirst, int low, int high, int middle, int saved) { }
    public record Trace(Matches matches, List<Step> steps) {
        public Trace {
            Objects.requireNonNull(matches, "matches");
            steps = List.copyOf(steps);
        }
    }
    public static Matches direct(int[] values, int from, int to, long target) {
        range(values, from, to);
        int first = endpoint(values, from, to, target, true, null);
        if (first == -1) return new Matches(-1, -1);
        return new Matches(first, endpoint(values, first, to, target, false, null));
    }
    /** Baseline also works on unsorted input, but then the span need not be all equal. */
    public static Matches linear(int[] values, int from, int to, long target) {
        range(values, from, to);
        int first = -1, last = -1;
        for (int i = from; i < to; i++) if (values[i] == target) {
            if (first == -1) first = i;
            last = i;
        }
        return new Matches(first, last);
    }
    public static Matches boundaries(int[] values, int from, int to, long target) {
        range(values, from, to);
        int low = from, high = to;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] >= target) high = middle;
            else low = middle + 1;
        }
        int first = low;
        if (first == to || values[first] != target) return new Matches(-1, -1);
        high = to;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] > target) high = middle;
            else low = middle + 1;
        }
        return new Matches(first, low - 1);
    }
    /** Order validation takes linear time in the selected length. */
    public static Matches checked(int[] values, int from, int to, long target) {
        range(values, from, to);
        for (int i = from; i < to - 1; i++) if (values[i] > values[i + 1])
            throw new IllegalArgumentException("range must be nondecreasing");
        return direct(values, from, to, target);
    }
    public static Trace inspect(int[] values, int from, int to, long target) {
        range(values, from, to);
        List<Step> steps = new ArrayList<>();
        int first = endpoint(values, from, to, target, true, steps);
        int last = first == -1 ? -1 : endpoint(values, first, to, target, false, steps);
        return new Trace(new Matches(first, last), steps);
    }
    private static int endpoint(int[] values, int low, int high, long target,
                                boolean first, List<Step> steps) {
        int saved = -1;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] == target) saved = middle;
            if (steps != null) steps.add(new Step(first, low, high, middle, saved));
            // Equality keeps a candidate, then searches for a better endpoint.
            if (values[middle] > target || (first && values[middle] == target)) high = middle;
            else low = middle + 1;
        }
        return saved;
    }
    private static void range(int[] values, int from, int to) {
        Objects.requireNonNull(values, "values");
        Objects.checkFromToIndex(from, to, values.length);
    }
}
```

## Dry run with a saved fallback

For `[1,3,3,3,8,12]` and target three, the first search starts at `[0,6)`. Middle three matches, so save three and keep `[0,3)`. Middle one matches, so save one and keep `[0,1)`. Middle zero is smaller, so low becomes one. The interval is empty and the saved first index is one.

The last search starts at `[1,6)`. Middle three matches, so save three and keep `[4,6)`. Middle five is larger, so high becomes five. Middle four is larger, so high becomes four. The interval closes with saved three. The [full trace](../../worked-examples/first-last-equality-and-saved-candidates.md) explains why discarding a saved match is safe.

For target four, comparisons close the first search without saving anything. An insertion point between three and eight is not an occurrence. The boundary alternative must test equality before converting boundaries to inclusive endpoints.

## Costs, edge cases and failures

Each endpoint search halves a nonnegative unknown interval. Two searches take O(log(m+1)) comparisons and O(1) auxiliary space. The plus one includes an empty selected range. A diagnostic trace stores O(log(m+1)) steps; the ordinary search does not allocate that history. Checked order validation costs O(m), making its total linear. It does not secretly sort the caller's data.

All equal values are an important case because equality must keep shrinking instead of stopping. Empty, single-item, absent-below, absent-between, absent-above and selected-range endpoints are separate cases. `low=middle` can repeat a one-element interval forever. `high=middle-1` mixes closed and half-open conventions and can discard an endpoint incorrectly. Reading `values[to]` is out of bounds.

Unsorted data breaks the discard proof. Sorting first changes positions and adds sorting cost. If original indices matter, sorting is not a repair of the same task. On a linked list, reaching middle is not constant-time, so the array cost argument does not transfer unchanged.

## Practice, revision and interview reasoning

[Verified practice](../../problem-sets/first-last-occurrence-practice.md) starts with Easy 2089 and then Medium 34. There is no artificial Hard problem added only to fill a difficulty label. [Separate solutions](../../solutions/first-last-34-and-2089.md) keep official index semantics clear. Only 06.07 adds source coverage here. Later source rows stay unfinished.

Why not return on equality? Because another equal value may be a better endpoint. Why save middle before excluding it? Because it remains the fallback if the remaining interval has no equal value. Why does the first endpoint search remain logarithmic on all-equal input? Equality still halves the interval. Can count be computed by last minus first plus one? Only under the contiguous-equal-block contract and after handling absence.

For revision, explain the saved-candidate invariant, both equality directions, strict interval shrinkage, inclusive endpoint versus exclusive boundary, checked-validation cost and the duplicate-expansion counterexample. Then run the [tests](../src/test/java/atlas/searching/FirstLastOccurrenceTest.java) and [demo](../src/main/java/atlas/searching/FirstLastOccurrenceDemo.java).
