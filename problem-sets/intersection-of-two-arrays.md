# Intersection of Two Arrays

[Official problem](https://leetcode.com/problems/intersection-of-two-arrays/), LeetCode 349, Easy. The full current statement, both examples, raw constraints and Java entry were checked on 23 November 2026. Public and internal identity are both 349. The required ordinary-instance entry is `int[] intersection(int[] nums1, int[] nums2)` in class Solution.

## Common values, one copy each

Return the values present in both arrays, without duplicates in the result. The official statement allows the answer in any order. It does not ask for the smaller of the two occurrence counts. For [2,2] and [2,2,2], the answer is [2], not [2,2]. That latter output belongs to a multiset-intersection task with another contract.

Official input lengths are 1 through 1000 and values 0 through 1000. Our course methods accept empty arrays and all int values. Both caller inputs stay unchanged, including when they are the same array object. Each call returns a fresh exact-size result, even for empty output. The course deliberately returns values in their first encounter order in the second input. This is a useful deterministic choice that is stronger than the judge's any-order requirement, not something the official problem demands.

The [Remove Duplicates source note](../04-arrays/notes/08-remove-duplicates.md) explains stable first-occurrence membership. Here output selection has another condition: the retained value must also occur in the first array. Deduplicating only the second array would incorrectly include its non-common values.

## Hints in increasing detail

First ignore performance and state how to decide whether a second-input item belongs in the answer. Search for it in the first input, then check whether the answer already contains it. This gives a baseline with a clear output contract.

Now ask what information from the first array can make repeated membership checks cheaper. A set is enough because multiplicity does not affect the unique result. Finally ask how to combine membership with the no-second-output rule. Removing an available value once can do both. Do not depend on the order a HashSet later yields its members.

![Diagram: unique intersection membership](diagrams/unique-intersection-membership.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["First input 4 9 5; available membership contains 4 9 5"] --> B["Second input starts 9; remove 9 succeeds; append 9"]
 B --> C["Read 4; remove 4 succeeds; append 4"]
 C --> D["Read 9 again; already removed; append nothing"]
 D --> E["Read 8; absent from first input; append nothing"]
 E --> F["Read 4 again; already removed; append nothing"]
 F --> G["Return fresh result 9 4; both inputs unchanged"]
```

</details>

[Editable intersection trace](diagrams/unique-intersection-membership.mmd).

## A read-only scanning baseline

Allocate a temporary output buffer with capacity min(m,n), where m and n are input lengths. The answer cannot have more unique values than either input has positions. For each value from the second input, scan the first input to see whether it occurs. If it does not, skip it. If it does, scan the established output prefix to check whether it was already emitted. Append only if it is new there.

At each second-input step, the output prefix is the unique common values seen so far in second-input encounter order. Membership in the first array proves the common part. Absence from the output proves the new unique part. An append extends the exact required sequence. A skip removes no required first occurrence. The outer loop advances once per second-input position, so it terminates. Neither input is ever assigned to.

This is a genuine alternative rather than a HashSet method relabeled brute force. It uses direct comparisons for both questions. It is also not constant total workspace: its temporary buffer and returned exact-size copy are output construction storage. There is no hidden in-place requirement in this official problem, but costs still need to be counted.

## Consume membership once

Build available from all values in the first input. Repeated first-input values collapse into the same membership entry. Then scan the second input in order. If available.remove(item) returns true, the value was in the first input and has not yet been emitted. Append it. The successful removal ensures a later matching item cannot be emitted twice.

A failed remove has two valid explanations. The value never appeared in the first input, or it already supplied its one allowed output. Neither case needs an append. We do not need separate states for those two reasons because they prescribe the same next step.

![Diagram: intersection remove once proof](diagrams/intersection-remove-once-proof.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before each second-input read<br/>Available is first-input membership<br/>minus values already emitted"] --> B{"remove current succeeds?"}
 B -->|Yes| C["Present and not yet emitted<br/>Append once; membership consumed"]
 B -->|No| D["Never present or already emitted<br/>Skip in both cases"]
 C --> E["Advance second-input scan<br/>Output has unique common prefix"]
 D --> E
 E --> F["Input scan chooses result order<br/>HashSet iteration is unused"]
```

</details>

[Editable consume-once proof](diagrams/intersection-remove-once-proof.mmd).

The invariant is precise. Before each second-input read, available is the distinct first-input membership minus values already emitted. The output prefix contains exactly the required first encounters from the second-input prefix. Successful removal adds exactly the next missing common value; failed removal leaves the exact prefix unchanged. The invariant and a completed second scan give a complete unique intersection.

Notice where result order comes from. We append at the moment an item is first encountered in the second array. We never iterate over available to produce output. HashSet itself does not promise encounter order. Its state shown as a set in the figure means mathematical membership, not an iteration trace.

## Complete original Java

```java
package atlas.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Read-only inputs; unique output follows second-input encounter order, stronger than official349.
 */
public final class UniqueIntersectionPractice {
  private UniqueIntersectionPractice() {}

  private static void check(int[] first, int[] second) {
    Objects.requireNonNull(first, "first");
    Objects.requireNonNull(second, "second");
  }

  /** Nested membership and output-prefix scans. No set and no sorting of caller input. */
  public static int[] byScanning(int[] first, int[] second) {
    check(first, second);
    int[] output = new int[Math.min(first.length, second.length)];
    int write = 0;
    for (int item : second) {
      boolean present = false;
      for (int value : first)
        if (value == item) {
          present = true;
          break;
        }
      if (!present) continue;
      int at = 0;
      while (at < write && output[at] != item) at++;
      if (at == write) output[write++] = item;
    }
    return Arrays.copyOf(output, write);
  }

  /** Successful removal is both a membership test and a one-output-per-value guard. */
  public static int[] intersection(int[] first, int[] second) {
    check(first, second);
    Set<Integer> available = new HashSet<>();
    for (int item : first) available.add(item);
    int[] output = new int[Math.min(first.length, second.length)];
    int write = 0;
    for (int item : second) if (available.remove(item)) output[write++] = item;
    return Arrays.copyOf(output, write);
  }
}
```

Both methods validate both references before allocating the output or reading input values. This gives a clear null failure boundary. They do not sort caller arrays. If the same array is passed twice, scanning and membership remain well-defined because neither input is modified. Full-int equality and hashed Integer membership handle zero, negative values and extrema without using any payload as an absence marker.

The output array can have length zero even when both inputs are nonempty. Arrays.copyOf returns fresh copied storage, not a view into the temporary buffer. Changing the returned array therefore cannot change either caller input. Freshness is checked explicitly instead of inferred only from matching values.

## Both official examples and a useful counterexample

For first [1,2,2,1] and second [2,2], available initially has 1 and 2. Removing the first 2 succeeds and appends 2. Removing the next 2 fails, so the output is [2]. One allowed output value does not need a count of how often either input contained it.

For first [4,9,5] and second [9,4,9,8,4], the first 9 and 4 succeed. The later 9 and 4 have already been consumed; 8 was never available. Return [9,4]. The official statement also accepts [4,9], but the course's second-input order makes [9,4] the exact tested result.

Merely copying unique values from the first array would include 5 even though it is absent from the second. Merely collecting unique values from the second would include 8. Keeping every successful contains call without recording emission would repeat 9 and 4. Successful remove combines the two necessary checks without conflating intersection with plain deduplication.

## Time and storage

Let m and n be the input lengths, c=min(m,n) and u be the number of distinct values in the first input. The scanning baseline performs up to m equality comparisons per second-input item, plus at most c output-prefix comparisons when membership succeeds. A safe bound is O(n*(m+c+1)+c+1). For nonempty m, this is O(m*n+c+1), but the fuller form shows buffer initialization and handles empty inputs without pretending all work vanishes.

The hashed method builds first-input membership then scans the second input. Its expected bound is O(m+n+c+1) under the standard proper-dispersion/amortized hash-table model. The Oracle HashSet contract conditions constant basic operations on proper dispersion; this is not an unconditional worst-case linear guarantee. There is no iterator cost in the output loop because it does not iterate over the set.

The temporary buffer has c slots and the returned array has k slots for k common distinct values. The set has O(u) membership entries. Under the ordinary representation model the hashed method uses O(u+c) construction/membership workspace beyond O(k) returned storage. The baseline has O(c) construction workspace beyond its O(k) returned storage. These arrays may coexist during construction. An empty result still owns a fresh array.

For m=0 the result is empty. This implementation's hash method still scans the second array to attempt removals; it does not claim an unimplemented early-return bound. No method-level speed ranking is based on a benchmark. If one input is much smaller, a different orientation can save set memory, but preserving this exact second-input output order needs its own reasoning. The implementation does not silently swap roles.

## Pattern choice and nearby tasks

Use this consume-once set when output needs unique common membership and an explicit input scan can define order. Use counts rather than a set when every shared occurrence matters. Use sorted two-array movement only when order/preprocessing and caller mutation are permitted, and prove that duplicate runs are skipped under the selected output contract.

A value-range boolean table is possible for the official 0..1000 domain, but it is a different bounded-universe representation and would not directly support the course full-int extension. A HashSet handles the declared course payload domain without allocating a table indexed by arbitrary negative or very large values. No unverified universal claim about the best choice is needed.

## Independent execution and revision

Tests cover all 3969 pairs of binary arrays through length 5 with a separate List/direct-comparison oracle, not a call to production set code. Two thousand seeded full-int input pairs, both official examples, empty/disjoint/all-repeated cases and signed extrema supplement them. Inputs are compared before and after every call. Same-array aliases and fresh empty/nonempty output identity are checked. Official 1000 element and 200000 linear course-extension fixtures exercise larger construction.

Two ordinary-instance Solution adaptations run both official examples, four local checks. They include the complete algorithm and helpers. This is not an online accepted-submission claim. Run `mvn -pl 04-arrays -am test` from the repository root.

Why can membership discard first-input occurrence counts? Why does remove prevent a duplicate output? What does a failed remove tell me, and why are both reasons safe to skip? Which scan gives result order? Why would a later HashSet iteration need a weaker order contract? What memory belongs to construction and what belongs to the returned result?

The most common mistakes are returning repeated common values, emitting values found in only one input, sorting a caller array despite the read-only course promise, assuming official any-order output requires a random order, or calling an extra-set method constant-space because the final array is unavoidable. Match the contract before comparing loop shapes.

[Remove Duplicates source note](../04-arrays/notes/08-remove-duplicates.md) | [At most two sorted copies](remove-duplicates-from-sorted-array-ii.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
