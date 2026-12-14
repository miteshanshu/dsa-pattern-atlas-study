# 373. Find K Pairs with Smallest Sums

## The statement

Two integer arrays sorted in ascending order, and an integer k. Return the k pairs, one element from each array, with the smallest sums, smallest sum first.

## Hints

1. The smallest pair is the first element of each array.
2. From a pair, the next candidates are one step along the first array or one step along the second.
3. A min heap keyed by the sum holds the candidates, and a set of indices keeps each pair from being pushed twice.

## The solution

```java
    /** The k pairs with the smallest sums, ties broken by the first index and then the second. */
    public static List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> pairs = new ArrayList<>();
        if (nums1.length == 0 || nums2.length == 0 || k <= 0) {
            return pairs;
```

## Why the heap is enough

Every pair is reachable from the first pair by steps along one array or the other, and each step only adds a non-negative amount because both arrays are sorted. So the smallest untaken pair is always one of the candidates the heap holds, and taking it makes at most two new candidates.

## What it costs

At most k pairs are taken and each pushes at most two candidates, so the heap work is the k pairs times the logarithm of the heap, and the set holds at most the pairs pushed.

## On the official examples

The arrays 1, 7, 11 and 2, 4, 6 with k three answer the pairs 1 and 2, 1 and 4 and 1 and 6. The arrays 1, 1, 2 and 1, 2, 3 with k two answer the pair 1 and 1 twice.

## Where to read next

- [Practice](../problem-sets/rm2-practice.md)
- [The lesson](../notes/07-meeting-rooms-ii.md)

![Diagram: Find K Pairs with Smallest Sums](../diagrams/rm2-solution-373.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Push the first pair] --> B[Pop the smallest sum]
    B[Pop the smallest sum] --> C[Push its two neighbours]
    C[Push its two neighbours] --> D[Stop at k pairs]
```

</details>
