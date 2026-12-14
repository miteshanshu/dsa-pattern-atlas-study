# Fixed-Size Sliding Window

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/01-fixed-size-sliding-window.md)

## Keep the overlap, replace the edges

I start by asking which positions belong to one answer. Here the answer always describes exactly k consecutive elements. When that block moves one position right, k-1 old positions remain. Only the old left position leaves and one new right position enters. Rebuilding everything ignores that overlap.

The source maps this row to running sum and frequency updates. A sum keeps one numeric total. A frequency table keeps how many live occurrences each value has. Both use the same boundary movement, but they answer different questions. The state must match the property the problem asks for.

This is a fixed-width scan, not a rule for choosing a variable left boundary. Negative values are allowed in the general numeric implementation. They do not change which positions are in a length-k block. I do not shrink a fixed window because its sum looks too large.

## Why this pattern exists

Suppose daily values are [1,2,1,3,-2,3] and every report covers three consecutive days. Rebuilding the four sums takes twelve additions. The first report needs three additions. After that, each report can reuse the old total, subtract one old value and add one new value. For a large width, that removes most repeated work.

A sum cannot tell whether a value is duplicated. The first block [1,2,1] has sum 4, two distinct values and one value occurring exactly once. A second state, positive frequencies, records those multiplicities. A plain set would lose the fact that another 1 remains when the first 1 leaves.

## Prerequisites and notation

Read [array traversal](../../04-arrays/notes/01-array-traversal.md), [hashing](../../08-hashing/README.md) and [complexity](../../02-time-and-space-complexity/README.md). The [earlier frequency ledger](../../08-hashing/patterns/fixed-window-frequency-ledger.md) is related, but this lesson derives both mapped mechanisms from fixed-width geometry.

The half-open interval [left,left+k) includes left and excludes left+k. Its length is k. For n positions and 1<=k<=n, valid starts are 0 through n-k, giving m=n-k+1 full windows. After a slide whose incoming index is right, the new block is [right-k+1,right+1). The outgoing index is right-k, not right-k+1.

## Start with rebuilding

