# Insertion & Deletion

## Central idea

Element shifting describes which old values move. In-place modification describes which storage is changed. They answer different questions. An ordered insertion can shift a suffix inside the original array, or copy that suffix into a fresh result. A compaction can modify an array without repeatedly shifting its whole suffix.

I first fix the sequence and ownership contract. Which positions are used? Must old order survive? May aliases observe changes? Only then do I decide which direction makes a write safe.

## Why this concept exists

Assignment replaces one component. Insertion adds values to a sequence and therefore changes the positions of later values. Deletion removes positions and closes the gap if order must be preserved. A fixed-length Java array does not acquire a new length during either operation. It needs spare physical capacity, a changed logical size, a fresh output, or an explicitly truncated result.

These choices appear in buffers, compacted outputs, fixed-size simulations and array-backed data structures. A rule about storage is not a proof that the sequence has the right values. A rule about shifting is not a promise of constant auxiliary space.

## Prerequisites

Use [array traversal](01-array-traversal.md) for processed ranges and preserved original values, [arrays and basic collections](../../01-programming-fundamentals/notes/08-arrays-and-basic-collections.md) for references and slots, [method contracts](../../patterns/method-contracts.md) for ownership, and [space complexity](../../02-time-and-space-complexity/notes/14-space-complexity.md) for retained output versus auxiliary state.

## Exact mapped techniques and recognition

### Element Shifting

Use [Element Shifting](../../patterns/element-shifting.md) when an ordered positional edit changes where a contiguous suffix belongs. Insertion moves that suffix right; stable erasure moves it left. Preserve original sources until their final read. Move an overlapping right shift from high to low and an overlapping left shift from low to high.

A block of k values can open k positions in one suffix move. Repeated single insertions can unnecessarily move the same suffix k times. A half-open deletion interval [from,to) similarly closes one gap of width to-from instead of deleting each position separately.

### In-place Modification

Use [In-place Modification](../../patterns/in-place-modification.md) only when changing the supplied object is allowed. State which positions form the result, whether the physical length stays fixed, whether survivor order is stable, and what happens to aliases. The source label does not by itself guarantee constant workspace, failure before writes, or an unchanged suffix.

Our block-edit methods use constant working state with explicit boundaries. Their required original values fit in still-unread positions. The separate practice methods show a fixed-length expanded output and a shorter logical unique prefix. Those contracts must not be mixed. The [comparison](../../comparisons/shifting-vs-in-place-modification.md) keeps movement, ownership and logical length separate.

## Capacity, bounds and ownership

For insertBlock, size means exactly the used prefix [0,size), with zero through storage.length allowed. A gap is between zero and size inclusive. A block of k values needs at least k free slots. The block must be a different array object from storage, including when both are empty. This is an explicit rejection policy, not silent copying with an uncounted allocation. Null, size, gap, alias and capacity checks occur before writes. The caller must retain the returned size.

For eraseInterval, require zero <= from <= to <= size. The interval includes from and excludes to. Empty intervals are no-ops. Stable survivors remain in original order. The helper explicitly clears the vacated old used slots to zero, but leaves components beyond the old size untouched. Zero remains valid data; it is not a marker that defines size.

insertedCopy treats every input component as used and returns a fresh exactly sized result. Because its destination is independent, values and block may alias each other. Both inputs stay unchanged. That differs deliberately from insertBlock's nonaliasing requirement. All methods assume no concurrent external mutation. The [Java array specification](https://docs.oracle.com/javase/specs/jls/se17/html/jls-10.html) fixes physical length; logical size belongs to our method contract.

## Visual explanation

