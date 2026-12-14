# A seven-occurrence merge ledger

[Sorting chapter](../07-sorting-algorithms/README.md) · [Repository root](../README.md)

## The question

Merge A=[-3,2,2], B=[], C=[-3,0,7], D=[2]. Keep all occurrences. Inputs remain unchanged. Equal values use row order, then column order. Row letters are presentation labels for indices 0 through 3.

![Diagram: merge-sources-ledger](../07-sorting-algorithms/diagrams/merge-sources-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Heads A0=-3, C0=-3, D0=2<br/>Emit A0, expose A1=2"] --> B["Heads C0=-3, A1=2, D0=2<br/>Emit C0, expose C1=0"]
 B --> C["Emit C1=0, expose C2=7<br/>A1 and D0 still wait"]
 C --> D["Emit A1=2, then A2=2<br/>Earlier source wins equal values"]
 D --> E["Emit D0=2, then C2=7<br/>All seven occurrences preserved"]
```

</details>

## Before starting

All rows are non-decreasing. k=4, r=3, N=7. The initial frontier is A0=-3,C0=-3,D0=2. The empty B contributes nothing. The frontier is shown in sorted candidate order, not as a claim about PriorityQueue's internal layout.

## Consume and replace

1. Emit A0=-3. Its next occurrence A1=2 replaces it. Prefix [-3].
2. Emit C0=-3. Insert C1=0. Prefix [-3,-3].
3. Emit C1=0. Insert C2=7. Prefix [-3,-3,0].
4. Emit A1=2. Insert A2=2. Prefix [-3,-3,0,2].
5. Emit A2=2. A is exhausted, so add no replacement. Prefix [-3,-3,0,2,2].
6. Emit D0=2. D is exhausted. Prefix [-3,-3,0,2,2,2].
7. Emit C2=7. C is exhausted and the heap becomes empty. Prefix [-3,-3,0,2,2,2,7].

After every removal, only the winning source advances. At emission four, A2=2 wins before D0=2 because A's row index is smaller. This is an explicit origin policy. A queue comparing values alone could choose either 2 without breaking value order.

## Check the invariant at the useful point

Just before emission three, the heads are A1=2,C2=7,D0=2. A's hidden suffix is only A2=2. It is not smaller than A1. C has nothing after 7, and D has nothing after 2. Choosing A1 cannot skip a smaller occurrence. This is the same argument used at every iteration, not a property unique to this example.

## What the trace owns

`SortedSources.trace` stores an immutable candidate list and immutable prefix for every emission. Later changes to the caller's array cannot change the saved record values. Saving all prefixes costs quadratic total entries in the number of outputs, so the trace accepts at most 48 rows and 48 values. The ordinary merge does not retain those snapshots.

## Reproduce and challenge it

Run [SortedSourcesDemo](../07-sorting-algorithms/src/main/java/atlas/sorting/SortedSourcesDemo.java) after compiling the chapter. The [JUnit test](../07-sorting-algorithms/src/test/java/atlas/sorting/SortedSourcesTest.java) checks each trace frontier against independent cursor positions and confirms immutable lists. Replace C with[7,0] and the checked API rejects the input. Without that check, hiding 0 behind 7 would invalidate the proof.

## Transfer

The same successor rule becomes next-node selection in [Hard 23](../solutions/multiway-list-copy-23.md). [Medium 373](../solutions/multiway-pairs-373.md) exposes the next column from an implicit sorted row. [The main note](../07-sorting-algorithms/notes/13-merge-k-sorted-arrays.md) explains bounds and alternatives.
