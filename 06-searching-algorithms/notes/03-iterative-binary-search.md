# Iterative binary search is a sequence of justified boundary updates

[Searching](../README.md) · [Repository](../../README.md) · [Binary search](02-binary-search.md)

The loop is small, but each assignment makes a claim. Setting low to middle+1 says every earlier candidate is impossible. Setting high to middle-1 says every later candidate is impossible. I derive those updates from the interval rather than mixing lines from different templates.

Source 06.03 maps [Low-Mid-High Pointer Updates](../../patterns/low-mid-high-pointer-updates.md). This note turns that mapping into two complete exact-match loops, a range API, executable transition snapshots and boundary tests. The earlier binary-search introduction explains ordering. This row focuses on carrying the loop state correctly. Recursive search, lower bound and upper bound remain separate source rows.

## What problem the loop solves

Given a nondecreasing random-access array range and a target, return any matching original index inside that range, or -1. No insertion position is requested. A duplicate hit may be any equal occurrence. Values outside the selected range are irrelevant and need not be sorted.

This fits a sorted segment inside a larger array, repeated exact lookups, and interview tasks where stack allocation is unnecessary. Read [arrays](../../04-arrays/README.md), [complexity](../../02-time-and-space-complexity/README.md) and [binary search](02-binary-search.md) first. The range passed to every API is [from,to): from is included, to is excluded. The closed method converts that external range to internal candidates [from,to -1]. External API notation and internal loop notation need not be identical.

## Start with a scan

A linear scan checks each index from from to to -1. Its exhausted-prefix proof works even when the range is unsorted. A missing target takes m tests for range length m and O(1) auxiliary space. That is a useful baseline and the independent oracle in the tests.

Binary search improves the number of inspected positions only because order lets a failed middle comparison rule out more positions. Sorting secretly is not a free repair. It costs time, may change original coordinates, and changes the task if the caller needed an index into the existing array.

## Closed candidates and the invariant

Initially low=from and high=to -1. Before every iteration, every matching index in the selected range remains between low and high. This stronger form is easy to preserve because a strict comparison discards no equal value.

While low<=high, compute middle=low+(high-low)/2. If a[middle] equals target, return middle. If a[middle]<target, every selected position at or left of middle is also too small. Set low=middle+1. If a[middle]>target, every selected position at or right of middle is too large. Set high=middle-1. These are index movements, not arithmetic on the target value.

