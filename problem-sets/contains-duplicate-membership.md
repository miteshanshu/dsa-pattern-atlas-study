# Contains Duplicate

Official [LeetCode 217](https://leetcode.com/problems/contains-duplicate/description/), Easy, free when checked on 23 November 2026. Public and internal IDs are both 217. The Java judge entry is ordinary-instance boolean containsDuplicate(int[] nums). The complete official statement and all three examples were read.

Return true if any value occurs at least twice. Otherwise return false. Official length is 1 through 100,000 and values are between -1,000,000,000 and 1,000,000,000. The requested output is a boolean, not the value that repeats or a list of repeats. No sortedness or compact nonnegative domain is promised.

## Why membership fits

Before processing a new value, I only need to know whether an equal value already occurred. Exact multiplicity is unnecessary: a second occurrence already settles true. A set stores precisely this seen-membership information. The [Duplicate Numbers note](../04-arrays/notes/10-duplicate-numbers.md) contrasts it with a dense frequency array and a constrained successor graph.

[Find the Duplicate Number](find-the-duplicate-number.md) supplies length n+1 and values 1..n with one distinct repeated value. This exercise does not. Its negative and large values are not safe array indices. Do not import Floyd's index-successor proof into a domain that does not satisfy its premises.

## Increasing hints

### Hint 1

The repeated positions need not be adjacent. In [1,2,3,1], which earlier position must the final 1 be compared with?

### Hint 2

An exhaustive baseline compares each value with all earlier positions. What information do those repeated comparisons keep rediscovering?

### Hint 3

A set can remember every distinct value in the processed prefix. What does insertion tell you if the value is already present?

### Hint 4

HashSet.add returns false when the equal member is already stored. Return true at that point. If every insertion succeeds, no input position has an earlier equal witness.

## Pair comparison baseline

For second from one through the last position, compare nums[second] with each earlier nums[first]. A match returns true. No match after all pairs returns false. Every unordered pair has exactly one later position, so this loop tests every possible duplicate witness once.

On [1,2,3,1], second 1 checks 2 against 1. Second 2 checks 3 against 1 and 2. Second 3 checks 1 against the first 1 and succeeds. This is simple and correct without changing the input, but all-distinct input requires m(m-1)/2 comparisons. Worst-case time is O(m squared) and auxiliary space O(1). The first pair can succeed in O(1) time.

The final method removes repeated searches by storing membership. It does not need to know the largest value or reserve a slot for every value in the official two-billion-wide span.

## HashSet algorithm

Create an empty set. Visit the array in its original order. Try to add each value. If add returns false, return true. If the scan finishes, return false.

Before visiting position r, seen contains exactly the distinct values at positions before r. Initially this is the empty prefix. If the current value is already in seen, an earlier equal position exists and true is correct. If insertion succeeds, the current value had no earlier occurrence and adding it establishes the invariant for the longer prefix. A complete successful scan means no position had an earlier equal value, so every pair is distinct.

This proof uses membership, not iteration order. HashSet may store or visit values in a different order. The algorithm never iterates the set and therefore does not depend on an ordering guarantee that the API does not give.

## Trace the official examples

For [1,2,3,1], insert 1, then 2, then 3. The last 1 is already a member, so insertion fails and the answer is true. The two distinct witness positions are zero and three.

For [1,2,3,4], all four insertions succeed. End of input returns false. Reaching a large set is not an error; it is the expected all-distinct case.

For [1,1,1,3,3,4,3,2,4,2], the second item already settles true. There is no need to discover every other repeat. The boolean contract makes that early return valid. A later unrelated value cannot invalidate the existence of the equal pair already witnessed.

## Complete Java and contract

The complete DuplicateDetection class below is the independently compiled source. byPairs and bySet accept every int, reject null, return false for empty input and do not change the input. Empty input and signed extrema outside official bounds are labelled course extensions.

The class also contains a separate byFrequency helper with an explicitly supplied domain. That method is not presented as a direct solution to the broad official input. It validates all values before allocating counts or returning. An early duplicate cannot hide a later invalid dense-domain value. The set method has no such narrow value rejection rule because all ints are accepted.

## Cost model

If m positions are visited and hash values are suitably dispersed, the set approach takes expected O(m) time. A duplicate in the first two positions can stop after constant work. With no duplicate, the scan consumes the full input. The API's hash-dispersion condition belongs with the expected bound; it is not an unconditional worst-case O(1) guarantee for every insertion.

At most one membership entry is needed per distinct value consumed. Auxiliary storage is O(d), where d is that distinct count, bounded by O(m). Primitive input values are boxed for HashSet<Integer>, with table and entry storage as well. Read-only input does not mean constant additional memory.

A count array would take O(D) space for a dense domain of width D and O(m+D) time including initialization. The original statement's numeric span makes that a poor default. A sorted copy would use O(m) copy storage and O(m log m) sorting time. In-place sorting changes the caller's array. Those tradeoffs are different from the set method, even when the final boolean agrees.

## Mistakes and counterexamples

Checking only adjacent values fails on [1,2,3,1]. Comparing every value only with the first value fails on [1,2,3,2]. A set needs all distinct processed membership, not merely one remembered item.

Do not return false after one failed equality comparison. One unequal pair says nothing about every other pair. Return false only after all necessary evidence has been checked. Conversely, one equal pair is enough to return true.

Do not use a value directly as a frequency-array index without the needed domain. -1 is legal officially and is not a legal Java index. Allocating max+1 also fails as a general answer to sparse signed input, and arithmetic near signed limits needs its own overflow reasoning.

Do not claim that equal hash codes alone define duplicates. Membership equality decides the result. A hash table must distinguish unequal keys that land in the same bucket. Do not rely on HashSet iteration order to choose a repeated value; no repeated scalar is requested here in the first place.

Floyd does not apply merely because a duplicate exists. Without values being legal successor indices and the positive-domain entry witness, a cycle says nothing about the required repeated input value.

## Tests and local judge checks

The independent tests check all official examples, separated repeats, all distinct values, empty/singleton course inputs, null rejection and signed extrema. A copied-sort oracle checks 87,381 short dense arrays against pair comparison, HashSet and the separate dense frequency helper. The oracle sorts only its own copy. Input preservation is checked after the method calls.

Another 2,500 seeded full-int arrays compare pair and set methods with that oracle. The set method also handles an official-maximum 100,000-position distinct array, then a copy of the first value at the end. Dense frequency tests reject a bad trailing value even after an earlier repeat. Those checks test the actual stated contract rather than only happy-path examples.

Two ordinary-instance adapters, one for each general approach, passed all three official examples. Across this source row's two practices, four adapters passed twelve official examples. Local execution is not an online accepted-submission claim.

## Interview checks and revision

What does seen mean before each visit? It is exactly processed distinct membership. Why can failed insertion stop immediately? It supplies an earlier equal witness. Why can a successful insertion not prove the whole array is distinct? Future positions are still unread.

Why does a set fit better than a frequency array here? The values are broad and signed rather than a small dense domain. What controls expected cost? The hash-dispersion assumption stated by the API. Does the method mutate the input? No. Does it use constant auxiliary space? No, the membership table grows.

For revision, trace [1,2,3,1] and [1,2,3,4] without treating the printed set order as an API promise. State the invariant, the early-success witness and the end-of-input false proof. Then explain why the constrained Floyd technique belongs to a different official exercise.

[Duplicate Numbers](../04-arrays/notes/10-duplicate-numbers.md) | [Arrays](../04-arrays/README.md) | [Repository root](../README.md)

![Diagram: contains duplicate membership](diagrams/contains-duplicate-membership.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1, 2, 3, 1; seen initially empty"] --> B["add 1 succeeds: seen contains 1"]
 B --> C["add 2 succeeds: seen contains 1 and 2"]
 C --> D["add 3 succeeds: seen contains 1, 2 and 3"]
 D --> E["add final 1 fails: an earlier 1 exists"]
 E --> F["true; witness positions 0 and 3"]
```

</details>

[Editable diagram source](diagrams/contains-duplicate-membership.mmd).

![Diagram: contains duplicate separated](diagrams/contains-duplicate-separated.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1, 2, 3, 2"] --> B["Adjacent comparisons all differ"]
 B --> C["Comparing only with first 1 also misses repeat"]
 C --> D["Processed membership includes 2"]
 D --> E["Last add 2 fails: true"]
```

</details>

[Editable diagram source](diagrams/contains-duplicate-separated.mmd).

## Independently compiled class

```java
package atlas.arrays;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/** Read-only duplicate existence checks. Null is rejected; empty input has no duplicate. */
public final class DuplicateDetection {
  private DuplicateDetection() {}

  /** Compares each unordered pair, without sorting or changing the input. */
  public static boolean byPairs(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int second = 1; second < values.length; second++) {
      for (int first = 0; first < second; first++) {
        if (values[first] == values[second]) return true;
      }
    }
    return false;
  }

  /** Hash dispersion governs the expected operation cost. Every int value is accepted. */
  public static boolean bySet(int[] values) {
    Objects.requireNonNull(values, "values");
    Set<Integer> seen = new HashSet<>();
    for (int value : values) {
      if (!seen.add(value)) return true;
    }
    return false;
  }

  /**
   * Uses an explicit dense domain [0, domainSize). Validates the entire input before allocating
   * counts or returning a duplicate. A huge domain can exhaust memory; it is not a suitable
   * replacement for a set on sparse or signed integer values.
   */
  public static boolean byFrequency(int[] values, int domainSize) {
    Objects.requireNonNull(values, "values");
    if (domainSize < 0) throw new IllegalArgumentException("negative domain size");
    for (int value : values) {
      if (value < 0 || value >= domainSize) {
        throw new IllegalArgumentException("value outside dense domain");
      }
    }
    if (values.length < 2) return false;
    int[] counts = new int[domainSize];
    for (int value : values) {
      counts[value]++;
      if (counts[value] == 2) return true;
    }
    return false;
  }
}
```
