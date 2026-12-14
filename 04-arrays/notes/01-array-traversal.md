# Array Traversal

## Central idea

A scan becomes useful when its state answers the next question without rereading everything. Direction is part of that choice. A forward scan naturally exposes a processed prefix. A reverse scan naturally exposes a processed suffix.

I do not choose the loop first. I ask what the next output needs to know, which original values remain available, and whether a current answer is already final. This note uses a balance index and greatest-on-the-right replacements to make those decisions concrete.

## Why this concept exists

Many array problems repeat nearly the same work for adjacent positions. Summing both sides separately for every candidate repeats additions. Searching the whole right suffix for every output repeats comparisons. A small proven summary can remove that repetition without changing the required result.

A reverse traversal is also a linear scan when it visits each position once with constant work. The source's Linear Scan and Reverse Traversal labels describe related choices, not mutually exclusive complexity classes. Neither label automatically means that the input should be reversed or modified.

## Prerequisites

Read [arrays and basic collections](../../01-programming-fundamentals/notes/08-arrays-and-basic-collections.md) for positions, values and ownership, [for loops](../../01-programming-fundamentals/notes/04-for-loops.md) for counted progress, and [linear complexity](../../02-time-and-space-complexity/notes/07-linear-complexity-o-n.md) for visits versus work per visit. The [method-contract guide](../../patterns/method-contracts.md) separates read-only results from deliberate mutation.

## Mapped techniques and recognition

### Linear Scan

Look for an answer that can be updated from a small summary of already processed positions. Before choosing that summary, write the exact result. A total consumes all values. A leftmost qualifying index may stop once earlier candidates have been ruled out. A position-dependent condition may need one preliminary pass before the candidate scan.

For a pivot at i, let total be the whole-array sum and left be the sum strictly before i. The right sum is total minus left minus the current value. Compare before adding the current value to left. Otherwise the candidate itself leaks into the wrong side. The [linear traversal guide](../../patterns/linear-traversal.md) retains its basic sum example and adds this separate two-pass context.

### Reverse Traversal

Look for an output at i that depends on values after i and whose needed suffix can be summarized compactly. For the greatest value strictly to the right, retain one suffix maximum. Moving from right to left makes that suffix available before the next output is written.

The current value is not in its own answer. Write the old suffix summary first, then extend the summary with the original current value. If writing in place, save that old current value before replacing it. The [reverse traversal guide](../../patterns/reverse-traversal.md) explains the invariant and a failing overwrite order.

## Visual explanation