![Diagram: 02 insertion and deletion](../diagrams/02-insertion-and-deletion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Used: 2, 8, 10<br/>capacity 7, size 3<br/>Insert block 4, 6 at gap 1"] --> B["Move old 10 from index 2 to 4<br/>Move old 8 from index 1 to 3<br/>Read high positions first"]
 B --> C["Write external block at indices 1, 2<br/>Used: 2, 4, 6, 8, 10<br/>Return size 5"]
 C --> D["Erase interval from 1 through 2<br/>Half-open bounds: from 1, to 3<br/>Move 8 and 10 left two slots"]
 D --> E["Clear vacated indices 3, 4<br/>Used: 2, 8, 10<br/>Return size 3, capacity still 7"]
 E --> F["Originally inactive indices 5, 6<br/>were never part of the sequence<br/>They remain untouched"]
```

</details>

[Editable block-edit trace](../diagrams/02-insertion-and-deletion.mmd). The same seven-slot object first has five used components and then three. The clear applies only to two vacated old used slots.

![Diagram: 02 edit dependency failure](../diagrams/02-edit-dependency-failure.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Wrong block insertion<br/>Used: 2, 8, 10<br/>Open two slots at gap 1"] --> B["Copy old index 1 to 3<br/>Then write block 4, 6 early<br/>Index 2 now contains 6"]
 B --> C["Later read index 2<br/>Original 10 is gone<br/>Result cannot preserve old sequence"]
 C --> D["Correct: move whole old suffix<br/>from high index down to gap<br/>before copying the external block"]
 D --> E["Also check source aliasing<br/>An external block must not be<br/>the mutable destination object"]
```

</details>

[Editable dependency counterexample](../diagrams/02-edit-dependency-failure.mmd). Moving one suffix component is not enough before writing the entire block. Original ten still has a future read.

## Direct and improved approaches

A fresh inserted copy is a useful direct solution when the caller needs the original. Copy the old prefix, write the block and copy the old suffix at offset k. It touches every old component and allocates n+k result slots. A checked length sum rejects arithmetic overflow; it cannot promise that a large allocation succeeds.

With spare capacity and permitted mutation, move only the old suffix once and copy the block into its gap. This avoids a new output array and avoids copying an unaffected prefix. It is not universally constant-time. A front insertion still moves the active suffix. A block append still writes all k new values.

For deleting many contiguous positions, move their surviving suffix once, then clear the vacated range as this helper chooses. Repeating single deletion at the same position is correct but can move the same survivors many times. For predicate or run-based removal, read/write compaction can avoid those repeated shifts altogether. It needs its own invariant and output contract.

## Step-by-step working

For block insertion, check every precondition before touching storage. If k is zero, return size. Otherwise visit original source positions size-1 down to gap, placing each at source+k. Only after the old suffix is safe, write the independent block at gap through gap+k-1. Return size+k.

For interval erasure, check the half-open range. If its width is zero, return size. Otherwise visit old positions to through size-1 in increasing order, placing each width positions earlier. Clear [size-width,size) and return size-width. These clears do not form part of the retained sequence.

## Java implementation

This complete compiled class includes validators and imports. Run `mvn -pl 04-arrays -am test` from the repository root. [ArrayRangeEditsDemo](../src/main/java/atlas/arrays/ArrayRangeEditsDemo.java) prints the actual states.

```java
package atlas.arrays;

import java.util.Arrays;
import java.util.Objects;

/** Ordered block edits distinguish active size from physical capacity. */
public final class ArrayRangeEdits {
  private ArrayRangeEdits() {}

  /** Nonaliasing block required. All validation precedes mutation. Returns the new active size. */
  public static int insertBlock(int[] storage, int size, int gap, int[] block) {
    checkSize(storage, size);
    Objects.requireNonNull(block, "block");
    if (gap < 0 || gap > size) throw new IndexOutOfBoundsException("gap");
    if (block == storage) throw new IllegalArgumentException("block aliases storage");
    if (block.length > storage.length - size)
      throw new IllegalStateException("insufficient capacity");
    if (block.length == 0) return size;
    for (int read = size - 1; read >= gap; read--) storage[read + block.length] = storage[read];
    for (int i = 0; i < block.length; i++) storage[gap + i] = block[i];
    return size + block.length;
  }

  /** Every component of values is used. Fresh output permits values and block to alias. */
  public static int[] insertedCopy(int[] values, int gap, int[] block) {
    Objects.requireNonNull(values, "values");
    Objects.requireNonNull(block, "block");
    if (gap < 0 || gap > values.length) throw new IndexOutOfBoundsException("gap");
    int[] result = new int[Math.addExact(values.length, block.length)];
    for (int i = 0; i < gap; i++) result[i] = values[i];
    for (int i = 0; i < block.length; i++) result[gap + i] = block[i];
    for (int i = gap; i < values.length; i++) result[block.length + i] = values[i];
    return result;
  }

  /** Removes [from,to) stably and explicitly clears vacated int slots, not the inactive suffix. */
  public static int eraseInterval(int[] storage, int size, int from, int to) {
    checkSize(storage, size);
    if (from < 0 || to < from || to > size) throw new IndexOutOfBoundsException("interval");
    int removed = to - from;
    if (removed == 0) return size;
    for (int read = to; read < size; read++) storage[read - removed] = storage[read];
    int newSize = size - removed;
    Arrays.fill(storage, newSize, size, 0);
    return newSize;
  }

  private static void checkSize(int[] storage, int size) {
    Objects.requireNonNull(storage, "storage");
    if (size < 0 || size > storage.length) throw new IllegalArgumentException("size");
  }
}
```

[Compiled owner](../src/main/java/atlas/arrays/ArrayRangeEdits.java). The exact-addition API defines integer-overflow failure. The Arrays.fill contract uses inclusive start and exclusive end. All its range bounds are established before our first edit.

## Detailed dry run

Start with storage `[2,8,10,77,88,99,123]`, size three and block `[4,6]` at gap one.

| # | Movement | Meaning |
|---|---|---|
| 1 | old index 2 to index 4 | Original ten is safe |
| 2 | old index 1 to index 3 | Original eight is safe |
| 3 | block to indices 1,2 | Fill the opened gap |
| 4 | return five | Used: 2,4,6,8,10 |
| 5 | old 3,4 to 1,2 | Erase half-open [1,3) |
| 6 | clear indices 3,4 | Used: 2,8,10 |

Indices five and six remain 99 and 123 throughout. Their old values were inactive before insertion and remain outside both results. The fresh-copy alternative on `[2,8,10]` returns `[2,4,6,8,10]` without touching that input.

## Correctness and termination

For right shifting, before processing source position r, every original suffix position greater than r is already copied to its final location r'+k. The current original source is intact because earlier destinations were strictly greater than the sources still needed. Copying r establishes its final value. Decreasing r makes progress. At exit the whole affected suffix is safe, so writing the nonaliasing block cannot destroy any needed original. The unaffected prefix, inserted block and shifted suffix concatenate to exactly the required sequence.

For erasure of width d, before processing source r, survivors from [to,r) already occupy their final positions d earlier. The destination r-d is less than r, so the write cannot destroy a later unread source. Incrementing r makes progress. At exit every surviving suffix component is in place. Clearing starts at the new logical size, beyond every retained output, so it cannot change the result. Empty ranges preserve all components.

For a fresh insertion, the three destination ranges are disjoint and cover the result: old prefix, block, shifted old suffix. Each reads only unchanged input. Their finite loops therefore produce the same required sequence while preserving both sources, even when those two sources alias.

## Complexity

Use a fixed-width array-access cost model. Let s be active size, k block length and p gap. For k>0, insertBlock takes Theta(s-p+k) time and O(1) auxiliary state, with no result allocation. An empty block is constant work after checks. Appending a nonempty block is Theta(k), not automatically constant.

For erasing [f,t) of positive width d, moving s-t survivors and clearing d slots takes Theta(s-t+d), or Theta(s-f). Erasing a nonempty suffix still clears all d vacated slots. An empty interval is constant work. The method uses O(1) auxiliary state. Its explicit clearing policy explains why deleting the whole active range is linear rather than constant.

insertedCopy takes Theta(n+k) time and n+k returned slots for a growing result, plus O(1) working state. Empty inputs take constant work but still return a fresh empty object. To obtain the same block with repeated single insertions at a fixed gap, insert its values in reverse order. The moved suffix grows after each insertion, giving Theta(k times the original suffix length plus k squared) work for k>0. The block operation moves that old suffix only once.

## Patterns, conditions and failure cases

Recognize a positional ordered edit by a contiguous range that changes index. Recognize a compaction by a stream of survivors that can be written no farther right than the current read. Recognize a fixed-capacity expansion by final output positions that can be settled from the back while skipping virtual positions beyond capacity. Each needs different retained state.

An aliasing insertion block breaks this in-place template because shifting storage can also change the supposed source block. A fresh destination handles that case. Unsorted input breaks adjacent-run deduplication. A fixed-length expansion must discard overflowing suffix output, while a logical-prefix deletion returns its retained count. None of those failures is repaired merely by changing loop direction.

## Edge cases and common mistakes

Check empty active prefixes, first and final gaps, zero-length blocks, full storage, empty/all erasure, half-open endpoints, aliases, duplicate values, zero and signed extrema. Invalid calls must leave mutable input unchanged under the stated contract.

Do not use capacity as logical size, write a block before preserving its whole suffix, forget a returned size, treat zero as an empty marker or hide a clone when calling an operation constant-space. Do not assume all methods that modify input have the same output length or failure behavior.

## Practice by difficulty

### Easy

[Duplicate Zeros](../../problem-sets/duplicate-zeros.md), official 1089, contrasts repeated shifting, a linear extra array and backwards virtual expansion in the same fixed-length object. [Remove Duplicates from Sorted Array](../../problem-sets/remove-duplicates-from-sorted-array.md), official 26, contrasts repeated stable deletion with validated stable run compaction. Both have original separate explanations and checked Java stubs. The latter is a concrete exercise here, not completion of later source row 04.08.

## Revision notes

State physical length, active size, order and ownership before touching the array. For each write, name the original values still needed. Open ordered gaps right to left and close them left to right. Batch a contiguous edit when possible. Count returned storage, validation, copying and deliberate clearing separately.

## Interview questions

### Are Element Shifting and In-place Modification competing algorithms?

No. Shifting describes movement and in-place describes reuse of caller storage. A right shift can be done in place; a fresh insertion can copy the same moved sequence into another object. A compaction is in-place without repeatedly shifting an entire suffix.

### Why is the block required not to alias storage?

A shift can change components that the block copy would later read. Rejecting aliasing before writes keeps the template constant-workspace and its source stable. insertedCopy has a fresh destination, so it can support aliased read-only sources instead.

### Why does erasing a suffix still cost more than constant time here?

This helper explicitly clears every vacated old active slot. The logical size change alone is constant, but the promised clearing is not. Another contract could choose not to clear, but that is a different method policy.

### Why validate sorted input before run compaction?

The proof relies on equal values being adjacent. A full preliminary check rejects an unsorted input before mutation instead of returning a plausible incomplete set. It makes the checked implementation two linear passes.

## Related concepts

[Traversal](01-array-traversal.md), [method contracts](../../patterns/method-contracts.md), [in-place reversal](../../patterns/in-place-algorithms.md) and [the storage/movement comparison](../../comparisons/shifting-vs-in-place-modification.md) support this note. Continue with [Maximum & Minimum Element](03-maximum-and-minimum-element.md), whose read-only bounds need no structural writes. Reversal, deduplication and later Arrays source rows remain independently unfinished.

[Arrays](../README.md) | [Repository root](../../README.md)
