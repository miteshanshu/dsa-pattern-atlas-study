# Maximum & Minimum Element

I do not need the whole input in sorted order to know its smallest and largest values. I need two values that still mean the right thing after each new position. If the answer also needs their original positions, the tie rule becomes part of that state.

This is source row 04.03, mapped to [Single-Pass Tracking](../../patterns/single-pass-tracking.md). The mapping is not Multiple Variable Tracking from the next source row. A few fields support this particular summary, but this note does not mark second-largest or smallest as reviewed.

## Purpose and prerequisites

Bounds answer range and threshold questions. They can also support a total with exclusions or a count that ignores every extreme occurrence. Those questions need different extra state. Knowing a minimum and maximum alone does not answer every array problem.

Read [Array Traversal](01-array-traversal.md), [for loops](../../01-programming-fundamentals/notes/04-for-loops.md), [linear complexity](../../02-time-and-space-complexity/notes/07-linear-complexity-o-n.md) and [method contracts](../../patterns/method-contracts.md). The useful starting point is a processed prefix, not a memorized loop.

## Exact contract and terminology

The input is a nonempty int array. Any int value is allowed, including both endpoints and duplicates. Neither method writes an input component. Null throws NullPointerException; an empty array throws IllegalArgumentException. There is no made-up minimum for an empty input.

The returned Snapshot contains the minimum value and its first original index, followed by the maximum value and its first original index. First means the lowest index among equal extreme occurrences. A singleton supplies both values and both indices. The returned record contains primitive fields, not a reference that exposes the input array.

Value extrema are unchanged by rearranging the same multiset. Their first original indices are not unchanged by rearrangement. Keep that distinction when deciding whether order matters.

## Baseline: separate the questions

A direct baseline scans for the minimum index, then scans for the maximum index. Start both indices at zero. Replace the minimum index only for a strictly smaller value, and replace the maximum index only for a strictly larger value. Equality keeps the earlier position.

This baseline already takes linear time and constant working space. It is not quadratic merely because it has two loops. Each loop visits n-1 later positions, and those counts add. It also leaves the input unchanged.

Sorting a copy could expose the extreme values, but sorting is unnecessary here. It creates an ordering that this answer does not request, and a sorted position is not automatically the first original position. Sorting the caller's actual array would also violate this method's ownership contract.

## Single-pass tracking

Seed both values from values[0] and both indices from zero. Before iteration i, the fields describe exactly positions zero through i-1. Read values[i]. A strict smaller comparison replaces the minimum value and its index together. A strict larger comparison replaces the maximum value and its index together. Every other field stays as it was.

The comparisons are separate in this implementation. That makes their fixed count clear. A carefully reasoned else-if variant can also work after correct nonempty seeding, but its comparison count is different. The mistake is not the mere existence of else-if. The mistake is overwriting a bound without establishing that the current value improves it.

For example, replacing the maximum with every value that is not a new minimum loses eight on input [8,1,3]. Three is neither a new minimum nor a new maximum. Both existing bounds should survive.

## Worked state trace

For [8,-4,8,-4,3], the returned answer is minimum -4 at index one and maximum 8 at index zero. Each read cell gives index and value. Each bound cell gives its value and first original index.

| Read | Min, first i | Max, first i |
|---|---|---|
| 0: 8, seed | 8 at 0 | 8 at 0 |
| 1: -4 | -4 at 1 | 8 at 0 |
| 2: 8 | -4 at 1 | 8 at 0 |
| 3: -4 | -4 at 1 | 8 at 0 |
| 4: 3 | -4 at 1 | 8 at 0 |

