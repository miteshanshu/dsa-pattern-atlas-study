# Insertion Sort Practice

The word insert does not choose the algorithm. First identify what is already ordered, what storage can change, and whether the output is a real sequence or only a count. These problems exercise [sorted prefix maintenance](../patterns/incremental-sorted-prefix.md) and the limits of [array shifting](../patterns/saved-key-shifting.md).

[Repository](../README.md) · [Sorting chapter](../07-sorting-algorithms/README.md) · [Main lesson](../07-sorting-algorithms/notes/03-insertion-sort.md)

![Diagram: insertion reasoning](../diagrams/insertion-sort-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["88: two sorted runs<br/>Spare slots at back"] --> B["Backward merge<br/>No repeated shifts"]
 B --> C["147: linked nodes<br/>Insertion sort required"]
 C --> D["Find predecessor<br/>Relink original node"]
 D --> E["1649: strict counts only<br/>100000 instructions"]
 E --> F["Query frequency prefixes<br/>Do not materialize sorted array"]
```

</details>

## Easy 88, Merge Sorted Array

[Official statement](https://leetcode.com/problems/merge-sorted-array/) supplies two nondecreasing arrays. The first array has m+n slots, with only its first m entries live. Its final n zeros are padding, not a value sentinel. Write the merged result into `nums1` without returning a new array. Either live run may be empty, total size is 1 through 200, and keys range from -10^9 to 10^9. The follow-up asks for O(m+n) time.

Repeatedly inserting the second run into the first would preserve order but can repeatedly shift the same values. Recognize the stronger structure: both runs are already ordered and spare slots are at the back.

Hint 1: What happens if output grows from the beginning and overwrites an unread value? Hint 2: Compare the largest remaining value in each run. Hint 3: Write that larger value into the final unused output slot and move its source pointer. Continue while the second run still has values. The [separate solution](../solutions/merge-sorted-array-backward-88.md) proves why the unread first run is safe.

## Medium 147, Insertion Sort List

[Official statement](https://leetcode.com/problems/insertion-sort-list/) explicitly requires insertion sorting a singly linked list. It has 1 through 5000 nodes with values from -5000 to 5000. Return the sorted head. The source's graphical example is not reused here; the lesson has its own diagrams.

Maintain a sorted consumed list, save the unread successor, and place the removed node after its proper predecessor. Array movement disappears, but finding the predecessor still costs work. Preserve actual nodes instead of rebuilding equal values into new nodes.

Hint 1: A dummy head makes insertion before the old first node ordinary. Hint 2: Pass existing equal keys so stable identity order is kept. Hint 3: If the new node is at least the sorted tail, append it directly; otherwise scan from the dummy. Save the unread next pointer before changing any link. The [separate solution](../solutions/insertion-sort-list-stable-147.md) traces exact links and the tail invariant.

## Hard 1649, Create Sorted Array through Instructions

[Official statement](https://leetcode.com/problems/create-sorted-array-through-instructions/) processes up to 100000 positive `instructions`, each at most 100000. At each step the cost is the minimum of the number of prior keys strictly less and strictly greater. Equal occurrences count on neither side. Return the total modulo 10^9+7. It does not ask for the final sorted array itself.

A literal shifting array can simulate small examples but has quadratic movement. Binary searching the place still has that movement. Recognize a count query under a bounded key domain. A frequency index can avoid materializing the ordered container.

Hint 1: If seen values have arrived, greater=seen- `lessOrEqual`. Hint 2: Query prefix(value-1) and prefix(value), not two identical strict prefixes. Hint 3: Store prior frequencies in a Fenwick tree, query before updating, and reduce a long total modulo the required modulus. The [separate solution](../solutions/create-sorted-array-frequencies-1649.md) explains the tree intervals and original complete function. This extension does not complete later Fenwick source coverage.

## Local evidence and revision

Current official native statements, difficulty and Java signatures were checked together. The exact three standalone functions passed 89859 independent local cases: 40004 for 88, 30007 for 147 and 19848 for 1649. These include every official example, signed endpoint keys, full node-count boundaries with identity/stability checks, duplicate-sensitive strict counts and a 100000 instruction modulo case. No online submission or acceptance is claimed.

Before reading code, state the requested output and input bound. Then explain why the same sorted-prefix idea becomes backward merge, linked insertion or frequency counting. Describe what an ordinary insertion sorter would do, where its cost comes from, and which stronger fact lets the chosen method do better. Only 07.03 adds source coverage in this batch.
