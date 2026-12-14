# Second Largest / Smallest

The source maps this row to [Multiple Variable Tracking](../../patterns/multiple-variable-tracking.md). It does not say whether equal values take another rank. I need to settle that before writing a loop. In `[9,9,4]`, the second distinct largest is four. The second largest sorted occurrence is nine. Both are sensible answers to different questions.

This note names both contracts rather than silently choosing one. The methods return both second smallest and second largest. They read the input without changing it. Continue with [Reverse an Array](05-reverse-an-array.md), which places mirror partners instead of retaining ranks. Its [comparison](../../comparisons/mirror-placement-vs-endpoint-elimination.md) keeps placement, candidate elimination and ownership separate.

## Prerequisites, meaning and recognition

Read [Array Traversal](01-array-traversal.md), [Maximum & Minimum Element](03-maximum-and-minimum-element.md), [linear complexity](../../02-time-and-space-complexity/notes/07-linear-complexity-o-n.md) and [method contracts](../../patterns/method-contracts.md). A minimum summarizes the whole processed prefix. A second minimum needs another piece of information that the minimum alone has discarded.

A distinct rank belongs to a distinct value. For ascending distinct values, second smallest is the value at index one. Second largest is the value just below the last. A positional rank belongs to an occurrence in sorted order. Equal values at separate original positions can fill both ranks. The implementations do not actually sort; sorted views only define the required answer.

Useful signals are a fixed number of best values, a stream that can be read once, or a request to avoid sorting a read-only array. A fixed second or third rank can fit a few variables. An arbitrary changing k, many historical range queries, or a need to return every sorted value is a different state problem.

