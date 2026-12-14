# Count Elements With Strictly Smaller and Greater Elements

[Official problem 2148](https://leetcode.com/problems/count-elements-with-strictly-smaller-and-greater-elements/), Easy. Count positions whose values have both a strictly smaller value and a strictly greater value somewhere in the array. The witnesses need not be adjacent or on different sides of the position.

Official length is 1 through 100. Values are between -100000 and 100000. Its examples are `[11,7,2,15]` giving two, and `[-3,3,3,90]` giving two. In the first, 11 and 7 qualify. In the second, each occurrence of 3 qualifies. Count occurrences, not distinct values.

## Required concepts and recognition

Start with [Maximum & Minimum Element](../04-arrays/notes/03-maximum-and-minimum-element.md), [traversal](../04-arrays/notes/01-array-traversal.md) and [Single-Pass Tracking](../patterns/single-pass-tracking.md). Understand strict comparison and the difference between a value and the number of positions holding that value.

The statement sounds like a separate search for each candidate. But a smaller witness exists exactly when the global minimum is smaller than the candidate. A greater witness exists exactly when the global maximum is greater. Those two summaries can replace repeated searches. For a one-pass final count, I also need the multiplicity of each boundary value.

This is not an ordered triple problem. Sorting is unnecessary for discovering two bounds, and a HashSet would lose the duplicate occurrences the result must count. If witnesses had to lie to the left and right, the global-bound equivalence would no longer be enough.

## Hints in increasing detail

1. For one candidate, what two facts must separate scans or one inner scan establish?
2. Which single value can witness every possible smaller-than condition? Which can witness every greater-than condition?
3. After finding the two global bounds, count values strictly between them in another pass.
4. To avoid that second pass, count occurrences of the current minimum and maximum while updating them. Reset a boundary count when a new boundary appears. Handle equal final bounds before subtracting both counts.

## Contract and ownership

All course methods are read-only, reject null with NullPointerException and accept the full signed int range. Empty arrays deliberately return zero, beyond the official nonempty contract. No sorting, input replacement or result array is hidden inside these implementations. The caller must not change the array concurrently.

A singleton has no strict witnesses. Two distinct values are both boundaries and also give zero. Equal values cannot witness strict comparisons for one another. A valid counted value must lie strictly between two distinct bounds.

## Approach 1, rescan for each candidate

For each position, inspect array values until both flags, smaller and greater, are true, or the inner scan ends. Increment once if both flags became true. The witnesses can be different positions and can occur in either order. The early break is safe only after both facts are established.

This direct method is useful for checking the statement literally. Its repeated searches are the cost to remove. It does not need arithmetic subtraction of values, so full signed endpoints are safe.

## Approach 2, bounds then count

Find minimum and maximum in one scan. In a second scan, count every occurrence satisfying minimum < value < maximum. This version is often the clearest choice. It separates discovering final boundaries from classifying positions against them. Two passes are still linear, and its final condition handles all-equal arrays naturally.

## Approach 3, boundary frequencies in one pass

Keep minimum, minimumCount, maximum and maximumCount for the consumed prefix. A new lower value resets minimumCount to one because no earlier position had that lower value. A value equal to the current minimum increments its count. Larger values do neither. Apply the symmetric rules independently for maximum.

At the end, if the two bounds differ, minimum positions and maximum positions form disjoint excluded groups. Subtract their counts from n. If the bounds are equal, every position belongs to both groups; return zero instead of double-subtracting. This extra state allows finalization after one scan. One pass is not automatically simpler than the two-pass version.

## Complete Java implementation

```java
package atlas.arrays;

import java.util.Objects;

/** Counts occurrences, not distinct values, with a strict smaller and greater witness. */
public final class InteriorCountPractice {
  private InteriorCountPractice() {}

  public static int countByRescanning(int[] values) {
    Objects.requireNonNull(values, "values");
    int result = 0;
    for (int candidate : values) {
      boolean smaller = false;
      boolean greater = false;
      for (int other : values) {
        if (other < candidate) smaller = true;
        if (other > candidate) greater = true;
        if (smaller && greater) break;
      }
      if (smaller && greater) result++;
    }
    return result;
  }

  public static int countWithTwoPasses(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) return 0;
    int minimum = values[0];
    int maximum = values[0];
    for (int i = 1; i < values.length; i++) {
      if (values[i] < minimum) minimum = values[i];
      if (values[i] > maximum) maximum = values[i];
    }
    int result = 0;
    for (int value : values) {
      if (minimum < value && value < maximum) result++;
    }
    return result;
  }

  public static int countElements(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) return 0;
    int minimum = values[0];
    int maximum = values[0];
    int minimumCount = 1;
    int maximumCount = 1;
    for (int i = 1; i < values.length; i++) {
      int value = values[i];
      if (value < minimum) {
        minimum = value;
        minimumCount = 1;
      } else if (value == minimum) {
        minimumCount++;
      }
      if (value > maximum) {
        maximum = value;
        maximumCount = 1;
      } else if (value == maximum) {
        maximumCount++;
      }
    }
    if (minimum == maximum) return 0;
    return values.length - minimumCount - maximumCount;
  }
}
```

All three approaches are in this exact [compiled class](../04-arrays/src/main/java/atlas/arrays/InteriorCountPractice.java). Run `mvn -pl 04-arrays -am test` from the repository root. [ExtremaTrackingDemo](../04-arrays/src/main/java/atlas/arrays/ExtremaTrackingDemo.java) prints the same official duplicate example through all three methods and also demonstrates all-equal and empty inputs.

## Why the equivalence is correct

If an array value smaller than x exists, the minimum is no greater than that witness and is therefore smaller than x. Conversely, if the minimum is smaller than x, the minimum's own position supplies the required witness. The same argument works for greater values using the maximum. Both conditions together are exactly minimum < x < maximum.

The rescan checks the original existence conditions directly for every occurrence. The two-pass method computes final bounds and applies the equivalent condition. In the one-pass method, initialization represents the first position with both boundary counts equal to one. Each update either extends an existing boundary's multiplicity, replaces a boundary with a newly seen value, or leaves that boundary unchanged. The prefix invariant therefore holds after each iteration. The index advances through every remaining position and terminates.

With distinct final bounds, a value fails the condition exactly when it equals one of those bounds. The groups do not overlap, so n-minimumCount-maximumCount is the answer. Equal bounds mean no strict witness exists anywhere and require the separate zero result.

## Detailed dry run

![Diagram: count elements with strictly smaller and greater elements](diagrams/count-elements-with-strictly-smaller-and-greater-elements.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: -3, 3, 3, 90<br/>Seed min -3 count 1<br/>max -3 count 1"] --> B["Read first 3<br/>min -3 count 1<br/>new max 3 count 1"]
 B --> C["Read second 3<br/>min -3 count 1<br/>max 3 count becomes 2"]
 C --> D["Read 90<br/>min -3 count 1<br/>new max 90 resets its count to 1"]
 D --> E["Four occurrences minus the two boundaries<br/>4 - 1 - 1 = 2<br/>Both 3s are strictly interior"]
 style E fill:#e5f2ed,stroke:#347568
```

</details>

[Editable diagram source](diagrams/count-elements-with-strictly-smaller-and-greater-elements.mmd). Both threes are positions to count. When 90 arrives, the old maximum of 3 and its count of two must be replaced by 90 with count one.

For `[11,7,2,15]`, the successive boundary summaries are `(11,1;11,1)`, `(7,1;11,1)`, `(2,1;11,1)` and `(2,1;15,1)`, where each pair is value,count. The final answer is 4-1-1, or two. The two-pass method instead classifies the original 11 and 7 directly between 2 and 15.

A provisional bound is not a final classification. In `[5,1,9]`, the first five eventually qualifies. In `[5,5,5]`, it never does. This is why the one-pass method tracks replaceable boundary summaries instead of irrevocably labeling each position as it arrives.

## The all-equal failure case

![Diagram: interior all equal is one boundary](diagrams/interior-all-equal-is-one-boundary.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 7, 7, 7<br/>Final min and max are both 7<br/>Each extreme counter is 3"] --> B["Wrong: subtract both counts<br/>3 - 3 - 3 = -3<br/>The same positions were excluded twice"]
 B -. "Use this finalization instead" .-> C["Correct: first check min equals max<br/>No strict smaller or greater witness exists<br/>Return 0"]
 style B fill:#fce9e7,stroke:#ca382f
 style C fill:#e5f2ed,stroke:#347568
```

</details>

[Editable diagram source](diagrams/interior-all-equal-is-one-boundary.mmd). The wrong negative result exposes overlapping excluded groups. The implementation tests equality before applying the disjoint-group subtraction.

The [salary practice](average-salary-excluding-the-minimum-and-maximum-salary.md) removes only one occurrence of each extreme. That is a different rule. Here `[2,2,10,10,6]` has one qualifying occurrence, six. Subtracting only two boundary positions would incorrectly count three.

## Complexity and choosing an approach

The rescan's worst case is Theta(n^2). All-equal input forces every candidate to inspect all n values without finding either strict witness. Early breaking does not improve that worst case. Its best case for growing nonempty inputs can be Theta(n), for example `[0,2,1,1,...]`: the two extreme candidates each scan all n positions, while each interior candidate finds both witnesses in the first two positions. The outer loop still visits n candidates.

The two-pass and frequency methods take Theta(n) time on every valid nonempty input. Each performs a constant number of constant-work iterations per position. Every method uses O(1) auxiliary state and returns one int. Empty course inputs take constant work. Frequency counts never exceed the array length. In the distinct-bound finalization, the two counts are disjoint and their sum is at most n, so the result calculation stays within int. No difference between full-range int values is computed.

Choose two passes when the direct predicate is easier to explain. Choose boundary frequencies when one input traversal matters and the four-variable invariant remains clear. Choose neither unchanged when the question requires nearest witnesses, ordered positions or answers for many subarrays. Those questions need other state and appear in their own source rows. Read the [comparison](../comparisons/fused-tracking-vs-repeated-queries.md).

## Edge cases and common mistakes

Test empty course input, singleton, pair, all-equal values, repeated minima/maxima, repeated interior values, increasing/decreasing arrays and signed endpoints. Reset a count on a new extreme. Increment on equality. Do not keep the old extreme's count, use non-strict inequalities, subtract just two positions, deduplicate the array, or forget the overlap case.

The two bound updates are independent. A first or equal-valued prefix may simultaneously describe both bounds. This is why the implementation separates the minimum and maximum update blocks rather than putting one entire block in the other's else branch.

## Verification and Java judge mapping

[Tests](../04-arrays/src/test/java/atlas/arrays/InteriorCountPracticeTest.java) check both official examples, duplicate-boundary resets, all-equal arrays, null, empty course input, singleton, pair and full-int values. An independent sorted-copy oracle skips the complete first and last equal-valued runs rather than copying the production boundary-frequency update logic.

All three methods are checked on all 19531 arrays of lengths zero through six over `{-2,-1,0,1,2}`, plus 5000 seeded full-int cases. Every method also runs on official maximum-length/range fixtures. Each successful result is followed by an unchanged-input assertion. These local checks do not claim an online accepted submission.

The actual Java judge method is `public int countElements(int[] nums)` in Solution. Remove the package declaration, rename the class to Solution, remove the private InteriorCountPractice constructor, and remove static from the countElements entry. Keep the Objects import. The method's parameter can stay named values; parameter spelling is not part of a Java method's type signature. The other static alternatives may remain. For a two-pass or rescan submission, rename that selected entry to countElements and omit the other method with that name so there is no duplicate signature. The complete course class is not an unchanged judge submission.

## Revision and interview checks

Can I prove the global-bound equivalence in both directions? Why are occurrences preserved? What resets when a new maximum arrives? Why does the all-equal case break plain subtraction? What extra state removes the second pass? Why can the baseline be linear on some inputs and still have quadratic worst-case time? If witnesses must have a positional order, I need to change the reasoning before changing the code.

[Source note](../04-arrays/notes/03-maximum-and-minimum-element.md) | [Tracking guide](../patterns/single-pass-tracking.md) | [Arrays](../04-arrays/README.md) | [Repository root](../README.md)
