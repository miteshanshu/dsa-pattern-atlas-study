# In-place Modification needs an explicit output contract

## Central idea

Changing the supplied array is an ownership decision. It does not by itself say which positions are output, whether physical length changes, whether order is stable or how much auxiliary storage is used. State those details for the actual method.

I treat a write as a dependency question: which original values will later reads still need? Reusing the same object is safe only when that question has an answer.

## Why it works in stable compaction

For sorted unique-prefix removal, every new run contributes one representative. A read position advances through original values. A write position counts retained representatives. At each actual write, its destination is no greater than read, so it lands in an already processed position or the current position. No unread later value is destroyed.

## Recognition clues

The caller explicitly permits mutation, a fixed-capacity output or a logical prefix is acceptable, and a small proven state can settle output positions. Mutation is not automatically an improvement: caller-side preservation may require a clone, and some algorithms still allocate a temporary buffer even though they copy back into the original object.

## Preconditions and guarantees

The template accepts a nonnull nondecreasing int array, including empty course input. It verifies the complete sortedness promise before writing. Invalid input therefore remains unchanged. Valid input returns k, with the first k positions holding exactly the sorted distinct values. Physical length stays fixed. Trailing slots are unspecified and aliases observe all writes. No concurrent external mutation is allowed.

## Typical problem types

Stable survivor prefixes, run compaction, permitted reversal and fixed-length expansions. Their invariants differ. [In-place reversal](in-place-algorithms.md) swaps endpoints; it does not prove a compaction correct. [Duplicate Zeros](../problem-sets/duplicate-zeros.md) needs a complete fixed-length output, not a shorter returned prefix.

## Template implementation

```java
  public static int uniqueByCompaction(int[] sorted) {
    requireSorted(sorted);
    if (sorted.length == 0) return 0;
    int write = 1;
    for (int read = 1; read < sorted.length; read++) {
      if (sorted[read] != sorted[write - 1]) sorted[write++] = sorted[read];
    }
    return write;
  }
```

The complete [ArrayMutationPractice owner](../04-arrays/src/main/java/atlas/arrays/ArrayMutationPractice.java) includes requireSorted and Objects. The validator is part of this checked contract, not an optional missing helper. Use `mvn -pl 04-arrays -am test`. This is not a generic deduplication template for unsorted input.

## Worked example and step-by-step dry run

For `[1,1,3,3,5]`, validate first. Keep one, set write to one, and skip the second one. Read original three at index two and copy it into index one, then advance write to two. Skip the next three. Read five at index four, write it at index two, and return three. The meaningful prefix is `[1,3,5]`.

![Diagram: in place modification](diagrams/in-place-modification.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted input: 1,1,3,3,5<br/>First verify nondecreasing order<br/>No writes during validation"] --> B["Keep first 1, write 1<br/>Skip read 1, another 1<br/>Original later slots stay available"]
 B --> C["read 2 has 3<br/>Write it at index 1<br/>Unique prefix: 1,3"]
 C --> D["Skip repeated 3 at read 3<br/>Read 4 has 5, write at index 2<br/>Unique prefix: 1,3,5"]
 D --> E["Return logical size 3<br/>Same object, capacity 5<br/>Trailing slots are not results"]
```

</details>

[Editable source](diagrams/in-place-modification.mmd). The output occupies the same object, but the final two slots are not result data. Their values do not need to be cleared.

## Correctness and termination

Before each read, the settled prefix contains one representative of every original run already encountered. Sortedness means a value different from the last retained representative begins a new run. Appending it preserves the invariant. An equal value belongs to the same run and is skipped. The write destination is not ahead of the current read, so the write cannot destroy a later original. At the end every original run has been handled exactly once, so the returned prefix and count are correct. Increasing read proves termination.

The order check happens before compaction and performs no writes, so its rejection policy is independent of output correctness on valid arrays. A promise of unchanged input on invalid calls requires that separate reasoning.

## Complexity

Complete validation and compaction are two linear passes, Theta(n), with O(1) auxiliary state and no new output array. Empty input takes constant work. A caller that first clones to preserve its original adds O(n) storage to that complete workflow. The mutating method's bound does not erase caller-side costs.

Mutation alone does not imply this bound. The separate-output zero-duplication method allocates n slots and copies back, while still modifying the original object. Repeated stable deletion uses constant state but can take quadratic time. Name the actual algorithm rather than claiming all in-place-looking work is efficient.

## Common variants

A returned prefix, a fully rewritten fixed-length array and a reordered survivor multiset are distinct contracts. Stable compaction preserves order. End replacement can change it. Sorted uniqueness relies on adjacent runs, while arbitrary unsorted uniqueness needs different retained information. Range erasure may deliberately clear vacated slots; this compaction does not promise that.

## Common mistakes and failure conditions

Treating a copied reference as independent storage, changing shared input without a mutation agreement, reading beyond returned k as output, requiring an arbitrary trailing arrangement or applying the adjacent-run proof to `[1,2,1]`. Modifying first and validating later breaks the unchanged-input rejection guarantee. A concurrent writer invalidates the ordinary single-threaded proof.

## Alternative patterns and practice

Use a fresh output when the original must survive. Use [Element Shifting](element-shifting.md) when an ordered positional edit must move a contiguous suffix. Compare [the movement and storage choices](../comparisons/shifting-vs-in-place-modification.md). [Sorted unique-prefix practice](../problem-sets/remove-duplicates-from-sorted-array.md) includes both a repeated-deletion baseline and this checked compaction. Later source rows retain their own mapped techniques and are not completed by this example.

[Insertion & Deletion](../04-arrays/notes/02-insertion-and-deletion.md) | [Arrays](../04-arrays/README.md) | [Repository root](../README.md)
