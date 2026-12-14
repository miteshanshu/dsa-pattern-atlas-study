# Practise missing-positive selection with the exact contract

[Searching](../06-searching-algorithms/README.md) | [Repository](../README.md)

![Diagram: Practise missing-positive selection with the exact contract](diagrams/kth-missing-positive.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["1539 asks kth missing positive"] --> B["Input is strictly increasing
Not duplicates and not arbitrary order"]
 B --> C["Prove count is nondecreasing"]
 C --> D["Find first count at least k
Cover boundaries 0 and n"]
 D --> E["Verify absent result and rank
Keep input unchanged"]
```

</details>

## Easy, 1539 Kth Missing Positive Number

[Official problem](https://leetcode.com/problems/kth-missing-positive-number/). The current native statement is free and verified. Given strictly increasing positive arr and positive k, return the kth positive integer absent from arr. Constraints are 1<=arr.length<=1000,1<=arr[i]<=1000 and 1<=k<=1000. Java's exact method is `public int findKthPositive(int[] arr, int k)`. Official examples are [2,3,4,7,11],k=5 returning 9 and [1,2,3,4],k=2 returning 6.

This directly practises the source mapping Binary Search on Missing Count. First hint: count how many positive integers exist through arr[i], then subtract how many are stored. Second hint: compare consecutive derived counts to prove nondecreasing order. Third hint: find the first count at least k, including the no-real-index case. Final hint: at boundary b there are b present values below the absent answer, so answer=k+b. Prove it with both neighboring inequalities rather than memorizing the expression.

Attempt [the main lesson](../06-searching-algorithms/notes/15-find-kth-missing-positive.md) and [trace](../worked-examples/kth-missing-five-probes.md) before opening the [separate original solution](../solutions/kth-missing-positive-1539.md). The implementation must not mutate input. Check first gap, beyond-last selection, one element, consecutive values, plateaus and a count jump over k. The generic library's empty input and large-rank long result are explicit extensions, not official input promises.

## Related contracts, not extra source completion

[268 Missing Number](https://leetcode.com/problems/missing-number/) is verified free Easy with an unsorted array of distinct values 0..n and exactly one absence. Explain why the sorted-positive index formula cannot be applied unchanged. It is a comparison exercise, not a claimed direct application or an extra judge implemented in this checkpoint.

[1060 Missing Element in Sorted Array](https://leetcode.com/problems/missing-element-in-sorted-array/) is officially identified as paid Medium. Full native statement and snippets were unavailable. A secondary description uses a shifted origin; details are explicitly mirror-only in the [comparison](../comparisons/missing-positive-contracts.md). No subscription, purchase or verified standalone contract is claimed. No unrelated Hard problem is added to fill a label.

## Review questions

Why are duplicates invalid? Why can counts be equal? Why search >= rather than ==? Why is b=n safe without reading arr[n]? What prevents midpoint or answer overflow? Where is the cost of full order validation? Can the trace be edited? Does changing the caller's array change an already prepared snapshot? The [tests](../06-searching-algorithms/src/test/java/atlas/searching/MissingPositiveSearchTest.java) answer these with executable checks. Local harness success is not an online accepted submission.
