# 2570. Merge Two 2D Arrays by Summing Values

## The statement

Two lists of key-value pairs, each sorted by key, merged into one list sorted by key, where a key in both lists appears once with its values added.

## Hints

1. Both lists are sorted by key, so the smallest key not yet written is at one of the two fronts.
2. One pointer per list, and write the smaller key.
3. Equal keys are one output with the two values added, and both pointers move.

## The solution

```java
    /** The merged key-value pairs, keys ascending, equal keys summed. */
    public static int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        List<int[]> merged = new ArrayList<>();
        int left = 0;
        int right = 0;
        while (left < nums1.length || right < nums2.length) {
            if (right == nums2.length || (left < nums1.length && nums1[left][0] < nums2[right][0])) {
```

## Why one pass is enough

Each list is sorted, so the smallest unwritten key is always one of the two fronts, and taking it can never skip a smaller key behind it. Equal keys are consumed together, so a key never appears twice in the output.

## What it costs

One pass over the two lists together, and an output list as long as the distinct keys.

## On the official examples

The lists 1, 2 and 2, 3 and 4, 5 against 1, 3 and 3, 4 and 4, 1 answer 1, 5, then 2, 3, then 3, 4, then 4, 6, because the key 4 appears in both lists. The lists 2, 4, 3, 6, 5, 5 against 1, 3 and 4, 3 answer five pairs, with no key shared.

## Where to read next

- [Practice](../problem-sets/uni-practice.md)
- [Sorting with a greedy merge](../../patterns/sorting-greedy-merge.md)

![Diagram: Merge Two 2D Arrays](../diagrams/uni-solution-2570.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One pointer per list] --> B[Write the smaller key]
    B[Write the smaller key] --> C[Sum equal keys]
    C[Sum equal keys] --> D[Advance both on a match]
```

</details>
