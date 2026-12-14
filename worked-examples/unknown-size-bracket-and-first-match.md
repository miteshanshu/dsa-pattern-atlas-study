# Trace the bracket and the first matching value

[Lesson](../06-searching-algorithms/notes/12-search-in-infinite-sorted-array.md) · [Repository](../README.md)

![Diagram: Trace the bracket and the first matching value](diagrams/unknown-size-bracket-and-first-match.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
A["Target 9; values -1, 0, 3, 5, 9, 12"] --> B["Probe 0=-1, 1=0, 2=3: too small"]
 B --> C["Probe 4=9 closes bracket 3..4"]
 C --> D["mid 3 gives 5; low becomes 4"]
 D --> E["Lower bound is 4"]
 E --> F["Present value 9 confirms exact match"]
```

</details>

Take the hidden values -1,0,3,5,9,12 and target 9. Read 0=-1, so index 0 is too small and low becomes 1. Read 1=0, move low to 2 and high to 2. Read 2=3, move low to 3 and high to 4. Read 4=9 and stop expansion. The inclusive candidate interval is 3..4, not the entire unknown source.

mid=3+(4-3)/2=3 gives 5, which is below 9. low becomes 4 and search ends. The insertion index is 4. firstIndexOf reads 4 again, sees 9 and returns 4. The demo prints the two exact-match answers 4 and -1, the insertion position 2 for target 2, and expansion/binary probes for target 9.

For target 13 on the same reader, probes 0,1,2,4 are below target and 8 is END. The bracket is 5..8. mid 6 is END, so high=6. mid 5 is 12, so low=6. Return insertion 6, the hidden length. Reading 6 yields END, so exact match returns -1. An out-of-range probe is an expected observation, not an array exception to swallow.

For values 1,2,2,2,9 and target 2, index 0 is false and index 1 is true, returning 1. For values 0,0,0,2,2,2,2,2,9, expansion reaches 4 with equality, but the first 2 is at 3. The binary stage must still search 3..4. Returning the first equal expansion probe would return the wrong duplicate.

For an empty reader, read 0 is END. The lower bound is 0 and exact match is absent. For the virtual identity reader of length Integer.MAX_VALUE and target Integer.MAX_VALUE, every valid value is too small. Expansion saturates at Integer.MAX_VALUE, sees END, and lower bound returns that legal insertion position without ever overflowing an index.
