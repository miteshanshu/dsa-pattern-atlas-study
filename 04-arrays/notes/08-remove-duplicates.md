# Remove duplicates, first decide which copies are the same answer

The source row says Remove Duplicates and names Slow-Fast Pointers and HashSet. Those labels do not make every input contract identical. A sorted array can put all equal values together. An arbitrary array may repeat a value much later. A stable result keeps the first occurrence order. A set result may allow any order. Before choosing a loop, decide which of these answers the caller wants.

This note covers original atlas 04.08 only. It does not complete later Missing Numbers, Duplicate Numbers, the later Two Pointers deduplication row or a whole Hashing topic. The earlier [sorted-array practice 26](../../problem-sets/remove-duplicates-from-sorted-array.md) already showed one specific prefix contract. Here the source row gets its own mapped choices, contrasting proofs and independently tested range implementation.

## Prerequisites and output contract

Read [array traversal](01-array-traversal.md), [insertion and deletion](02-insertion-and-deletion.md) and [Move Zeroes](07-move-zeroes.md). The read/write frontier idea carries over. The keep condition and required tail do not. Move Zeroes requires a full zero suffix. A duplicate-removal prefix can leave its tail unspecified.

The core methods accept an int array and a checked half-open range [from,to). Every int is a legal payload, including zero and both signed extrema. Null or invalid endpoints reject before writes. Empty ranges are legal. Mutators leave all positions outside the selected range unchanged. They return the absolute exclusive end of the retained prefix, not the number of values. For a range starting at five, an end of eight means three retained values.

Only [from,end) is result data. [end,to) is unspecified storage. It may contain old values or copies left by earlier assignments. Its physical length has not changed. Do not print the full array and assume the tail is part of the logical result. A caller that wants an independent exact-size array can use stableCopy instead. That method preserves the whole caller input and returns fresh storage, even when there are no selected values.

## Why sorted input needs less memory

Use the sorted selected values -2,-2,0,0,5. Every copy of a value is in one contiguous run. Keeping one representative per run therefore keeps one representative per distinct value. The next original item is new precisely when it differs from the most recently retained representative. We do not need to remember every earlier value.

The sortedUnique method first validates the whole selected range. It does not silently sort a bad input. Only the chosen range must be nondecreasing; outside sentinel values need not fit that order. A descending pair near the end still rejects before the first write. This makes the wrapper two linear passes, not one total pass. The sorted-input promise on a judge may make that validation unnecessary, but the course method deliberately provides the stronger failure guarantee.