![Diagram: 04 duplicate rank policies](../diagrams/04-duplicate-rank-policies.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Same input<br/>9, 9, 1, 1, 5"] --> B["Distinct sorted view<br/>1, 5, 9<br/>Second ranks: 5 and 5"]
 B -. "Different definition, same input" .-> C["Positional sorted view<br/>1, 1, 5, 9, 9<br/>Second ranks: 1 and 9"]
 C --> D["Equal payloads may occupy<br/>different positions<br/>Name the policy before coding"]
 style B fill:#e5f2ed,stroke:#347568
 style C fill:#e5f2ed,stroke:#347568
```

</details>

[Editable duplicate-policy diagram](../diagrams/04-duplicate-rank-policies.mmd). The two views show definitions, not writes to the caller's array. For `[7,7]`, distinct ranks are absent, while both positional answers are seven.

## Contract, absence and ownership

Every method rejects null with NullPointerException. Empty and singleton arrays return two empty OptionalInt values. The distinct methods also return absence if fewer than two distinct values exist. The positional methods have both answers whenever length is at least two. All signed int payloads are accepted, including MIN_VALUE and MAX_VALUE.

`SecondRanks` is a record of two non-null OptionalInt components. The record constructor rejects a null component. A missing answer is not zero, -1 or MIN_VALUE. Those can all be genuine values. Internal zero placeholders are read only when their presence flag is true. A returned absent value is an object representing absence, not a null OptionalInt reference.

Use `isPresent`, `isEmpty` or value equality. Do not compare OptionalInt.empty objects by identity or depend on their exact debug string. The demo prints an explicit `absent` label. No input array is retained in the result. A later caller write cannot alter an already returned rank. Concurrent caller mutation during a scan is outside this contract.

## Approach 1, distinct ranks in two scans

First find the global minimum and maximum, seeded from an actual input value. Then find the smallest value strictly greater than that minimum and the largest value strictly less than that maximum. Each candidate has its own presence flag. This is already linear time. It is a useful baseline because the second scan states the distinct-rank definition directly.

A repeated maximum is not a candidate for second distinct maximum. A repeated minimum is not a candidate for second distinct minimum. An all-equal array never admits either candidate. No subtraction between values is needed, so signed endpoints do not overflow a difference.

## Approach 2, distinct ranks with one prefix state

Before reading index i, keep the smallest and largest values of positions zero through i-1. When present, secondSmall is the smallest value strictly above the current minimum and secondLarge is the largest value strictly below the current maximum.

A new strict minimum moves the old minimum to secondSmall before replacing smallest. An intermediate value can replace secondSmall. A value equal to smallest does neither. Apply the symmetric rule independently for the maximum side. A new strict maximum demotes the old maximum before replacing it. Equality must not create another distinct rank.

The minimum and maximum blocks are separate. They describe two facts about the same enlarged prefix. Updating one does not justify skipping the other. There is no copy or input write.

## Approach 3, positional ranks in two scans

Find one actual index of the minimum and one of the maximum. In the second scan, exclude only the selected minimum index when finding secondSmall, and only the selected maximum index when finding secondLarge. Excluding every equal value would accidentally change this into distinct ranking.

Length at least two guarantees a remaining index for each side. The excluded indices may coincide when all values are equal; each independent selection still has another position. Presence flags keep the second-scan candidate initialization honest.

## Approach 4, positional ranks with one prefix state

Seed the smallest two and largest two occurrences from the first two positions. They may hold the same value. For each later value, equality with the current minimum can demote an old minimum occurrence. Equality with the maximum can demote an old maximum occurrence. These non-strict first-rank checks differ from the distinct method on purpose.

Each retained pair describes two occurrences from different processed positions, even though no original indices need to be returned. A new occurrence replaces at most one old member on each side. A value between the first and second ranks replaces only the second rank. The two sides again update independently.

## Complete Java implementation

```java
package atlas.arrays;

import java.util.Objects;
import java.util.OptionalInt;

/** Second ranks under explicit distinct-value and sorted-position policies; input is read-only. */
public final class SecondExtrema {
  private SecondExtrema() {}

  public record SecondRanks(OptionalInt secondSmallest, OptionalInt secondLargest) {
    public SecondRanks {
      Objects.requireNonNull(secondSmallest, "secondSmallest");
      Objects.requireNonNull(secondLargest, "secondLargest");
    }
  }

  public static SecondRanks distinctByTwoScans(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 2) return absent();
    int smallest = values[0];
    int largest = values[0];
    for (int value : values) {
      if (value < smallest) smallest = value;
      if (value > largest) largest = value;
    }
    boolean hasSmall = false;
    boolean hasLarge = false;
    int secondSmall = 0;
    int secondLarge = 0;
    for (int value : values) {
      if (value > smallest && (!hasSmall || value < secondSmall)) {
        secondSmall = value;
        hasSmall = true;
      }
      if (value < largest && (!hasLarge || value > secondLarge)) {
        secondLarge = value;
        hasLarge = true;
      }
    }
    return ranks(hasSmall, secondSmall, hasLarge, secondLarge);
  }

  public static SecondRanks distinctByTracking(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 2) return absent();
    int smallest = values[0];
    int largest = values[0];
    int secondSmall = 0;
    int secondLarge = 0;
    boolean hasSmall = false;
    boolean hasLarge = false;
    for (int i = 1; i < values.length; i++) {
      int value = values[i];
      if (value < smallest) {
        secondSmall = smallest;
        hasSmall = true;
        smallest = value;
      } else if (value > smallest && (!hasSmall || value < secondSmall)) {
        secondSmall = value;
        hasSmall = true;
      }
      if (value > largest) {
        // The old maximum becomes the second rank before the maximum changes.
        secondLarge = largest;
        hasLarge = true;
        largest = value;
      } else if (value < largest && (!hasLarge || value > secondLarge)) {
        secondLarge = value;
        hasLarge = true;
      }
    }
    return ranks(hasSmall, secondSmall, hasLarge, secondLarge);
  }

  public static SecondRanks positionalByTwoScans(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 2) return absent();
    int smallestIndex = 0;
    int largestIndex = 0;
    for (int i = 1; i < values.length; i++) {
      if (values[i] < values[smallestIndex]) smallestIndex = i;
      if (values[i] > values[largestIndex]) largestIndex = i;
    }
    boolean hasSmall = false;
    boolean hasLarge = false;
    int secondSmall = 0;
    int secondLarge = 0;
    for (int i = 0; i < values.length; i++) {
      // Only the chosen occurrence is excluded, not every equal value.
      if (i != smallestIndex && (!hasSmall || values[i] < secondSmall)) {
        secondSmall = values[i];
        hasSmall = true;
      }
      if (i != largestIndex && (!hasLarge || values[i] > secondLarge)) {
        secondLarge = values[i];
        hasLarge = true;
      }
    }
    return ranks(hasSmall, secondSmall, hasLarge, secondLarge);
  }

  public static SecondRanks positionalByTracking(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 2) return absent();
    int smallest = Math.min(values[0], values[1]);
    int secondSmall = Math.max(values[0], values[1]);
    int largest = Math.max(values[0], values[1]);
    int secondLarge = Math.min(values[0], values[1]);
    for (int i = 2; i < values.length; i++) {
      int value = values[i];
      if (value <= smallest) {
        secondSmall = smallest;
        smallest = value;
      } else if (value < secondSmall) {
        secondSmall = value;
      }
      if (value >= largest) {
        secondLarge = largest;
        largest = value;
      } else if (value > secondLarge) {
        secondLarge = value;
      }
    }
    return new SecondRanks(OptionalInt.of(secondSmall), OptionalInt.of(secondLarge));
  }

  private static SecondRanks absent() {
    return new SecondRanks(OptionalInt.empty(), OptionalInt.empty());
  }

  private static SecondRanks ranks(boolean hasSmall, int small, boolean hasLarge, int large) {
    return new SecondRanks(
        hasSmall ? OptionalInt.of(small) : OptionalInt.empty(),
        hasLarge ? OptionalInt.of(large) : OptionalInt.empty());
  }
}
```

This is the exact [compiled class](../src/main/java/atlas/arrays/SecondExtrema.java). Its four public methods expose both policy and scan choice in their names. The OptionalInt constructor and helper methods are part of the complete class, not hidden dependencies of the snippet.

## Dry run, distinct ranks

![Diagram: 04 second largest smallest](../diagrams/04-second-largest-smallest.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seed with 4<br/>min 4; second min absent<br/>max 4; second max absent"] --> B["Read 2<br/>min 2; second min 4<br/>max 4; second max 2"]
 B --> C["Read 9<br/>min 2; second min 4<br/>max 9; second max 4"]
 C --> D["Read 7<br/>min 2; second min 4<br/>max 9; second max 7"]
 D --> E["Distinct answers<br/>second smallest 4<br/>second largest 7"]
 style E fill:#e5f2ed,stroke:#347568
```

