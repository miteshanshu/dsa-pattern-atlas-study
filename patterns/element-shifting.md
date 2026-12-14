# Element Shifting preserves an ordered positional edit

## Central idea

Move each affected original component to the position that the edited sequence requires. The shift width comes from the edit. A block insertion moves a suffix right by k; stable interval erasure moves its surviving suffix left by the interval width.

## Why it works

The unaffected prefix already has its final positions. The affected suffix keeps the same relative order, only with a fixed index offset. A safe copy order makes every source available until its final read. For overlapping right movement, read from high indices down. For overlapping left movement, read from low indices up.

## Recognition clues

The problem names an index or contiguous interval, requires relative order, and changes where later components belong. Distinguish that from replacing a value, swapping endpoints or partitioning without order. If several adjacent edits can be expressed as one block, check whether the same suffix is being moved repeatedly.

## Preconditions and ownership

The implementation below receives a valid used prefix [0,size), a gap from zero through size, enough spare capacity and a separate nonnull block. block must not be the storage object. All checks occur before writes, including this alias policy. The caller retains the returned new size. Physical length stays fixed and aliases of storage see the change. No concurrent external mutation is allowed.

## Typical problem types

Ordered buffers, positional insertion, stable range erasure and fixed-capacity simulations. [Duplicate Zeros](../problem-sets/duplicate-zeros.md) starts with repeated shifting but later replaces it with a different whole-output construction. [Sorted unique-prefix removal](../problem-sets/remove-duplicates-from-sorted-array.md) shows when compaction avoids repeatedly closing individual gaps.

## Template implementation

```java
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
```

The complete [ArrayRangeEdits owner](../04-arrays/src/main/java/atlas/arrays/ArrayRangeEdits.java) supplies checkSize and Objects. Keep that class and its imports when running the excerpt. Use `mvn -pl 04-arrays -am test`. This is a checked block insertion, not a standalone generic solution for every shifting problem.

## Worked example and dry run

Use active `[2,8,10]` in capacity seven, block `[4,6]`, gap one. First copy original ten from two to four. Then copy original eight from one to three. The still-unwritten block positions one and two no longer contain any source that will be needed. Write four and six there. The used sequence becomes `[2,4,6,8,10]` and size becomes five.

![Diagram: element shifting](diagrams/element-shifting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Open 2 positions at gap 1<br/>Original suffix: index 1 is 8<br/>index 2 is 10"] --> B["Read highest original first<br/>Copy 10 from 2 to 4<br/>Unread old 8 stays intact"]
 B --> C["Copy 8 from 1 to 3<br/>Whole old suffix now settled<br/>No old suffix reads remain"]
 C --> D["Copy external block 4,6<br/>into indices 1,2<br/>Used: 2,4,6,8,10"]
 D --> E["Invariant follows sources<br/>Every future read still has<br/>its original value available"]
```

</details>

[Editable source](diagrams/element-shifting.mmd). The invariant belongs to original source values, not to whichever duplicate values happen to be visible during the move.

## Correctness and termination

Before source r, originals above r already occupy their destinations k later, and originals at or below r that still need reading remain intact. A right-shift write lands above r, so it cannot destroy a future lower source. Decreasing r preserves the invariant and eventually finishes the suffix. The independent block can then fill its final range. Combining unchanged prefix, block and shifted suffix yields exactly the edited sequence.

For stable erasure, destination is smaller than source, so increasing source preserves all later unread components. Clearing vacated slots occurs only after the final survivor prefix and is a separate method policy. Both directions terminate by shrinking an integer source interval.

## Complexity

For a nonempty k-component block at gap p in active size s, work is Theta(s-p+k), with O(1) auxiliary state and no returned array allocation. An empty block is constant after checks. Appending k values still needs Theta(k) writes. Closing a nonempty erased interval [f,t) costs Theta(s-t) movement plus the explicit clearing of t-f slots, giving Theta(s-f) for this implementation.

A fresh inserted copy has different ownership and n+k returned slots. Repeating single insertions can move the same old suffix k times. To obtain the same final block using repeated insertion at one fixed gap, insert block values in reverse order; its total moved suffix includes both old values and previously inserted values. One block move avoids that repeated work.

## Common variants

A bulk-copy API can define overlap behavior, but its short call is not evidence of constant time or a particular hidden implementation allocation. A fresh destination removes source/destination overlap. Unordered end replacement can avoid stable movement only when the output permits a different survivor order. Sparse or linked representations have different position and update costs.

## Common mistakes and failure conditions

Writing the block before moving its whole old suffix, moving right from low to high, moving left from high to low, using capacity as size, accepting an aliasing source without a proof, or silently assuming cleared zeroes define the sequence. A full buffer cannot hold the insertion without another storage choice. A read-only caller cannot accept the same-object template.

## Alternative patterns and related concepts

Use [In-place Modification](in-place-modification.md) to state the ownership and result-range contract. Use [the comparison](../comparisons/shifting-vs-in-place-modification.md) to keep storage and movement separate. Use read/write compaction when an entire predicate-based survivor prefix can be formed directly rather than by repeated positional deletion.

[Insertion & Deletion](../04-arrays/notes/02-insertion-and-deletion.md) | [Arrays](../04-arrays/README.md) | [Repository root](../README.md)
