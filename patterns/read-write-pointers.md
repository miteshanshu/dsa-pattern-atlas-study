# Read-write pointers, build a stable output prefix

## Central idea

Read every original item once. Write only the items the output keeps. The two indices are positions with different jobs, not a fast runner and a slow runner moving at fixed speeds. Their relation protects unread input. At scan-loop entry, from <= write <= read <= to.

## Why it works

The prefix [from,write) contains exactly the retained original values from [from,read), in order. A kept value is appended to this prefix. Since write never exceeds read, that copy changes only consumed storage or the saved current item. No future input is overwritten. Skipping an item advances only read. The remaining unread length decreases once per iteration, so the scan terminates and the stable prefix is complete.

The output contract decides what happens next. A logical filter can return the prefix boundary and leave the suffix unspecified. Move Zeroes must retain full physical length and zero every suffix slot. Overwrite compaction alone is only the first part of that answer.

## Recognition clues and preconditions

Look for retaining selected items in their original order, caller-visible mutation, a next free output position and a one-way input scan. No sortedness is needed for nonzero selection. Deduplicating sorted data adds a separate ordering precondition. A general keep predicate must be well-defined on the original values and must not mutate unread storage. The implemented template deliberately uses the fixed pure test item != 0 rather than exposing an unsafe callback API.

The course template accepts every int value in a checked half-open range. Null and invalid endpoints reject before writes. Empty ranges are legal. The result is an absolute suffix-start index, not a count. Outside values stay unchanged and aliases see the writes.

## Typical problem types

Stable zero movement, logical value removal, sorted duplicate retention and some in-place transformations use this output-prefix idea. They do not all specify the same suffix or the same keep condition. This checkpoint fully implements zero movement. Merely naming later source rows does not review them.

## Template implementation

```java
  public static int byOverwrite(int[] values, int from, int to) {
    check(values, from, to);
    int write = from;
    for (int read = from; read < to; read++) {
      int item = values[read];
      if (item != 0) {
        if (values[write] != item) values[write] = item;
        write++;
      }
    }
    for (int at = write; at < to; at++) {
      if (values[at] != 0) values[at] = 0;
    }
    return write;
  }
```

This exact method comes from the [complete compiled ZeroCompaction class](../04-arrays/src/main/java/atlas/arrays/ZeroCompaction.java). Keep its private check helper, Objects import and owning class. The excerpt is not a standalone file. Run `mvn -pl 04-arrays -am test` at the root.

## Worked example and detailed dry run

Use [0,4,0,2,7,0], from=0,to=6. With read=0, skip zero and leave write=0. At read=1, put four at slot zero and set write=1. Skip read=2. At read=3, put two at slot one and set write=2. At read=4, put seven at slot two and set write=3. Skip read=5. The temporary array [4,2,7,2,7,0] has a correct prefix and an invalid full tail. Clear [3,6) to obtain [4,2,7,0,0,0]. Return three.

![Diagram: read write pointers](diagrams/read-write-pointers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read 0,4,0,2,7,0<br/>Keep original nonzero order"] --> B["Append 4, then 2, then 7<br/>write never exceeds read"]
 B --> C["Temporary array 4,2,7,2,7,0<br/>First 3 slots are established"]
 C --> D["Prefix-only filter<br/>Return boundary 3<br/>Remaining values unspecified"]
 D -. "A stronger output contract" .-> E["Full Move Zeroes<br/>Clear remaining slots 3,4,5<br/>Result 4,2,7,0,0,0"]
 E --> F["The keep rule gives a prefix<br/>The required output decides the tail"]
```

</details>

[Editable diagram source](diagrams/read-write-pointers.mmd).

## Complexity

For m selected positions, m scan iterations plus m-k suffix checks give Theta(m+1) time with constant scalar workspace. There is no nested rescan. The returned boundary is one scalar. A fresh result alternative adds m output slots, even if every original value is zero. Repeated shifting is quadratic in a long gap because one retained value may cross many zeros.

## Write cost is a separate metric

![Diagram: compaction write cost](diagrams/compaction-write-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Fix the unique required final array<br/>Compare each original slot with its final value"] --> B["Every differing slot needs at least one write<br/>Equal slots need no write"]
 B --> C["Output prefix destinations increase once<br/>Final suffix is disjoint from the prefix"]
 C --> D["Before its destination check<br/>A slot still holds its original value<br/>Skip equality, assign only a difference"]
 D --> E["Exactly one write per differing slot<br/>A lower bound for slot writes is met"]
 E --> F["Comparisons and scan work still count<br/>This is not minimum total operations<br/>Swaps have a different write cost"]
```

</details>

[Editable diagram source](diagrams/compaction-write-cost.mmd).

Every output prefix destination is considered once, and the final suffix is disjoint from those destinations. Before its destination check, that slot still has its original value. The conditional assignment therefore writes exactly the positions whose original and required final values differ. This meets a necessary array-slot-write lower bound, but it spends comparisons to save writes. It is not a universal minimum-operation theorem. Payload duplicates matter for this count.

## Variants

A swap frontier keeps [write,read) zero throughout and moves a current nonzero into that known gap. It needs no tail fill, but can write more slots. A prefix-only filter leaves unspecified tail data. A fresh buffer is simpler ownership-wise but not in place. A fused transform can append an item only once its final value is known and no future operation will revisit it. [Apply Operations](../problem-sets/apply-operations-to-an-array.md) proves that extra condition rather than assuming all loops can be fused.

## Common mistakes and failure conditions

Clearing future positions before reading them loses data. Incrementing write on rejection creates holes. Treating write as a count in a nonzero-offset range returns the wrong coordinate. Claiming that the overwrite gap is all zero uses the swap proof for different code. Swapping from the opposite end can reorder retained items. A predicate that changes unread input breaks the original-subsequence argument. A length-expanding transformation can make write pass read and needs another storage or traversal strategy.

Literal zeros have no distinct record identity. This implementation does not solve arbitrary stable two-group record partitioning. Nor is it Floyd cycle detection, a sorted-pair elimination rule or a fixed-width sliding window.

## Alternatives, practice and related patterns

Use a fresh buffer if input must remain unchanged. Use stable shifts for a small explanatory baseline. Use mirror or cyclic placement for a specified permutation, not a keep/drop output. The [comparison](../comparisons/stable-compaction-vs-permutation.md) gives counterexamples.

[Move Zeroes](../problem-sets/move-zeroes.md) tests the full suffix and guarded writes. [Apply Operations](../problem-sets/apply-operations-to-an-array.md) tests when output becomes final. Both are verified Easy practices with original Java and local ordinary-instance adapters. [Two pointers](two-pointers-boundaries.md) | [Linear traversal](linear-traversal.md) | [Arrays](../04-arrays/README.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Root](../README.md)