![Diagram: Closed candidate updates](../diagrams/03-iterative-binary-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
%%{init: {"themeVariables":{"fontSize":"24px"},"flowchart":{"padding":24,"wrappingWidth":320}}}%%
flowchart TD
 A["Closed candidates low..high"] --> B["If low exceeds high
Return minus one"]
 B --> C["Otherwise read the middle
low + half the distance"]
 C --> D["If middle value equals target
Return its original index"]
 D --> E["Otherwise discard one side
Too small: low = middle + 1
Too large: high = middle - 1"]
 E --> F["Repeat with fewer candidates
Every possible match remains"]
```

</details>

On each failed probe, the middle itself was disproved and leaves the interval. A nonempty interval therefore gets strictly shorter. If the loop exits, low>high and there are no candidates left. The invariant proves absence. Equality returns a valid matching index directly. Those are separate correctness and termination arguments.

## Trace actual values and original coordinates

Use [99,-8,-3,0,5,12,-99] with selected range [1,6). Only [-8,-3,0,5,12] must be sorted. For target 12, closed bounds start low 1, high 5. Middle 3 stores 0, so low becomes 4. Middle 4 stores 5, so low becomes 5. Middle 5 stores 12 and returns 5. The answer is not 4, the offset inside the selected range.

For target 4, the first step again moves low to 4. The next middle 4 stores 5, so high becomes 3. Now low 4>high 3 and the result is -1. Returning low 4 here would incorrectly report a match. The [worked trace](../../worked-examples/iterative-binary-search-range-transitions.md) records every before/after state, including empty, singleton and two-element ranges.

## A half-open loop answers the same exact-match question

The second method starts low=from, high=to and interprets candidates as [low, high). Its guard is low<high. Equality still returns immediately. A smaller middle value advances low=middle+1. A greater middle value sets high=middle, which excludes that index because high is already excluded.

This is not lower bound merely because high is exclusive. Lower-bound algorithms use a different postcondition and often keep searching after equality. Here an empty interval returns -1. On duplicate input the two methods can return different correct matching indices. For [2,2], the closed lower-middle method returns 0 and the half-open method returns 1. Compare the contract, not accidental equality of outputs.

## Runnable Java, range checks and snapshots

[IterativeBinarySearch.java](../src/main/java/atlas/searching/IterativeBinarySearch.java) is the exact compiled implementation below. `closed` and `halfOpen` assume only the selected range is nondecreasing and stable during the call. Null throws NullPointerException. Invalid bounds, including reversed bounds, throw IndexOutOfBoundsException through `Objects.checkFromToIndex`. Empty ranges at either endpoint are valid.

`checked` scans adjacent pairs in the selected range and rejects descending order with IllegalArgumentException. It does not reject arbitrary unsorted values outside the range. None of these methods sorts, copies or writes the input.

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Iterative exact-match search in a sorted, stable half-open input range. */
public final class IterativeBinarySearch {
    private IterativeBinarySearch() { }
    public enum Decision { LEFT, RIGHT, FOUND }
    /** Bounds are inclusive in this diagnostic closed-interval trace. */
    public record Step(int low, int high, int middle, int value,
                       Decision decision, int nextLow, int nextHigh) { }
    public record Trace(int index, List<Step> steps) {
        public Trace { steps = List.copyOf(steps); }
    }

    /** Range is [from,to). Values outside it need not be sorted. */
    public static int closed(int[] values, int from, int to, int target) {
        range(values, from, to);
        return closedCore(values, from, to, target, null);
    }

    /** Same any-match contract, but the live candidate interval excludes high. */
    public static int halfOpen(int[] values, int from, int to, int target) {
        range(values, from, to);
        int low = from, high = to;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] == target) return middle;
            if (values[middle] < target) low = middle + 1;
            else high = middle;
        }
        return -1;
    }

    /** Validation is linear in range length; other methods assume sorted order. */
    public static int checked(int[] values, int from, int to, int target) {
        range(values, from, to);
        for (int i = from; i < to - 1; i++) {
            if (values[i] > values[i + 1])
                throw new IllegalArgumentException("range must be nondecreasing");
        }
        return closedCore(values, from, to, target, null);
    }

    public static Trace inspect(int[] values, int from, int to, int target) {
        range(values, from, to);
        List<Step> steps = new ArrayList<>();
        return new Trace(closedCore(values, from, to, target, steps), steps);
    }

    private static int closedCore(int[] a, int from, int to, int target, List<Step> steps) {
        int low = from, high = to - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            int value = a[middle];
            if (value == target) {
                if (steps != null) steps.add(new Step(low, high, middle, value,
                        Decision.FOUND, low, high));
                return middle;
            }
            if (value < target) {
                int nextLow = middle + 1;
                if (steps != null) steps.add(new Step(low, high, middle, value,
                        Decision.RIGHT, nextLow, high));
                low = nextLow;
            } else {
                int nextHigh = middle - 1;
                if (steps != null) steps.add(new Step(low, high, middle, value,
                        Decision.LEFT, low, nextHigh));
                high = nextHigh;
            }
        }
        return -1;
    }

    private static void range(int[] values, int from, int to) {
        Objects.requireNonNull(values, "values");
        Objects.checkFromToIndex(from, to, values.length);
    }
}
```

`inspect` records closed-interval transitions. Each Step contains before bounds, middle, observed value, decision and after bounds. FOUND has unchanged after bounds because the method returns without another update. Records hold primitive snapshots, and Trace makes an immutable copy of the list. Changing the input later cannot change recorded values. This is diagnostic storage, not the constant-space core. Concurrent writes during search remain outside the contract.

The midpoint formula is safe under 0<=low<=high for closed candidates, or 0<=low<high<=length for half-open candidates. Its difference and result fit nonnegative index bounds. It is not a general guarantee for endpoints spanning the full signed-int domain. Compare values directly; subtracting a[middle]-target can overflow even when the midpoint is safe.

## Cost belongs to the method actually called

For m>0 candidates, either loop leaves at most floor(m/2) candidates after a failed probe. Repeated halving gives at most floor(log2 m)+1 probes. Empty ranges take zero probes. Best-case nonempty search finds the initial middle in one probe. Worst-case time is O(log(m+1)) with O(1) auxiliary space for `closed` and `halfOpen`.

A probe may perform both equality and less-than comparisons, so probe count is not an exact primitive-comparison count. `checked` adds a full range scan, making its total O(m+1) time, including the empty-range overhead. `inspect` stores O(log(m+1)) steps and copies their references on construction. Its total time remains logarithmic, but its storage does not stay constant. Range validation itself is constant time.

Iteration stores a fixed set of local indices. The recursive equivalent uses a chain of pending calls, ordinarily O(log(m+1)) stack space in Java. That does not mean recursion is incorrect or exponential. It is a different state-storage choice. A full recursive treatment belongs to the next source row.

## Where this pattern fits and fails

Use it when a failed middle comparison proves an entire side cannot match. Stable sorted values give that proof. Arbitrary order does not. In [3,1,2], target 3 can be discarded by an unjustified right move from middle 1. A rotated sorted array needs additional logic; it is not accepted just because most adjacent pairs are ordered.

If the task asks for the first duplicate, last duplicate, insertion point, feasible numeric boundary or smallest true predicate, state that postcondition before changing the loop. The [comparison](../../comparisons/iterative-search-interval-conventions.md) separates notation from answer semantics. The [pattern guide](../../patterns/low-mid-high-pointer-updates.md) derives updates and identifies the strict progress measure.

## Edge cases and common bugs

For [from,from), closed high=from-1 and half-open high=from, so neither reads an element. A singleton still gets one comparison. Two candidates expose low=middle bugs: with [1,3] and target 3, middle 0 repeats forever if low stays 0. Closed high=middle has a similar singleton failure after a greater comparison. Those updates can be correct in other algorithms only with a different invariant and progress rule.

Do not return low on an exact-match miss. Do not treat to as an included index. Do not accidentally subtract from a target at Integer.MIN_VALUE. Do not promise the first duplicate. Do not count an order-validation wrapper as logarithmic. A large index arithmetic test can check overflow without allocating a billion-element array, but it does not test such an allocation.

## Practice, validation and revision

[Verified practice](../../problem-sets/iterative-binary-search-practice.md) contains free Easy 704 Binary Search with increasing hints and a [separate original solution](../../solutions/iterative-binary-search-704.md). Medium and Hard headings are not padded with unrelated boundary tasks. Local checks do not establish online acceptance.

Tests compare both interval conventions to a scan over every selected range of ternary arrays through length seven. They check before/after bounds, discarded-match preservation, exact hit indices when unique, range isolation, immutable traces, official domains and integer extremes. The [demo](../src/main/java/atlas/searching/IterativeBinarySearchDemo.java) prints actual transitions for the examples above. Run `mvn -B clean verify`, then `java -cp 06-searching-algorithms/target/classes atlas.searching.IterativeBinarySearchDemo`.

Explain why low<=high includes a singleton. Derive why high=middle is correct only with an exclusive high in this exact-match pair. Identify the decreasing interval length. Explain why a half-open exact-match loop is not automatically lower bound. State which method allocates trace storage. Those answers matter more than memorising three pointer names.
