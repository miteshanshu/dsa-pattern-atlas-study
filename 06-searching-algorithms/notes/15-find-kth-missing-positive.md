# Find the missing rank without listing every absent value

[Searching](../README.md) | [Repository](../../README.md)

![Diagram: Find the missing rank without listing every absent value](../diagrams/15-find-kth-missing-positive.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Stored values 2 3 4 7 11"] --> B["Missing counts 1 1 1 3 6"]
 B --> C["Rank k is 5
First count at least 5 is index 4"]
 C --> D["Answer is k plus index
5 plus 4 is 9"]
```

</details>

The stored array is not the answer space. In [2,3,4,7,11], the missing positives start 1,5,6,8,9,10,12. I want the fifth missing value, 9, without walking through every positive integer. The exact source mapping is Binary Search on Missing Count.

## Prerequisites and input model

Read [binary search](02-binary-search.md), [lower bounds](05-lower-bound.md) and [upper bounds](06-upper-bound.md) and the [boundary pattern](../../patterns/searching-missing-count-boundary.md). The array must contain strictly increasing positive integers. Being merely sorted is not enough. Duplicates invalidate the rank formula. Stable indexed reads are assumed during a borrowed query.

The generic library accepts an empty array, all positive int values and a positive int rank k. It returns long, because even [1] with k=Integer.MAX_VALUE has answer 2147483648. Null is rejected. The checked snapshot copies before validating; bad order, duplicates, zero and negative values are rejected. The trusted functions advertise their full precondition and check only null and rank. They do not quietly spend linear time verifying order inside a claimed logarithmic query.

## Start with counting actual gaps

A literal baseline walks positive candidates and remembers how many were absent. It is useful as an independent small-input test oracle, but its work depends on the numeric answer. A better linear baseline walks stored values. If previous is 4 and the next stored value is 7, exactly two missing positives lie between them: 5 and 6. If the remaining rank fits this gap, return previous+remaining. Otherwise subtract the gap and move to 7. After the last stored value, every later integer is missing, so return previous+remaining directly.

The gap baseline takes O(n) time and constant state. It does not enumerate k missing numbers and does not allocate a set. The implementation keeps arithmetic in long before subtraction or addition. Empty input immediately returns k.

## Derive the count at one index

At index i, the interval 1 through a[i] contains a[i] positive integers. Exactly i+1 of them are stored because the values are strictly increasing and positive. Therefore missing(i)=a[i]-(i+1). Since a[i] itself is present, this counts missing positives both strictly below it and at or below it.

The difference between consecutive counts is a[i+1]-a[i]-1, which is nonnegative. Counts can be equal. For [2,3,4,7,11], they are [1,1,1,3,6]. Calling them strictly increasing would be wrong. This nondecreasing derived sequence is enough for a first-true search on missing(i)>=k. I need no allocated count array.

## Search the boundary, then reconstruct the value

Let b be the first real index with missing(b)>=k, or n if none exists. Search the half-open candidate interval [low, high), initially [0, n). If the middle count is below k, all earlier counts are also below k, so set low=middle+1. Otherwise the first qualifying index is no later than middle, so set high=middle. Each move strictly shrinks the width. high=n is a boundary, never an array element to read.

At termination low=high=b. All indices before b have count below k, and all real indices from b onward have count at least k. The answer is k+b. To prove it, if b>0 then a[b-1]-b<k, so a[b-1]<k+b. If b<n then a[b]-(b+1)>=k, so a[b]>=k+b+1. Exactly b stored values lie below k+b, and the value itself is not stored. The count of missing positives through it is therefore (k+b)-b=k. This also covers b=0 and b=n without accessing a[-1] or a[n].

The [three-probe ledger](../../worked-examples/kth-missing-five-probes.md) records the real half-open run. An inclusive-interval implementation can choose different middle indices and still be correct. Do not mix its stopping condition with this one.

## Complete original implementation

The snapshot owns its copy. A later edit to the caller's original array cannot change its answers. A caller mutating the source during copying can still prevent a coherent snapshot, so construction is not a synchronization mechanism. Ordinary queries keep constant state; trace queries retain immutable records of actual middle values and intervals.

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Selection among missing positives, not among stored values. */
public final class MissingPositiveSearch {
    private MissingPositiveSearch() { }
    public record Probe(int low, int high, int middle, int value,
                        long missingBefore, boolean enough) { }
    public record Trace(long answer, int insertionIndex, List<Probe> probes) {
        public Trace { probes = List.copyOf(probes); }
    }
    /** Owns a validated copy; later caller edits do not affect queries. */
    public static final class Snapshot {
        private final int[] values;
        private Snapshot(int[] source) {
            values = Objects.requireNonNull(source, "values").clone();
            validate(values);
        }
        public int size() { return values.length; }
        public long kth(int k) { return kthAssumingStrictPositive(values, k); }
        public long linear(int k) { return linearAssumingStrictPositive(values, k); }
        public Trace trace(int k) { return traceAssumingStrictPositive(values, k); }
    }
    /** O(n) validation and copy time, O(n) owned storage. Empty input is valid. */
    public static Snapshot snapshot(int[] values) { return new Snapshot(values); }

    /** O(log(n+1)) query, O(1) state. Caller promises stable strictly increasing positives. */
    public static long kthAssumingStrictPositive(int[] values, int k) {
        return search(values, k, null).answer();
    }
    /** O(log(n+1)) query and retained output; same trusted input precondition. */
    public static Trace traceAssumingStrictPositive(int[] values, int k) {
        List<Probe> probes = new ArrayList<>();
        return search(values, k, probes);
    }
    private static Trace search(int[] values, int k, List<Probe> probes) {
        requireQuery(values, k);
        int low = 0, high = values.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            int value = values[middle];
            long missing = (long) value - middle - 1;
            boolean enough = missing >= k;
            if (probes != null)
                probes.add(new Probe(low, high, middle, value, missing, enough));
            if (enough) high = middle;
            else low = middle + 1;
        }
        return new Trace((long) k + low, low, probes == null ? List.of() : probes);
    }
    /** O(n) gap-skipping baseline, O(1) state, independent of the numeric size of k. */
    public static long linearAssumingStrictPositive(int[] values, int k) {
        requireQuery(values, k);
        long remaining = k, previous = 0;
        for (int value : values) {
            long gap = (long) value - previous - 1;
            if (remaining <= gap) return previous + remaining;
            remaining -= gap;
            previous = value;
        }
        return previous + remaining;
    }
    private static void requireQuery(int[] values, int k) {
        Objects.requireNonNull(values, "values");
        if (k <= 0) throw new IllegalArgumentException("positive rank required");
    }
    private static void validate(int[] values) {
        int previous = 0;
        for (int value : values) {
            if (value <= previous)
                throw new IllegalArgumentException("strictly increasing positive values required");
            previous = value;
        }
    }
}
```

[Library](../src/main/java/atlas/searching/MissingPositiveSearch.java) | [Demo](../src/main/java/atlas/searching/MissingPositiveSearchDemo.java) | [Tests](../src/test/java/atlas/searching/MissingPositiveSearchTest.java)

From the repository root run `mvn -pl 06-searching-algorithms -am test`, then `java -cp 06-searching-algorithms/target/classes atlas.searching.MissingPositiveSearchDemo` with Java 17 or newer. The demo probes indices 2,4,3 with missing counts 1,6,3. It returns answer 9 and insertion index 4. Editing the original source then leaves the snapshot answer 9. Empty input with rank 3 returns 3; [1] with maximum int rank returns 2147483648.

## Complexity, arithmetic and failure conditions

For trusted stable input, binary queries take O(log(n+1)) time and O(1) auxiliary state. For n>0 there are at most floor(log2(n))+1 probes; empty input uses zero. The trace retains O(log(n+1)) value records, and its immutable list copy also has linear cost in the trace length. Snapshot construction costs O(n) time and O(n) owned storage, so one checked construction plus one query is O(n) overall. Repeated queries reuse that preparation. The linear baseline takes O(n) time and O(1) extra query state.

The answer is k+b, with positive int k and 0<=b<=n. Mathematical n<=Integer.MAX_VALUE makes k+n<=4294967294, safely inside long. The cast must precede arithmetic. No missing count or answer relies on int wraparound. The official 1539 domain is narrower and its answer is at most 2000, so its exact int signature is safe.

Reject duplicates rather than silently treating occurrence count as distinct count. Do not use exact count equality: the count can jump over k. Do not return the stored boundary value. Do not stop an inclusive loop merely because low==high before its last probe. Do not assume the answer lies below the final stored value. Do not use this sorted-index proof on an unsorted array.

## Practice and revision questions

[Verified practice](../../problem-sets/kth-missing-positive.md) focuses on official 1539 and separates related contracts. [Original solution](../../solutions/kth-missing-positive-1539.md) has the exact judge signature. [Comparison](../../comparisons/missing-positive-contracts.md) explains why missing-from-one and missing-after-a-given-origin differ. No unrelated Hard problem is added and no online acceptance is claimed.

Why can counts be flat? Consecutive stored values introduce no new missing positive. Why does binary search still work? The threshold predicate remains false then true. What does b count? Stored values before the selected absent value. Why does k+b work past the end? All n stored values shift the missing rank once, and every later value is absent. Why not validate in every query? Full validation is linear, so preparation and trusted search have different costs.

The six test methods cover all positive subsets of 1..12 including empty input, ranks 1..18, 5000 seeded full-int gap cases, exact probe intervals and boundary certificates, extreme ranks, plateaus, snapshot ownership, invalid contracts, 100000 consecutive values and official examples. The independent standalone harness checks 108284 cases by enumerating missing values rather than reusing the binary formula. Input remains unchanged.

## Sources and next work

Source ledger records official contracts, invariant references and rejected secondary errors. Earlier square-root and matrix lessons remain separate. Only this final Searching source row can add coverage here. Later Sorting work is not completed by a reusable binary-search pattern.
