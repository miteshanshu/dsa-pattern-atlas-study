# Single-Pass Tracking

The useful question is what a processed prefix needs to remember. One loop is the result of a sufficient summary, not the reason the method is correct.

This guide supports source row 04.03, [Maximum & Minimum Element](../04-arrays/notes/03-maximum-and-minimum-element.md). It does not automatically complete every later pattern that also carries a few variables.

## Recognition signals and prerequisites

Try tracking when a small state can absorb the next value without revisiting earlier input. Typical answers are a total, an extreme, an extreme's first index, or the number of occurrences of current boundary values. The update rule must describe what those fields mean after each read.

Read [Linear Scan](linear-traversal.md), [method contracts](method-contracts.md) and [linear complexity](../02-time-and-space-complexity/notes/07-linear-complexity-o-n.md). A loop direction and a summary are different choices. A forward linear scan does not automatically have a useful constant-size summary for every requested output.

## State design before code

Write the final answer first. Values alone need fewer fields than values with first indices. A count of all strict interior occurrences needs more information than two final values if the input will not be reread. An average after two exclusions needs a total and a survivor count as well as bounds.

Then name the prefix exactly. In the extrema implementation, before reading index i, all four fields describe positions zero through i-1. That prefix is nonempty because initialization already admitted position zero. A tie preserves the existing index because the contract asks for the first occurrence.

Do not mix summaries for different prefixes. Do not let a value field describe the newly enlarged prefix while its index still describes the old one. The fields are one logical state, even though Java stores them in separate variables.

![Diagram: single pass tracking](diagrams/single-pass-tracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Name the exact answer<br/>Values only, first indices,<br/>a total or extreme counts?"] --> B["Define the processed-prefix state<br/>Seed it from a valid input<br/>or handle empty input separately"]
 B --> C["Read one original value<br/>Update every required field<br/>Keep the stated tie policy"]
 C --> D["Prove the new state summarizes<br/>the whole enlarged prefix"]
 D --> E{"Unread values remain?"}
 E -->|yes| C
 E -->|no| F["Finalize only the requested answer<br/>One pass is useful only when<br/>this state really is sufficient"]
 style F fill:#e5f2ed,stroke:#347568
```

</details>

[Editable state-design diagram](diagrams/single-pass-tracking.mmd).

This is the actual read-only method from [ArrayExtremaTracker](../04-arrays/src/main/java/atlas/arrays/ArrayExtremaTracker.java). It relies on that class's Snapshot and requireValues definitions. It is a method excerpt, not a standalone replacement for the whole class.

## Template implementation

```java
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
```

The source note embeds the full compilable class. Its real result for [8,-4,8,-4,3] is minimum -4 at one and maximum 8 at zero. The later equal values leave those first indices unchanged.

## Why the state is sufficient

Suppose the current minimum is truly the minimum of every admitted position. A new value can either beat it or fail to beat it. In the first case the new value becomes the minimum. In the second the old value remains the minimum. There is no third possibility requiring the full earlier array. A strict tie rule carries first-index metadata along with that proof.

This update is enough for extrema, but that does not prove it is enough for every task. Distinct second-largest requires more state and a precise duplicate policy. Producing a final label for every original position may require retained output, a second read, or a different data structure. An arbitrary historical range is not answered by one global pair of values.

## Extra state can replace a second pass

The [strict interior exercise](../problem-sets/count-elements-with-strictly-smaller-and-greater-elements.md) makes the trade clear. Two passes can first find global bounds, then count every value strictly between them. A one-pass final count instead keeps how often the current minimum and maximum occur. If a new minimum arrives, reset its count to one; earlier minimum values may now be interior. Equality increases the matching count. Do the corresponding maximum update independently.

At the end, unequal extreme values identify disjoint excluded sets. Their counts can be subtracted from n. If minimum equals maximum, the sets are the same whole input, so return zero before subtracting both. This extra invariant removes the need to reread input. It does not turn linear time into a smaller Big O class.

## Failure conditions and counterexamples

Initializing maximum to zero fails on [-8,-2,-6], whose real maximum is -2. Updating the maximum with every non-minimum fails on [8,1,3]. Replacing on equality changes first occurrence into last occurrence. Carrying just one global minimum and maximum says nothing about whether their positions satisfy a later-before-earlier restriction.

A scalar final interior count also does not imply immediate per-position classification. After an initial five, future values can make that five interior or leave it extreme. Compare full inputs [5,1,9] and [5,5,5]. An algorithm can delay the final scalar answer, but it cannot truthfully emit a permanent first-position label from the identical first value alone.

## Pass count, asymptotics and memory

Separate min/max scans and a fused scan are both Theta(n), with constant state and the same 2(n-1) source-level comparisons in the actual extrema code. Salary's separate total/min/max scans and fused version are also both linear. A quadratic repeated-witness search is a different baseline; replacing it with sufficient bounds really does change the worst-case class.

One pass does not mean constant space. A loop can build an n-element output or a growing set. Here the core Snapshot is constant size. Salary returns one double and strict interior returns one int. None of those methods copies or mutates the input.

## Correctness checklist and practice

State initialization, one-step preservation, loop progress and the exit condition. Explain why every returned field follows from the invariant. Verify null, empty, duplicates, negative values, extreme int values and input ownership under the actual method contract. Check oracle agreement without just comparing two implementations with the same possible bug.

[Average Salary](../problem-sets/average-salary-excluding-the-minimum-and-maximum-salary.md) adds a wide total and floating division. [Strict Interior Count](../problem-sets/count-elements-with-strictly-smaller-and-greater-elements.md) adds multiplicities and an all-equal case. The [comparison](../comparisons/fused-tracking-vs-repeated-queries.md) separates those tradeoffs.

## Revision and interview checks

What exact prefix does the state describe? Which future queries can it answer, and which information has it discarded? Does equality replace or preserve an index? Does one new value require resetting a counter or incrementing it? Is fewer passes being confused with less asymptotic work? What happens if future input changes the final bounds?

[Source note](../04-arrays/notes/03-maximum-and-minimum-element.md) | [Recognition guide](../PATTERN-RECOGNITION.md) | [Repository root](../README.md)
