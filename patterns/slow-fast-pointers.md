# Slow-fast pointers, retained output versus unread input

## Central idea and recognition

In this source row, slow and fast describe two different progress roles. Read visits every original position. Write advances only when an item belongs in the retained output. Neither has a fixed speed. The useful relation is from<=write<=read<=to, not a rule that one index must advance twice.

Use the pattern when output can be built as a prefix of the same array and the next decision can be made from safe retained state. Sorted duplicate removal is one example. Its next decision needs only the last retained representative because all copies of a value are adjacent. Without that precondition, [1,2,1] defeats the last-representative test.

This guide implements original Arrays 04.08's Slow-Fast Pointers label. It does not complete a later deduplication source row merely because that row uses the same guide. It is also not Floyd cycle detection. An index graph and a proof about meeting in a cycle would be another method with another state meaning.

## Preconditions and contract

The template accepts every int payload in a checked half-open range. It rejects null or invalid endpoints before mutation. It validates the selected range's nondecreasing order before writes, so a late descending pair preserves the whole caller array. Outside values do not need to be sorted and stay unchanged. Empty ranges are allowed.

The result is an absolute end index. Only the selected prefix [from,end) is answer data. The rest of the selected range is unspecified; the physical array length does not shrink. The method allocates no output array. Aliases see the prefix writes, so callers needing ownership isolation should select a fresh-result alternative explicitly.

## Why the invariant is enough

Before each read, the retained prefix is exactly one representative of every run in the original consumed prefix, in order. The last retained representative therefore describes the consumed prefix's current run. Empty output has no such value, so the first append is guarded separately.

A matching current item extends that run and is skipped. A different current item starts a new run and is appended. Sortedness means a different value cannot be an older value returning after an intervening run. This is the piece an unsorted sequence lacks.

Write is at or behind read. Saving the current item before assignment prevents a self-write from losing it, and the append cannot touch a later unread position. Each branch preserves the exact output prefix and advances read. The distance to-read strictly decreases until the original selected range is exhausted. At that boundary the invariant is the final unique-prefix contract.

![Diagram: slow fast retained prefix](diagrams/slow-fast-retained-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Loop entry: output from to write<br/>Original consumed input from to read"] --> B{"Empty output or current differs<br/>from last retained value?"}
 B -->|Yes| C["Append current at write<br/>Advance write"]
 B -->|No| D["Skip this repeated value<br/>Do not move write"]
 C --> E["Advance read in either branch<br/>write never exceeds read"]
 D --> E
 E --> F["At to: return absolute write<br/>Prefix is unique sorted input"]
 F --> G["Output frontier motion<br/>Not linked-list cycle detection"]
```

</details>

[Editable source](diagrams/slow-fast-retained-prefix.mmd).

## Template implementation

```java
  public static int sortedUnique(int[] values, int from, int to) {
    sorted(values, from, to);
    int write = from;
    for (int read = from; read < to; read++) {
      int item = values[read];
      if (write == from || values[write - 1] != item) values[write++] = item;
    }
    return write;
  }
```

This exact compiled method comes from [DistinctPrefixes](../04-arrays/src/main/java/atlas/arrays/DistinctPrefixes.java). Keep the private sorted/check helpers, Objects import and owning class. The complete validator is part of the course failure policy. The excerpt is not a standalone judge file.

## Worked example and dry run

Start with [90,-2,-2,0,0,5,80], from=1,to=6. Validation checks only -2,-2,0,0,5. Write starts 1. Read 1 keeps -2 and write becomes 2. Read 2 is another -2 and leaves write alone. Read 3 contains 0, which differs from the last retained -2; append at slot 2 and move write 3. Read 4 contains another 0 and is skipped. Read 5 contains 5 and writes slot 3. Return 4 with selected unique prefix [-2,0,5].

The boundary 4 means count 3 because from is 1. Sentinels 90 and 80 stay outside the selected region. The stale selected tail is not required to be zero or to retain a particular arrangement. A test comparing the full physical array against a zero-filled expectation would assert a contract this method does not provide.

## Costs and variations

With m selected positions, validation and compaction take Theta(m+1) work and constant scalar workspace. Two linear passes remain linear, but they are not one total pass. A valid-input-only judge adaptation can omit validation only if it states that changed precondition and keeps the official contract.

Keeping at most two copies uses more retained history. [Official 80](../problem-sets/remove-duplicates-from-sorted-array-ii.md) compares against output[write-2] after the first two kept values or carries a run count. It does not compare blindly against the original read position minus two after compaction has overwritten earlier slots. A positive configurable cap needs a separately checked API; this checkpoint implements exactly one and two in their stated methods.

A HashSet can handle separated duplicates in arbitrary input, but it adds membership storage. A quadratic scan of the established output prefix can avoid that set when deterministic constant state matters. Those choices use a shared safe output frontier but different sufficient summaries. Slow-fast movement alone does not prove membership correctness.

## Failure cases, alternatives and practice

Advancing write for every input creates holes or keeps unwanted copies. Reading at to is out of bounds. Treating the returned end as a count fails on nonzero from. Clearing future input before reading loses originals. Removing sortedness validation silently changes the course failure promise; sorting a bad input silently changes its order instead of rejecting it.

Do not confuse this with opposite-end two-pointer elimination. An endpoint swap can reorder survivors and does not maintain the same stable prefix. Do not assume a full suffix contract from Move Zeroes applies to duplicate removal. [Read-write pointers](read-write-pointers.md) explains that shared safety idea, while [HashSet membership](hash-set-membership.md) explains the larger state needed for arbitrary repeats.

[One-copy practice 26](../problem-sets/remove-duplicates-from-sorted-array.md) and [bounded-copy 80](../problem-sets/remove-duplicates-from-sorted-array-ii.md) are distinct verified problems. The new core tests cover every range of 3280 small arrays, separately sorted selections, seeded full ints, invalid late descents, outside sentinels and absolute boundaries. The whole source note provides the independent oracle and complete test evidence.

Why can one last representative replace a set? Why is the output boundary never ahead of unread input? What proves termination if a million repeated values never advance write? Which array slots are actually the answer? Answer those before remembering the loop condition.

[Comparison](../comparisons/sorted-runs-vs-membership.md) | [Source note](../04-arrays/notes/08-remove-duplicates.md) | [Arrays](../04-arrays/README.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Root](../README.md)