For each valid start, add the next k values from zero. Every full window appears once, so the returned sequence is correct. There are m windows and k additions per window, giving Theta(m&#42;k) time. The sum needs constant working storage, while returning all m answers needs O(m) storage. The [recomputedSums method](../src/main/java/atlas/window/FixedWindow.java) is the executable baseline.

For frequency statistics, an independent slower baseline checks earlier equal positions to identify the first occurrence of a value, then counts all of its occurrences in the block. That avoids sharing the optimized map logic. It takes O(m&#42;k^2) worst-case time and O(m) output storage. It is a test baseline, not a scalable frequency implementation.

## Build once, then slide

Build the first k positions directly and record that first answer. For each right from k through n-1, subtract values[right-k], add values[right], then record the new sum. The shared k-1 values were never removed, so their contribution stays in the total.

For frequency state, decrease the outgoing value's count. Remove its key when the count reaches zero. Increase the incoming value's count. Only after both updates may the code inspect key count, sum or exactly-once count. The [frequency pattern](../patterns/fixed-frequency-updates.md) explains each transition.

## Why the scan is correct

After initialization, the sum and counts describe exactly [0,k). Assume they describe the old window before a slide. Removing one occurrence at right-k leaves precisely the shared k-1 positions. Adding the occurrence at right produces precisely [right-k+1,right+1). The sum changes by those same two contributions. Counts stay positive because zero keys are removed.

That proves state accuracy, but I still need coverage. The first observation has start 0. Every slide increases start by one, and the last has start n-k. Thus every legal full window is observed once, with no partial block and no skipped first or last answer. A maximum or count over those observations then reduces the correct set of candidates.

## Runnable standalone Java 17

This complete template returns every sum. It rejects null and nonpositive width. A width larger than the input gives an empty result because no full window exists. The [checked core](../src/main/java/atlas/window/FixedWindow.java) also returns immutable boundary/statistic records, independent baselines and a signed optional maximum.

```java
import java.util.Objects;

public final class WindowSums {
    private WindowSums() { }
    public static long[] sums(int[] values, int width) {
        Objects.requireNonNull(values, "values");
        if (width <= 0) throw new IllegalArgumentException("width must be positive");
        if (width > values.length) return new long[0];
        long[] answer = new long[values.length - width + 1];
        long sum = 0;
        for (int i = 0; i < width; i++) sum += values[i];
        answer[0] = sum;
        for (int right = width; right < values.length; right++) {
            sum -= values[right - width];
            sum += values[right];
            answer[right - width + 1] = sum;
        }
        return answer;
    }
}
```

The accumulator is long, and subtraction and addition are separate statements. Writing `sum += incoming - outgoing` with int operands can overflow during the subtraction before the long assignment sees it. [The sum pattern](../patterns/fixed-running-sum.md) shows an extreme-value counterexample.

## Dry run and actual execution

For [1,2,1,3,-2,3] with k=3, the sums are [4,6,2,4]. The first update removes 1 and adds 3, changing 4 to 6. The next removes 2 and adds -2, changing 6 to 2. The final removes 1 and adds 3, changing 2 to 4. [The complete ledger](../worked-examples/fixed-window-ledger.md) also traces distinct and exactly-once counts.

From the repository root, run `mvn -pl 10-sliding-window -am test`, then `java -cp 10-sliding-window/target/classes atlas.window.FixedWindowDemo`. The demo uses the checked core and prints the boundary records rather than only a final maximum.

```text
[4, 6, 2, 4]
Window[start=0, endExclusive=3, sum=4, distinct=2, singletons=1]
Window[start=1, endExclusive=4, sum=6, distinct=3, singletons=3]
Window[start=2, endExclusive=5, sum=2, distinct=3, singletons=3]
Window[start=3, endExclusive=6, sum=4, distinct=2, singletons=1]
Best distinct sum: OptionalLong[6]
```

## Costs, storage and ownership

For fitting width, building costs k insertions. The slides add n-k insertions and n-k removals. That is Theta(n) sum work, not m&#42;k work. Scalar working storage is O(1), plus O(m) returned sums. When k>n, this implementation returns after validation in O(1) time without scanning input.

The frequency scan is expected/amortized O(n) under ordinary HashMap dispersion and resizing behavior. It stores O(min(k,d)) live keys, where d is the number of distinct input values. Returning m immutable records adds O(m) storage. `List.copyOf` also creates a detached reference array, so snapshots are not free. The optional maximum retains no result sequence and needs only the map plus constant numeric state.

The array supplies the outgoing value by index. A true one-pass stream needs expiry order, usually a queue or ring buffer of k values. The frequency table alone does not remember that order. Inputs are not changed, but callers must keep them stable during a scan. The methods do not promise an atomic snapshot under concurrent writes.

## Recognition, alternatives and failure conditions

Look for a contiguous block with an exact supplied length, or a pattern whose length fixes the candidate substring length. Then ask whether the required state supports deletion. Sums and frequency counts do. A scalar maximum does not reveal the next maximum after it expires. Extra candidate state, such as a monotonic deque, solves a different state-maintenance problem.

[The comparison](../comparisons/fixed-width-prefix-and-validity.md) separates this scan from arbitrary-range prefix sums and variable-width validity. Sorting the values is not a harmless optimization because it changes which positions are consecutive. A subsequence is not a window. Negative values do not break fixed-width sums, though they can break a particular variable-width sum argument.

## Edge cases and common mistakes

A positive width on an empty array gives no output. Width 1 reports each element. Width n reports one block. Width larger than n gives no full block. Zero and negative widths are rejected. Equal outgoing and incoming values leave aggregate values unchanged after both updates, but boundaries still advance.

Do not initialize a signed maximum to zero when all eligible sums might be negative. The general `maximumDistinctSum` uses OptionalLong to distinguish no eligible window from zero and a negative optimum. Native 2461 has positive values and explicitly requires zero for no eligible window, so its contract is different. Do not copy its sentinel into the general method.

Common off-by-one bugs skip the first built window, emit during warmup, remove the next start instead of the old start, or stop before the last legal start. Frequency bugs keep zero keys, delete all copies when only one leaves, or confuse distinct values with values occurring once.

## Practice, revision and interview questions

The [practice route](../problem-sets/fixed-window-practice.md) has Easy 643, Medium 1343 and Medium 2461 with increasing hints and separate original solutions. Hard 239 is a state-selection contrast only here, not an implemented Hard solution. Later source rows remain unfinished even when a related practice problem appears in this lesson.

Can I name the observed interval, its outgoing index and the first complete state? Prove both accurate state and complete enumeration? Explain why negatives are allowed? Separate sum, distinct and exactly-once statistics? Count working storage, result storage and stream expiry storage separately? Explain why a max scalar cannot be updated by subtraction? Those questions test the reasoning behind the template.

## Visual reasoning

![Diagram: Fixed-Size Sliding Window](../diagrams/01-fixed-size-sliding-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Positive width k<br/>full blocks only"] --> B["Build first k<br/>contributions"]
 B --> C["Observe first block"]
 C --> D["For each incoming right<br/>expire position right-k"]
 D --> E["Add incoming value<br/>then observe full block"]
 E --> F["Repeat to last input<br/>every legal start once"]
```

</details>

[Editable diagram](../diagrams/01-fixed-size-sliding-window.mmd).
