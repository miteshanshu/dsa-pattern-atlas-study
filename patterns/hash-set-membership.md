# HashSet membership, remember which values were seen

## Central idea

A set answers whether a value belongs to the processed prefix's distinct membership. It does not need every position or occurrence count when the decision is only first occurrence versus repeat. HashSet.add combines the question with the update: true means newly inserted, false means it was already present.

In stable deduplication, we scan input in order and append only successful first insertions. The input scan, not set iteration, selects output order. Oracle's Java 17 HashSet contract explicitly gives no iteration-order guarantee. A mathematical set shown in a trace is a membership summary, not a promise of visiting its members in the written order.

## Recognition and preconditions

Use membership when equal values may recur after intervening values, as in [4,2,4,1,2]. Comparing with only the last retained item cannot detect every repeat. Use a count map instead if the next decision depends on multiplicity, or a value-to-position map if output needs positions. Use a sorted-run representative only when that ordering promise is established.

The concrete template accepts every int in a checked half-open range, including zero and signed extrema. Null and endpoint validation happen before writes. The output is a stable first-occurrence prefix within the caller array. It returns an absolute exclusive end and leaves all outside positions unchanged. The selected tail is unspecified. Empty ranges return from without a read. No concurrent external array mutation is supported.

A mutating method with a HashSet is not constant-extra-space merely because it writes the answer into the original array. The set is additional storage. For primitive input, membership uses boxed Integer values and table entries under the normal Java representation model. These are not erased from the complexity account.

## Why it works

Before reading r, seen is exactly the original selected prefix's distinct membership, and the output prefix contains its first occurrences in original order. A successful add proves the current item has no earlier representative, so appending it is necessary and sufficient. A failed add proves it already has one, so skipping it preserves the exact output.

The append destination is at or behind the read position. We save the current item before writing and never touch a future unread original. Every iteration advances read, independent of whether insertion succeeds. Termination is the shrinking unread length, not a claim that every insertion must increase the set.

![Diagram: hash set membership prefix](diagrams/hash-set-membership-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before read: seen is distinct<br/>consumed original membership"] --> B{"add current returns true?"}
 B -->|Yes| C["First occurrence: append now<br/>Input scan preserves order"]
 B -->|No| D["Already seen: append nothing<br/>Keep established output"]
 C --> E["Advance input read<br/>Never use set iteration for output"]
 D --> E
 E --> F["Expected costs need hash dispersion<br/>Membership entries use storage"]
```

</details>

[Editable source](diagrams/hash-set-membership-prefix.mmd).

## Template implementation

```java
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
```

This exact compiled template is in [DistinctPrefixes](../04-arrays/src/main/java/atlas/arrays/DistinctPrefixes.java). Keep its check helper and Set/HashSet/Objects imports. The helper validates the range, including empty selected intervals, before the loop. This excerpt is not a standalone class or judge entry.

## Worked example

For selected values 4,2,4,1,2, begin with empty membership and output. The first 4 adds and is appended. The first 2 adds and follows it. The next 4 fails insertion and is ignored. One adds and is appended. The final 2 is already present. The exact stable output is 4,2,1. Whether a later iterator would list 1 before 4 has no bearing on this algorithm because no output step uses that iterator.

In a range beginning at index 1, three retained values give end 4 rather than count 3. The returned end lets a caller address the precise prefix without shifting it again. A fresh method can instead return an exact-size copy and keep the caller array untouched, but its temporary and returned arrays must be counted.

## Performance conditions and storage

Let m be selected length and u distinct membership. Under the standard proper-dispersion/amortized hash-table model, the whole scan has expected O(m+1) time and O(u) membership storage. The API conditions constant basic operations on well-dispersed hashes. Do not rewrite that as an unconditional worst-case linear theorem or as an average over an unstated distribution of input positions.

This loop never iterates over the set. Oracle separately describes HashSet iteration work in terms of size plus table capacity; that cost is not a reason to claim our input scan iterates over buckets. Allocation, growth and boxing still belong to membership construction. The note does not claim precise per-JVM byte counts or a universal benchmark win.

A repeated scan of the retained output prefix gives deterministic O(m*u+1) work with constant scalar state and quadratic worst case. Sorted input permits linear constant-state adjacent-run compaction. Sorting arbitrary input first may change the required stable encounter order. These alternatives change costs or preconditions, so compare them under the same desired output.

## Variants and their changed state

For duplicate existence, a failed add can return true immediately; no output prefix is required. [Contains Duplicate 217](../problem-sets/contains-duplicate.md) is an earlier separate verified exercise. Naming it here does not promote another original source row.

For [unique intersection 349](../problem-sets/intersection-of-two-arrays.md), initialize available from the first input and scan the second. A successful remove proves first-input membership and consumes the one allowed emission. A failure means absent or already emitted, both safe to skip. The new practice preserves both caller inputs and fixes second-input encounter order, while the official judge permits any order.

For a bounded sorted-copy rule such as 80, a HashSet loses needed multiplicity and adds storage the official task disallows. Retained output history or a run count is sufficient instead. A generic mutable object key can also break membership if its equality/hash state changes while inserted. This primitive-int template has no caller-controlled mutable-key equality behavior, but that does not make every object-domain set program safe.

## Failure cases and revision

Iterating HashSet to return stable encounter order has no proof. Treating a successful add as a duplicate reverses the branch. Clearing seen while earlier repeats can still arrive forgets needed history. Using an array value as a special marker excludes legal payloads. Claiming O(1) workspace hides table storage. Returning a sorted set changes stable order and may change time costs.

A set alone cannot tell how many earlier copies occurred, where the first copy was or which record identity should survive an equality class unless the surrounding contract supplies that information. Choose a richer summary only when the output needs it. This template intentionally stores just membership and uses the input scan to preserve numeric encounter order.

Can I state exactly what seen means before a read? Which branch changes output? Where does order come from? Is the hash-operation claim conditional? Which state belongs to temporary membership rather than returned storage? Why would a counted intersection require more information than consuming a set once?

Java 17 HashSet source | [Comparison](../comparisons/sorted-runs-vs-membership.md) | [Source note](../04-arrays/notes/08-remove-duplicates.md) | [Arrays](../04-arrays/README.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Root](../README.md)
