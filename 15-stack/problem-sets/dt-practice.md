[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the daily temperatures row

## What the row already holds

The row's own question is the wait for a warmer day, and both routes for it are complete here, so no practice slot is spent on the plain version. The two picks both ask which element owns a stretch of the array: one by a prime score, one by where the sorted order breaks.

## Pick one: 2818 Apply Operations to Maximize Score, Hard

An array of positive integers and a budget of operations, where each operation picks a subarray and multiplies the score by its element of highest prime score, taking the smallest index on a tie. The official examples are the array eight, three, nine, three, eight with two operations answering eighty one, and the array nineteen, twelve, fourteen, six, ten, eighteen with three operations answering four thousand seven hundred and eighty eight. The official statement is at https://leetcode.com/problems/apply-operations-to-maximize-score/ and the method name maxScore follows the official template.

The lesson is the row's own stack used twice per element: the next element with a strictly higher prime score bounds it on the left, and the next element with a higher or equal prime score bounds it on the right, so the number of subarrays that would pick this element is the two distances multiplied. The elements are then taken from the largest value down, each as many times as it is reachable, and a fast power finishes the product.

## Pick two: 1574 Shortest Subarray to be Removed to Make Array Sorted, Medium

An array, and the answer is the length of the shortest subarray whose removal leaves the rest non-decreasing. The official examples are the array one, two, three, ten, four, two, three, five answering three, the array five, four, three, two, one answering four, and the array one, two, three answering zero. The official statement is at https://leetcode.com/problems/shortest-subarray-to-be-removed-to-make-array-sorted/ and the method name findLengthOfShortestSubarray follows the official template.

The lesson is a boundary found by scanning, which is the row's shape without the stack: the kept elements are a prefix and a suffix, each already sorted, so the suffix starts where the order last breaks from the right and the prefix is grown one position at a time while the suffix start moves right until the two ends fit. The shortest removal is the smallest gap between them.

## How the two fit the row

Both ask where a stretch of the array ends, which is what the wait measures.

- 2818 bounds every element by the first position to its right that beats it on prime score, which is the row's comparison with a different key.
- 1574 finds the first position where the order breaks, which is a boundary read from the right rather than from the left.
- Neither is the row's own question, and each page says plainly which part of the row it uses.

## What to do

1. Walk 2818 on the first official example, writing the prime score of each element and the two bounds.
2. Say why the left bound uses a strictly higher score and the right bound a higher or equal one.
3. Walk 1574 on the first official example and mark where the suffix starts.
4. Say what 1574 answers for an array that is already sorted, and why the empty removal is allowed.

![Diagram: 2818 bounds each element](../diagrams/dt-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2818 bounds each element"]
 A --> B["1574 finds the break"]
 B --> C["Both answer a boundary"]
```

</details>