</details>

[Editable four-field trace](../diagrams/04-second-largest-smallest.mmd). The input is `[4,2,9,7]`. When nine arrives, the old maximum four becomes second largest. When seven arrives, it cannot beat nine, but it does beat the current second largest four. The minimum side stays two and four at both steps.

For the positional example `[9,9,1,1,5]`, the first two positions seed largest nine and second largest nine. Reading each one builds the two smallest occurrences as one and one. The final five changes neither positional pair. Under the distinct policy, nine duplicates are ignored, one becomes the minimum, and five ends as both second ranks. The same values therefore give `(5,5)` distinct and `(1,9)` positional.

## Why the four methods are correct

For the distinct two-scan method, the first scan produces true final bounds. A second-smallest candidate must be strictly above the minimum, and choosing the smallest such candidate is exactly the definition. The symmetric statement proves second largest. No candidate exists exactly when fewer than two distinct values exist.

For distinct tracking, initialization represents the nonempty prefix containing position zero. Its second ranks are absent. Assume the invariant before a read. A new lower minimum makes the previous minimum the smallest old value above it, so demotion is correct. Otherwise only a value strictly between the retained first and second minima can improve the second minimum. Equality with the first contributes no distinct rank. The symmetric maximum argument covers its independent block. Every possible new value fits one of those cases, so the invariant is preserved.

For the positional baseline, remove the chosen extreme occurrence from consideration, not its value class. The next extreme among the remaining positions is exactly sorted occurrence two. For positional tracking, the first two positions initialize both pairs correctly. A new occurrence at or beyond the first rank moves that old occurrence to second. A new occurrence between the two replaces second. A worse one cannot belong to the best two. Equality still represents a new position, so allowing it is correct.

