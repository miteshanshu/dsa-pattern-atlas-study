# Remove Duplicates from Sorted Array

[Official problem 26](https://leetcode.com/problems/remove-duplicates-from-sorted-array/), Easy. Given nondecreasing input, retain one occurrence of each value in its original relative order at the beginning of the same array. Return the number k of unique values. Only the first k slots are result data; trailing slots may be ignored. Physical array length does not shrink.

Official length is one through thirty thousand; values are minus one hundred through one hundred, and input is already sorted. Both official examples are checked below. The actual Java judge method is `public int removeDuplicates(int[] nums)`. Course methods additionally accept empty arrays and all sorted int values, reject null, and verify sortedness before mutation. They do not sort an invalid input silently.

## Required concepts and recognition

Equal values are adjacent because input is sorted. Keeping the first value of every run therefore keeps one representative of every distinct value, in order. Without sortedness, comparing only with the last retained value would miss a duplicate separated by another value.

I distinguish removing positions repeatedly from building the final survivor prefix directly. Both can modify the original array with constant state, but only one avoids repeatedly moving an entire suffix. Read [In-place Modification](../patterns/in-place-modification.md) and [Insertion & Deletion](../04-arrays/notes/02-insertion-and-deletion.md).

## Hints in increasing detail

1. What does sorted order say about where another copy of the current value can occur?
2. A direct method can repeatedly delete the next component when it equals the previous active component.
3. Keep a write boundary for unique representatives and compare the next value with the most recently retained representative.
4. Because each write destination is at or behind the current read, copying a new representative cannot destroy an unread original. Validate the sortedness promise before writing if the local method promises unchanged input on invalid calls.

## Approach 1, repeated stable deletion

Validate the complete order first. Let size be the active length and read begin at one. If the current active value equals its predecessor, erase just that component and reduce size. Stay at the same read index to classify the value shifted into it. Otherwise advance read.

```java
  public static int uniqueByDeleting(int[] sorted) {
    requireSorted(sorted);
    int size = sorted.length;
    int read = 1;
    while (read < size) {
      if (sorted[read] == sorted[read - 1])
        size = ArrayRangeEdits.eraseInterval(sorted, size, read, read + 1);
      else read++;
    }
    return size;
  }
```

This baseline calls [ArrayRangeEdits.eraseInterval](../04-arrays/src/main/java/atlas/arrays/ArrayRangeEdits.java), which preserves survivor order and explicitly clears vacated old active slots. That clearing is its policy, not an official requirement. Rechecking prevents adjacent equal values from being skipped.

## Approach 2, stable run compaction

After complete validation, return zero for empty course input. Otherwise keep the first component and set write to one. For each later original position, compare its value with the last retained representative. If different, copy it at write and advance write. If equal, it adds no new representative.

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

Both methods and their private requireSorted validator are compiled in [ArrayMutationPractice](../04-arrays/src/main/java/atlas/arrays/ArrayMutationPractice.java). Keep the owning class, Objects import and validator, plus the baseline's structural helper when using excerpts. Run `mvn -pl 04-arrays -am test` from the root. No concurrent external mutation is allowed. The checked optimized method performs a validation pass and a compaction pass, not one total pass.

## Correctness and termination

Sortedness makes each distinct value one contiguous run. In the baseline, positions before read contain exactly one representative of each completed run. If current equals the predecessor, deleting it removes an extra occurrence and preserves every other active value's order. Keeping read unchanged checks the replacement from the same run or the start of the next. If current differs, it begins a new run and advancing retains its representative. Each iteration reduces size or advances read, so the unclassified active interval shrinks to nothing.

In compaction, before reading position r, the first write components are exactly one representative of each run in the original prefix [0,r), in order. The last retained component is the value of that prefix's final run. A matching current value belongs to that run and is skipped. A different current value, by sortedness, starts a new run and is appended. write never exceeds read before an append, so no later original position is overwritten. The invariant extends to the next read. At termination every run has exactly one representative, and write is k. The increasing read loop terminates.

The complete preliminary order check performs no writes. If it finds any descending adjacent pair, rejection therefore preserves the entire input. Null rejects before that check. This failure policy is a course guarantee; valid judge inputs already satisfy sorting.

## Detailed dry run

![Diagram: remove duplicates sorted prefix](diagrams/remove-duplicates-sorted-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted: 0,0,1,1,1,2<br/>Validate all adjacent pairs first<br/>Keep first 0, write 1"] --> B["read 1 is another 0<br/>Skip it<br/>Unique prefix: 0"]
 B --> C["read 2 contains 1<br/>Different from last kept 0<br/>Write 1 at index 1"]
 C --> D["read 3 and 4 contain 1<br/>Both equal last kept value<br/>Unique prefix stays 0,1"]
 D --> E["read 5 contains 2<br/>Write at index 2, return 3<br/>Unique prefix: 0,1,2"]
 E --> F["Length remains 6<br/>Only first 3 slots are results<br/>Trailing slots are unspecified"]
```

</details>

[Editable unique-prefix trace](diagrams/remove-duplicates-sorted-prefix.mmd). A repeated value does not advance write. A new value may be assigned into an already processed position. That is the safe direction for compaction.

The first official example `[1,1,2]` keeps one first, skips the second one and writes two at index one. Return two with prefix `[1,2]`. The second `[0,0,1,1,1,2,2,3,3,4]` produces prefix `[0,1,2,3,4]` and returns five. Remaining positions are not part of either answer.

On an unsorted input `[1,2,1]`, a last-kept-only method without validation would incorrectly retain all three positions. Our methods reject before writes rather than silently sorting or claiming the prefix is unique.

## Complexity and alternatives

Repeated deletion takes Theta(n squared) worst-case time because many removals near the front move long suffixes. An all-equal input repeatedly shifts lengths n-2 through zero. With no duplicates, validation and the scan are Theta(n). It uses O(1) auxiliary state and no result array.

Compaction, including the complete preliminary validation, is Theta(n) for growing input. It uses O(1) auxiliary state and no new output slots. Empty course input takes constant work. The return value is a count, not allocated output storage.

A HashSet could detect repeats in an unsorted sequence but adds storage and a different problem contract. Sorting first would mutate order and add work that the given promise already makes unnecessary. End replacement is not interchangeable here: it need not preserve sorted survivor order. A future separate deduplication source row must discuss its own mapped choices; this exercise alone does not complete that row.

## Edge cases and mistakes

Check one component, one long run, all-distinct input, changes at the first and final run, negative values and full-int extrema in the course extension. The official bound on values limits possible distinct values but not array length. Do not confuse k with the final unique value.

Do not inspect ignored trailing slots as output, require clearing from every method, advance after a deletion before rechecking the replacement, lose the first representative, or apply adjacent-run reasoning to unsorted input. Changing physical length is neither possible nor required.

## Verification and judge mapping

Tests check both official examples, empty/singleton inputs, run boundaries, signed extrema, all 1771 nondecreasing arrays of lengths zero through twenty over `{-1,0,1}`, five thousand seeded sorted full-int inputs, explicit unsorted-input preservation and maximum official length fixtures for both methods. An independent distinct-value oracle computes the expected stable unique prefix. Tests compare the returned count and exactly that prefix, never unspecified trailing slots.

For a self-contained Java judge method, adapt one algorithm under removeDuplicates, retain its validator/imports if preserving the course checks, and include the structural helper for the deletion baseline. Do not submit an excerpt with missing helper bodies or replace the stable prefix with an arbitrary set iteration order.

[Source note](../04-arrays/notes/02-insertion-and-deletion.md) | [Duplicate Zeros](duplicate-zeros.md) | [Arrays](../04-arrays/README.md) | [Repository root](../README.md)
