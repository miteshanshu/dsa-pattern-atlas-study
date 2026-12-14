# Find a boundary, not an arbitrary equal element

[Searching Algorithms](../README.md) · [Repository](../../README.md)

I need a different stopping rule when the answer is the first position that qualifies. An equal midpoint proves that one position works. It does not prove that an earlier position fails. Lower bound keeps searching toward the beginning until the false prefix and true suffix meet.


![Diagram: Find a boundary, not an arbitrary equal element](../diagrams/05-lower-bound.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Unknown elements: low to high exclusive"]
 N1["If low equals high: return boundary"]
 N2["Otherwise probe safe middle"]
 N3["True: high becomes middle, keeping candidate"]
 N4["False: low becomes middle plus one"]
 N5["Either update strictly shrinks unknown range"]
 N6["Repeat until false and true regions meet"]
 N0 --> N1
 N1 --> N2
 N2 --> N3
 N3 --> N4
 N4 --> N5
 N5 --> N6
```

</details>

## Contract and prerequisites

Read [Binary Search](02-binary-search.md), [Iterative Binary Search](03-iterative-binary-search.md) and [Recursive Binary Search](04-recursive-binary-search.md). For selected range `[from,to)`, return the smallest original index whose value is at least target. If every selected value is smaller, return `to`. That coordinate is a valid result, but it is not a readable selected element. Duplicates are allowed. The selected range must be nondecreasing and stable during the search. The exterior need not be sorted. No input is sorted, sliced or modified.

Public bounds require `0 <= from <= to <= values.length`. Null throws `NullPointerException`; bad array ranges throw `IndexOutOfBoundsException`. Empty ranges return their shared endpoint without probing. `checked` validates the selected order before searching and therefore has linear total cost. Fast methods assume that order; they do not diagnose every unsorted input.

## Begin with a scan

Walk from `from` while the index is below `to` and the value is smaller than target. Stop at the first qualifying value or the exclusive endpoint. Sortedness makes every skipped value false and every later value true. The scan takes up to the selected length in comparisons and constant auxiliary space. It is useful for tiny ranges and as a simple independent oracle. On arbitrary unsorted input it can still find a first qualifying position, but it does not prove that later values form a qualifying suffix.

## Recognise a monotonic condition

Write the actual yes/no question: `values[i] >= target`. Sorted nondecreasing values turn this into zero or more false answers followed by zero or more true answers. There may be no true answer, or no false answer. The pattern is not restricted to equality or stored arrays. A stable callback over an ordered finite integer domain can expose the same partition. The dedicated [first-true pattern](../../patterns/lower-bound-first-true-partition.md) derives that general contract.

A request for the first index, insertion coordinate or beginning of a qualifying suffix is a useful clue. It is not enough by itself. Prove that once the predicate is true, it stays true farther right. On `[7,1,8]` and target five, the predicate is true, false, true. Ordinary boundary elimination can return index two and miss index zero. Do not apply the pattern to that input merely because it asks for a first index.

## Keep the answer inside the boundary candidates

Maintain unknown elements `[low,high)`. The possible boundary coordinates are `[low,high]`, including high. Initially low is from and high is to. Every selected position before low is known false; every selected position at or after high is known true. Those assertions are vacuous at the initial endpoints. The endpoint to acts as a no-qualifying-element result, not a real true element that must be read.

When low is below high, choose `middle = low + (high-low)/2`. If the predicate is true, middle may be the first true, so set high to middle. All positions after middle are true by monotonicity. If false, every position through middle is false, so set low to middle plus one. Do not set high to middle minus one in this half-open state. That would discard a possible boundary. Do not return on equality when duplicates matter.

## Correctness and termination

The initial state includes every possible boundary coordinate. A true midpoint removes only coordinates strictly later than a known qualifying position; middle remains a candidate. A false midpoint removes only positions proved too small. Thus every update preserves the false-prefix/true-suffix invariant and the actual boundary. Middle lies inside the unknown element interval, so either update strictly reduces its nonnegative width. Eventually low equals high. The unknown interval is empty, all earlier selected positions are false and all later selected positions are true. The shared endpoint is exactly the contract's result.

For nonnegative int endpoints, high minus low is representable and middle is strictly below high. Middle plus one is at most the original to. This also works for a virtual domain ending at `Integer.MAX_VALUE`, without allocating that many elements. It is not a general signed-endpoint formula: an interval spanning negative and positive int extremes needs wider arithmetic or a different representation.

## Runnable Java

[Library](../src/main/java/atlas/searching/LowerBound.java), [checked official wrappers](../src/main/java/atlas/searching/LowerBoundJudge.java), [demo](../src/main/java/atlas/searching/LowerBoundDemo.java), [core tests](../src/test/java/atlas/searching/LowerBoundTest.java) and [wrapper tests](../src/test/java/atlas/searching/LowerBoundJudgeTest.java) are separate files. Run `mvn -B clean verify` with Java 17 from the root, then `java -cp 06-searching-algorithms/target/classes atlas.searching.LowerBoundDemo`.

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

## Costs and edge cases

Let m be selected length. Ordinary iteration uses constant auxiliary state. For m positive, the maximum number of predicate probes is `floor(log2(m))+1`, equivalently `ceil(log2(m+1))`. At each probe the larger remaining unknown interval has at most half the old length rounded down. The shortest path has `floor(log2(m+1))` probes. Unlike any-match search, equality does not create a constant-time early exit. Empty input has zero probes and constant wrapper work.

Array comparisons are constant time. If a callback costs C per call, include that cost rather than claiming all predicates run in logarithmic time. `recursive` makes one smaller child per probe and retains logarithmic stack, with one final empty-interval base call. `inspect` stores and copies a logarithmic step list. `checked` scans order first, so it costs `O(m+1)` overall. Finding an insertion coordinate does not insert an element; moving an array suffix can still take linear work.

Test all values equal, target below every value, target above every value, absent target between values, singletons, empty selected ranges, duplicates cut by selected endpoints, int extremes and unsorted exterior values. Check `index < to` before reading the result. Compare values directly, not by subtraction that can overflow.

## Practice and revision

[Numeric trace](../../worked-examples/lower-bound-boundary-convergence.md), [comparison](../../comparisons/lower-bound-equality-and-predicate-search.md), [verified practice](../../problem-sets/lower-bound-practice.md) and [separate solutions](../../solutions/lower-bound-35-278-and-2300.md) develop different parts. Only source row 06.05 gains coverage. Search Insert Position is used as practice without completing its later source row.

Explain why high may equal to, why true keeps middle, why false skips it and why equality cannot return immediately. Then derive the loop from the partition instead of memorising punctuation. Distinguish a first qualifying position from a membership answer, a last qualifying position and a count. If monotonicity or stable access is missing, choose a scan or establish a different useful order before searching.