Every loop advances its index or enhanced-for cursor over a finite array. On exit, the retained state covers the complete input, so the two returned fields have their stated meanings. The length checks handle prefixes too short to initialize. Only scalar values and OptionalInt result components are returned.

## Time, space and choosing a version

All four methods take Theta(n) time for growing valid arrays and O(1) auxiliary state. Returned storage is also O(1). Inputs shorter than two take constant work. The distinct baseline executes two full scans for length at least two. Tracking reads the first element once for initialization and then n-1 later positions. The positional baseline scans n-1 later positions to find extreme indices and then all n positions. Positional tracking initializes two and reads n-2 later positions.

Those counts describe the code, not measured speed. A constant number of scans is still linear. There is no sorting buffer or recursion stack. Choose two scans when the simpler final-bound proof is easier to maintain. Choose tracking when a single input traversal matters and the stronger invariant is clear. Choose the duplicate policy from the question, not from which loop looks shorter. The [comparison](../../comparisons/bounds-vs-ranked-state.md) separates bounds, ranks and pass counts.

## Common mistakes and limits

Overwriting largest before saving its old value loses the rank to demote. On prefix `[4,2]` followed by nine, setting largest to nine and then copying it to secondLargest produces nine twice. A MIN_VALUE sentinel loses the valid second largest in `[MIN_VALUE,0]`. Initializing a maximum to zero fails on negative-only input.

Using equality in distinct promotion fills two ranks with the same value. Rejecting equality in positional selection can lose the two fives needed by a pair-product question. Filtering every occurrence of a minimum in the positional baseline changes the contract. Returning an arbitrary -1 for absence makes `[-1,-2]` ambiguous. Sorting the caller's array violates this note's read-only promise.

Fixed ranks do not by themselves preserve original positions, nearest neighbors or a legal earlier/later pair. The product practice needs two different indices but no relative order. A later stock or subarray row can need a different invariant and is not completed here.

## Practice, verification and running it

[Third Maximum Number](../../problem-sets/third-maximum-number.md), Easy, extends distinct ranks to three and has a maximum fallback. [Maximum Product of Two Elements in an Array](../../problem-sets/maximum-product-of-two-elements-in-an-array.md), Easy, instead needs two occurrences and permits equal values. Each has its own hints, proof, full Java, dry runs, edge cases and actual judge mapping.

[Tests](../src/test/java/atlas/arrays/SecondExtremaTest.java) use a TreeSet rank oracle for distinct values and an independently sorted copy for positional ranks. They cover every one of 21845 arrays of lengths zero through seven over `{-2,-1,0,2}`, 3000 seeded full-int arrays, endpoint payloads, empty/singleton/all-equal input, promotion order, duplicate policies and unchanged inputs. Length-100000 ordered and equal-value course fixtures exercise all four methods. Result snapshots are checked after later writes through a caller alias. These are local checks, not an online-judge result.

From the repository root:

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.SecondExtremaDemo
```

The [demo](../src/main/java/atlas/arrays/SecondExtremaDemo.java) actually prints the first eight lines below for the core methods:

```text
distinct second smallest = 5
distinct second largest = 5
positional second smallest = 1
positional second largest = 9
input remains = [9, 9, 1, 1, 5]
equal values, distinct rank = absent
equal values, positional rank = 7
minimum int is a valid rank = -2147483648
```

## Revision and interview checks

What does second mean for equal values? Why are two scans already linear? What must be saved before the maximum changes? Why is MIN_VALUE not an absence marker? Why does excluding one index differ from excluding a value? Can the same new position update summaries for both ends? What information would be missing if original indices or an arbitrary k were requested?

## Related concepts

[Next source note, Reverse an Array](05-reverse-an-array.md) | [Multiple Variable Tracking](../../patterns/multiple-variable-tracking.md) | [Single-Pass Tracking](../../patterns/single-pass-tracking.md) | [Bounds versus ranked state](../../comparisons/bounds-vs-ranked-state.md) | [Previous source note](03-maximum-and-minimum-element.md) | [Arrays](../README.md) | [Repository root](../../README.md)