![Diagram: 08 remove duplicates](../diagrams/08-remove-duplicates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Selected sorted range -2 -2 0 0 5; from 1"] --> B["Keep first -2; write becomes 2"]
 B --> C["Skip repeated -2; write stays 2"]
 C --> D["Read original 0; put it at slot 2; write 3"]
 D --> E["Skip repeated 0; then append 5 at slot 3"]
 E --> F["Return absolute end 4; count is 4 minus 1"]
 F --> G["Only slots 1 2 3 are result; outside range unchanged"]
```

</details>

[Editable sorted-prefix source](../diagrams/08-remove-duplicates.mmd).

With outside sentinels, the complete array is [90,-2,-2,0,0,5,80], from=1,to=6. The first unique value goes at slot 1, zero goes at slot 2 and five goes at slot 3. Return 4. The retained count is 3, and slots 0 and 6 stay 90 and 80. This is why count and absolute boundary cannot be used interchangeably.

## The Slow-Fast Pointers label means different progress rates

Here fast is the input read position and slow is the next free output position. Neither moves at a fixed multiple of the other. A repeat advances only read. A newly retained value advances both. Their relation, from <= write <= read <= to at loop entry, protects unread original values.

Before a sorted compaction iteration, the retained prefix is exactly the distinct values of the consumed original prefix, in order. If that prefix is empty, keep the current value. Otherwise, a value equal to the last retained one continues the same run and is skipped. A different value begins a new run and is appended. Sortedness rules out the possibility that it was seen in some older separated run.

The append destination never lies beyond read. Saving the current item before writing is enough to protect the read value, and no later original position changes. The retained-prefix invariant survives either branch. Read increases by one and never passes to, so the unprocessed range shrinks to zero. At termination, every original run has exactly one representative.

This is not Floyd's linked-structure cycle detector. There is no next-pointer graph, cycle-entry argument or two-steps-versus-one speed rule. Sharing the phrase slow-fast does not make those proofs interchangeable. The relevant proof is the frontier relation and the sortedness condition used here.

## What breaks without sortedness

Take [1,2,1]. Comparing only with the last retained value keeps 1, then 2, then 1 again. Adjacent-run removal would be correct if the request were only to collapse consecutive duplicates. It is incorrect for global uniqueness. Sorting is a different contract too. On [4,2,4], sorting and deduplicating gives [2,4], while stable first-occurrence output is [4,2]. Sorting is not a substitute when original encounter order matters.

For [4,2,4,1,2], stable global deduplication keeps 4,2,1. A deterministic baseline can scan the existing retained prefix for each original item. If the item is not there, append it. This uses constant scalar state and the output region in the caller array, but repeated membership scans take quadratic worst-case work when every item is new. It is an original baseline in the same class, not a different untested pseudocode contract.

The important safety point is that the retained prefix is a summary of consumed originals. It does not need stale tail values. A baseline that compares every current value with all earlier physical input positions after mutating those positions needs a different argument. Scanning the established output prefix avoids that confusion.

## HashSet adds membership, not output order

A HashSet remembers which values have appeared. Its add call returns true when the value was absent and is inserted. A successful add means keep this first occurrence. A failed add means a previous original position already supplied the representative. The current method appends while scanning the input, so encounter order comes from that scan.

![Diagram: 08 unsorted membership](../diagrams/08-unsorted-membership.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 4 2 4 1 2; empty membership"] --> B["Read 4: new; append 4; seen contains 4"]
 B --> C["Read 2: new; append 2; seen contains 4 and 2"]
 C --> D["Read 4: already present; skip; prefix stays 4 2"]
 D --> E["Read 1: new; append 1; prefix becomes 4 2 1"]
 E --> F["Read 2: already present; skip"]
 F --> G["Input scan gives output order; never iterate HashSet for order"]
```

</details>

[Editable membership-state source](../diagrams/08-unsorted-membership.mmd).

The mathematical set states in a trace describe membership, not iteration order. HashSet does not promise an order for visiting its members. Filling the answer by later iterating over it would not prove the same stable output. No LinkedHashSet is required here because we never use set iteration to choose output order.

Before reading position r, seen contains exactly the distinct original values in [from,r), and [from,write) contains their first occurrences in input order. A new value extends both summaries. A repeated value changes neither. The saved item and write<=read relation protect unread storage just as in sorted compaction. Read's remaining distance proves termination independently of hashing's performance assumptions.

For ordinary int arrays, boxing makes Integer membership objects, so the set is extra storage. Calling the result in place only because its prefix uses the original array hides that storage. We can say the method mutates the original array and uses O(u) membership state for u distinct selected values. We cannot call it constant-extra-space deduplication.

## Complete independent implementation

Keep the helper methods and imports. The sorted validator and range guard are part of the public contract, not optional details hidden by an excerpt. No concurrent external mutation is supported. Allocation failure is not promised to roll back earlier valid mutator writes; the before-writes guarantee concerns the explicit null, range and sortedness checks.

```java
package atlas.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/** Checked half-open ranges. Mutators return absolute ends; tails are unspecified. */
public final class DistinctPrefixes {
  private DistinctPrefixes() {}

  private static void check(int[] values, int from, int to) {
    Objects.requireNonNull(values, "values");
    Objects.checkFromToIndex(from, to, values.length);
  }

  private static void sorted(int[] values, int from, int to) {
    check(values, from, to);
    for (int at = from; at < to; at++) {
      if (at > from && values[at - 1] > values[at])
        throw new IllegalArgumentException("selected range must be nondecreasing");
    }
  }

  /** Two passes including validation. Equal runs need only the last kept representative. */
  public static int sortedUnique(int[] values, int from, int to) {
    sorted(values, from, to);
    int write = from;
    for (int read = from; read < to; read++) {
      int item = values[read];
      if (write == from || values[write - 1] != item) values[write++] = item;
    }
    return write;
  }

  /** Quadratic stable baseline for arbitrary values, using only the established output prefix. */
  public static int stableByPrefixScan(int[] values, int from, int to) {
    check(values, from, to);
    int write = from;
    for (int read = from; read < to; read++) {
      int item = values[read];
      int at = from;
      while (at < write && values[at] != item) at++;
      if (at == write) values[write++] = item;
    }
    return write;
  }

  /** Stable encounter order comes from the scan, never HashSet iteration. */
  public static int stableByHash(int[] values, int from, int to) {
    check(values, from, to);
    Set<Integer> seen = new HashSet<>();
    int write = from;
    for (int read = from; read < to; read++) {
      int item = values[read];
      if (seen.add(item)) values[write++] = item;
    }
    return write;
  }

  /**
   * Leaves caller input untouched. Temporary storage has range length; returned storage is exact.
   */
  public static int[] stableCopy(int[] values, int from, int to) {
    check(values, from, to);
    int[] buffer = Arrays.copyOfRange(values, from, to);
    int end = stableByHash(buffer, 0, buffer.length);
    return Arrays.copyOf(buffer, end);
  }
}
```

## Time, storage and what gets compared

Let m=to-from and u be the number of distinct values in the selected range. Including validation, sortedUnique uses Theta(m+1) work and constant scalar workspace. It allocates no result slots. Its result boundary is a scalar and the prefix lives inside the caller's array. The empty range still takes constant validation work.

stableByPrefixScan has O(m*u+1) work, with quadratic worst case when all m values are distinct. Repeating one value is linear because every membership scan ends at the first representative. It uses constant auxiliary state. This makes a useful tradeoff when deterministic costs and tiny inputs matter, not the default large arbitrary-input choice.

stableByHash uses expected O(m+1) time under the standard proper-dispersion/amortized table-growth model. The HashSet API's constant basic-operation statement has a condition about dispersion. It is not an unconditional worst-case linear theorem for every possible implementation or key behavior. The set has O(u) membership storage under the ordinary representation model. No measured speed ranking is claimed.

stableCopy first copies m values into temporary storage, runs the same stable hash-prefix method on that buffer, then returns an exact-size copy of u values. It uses O(m+u) temporary/membership storage in addition to the returned O(u) array. The two copied arrays can coexist during construction. A fresh result is easier for caller ownership, but it is not constant-space merely because the internal mutator uses a prefix.

## Practices with different retained information

The existing [Remove Duplicates from Sorted Array](../../problem-sets/remove-duplicates-from-sorted-array.md) keeps one per sorted run. It remains an independently reviewed earlier exercise, not a new implementation claim in this checkpoint. Its ignored suffix agrees with this note's logical-prefix view.

[Remove Duplicates from Sorted Array II](../../problem-sets/remove-duplicates-from-sorted-array-ii.md), official 80, changes one allowed copy to at most two. A run counter works. A different linear method compares the current item with the output value two positions behind the write frontier. It must compare against retained output, not blindly against original read-2. The official requirement forbids a separate result array. Both validation and output-prefix reasoning still need to be stated.

[Intersection of Two Arrays](../../problem-sets/intersection-of-two-arrays.md), official 349, asks for unique values present in both inputs. A set of the first input can be consumed while scanning the second. A successful removal both proves membership and prevents a second output copy. The official answer allows any order; our course method chooses second-input encounter order and preserves both caller arrays. Deduplication alone does not prove intersection membership.

These two practices have separate complete teaching pages with current official statements and actual Java entries. Duplicate existence, as in 217, only needs a boolean witness and can stop early. It is related, not the same output as constructing every unique representative.

## Independent checks and revision

A List-based oracle checks first occurrence order without calling our production set or compaction methods. Tests exhaust 3280 ternary arrays through length 7 and every selected range. The same original inputs are separately sorted by range for the sorted method. Outside sentinels, absolute boundaries and exact retained prefixes are compared. Unspecified tails are deliberately not asserted.

Two thousand seeded full-int range cases, invalid endpoints, null, late descending pairs, separated repeats, full signed extrema, aliases, fresh empty/nonempty copies and 200000-unit linear fixtures supplement those exhaustive checks. Quadratic baselines are only used at reasonable sizes. The practice tests and ordinary-instance judge adaptations are independent local execution checks, not online accepted submissions.

Can I name whether the request means adjacent, global or bounded duplicates? What lets sortedness replace a whole seen set with one last representative? Why does [1,2,1] defeat that substitution? Which exact positions are result data? Why is the returned end not always a count? Where does HashSet order enter this algorithm? It does not; input scanning chooses order.

Can I separate a mutating method from a constant-extra-space method? Does a fresh output own new storage even for an empty answer? Which explicit invalid calls fail before writes? Why would clearing the tail add a promise the caller did not request? Can I prove both frontier safety and membership correctness rather than naming two pointers and stopping there?

The [Slow-Fast Pointers guide](../../patterns/slow-fast-pointers.md), [HashSet guide](../../patterns/hash-set-membership.md), [comparison](../../comparisons/sorted-runs-vs-membership.md), [Arrays chapter](../README.md), [read-write guide](../../patterns/read-write-pointers.md) and [recognition index](../../PATTERN-RECOGNITION.md) give related entry points. Exact research reads and source limits are retained in the bounded source ledger. Original implementations, examples, proofs, tests and diagrams are written for this repository.

## Checked sources

The Java 17 HashSet contract defines conditional operation costs, membership updates and missing iteration-order guarantees. The Objects range check defines checked half-open endpoints. The Arrays copy methods define separate copied storage. [Cornell array invariants](https://www.cs.cornell.edu/courses/cs1110/2009fa/handouts/lectures/19-09nov05ArrayAlgs.pdf) supply an academic adjacent-run example, not a global-deduplication specification. Damaged extracted diagram formulae are not ported. Practice identities and source limits are recorded in the scoped research ledger.