![Diagram: 03 maximum and minimum element](../diagrams/03-maximum-and-minimum-element.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 8, -4, 8, -4, 3<br/>Seed both values from index 0<br/>min 8 at 0; max 8 at 0"] --> B["Index 1: -4 is smaller<br/>min becomes -4 at 1<br/>max stays 8 at 0"]
 B --> C["Index 2: another 8<br/>Equality does not replace<br/>the first maximum at 0"]
 C --> D["Index 3: another -4<br/>Equality does not replace<br/>the first minimum at 1"]
 D --> E["Index 4: 3 changes neither bound<br/>Return min -4 at 1; max 8 at 0<br/>Input remains unchanged"]
 style E fill:#e5f2ed,stroke:#347568
```

</details>

[Editable first-index trace](../diagrams/03-maximum-and-minimum-element.mmd).

The two equal later extremes are not replacements. If the requirement were last occurrence instead, non-strict comparisons would be a deliberate contract change, not an interchangeable implementation detail.

## Complete compiled Java

```java
package atlas.arrays;

import java.util.Objects;

/** Read-only extrema with the first original index for each tied extreme. */
public final class ArrayExtremaTracker {
  private ArrayExtremaTracker() {}

  public record Snapshot(int minimum, int minimumIndex, int maximum, int maximumIndex) {}

  public static Snapshot separateScans(int[] values) {
    requireValues(values);
    int minimumIndex = 0;
    for (int i = 1; i < values.length; i++) {
      if (values[i] < values[minimumIndex]) minimumIndex = i;
    }
    int maximumIndex = 0;
    for (int i = 1; i < values.length; i++) {
      if (values[i] > values[maximumIndex]) maximumIndex = i;
    }
    return new Snapshot(values[minimumIndex], minimumIndex, values[maximumIndex], maximumIndex);
  }

  public static Snapshot singlePass(int[] values) {
    requireValues(values);
    int minimum = values[0];
    int maximum = values[0];
    int minimumIndex = 0;
    int maximumIndex = 0;
    for (int i = 1; i < values.length; i++) {
      if (values[i] < minimum) {
        minimum = values[i];
        minimumIndex = i;
      }
      if (values[i] > maximum) {
        maximum = values[i];
        maximumIndex = i;
      }
    }
    return new Snapshot(minimum, minimumIndex, maximum, maximumIndex);
  }

  private static void requireValues(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) throw new IllegalArgumentException("an extreme needs a value");
  }
}
```


[Canonical source](../src/main/java/atlas/arrays/ArrayExtremaTracker.java). [Tests](../src/test/java/atlas/arrays/ArrayExtremaTrackerTest.java). Run the module with `mvn -pl 04-arrays -am test` from the root. After compilation, `java -cp 04-arrays/target/classes atlas.arrays.ExtremaTrackingDemo` prints actual examples.

## Correctness and termination

Initialization is valid because position zero exists. One position is both the minimum and maximum of that one-position prefix, and its first index is zero.

Assume the fields describe all positions before i. If the new value is strictly below the old minimum, it is the new minimum and position i is its only occurrence in the enlarged prefix so far. Otherwise the old minimum remains valid. In particular, equality does not displace its earlier first occurrence. The maximum argument is symmetric. Updating a value and its matching index together preserves their correspondence.

The loop advances i once on each iteration. It reads no position outside the input and eventually reaches length. At exit the processed prefix is the full array, so all four returned fields satisfy the contract. No step writes the input. The argument assumes ordinary single-threaded access, not an atomic snapshot against concurrent external writes.

## Costs and limits

Both implementations take Theta(n) time, including best and worst cases for nonempty inputs. Each uses constant auxiliary space and returns one constant-size record. Both implementations perform exactly 2(n-1) value comparisons. The fused method removes a separate traversal, not a Big O factor or those comparisons. This is a source-level count, not a wall-clock benchmark.

Neither compiled method stops early. In the worst case an unread final value can still improve a bound, so a general exact algorithm needs linear worst-case work. A special certificate can settle the result earlier: after both int type endpoints have appeared, no later value can improve either bound or replace an earlier first index. These methods do not implement that shortcut. A sorted-input promise would be another different opportunity, but this contract has none.

The summary does not preserve second-largest values, all positions of an extreme, a distribution, or arbitrary range-query answers. Those need other state and other source rows. A first-index Snapshot also does not prove an allowed ordered difference exists between the minimum and maximum positions.

## Empty inputs, sentinels and common mistakes

Do not seed a maximum with zero unless a suitable input contract justifies it. Every actual value can be negative. Do not seed a minimum with zero for an all-positive input either. Seeding from a real first component handles the whole int domain after the nonempty check.

![Diagram: 03 zero is not a bound](../diagrams/03-zero-is-not-a-bound.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: -8, -2, -6<br/>Every actual value is negative"] --> B["Wrong seed: maximum 0<br/>No input value exceeds 0"]
 B --> C["Wrong answer stays 0<br/>It is not even in the input"]
 C -. "Restart with a real input seed" .-> D["Correct seed: first value -8<br/>Read -2: maximum becomes -2<br/>Read -6: keep -2"]
 D --> E["Correct maximum is -2<br/>First original index is 1"]
 style B fill:#fce9e7,stroke:#ca382f
 style C fill:#fce9e7,stroke:#ca382f
 style E fill:#e5f2ed,stroke:#347568
```

</details>

[Editable zero-seed counterexample](../diagrams/03-zero-is-not-a-bound.mmd).

Do not return a value with a stale index. Do not silently replace first occurrence with last occurrence. Do not sort the caller's storage when the method promises no writes. Do not assume a late value is a new maximum just because it was not a new minimum. Count output storage separately from an input copy that was never necessary.

## Practice and uses

Both verified exercises below are Easy. Their original explanations have hints, whole compiled solutions, proofs and separate diagrams.

- [Average Salary Excluding the Minimum and Maximum Salary](../../problem-sets/average-salary-excluding-the-minimum-and-maximum-salary.md) carries total, minimum and maximum. The three-pass baseline and fused implementation are both linear.
- [Count Elements With Strictly Smaller and Greater Elements](../../problem-sets/count-elements-with-strictly-smaller-and-greater-elements.md) counts occurrences strictly inside global bounds. One pass can retain both extreme multiplicities instead of rereading candidates.

The [comparison](../../comparisons/fused-tracking-vs-repeated-queries.md) separates fewer passes from less repeated work. Read it before calling every one-loop solution an asymptotic improvement.

## Tests and revision

The tests compare both methods with a sorted-copy value oracle and an independent first-index search. They enumerate 19530 nonempty small signed arrays, add 6000 seeded full-int arrays, and separately cover singleton, equal, negative, repeated endpoint and first/last-position extremes. Every call is checked for input preservation.

Before coding, state which prefix the variables summarize. Seed from a legal component. Give ties a rule. Keep each value and index together. Read every required position. Return only the information the summary actually preserves.

## Interview checks

Why is the baseline already linear? Its two scan lengths add instead of multiplying. Why does strict comparison keep the first extreme? An equal later value never replaces its index. Can an unknown final value be skipped? Usually not without a certificate. Seeing both int type endpoints already settles these extrema; neither compiled method uses that early-exit shortcut. Does one pass necessarily use less asymptotic space? No, both methods use constant state. Can two bounds answer an ordered-pair question? Not by themselves; the original positions and required order still matter.

## Related concepts

[Traversal](01-array-traversal.md) supplies prefix reasoning. [Insertion & Deletion](02-insertion-and-deletion.md) shows why reading input and changing it need different contracts. Continue with [Second Largest / Smallest](04-second-largest-smallest.md), whose separate state keeps the next distinct value or the next sorted occurrence. Its [comparison](../../comparisons/bounds-vs-ranked-state.md) shows why one global min/max pair cannot recover an interior rank. Later rows remain in the original source index.

[Arrays](../README.md) | [Repository root](../../README.md)
