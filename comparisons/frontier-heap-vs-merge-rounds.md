# Frontier heap versus balanced merge rounds

[Sorting chapter](../07-sorting-algorithms/README.md) · [Repository root](../README.md)

Both approaches reuse source order. Neither needs to sort the full collection from scratch. Both preserve every occurrence. Their access patterns and intermediate storage differ.

![Diagram: frontier-heap-vs-merge-rounds](../07-sorting-algorithms/diagrams/frontier-heap-vs-merge-rounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Alternative algorithms, not stages"]
 space
 B["Head frontier<br/>One minimum head selected at a time<br/>Useful for lazy source access"]
 space
 C["Balanced pairwise rounds<br/>Merge adjacent complete runs<br/>Carry an odd run forward"]
 space
 D["Both preserve sorted source order<br/>Choose by access and memory contract"]
```

</details>

## The shared precondition

Each source must be non-decreasing under the output key. An unsorted source invalidates both merge proofs. The checked [SortedSources library](../07-sorting-algorithms/src/main/java/atlas/sorting/SortedSources.java) rejects it before producing output. Empty and ragged rows are valid.

## How the heap chooses

Keep one head per nonempty source. Emit the minimum and advance only that source. The frontier holds r entries. With N total values and k supplied rows, validation and merging take O(k+N log(1+r)). The returned array is O(N), beyond O(r) frontier storage. Immutable key records avoid in-queue mutations. A value/row/column comparator gives deterministic origin ties.

This is useful for lazy sources because it does not need their complete remaining suffixes in memory. The current array API still retains all inputs and returns the complete result. Do not describe that particular API as an external-memory streaming system.

## How balanced rounds choose

Pair adjacent nonempty rows and merge each pair linearly. Carry an odd final row to the next round. Continue until one run remains. At each round, each value is read and written at most once. There are at most ceil(log2 r) rounds. Time is O(k+N log(1+r)), including row checks. Intermediate arrays and current/next row lists give O(N+r) peak live auxiliary storage. Actual allocation volume can be O(N log(1+r)).

The implementation uses row references only for the first round. If r=1 it returns a clone so callers cannot mutate the input through the result. Later merges allocate new arrays. Neither old nor new rows are edited in place.

## Dry run

A=[1,8], B=[2], C=[3,4], D=[5], E=[6,7] first become AB=[1,2,8], CD=[3,4,5], E=[6,7]. The next round becomes ABCD=[1,2,3,4,5,8] plus E. The final merge gives [1,2,3,4,5,6,7,8]. The unpaired E is carried, not discarded.

A heap would instead hold heads 1,2,3,5,6, emit 1 and reveal 8, then emit 2 and exhaust B. These are alternative executions, not steps to run one after the other.

## What not to confuse

Sequentially merging an ever-growing accumulator is not balanced divide-and-conquer. Equal-length rows make that accumulator reread earlier values many times, approaching O(Nr). Flatten-and-sort instead ignores source order and takes O(k+N log(1+N)). The scan reference uses source order but scans all k heads per emission, taking O(k+Nk).

No blanket optimality claim is needed. Already separated value ranges, one active source, specialised keys and external storage can change the best practical choice. Choose from the contract and access pattern rather than the data-structure name.

## Choosing and testing

Use the heap when sources expose next values lazily or only a prefix is needed. Use balanced rounds when complete arrays and sequential merges fit the task. Keep scan/flatten references for reasoning and differential tests. For a single source, cloning may be enough. For many empty sources, include outer-row inspection in every bound.

The [tests](../07-sorting-algorithms/src/test/java/atlas/sorting/SortedSourcesTest.java) compare all four algorithms with an independent flattened-and-sorted oracle on ragged rows, duplicates and signed-int extremes. They also check odd merge levels and input ownership. [The main note](../07-sorting-algorithms/notes/13-merge-k-sorted-arrays.md) includes full code and a frontier trace. [Practice](../07-sorting-algorithms/problem-sets/multiway-practice.md) transfers the idea to real contracts.