![Diagram: 01 array traversal](../diagrams/01-array-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original: 8, 3, 9, 2<br/>Last output is -1<br/>rightMaximum starts at original 2"] --> B["i = 2, original value 9<br/>Write known right maximum 2<br/>Extend summary: max of 2 and 9 is 9"]
 B --> C["i = 1, original value 3<br/>Write 9<br/>Summary remains 9"]
 C --> D["i = 0, original value 8<br/>Write 9<br/>All required outputs settled"]
 D --> E["Return 9, 9, 2, -1<br/>Direction made the needed suffix available"]
```

</details>

[Editable suffix-state source](../diagrams/01-array-traversal.mmd). This is a greatest-on-the-right transformation, not array reversal. The output keeps the original position meanings.

![Diagram: 01 traversal dependency choice](../diagrams/01-traversal-dependency-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Question 1: leftmost pivot<br/>Compare sums strictly on each side"] --> B["Prepare total once<br/>Scan candidates left to right<br/>First equality is leftmost"]
 B -->|"Different output question"| C["Question 2: greatest value strictly right<br/>Retain a suffix summary"]
 C --> D["Scan from the right<br/>Write old suffix maximum first<br/>Then include current original value"]
 D --> E["Both can have linear work<br/>State and stopping rule follow the output"]
```

</details>

[Editable dependency-choice source](../diagrams/01-traversal-dependency-choice.mmd). Both decisions need a justified state. Changing a loop's direction without changing its invariant does not produce a proof.

## Brute-force approaches

For each pivot candidate, directly sum its strict left and right ranges. This follows the definition and returns the first equality, but may do n-1 additions for each of n candidates. An even-length array of equal positive values has no pivot and forces all candidates to be checked.

For each right-maximum output, scan the original suffix after that position. A forward in-place baseline is still correct here: earlier writes are to positions before every future suffix read. It is slow because suffixes overlap, not because every forward write is automatically unsafe.

## Improved approaches and their conditions

Preparing one total lets the pivot scan derive each right sum from total and left. It performs a full preliminary pass and a candidate pass, so it is two passes, still linear. It never sorts or changes the input. Scanning candidates left to right makes the first equality the required leftmost answer.

For greatest-on-the-right replacement, a reverse running maximum reuses suffix work. A fresh-output variant preserves the original array; a mutating variant avoids allocating result slots. The mutating version must retain the original current value before overwriting it. Both have linear time, but different ownership and storage contracts.

These summaries are specific. A sum cannot answer a maximum query. A suffix maximum cannot report all suffix values, their positions or an arbitrary order statistic. There is no permission to replace the required output with a smaller different answer.

## Step-by-step working

For the pivot method, sum the input once. Set left to zero. At each candidate, derive the strict-right sum, compare, and only if the candidate fails add its value to left. Return minus one if every candidate fails.

For the reverse method, handle empty input first. Save the original final value as the initial nonempty suffix summary and put minus one in the final output position. For each earlier position, emit the known maximum before including the original current value in the summary. Continue until position zero has its answer.

## Java implementation

This is the complete compiled class. Its generic course methods accept arbitrary int values and empty arrays, and reject null. The official exercises have narrower nonempty bounds. No other thread may change the array during a call.

```java
package atlas.arrays;

import java.util.Objects;

/** Direction follows data dependencies. All int values and empty arrays are accepted. */
public final class ArrayTraversalPatterns {
  private ArrayTraversalPatterns() {}

  /** Read-only baseline; repeated candidate sums can take quadratic time. */
  public static int pivotByRescan(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int candidate = 0; candidate < values.length; candidate++) {
      long left = 0, right = 0;
      for (int i = 0; i < candidate; i++) left += values[i];
      for (int i = candidate + 1; i < values.length; i++) right += values[i];
      if (left == right) return candidate;
    }
    return -1;
  }

  /** Two passes, constant auxiliary state, and the first matching index. */
  public static int pivotWithTotal(int[] values) {
    Objects.requireNonNull(values, "values");
    long total = 0;
    for (int value : values) total += value;
    long left = 0;
    for (int i = 0; i < values.length; i++) {
      long right = total - left - values[i];
      if (left == right) return i;
      left += values[i];
    }
    return -1;
  }

  /** Mutates from left to right, but each suffix read is still original. */
  public static int[] replaceRightByRescan(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int i = 0; i < values.length - 1; i++) {
      int best = values[i + 1];
      for (int j = i + 2; j < values.length; j++) best = Math.max(best, values[j]);
      values[i] = best;
    }
    if (values.length > 0) values[values.length - 1] = -1;
    return values;
  }

  /** Fresh-output alternative; the sentinel belongs only to the final output slot. */
  public static int[] rightMaximumCopy(int[] values) {
    Objects.requireNonNull(values, "values");
    int[] result = new int[values.length];
    if (values.length == 0) return result;
    result[values.length - 1] = -1;
    int rightMaximum = values[values.length - 1];
    for (int i = values.length - 2; i >= 0; i--) {
      result[i] = rightMaximum;
      rightMaximum = Math.max(rightMaximum, values[i]);
    }
    return result;
  }

  /** Save each old value before writing, then extend the original suffix summary. */
  public static int[] replaceRightInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) return values;
    int rightMaximum = values[values.length - 1];
    values[values.length - 1] = -1;
    for (int i = values.length - 2; i >= 0; i--) {
      int original = values[i];
      values[i] = rightMaximum;
      rightMaximum = Math.max(rightMaximum, original);
    }
    return values;
  }
}
```

[Compiled source](../src/main/java/atlas/arrays/ArrayTraversalPatterns.java) | [Runnable demo](../src/main/java/atlas/arrays/ArrayTraversalDemo.java). Run `mvn -pl 04-arrays -am test` from the repository root. The [topic entry point](../README.md) records actual demo output.

All int-array totals and contiguous segment sums fit long under the conservative language-level length bound. At most Integer.MAX_VALUE int components give total bounds -4611686016279904256 through 4611686014132420609. Every partial segment fits the same bounds. In the pivot formula, total-left is the remaining suffix including the current value; subtracting that value leaves its strict suffix. Those intermediate mathematical quantities therefore fit too. This is not a promise that every int-sized allocation succeeds or that arbitrary long-array sums fit long. The [Java array specification](https://docs.oracle.com/javase/specs/jls/se17/html/jls-10.html) supplies the component/length model.

## Detailed dry runs

For `[1,7,3,6,5,6]`, total is 28. The candidate's own value is excluded from both sides.

| i | Left | Value | Right |
|---|---|---|---|
| 0 | 0 | 1 | 27 |
| 1 | 1 | 7 | 20 |
| 2 | 8 | 3 | 17 |
| 3 | 11 | 6 | 11 |

Candidate three is the first equality, so the result is three. The left update is not needed after that return. For `[0,0]`, candidate zero already qualifies. A reverse scan that immediately returned the first match it saw would return one instead and violate leftmost.

For `[8,3,9,2]`, the original last value seeds the suffix maximum at two. Position two receives two, then its original nine extends the maximum to nine. Position one receives nine and does not change the maximum. Position zero receives nine. The final answer is `[9,9,2,-1]`.

## Correctness and termination

For the pivot method, total remains the sum of the unchanged input. Before candidate i, left is the sum of exactly positions below i. The decomposition into strict left, current and strict right proves the derived right sum. Equality therefore identifies a pivot. Earlier failures and forward candidate order prove it is the leftmost pivot. Adding the current value after a failed test preserves the invariant for i+1. A finite candidate range proves termination.

For reverse replacement, before processing i the summary is the maximum of original positions strictly after i. Earlier output positions have not yet been written. The summary is therefore the correct current output. Saving the current original value and then taking its maximum with the old summary establishes the suffix needed for i-1. The final position is handled separately because its suffix is empty. Each step decreases the index, so all earlier outputs are eventually settled.

The forward rescan baseline preserves the needed original suffix because it writes only the current position. Future suffix scans start at a larger index. Its correctness does not make its repeated work efficient.

## Complexity analysis

Use the fixed-width constant-cost array-access model. Pivot rescanning has linear best-case work for nonempty growing arrays because even its first candidate scans the opposite side. Its worst case is quadratic when all n candidates need n-1 additions. The total-based implementation is Theta(n) for every nonempty input, including a pivot at zero, because its preliminary total pass is complete. Empty input takes constant work. Both use O(1) auxiliary space.

Right-suffix rescanning reads suffix lengths n-1 down through one, for n(n-1)/2 value reads when n is nonempty. It is quadratic as n grows. Reverse methods do constant work per position and are Theta(n) for nonempty input. The copy returns O(n) new slots plus O(1) auxiliary state. Both mutating methods return the original object and retain O(1) auxiliary state, with no newly allocated output array.

Loop direction alone does not determine the bound. Nor does two passes mean quadratic work. The [direction comparison](../../comparisons/forward-vs-reverse-traversal.md) connects the dependency, output and ownership decisions.

## Edge cases

Empty pivot input returns minus one. Any singleton has a pivot at zero because both strict sides are empty. Multiple pivots require the leftmost one. Negative values are permitted in the official pivot exercise and can make naive monotonic-search assumptions fail.

For right-maximum replacement, the final output is minus one even for a singleton. The generalized course helpers also accept negatives and signed extrema. On `[-5,-7]`, the first answer is minus seven, not minus one. The sentinel is only the empty-suffix output; it is not an actual original value to merge into earlier maxima. Null is rejected rather than treated as empty.

## Common mistakes and failure conditions

Do not include the candidate in a strict-side pivot sum, update left before comparing, return an arbitrary pivot, or sort away the original positions. Do not claim that the total-based code is a single pass.

Do not update the suffix maximum with the current value before writing its strict-right answer. Do not overwrite a value and then try to read its old contribution. Do not use a sentinel as a universal lower bound when the generalized input permits smaller values. Do not call reverse traversal a two-pointer swap or an allocated copy constant total space.

## Practice problems

### Easy

[Find Pivot Index](../../problem-sets/find-pivot-index.md), official 724, compares direct repeated sums with a prepared total and a forward candidate scan. It teaches strict-side state and the leftmost stopping rule.

[Replace Elements with Greatest Element on Right Side](../../problem-sets/replace-elements-with-greatest-element-on-right-side.md), official 1299, compares direct suffix rescanning with reverse state reuse. It also separates the official mutating replacement contract from a read-only fresh-output alternative.

Each has verified official references, increasing hints, original proofs and traces, compiled methods, tests and actual Java judge-signature mapping.

## Revision notes

Write the exact output and its position meaning. Identify which earlier or later original values it depends on. Choose a direction that exposes a sufficient summary. Prove when to test, when to update, what a write destroys, and why stopping is valid. Count every pass and every returned slot.

## Interview questions

### Is reverse traversal different from linear scanning?

It describes direction, while linear describes work growth. A reverse pass with constant work per position is linear. It does not necessarily reverse the array.

### Why is the pivot comparison before the left update?

The candidate must be excluded from both strict sides. Before the update, left has exactly that meaning.

### Why can the right-maximum method write in place?

The needed processed suffix has been retained in one maximum, and the current original value is saved before replacement. The full original suffix is no longer required.

### Can minus one seed every maximum?

Only with a domain promise that makes it a valid lower bound. The generic implementation instead seeds from an actual original suffix value and keeps the final-output sentinel separate.

## Related concepts

[Linear traversal](../../patterns/linear-traversal.md), [reverse traversal](../../patterns/reverse-traversal.md), [method contracts](../../patterns/method-contracts.md) and [linear complexity](../../02-time-and-space-complexity/notes/07-linear-complexity-o-n.md) support this note. Array reversal changes positions; greatest-on-the-right replacement keeps their original meaning. These are different transformations.

Continue in source order with [Insertion & Deletion](02-insertion-and-deletion.md), where writes must preserve unread originals and output ownership is explicit. Then [Maximum & Minimum Element](03-maximum-and-minimum-element.md) shows when one global prefix summary is enough and when extra multiplicity state replaces a second pass. Later source rows remain unfinished.

[Arrays](../README.md) | [Repository root](../../README.md)
