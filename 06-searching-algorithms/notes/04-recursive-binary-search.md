# Return the answer from a smaller candidate interval

[Searching Algorithms](../README.md) · [Repository](../../README.md)

I do not treat recursion as a different search rule. The sorted-order argument still removes one half. What changes is where the unfinished work lives. A parent call waits for a child call, and must return the child's answer unchanged. Forget that return and the search can find the right element internally while its public result is wrong.


![Diagram: Return the answer from a smaller candidate interval](../diagrams/04-recursive-binary-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    N0["Selected sorted range"]
    N1["Closed helper: low and high"]
    N2["Empty interval? Return minus one"]
    N3["Otherwise probe safe middle"]
    N4["Equal? Return original index"]
    N5["Otherwise return one smaller child"]
    N6["Parent returns child answer"]
    N0 --> N1
    N1 --> N2
    N2 --> N3
    N3 --> N4
    N4 --> N5
    N5 --> N6
```

</details>

## Contract and prerequisites

Read [Binary Search](02-binary-search.md), [Iterative Binary Search](03-iterative-binary-search.md) and the recursion chapter first. A call frame stores one invocation's parameters and local variables. The selected input range is `[from,to)`, with `0 <= from <= to <= values.length`. Only that range must be nondecreasing. Values outside it may be unordered. The array must remain stable while the search runs.

Return an original array index containing the target, or `-1` if none exists in the selected range. Equal values are allowed; no first or last occurrence is promised. Empty selected ranges are valid. Null fails with `NullPointerException`, invalid public ranges with `IndexOutOfBoundsException`. There is no sort, slice or input mutation. An unvalidated call assumes sorted order. `checked` verifies it before searching.

## Start with the baseline

A sequential scan checks each selected element until it matches, then returns its original index. It uses constant extra space and needs no sortedness. Its worst-case work is linear in selected length. This is the independent correctness oracle in the tests. Do not sort a one-off unsorted input merely to call binary search unless that preprocessing and changed coordinate system are part of the actual task.

## A recursive state and two stopping cases

The closed helper owns `[low,high]`. If a match exists in the original range, at least one match is still inside that interval. First test `low > high`. That means no candidate remains, so return `-1` without reading the array. Otherwise choose `middle = low + (high-low)/2` and read its value. Equality is the other base case: return the index immediately.

If the middle value is less than target, every position through middle is too small. Return the result of searching `[middle+1,high]`. If it is larger, every position from middle onward is too large. Return the result of `[low,middle-1]`. Both recursive branches exclude the already disproved midpoint.

## Proof of progress and correctness

On entry, all live indices are inside the selected range. The empty base is checked before access. The distance midpoint lies between live endpoints. In a nonempty interval of length `m`, either child has at most `floor(m/2)` positions, strictly fewer than `m`. Thus a nonnegative length decreases until a base case.

Equality returns a genuine matching position. On an unequal comparison, sorted order rules out the discarded side, so the recursive child retains every possible match. By induction on interval length, that child returns a valid matching index or proves its interval empty of matches. Returning its result carries the same conclusion back through each waiting caller. The root therefore fulfils the selected-range contract.

This is one recursive child, not two. A recurrence that adds two child searches describes a different algorithm. Calling both sides after an unequal comparison throws away the reason binary search is fast.

## Half-open recursive form

The second implementation owns `[low,high)`. Its empty base is `low == high`, its left child is `[low,middle)`, and its right child is `[middle+1,high)`. Equality still returns immediately. An exclusive high endpoint does not turn exact matching into lower bound. Mixing the closed empty test with half-open bounds can inspect index `to` or fail to terminate.

For nonnegative valid array endpoints, `high-low` fits in int. The distance midpoint avoids overflowing `low+high`. It is not a general formula for arbitrary signed numeric endpoints. The extreme-endpoint arithmetic test checks that distinction without allocating a billion-element array.

## Runnable Java

[Library](../src/main/java/atlas/searching/RecursiveBinarySearch.java), [demo](../src/main/java/atlas/searching/RecursiveBinarySearchDemo.java), [core tests](../src/test/java/atlas/searching/RecursiveBinarySearchTest.java) and [checked official wrapper](../src/main/java/atlas/searching/RecursiveBinarySearchJudge.java) are separate files. From the repository root run `mvn -B clean verify` with Java 17, then `java -cp 06-searching-algorithms/target/classes atlas.searching.RecursiveBinarySearchDemo`.

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Recursive any-match search. Only the selected half-open input range must be sorted. */
public final class RecursiveBinarySearch {
    private RecursiveBinarySearch() { }
    public enum Branch { LEFT, RIGHT, FOUND }
    /** One nonempty helper call. low/high are inclusive and depth starts at one. */
    public record Step(int low, int high, int middle, int value, int depth, Branch branch) { }
    /** A miss ends in exactly one empty helper call, which does not read the array. */
    public record Trace(int index, List<Step> steps, int emptyCalls) {
        public Trace { steps = List.copyOf(steps); }
        public int helperCalls() { return steps.size() + emptyCalls; }
    }
    public static int closed(int[] values, int from, int to, int target) {
        range(values, from, to);
        return closedCore(values, from, to - 1, target, 1, null);
    }
    public static int halfOpen(int[] values, int from, int to, int target) {
        range(values, from, to);
        return halfOpenCore(values, from, to, target);
    }
    /** This entry point checks order in linear time before the logarithmic search. */
    public static int checked(int[] values, int from, int to, int target) {
        range(values, from, to);
        for (int i = from; i < to - 1; i++) {
            if (values[i] > values[i + 1])
                throw new IllegalArgumentException("range must be nondecreasing");
        }
        return closedCore(values, from, to - 1, target, 1, null);
    }
    public static Trace inspect(int[] values, int from, int to, int target) {
        range(values, from, to);
        List<Step> steps = new ArrayList<>();
        int index = closedCore(values, from, to - 1, target, 1, steps);
        return new Trace(index, steps, index < 0 ? 1 : 0);
    }
    private static int closedCore(int[] a, int low, int high, int target,
                                  int depth, List<Step> steps) {
        if (low > high) return -1;
        int middle = low + (high - low) / 2;
        int value = a[middle];
        Branch branch = value == target ? Branch.FOUND : value < target ? Branch.RIGHT : Branch.LEFT;
        if (steps != null) steps.add(new Step(low, high, middle, value, depth, branch));
        if (value == target) return middle;
        if (value < target) return closedCore(a, middle + 1, high, target, depth + 1, steps);
        return closedCore(a, low, middle - 1, target, depth + 1, steps);
    }
    private static int halfOpenCore(int[] a, int low, int high, int target) {
        if (low == high) return -1;
        int middle = low + (high - low) / 2;
        if (a[middle] == target) return middle;
        if (a[middle] < target) return halfOpenCore(a, middle + 1, high, target);
        return halfOpenCore(a, low, middle, target);
    }
    private static void range(int[] values, int from, int to) {
        Objects.requireNonNull(values, "values");
        Objects.checkFromToIndex(from, to, values.length);
    }
}
```

## Count probes, calls and live frames separately

For nonempty selected length `m`, the worst-case number of middle-element probes is `floor(log2(m))+1`. A miss adds one empty-base helper call that reads no element. An empty initial range has zero probes and one helper call. A successful path with `p` probes has `p` helper calls; a miss has `p+1`. The wrapper is a separate constant amount of work.

At each level only one child is active, but its callers remain live while waiting. Ordinary recursion therefore uses `O(log(m+1))` additional stack space for nonempty growth, or `O(1)` at an empty input. Java source-level tail position is not a promise that frames disappear. Iteration avoids this recursive stack. No array is copied by these implementations. Slicing each recursive interval would add allocation and copying costs absent from this analysis.

`checked` scans up to `m-1` adjacent pairs before the search, so its total cost is `O(m+1)`, not logarithmic. `inspect` stores one immutable step per probe and copies its step list for ownership. Its diagnostic storage and copying are `O(log(m+1))`; it is not the constant-output ordinary search. The recorded depth starts at one for the first nonempty call. Empty calls are counted separately.

## Practice, failure cases and revision

[Practice](../../problem-sets/recursive-binary-search-practice.md) verifies 704 separately from the broader library contract. [Solutions](../../solutions/recursive-binary-search-704.md) contains an ordinary original submission. [Return propagation](../../patterns/recursive-binary-search-return-propagation.md), [frame trace](../../worked-examples/recursive-binary-search-frame-unwinding.md) and [comparison](../../comparisons/recursive-binary-search-calls-probes-and-iteration.md) develop different parts of the reasoning.

Test an empty range, a singleton hit and miss, absent values below and above all candidates, duplicates, extreme int values and an unsorted exterior around a sorted selected range. Missing the empty base can read an invalid index. Reusing middle in an unequal child can repeat the same singleton forever. Ignoring the child's return loses the answer. Adding a subarray offset twice corrupts coordinates. Never infer a first occurrence from any-match output.

Before an interview, explain why only one child is needed, prove its size decreases, trace a miss all the way through the empty call and distinguish probes from helper calls. State the sorted/stable precondition before claiming logarithmic search. Only source row 06.04 is covered here; later boundary and rotated-array rows remain separate work.
