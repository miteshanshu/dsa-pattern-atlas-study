# The ledger of one sorted search

[Backtracking](../README.md) | [Repository root](../../README.md)

## The case

The candidates are 1, 1, 2 and 5, the target is 3, and the search keeps the distinct answers. The sorted array is 1, 1, 2, 5, so the two copies of 1 are neighbours. The lines below are the exact output of `CombinationSumII.trace(new int[] {1, 1, 2, 5}, 3)` from the lesson program.

![Diagram: Ledger of the sorted search](../diagrams/combination-sum-ii-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted 1,1,2,5"] --> B
 B["Take the first 1"] --> C
 C["Take the second 1"] --> D
 D["Too large, stop"] --> E
 E["Take 2, keep the answer"] --> F
 F["Skip the twin of 1"]
```

</details>

## Reading the lines

A take prints `take v at index i`. A skip of a repeated value prints `skip duplicate v at index i`. An answer prints `answer [...]`. A loop that meets a value larger than the remaining target prints `stop at index i with remaining r` and ends.

The ten lines in order:

1. take 1 at index 0
2. take 1 at index 1
3. stop at index 2 with remaining 1
4. take 2 at index 2
5. answer [1, 2]
6. stop at index 3 with remaining 2
7. skip duplicate 1 at index 1
8. take 2 at index 2
9. stop at index 3 with remaining 1
10. stop at index 3 with remaining 3

## What the lines show

Lines 1 to 3 take both copies of 1 and then meet the value 2 with a remaining target of 1, so the loop stops instead of taking it. Line 4 is the same level taking 2 with a remaining target of 2, and line 5 is the only answer, 1, 2. Line 6 is the level that holds one 1 finishing its loop.

Line 7 is the skip doing its work: at the top level, the second copy of 1 is refused because the value 1 was already tried there. Without that line the search would take the second copy of 1 and build 1, 2 a second time, which is the duplicate the row is about.

## What the ledger teaches

The answer 1, 2 is built once, and the path that would build it again is the one line 7 removes. The dead ends are of one kind here, a value larger than the remaining target, which the sorted order turns into a stop instead of a walk over the rest of the array.

## The counts

The lesson program reports 17 calls and a depth of 3 for the row's own case of seven candidates against the target 8, and the plain search there keeps 6 answers where the sorted search keeps 4. The trace itself prints the branches instead of a call count.
