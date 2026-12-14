# Wave and local-order practice

[Wave note](../notes/16-wave-zigzag-sorting.md) | [Sorting chapter](../README.md) | [Repository](../../README.md)

Current statements and Java starters were checked 25 November 2026. The ladder includes direct wave exercises and marked transfer problems. Difficulties are the platforms' current labels, not my estimate. No online submission or personal solve claim is made.

![Diagram: Practice contracts](../diagrams/wave-practice-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Practice by the contract"]
 space
 B["922: index parity<br/>Repair two wrong positions"]
 space
 C["GFG: sorted and smallest wave<br/>Swap adjacent sorted pairs"]
 space
 D["1968: distinct neighbor averages<br/>Use strict local extrema"]
 space
 E["324: strict wave with duplicates<br/>Reverse the rank halves"]
 space
 F["135: fixed ratings, minimum candy<br/>Combine both directional bounds"]
```

</details>

## Easy: positional repair before inequalities

[922. Sort Array By Parity II](https://leetcode.com/problems/sort-array-by-parity-ii/) is Easy and free. Half the values are even and half odd. Match value parity to index parity. It teaches finding a second wrong slot whose exchange fixes both positions. It is a warmup, not a wave inequality problem. Hint 1: only an odd value at an even index needs a partner. Hint 2: that partner is an even value at an odd index. Hint 3: advance an odd-index pointer monotonically; balanced counts guarantee a partner. [Original solution](../../solutions/wave-parity-922.md).

## Medium: choose the exact wave contract

[Wave Array](https://www.geeksforgeeks.org/problems/wave-array-1587115621/1) is currently Medium, not the Easy label in older excerpts. The current Java starter is `sortInWave(int[] arr)`, not the older `convertToWave(n,arr)`. Input is sorted, duplicates are not excluded, modification is in place, and the smallest lexicographic peak-first wave is requested. Hint 1: use the sorted precondition. Hint 2: decide the smallest feasible first pair before moving on. Hint 3: the smallest feasible first pair is the second-smallest value followed by the smallest, including the equal case; repeat on the remaining sorted multiset. [Original solution and duplicate-aware proof](../../solutions/wave-gfg.md).

[1968. Array With Elements Not Equal to Average of Neighbors](https://leetcode.com/problems/array-with-elements-not-equal-to-average-of-neighbors/) is Medium/free and has distinct values. Hint 1: a local maximum or minimum cannot be the average of its two neighbors. Hint 2: construct a strict alternating order using distinctness. Hint 3: the one-pass non-strict repair becomes strict automatically because values are distinct. [Original solution](../../solutions/wave-average-1968.md).

[324. Wiggle Sort II](https://leetcode.com/problems/wiggle-sort-ii/) is Medium/free, not Hard. It requires strict valley-first inequalities with duplicates and guarantees a valid answer. Hint 1: adjacent equality is now illegal. Hint 2: split sorted ranks into small and large halves. Hint 3: read both halves backward when interleaving. The standalone answer is O(n log n)/O(n), while the library also demonstrates expected-linear virtual partition with an atomic work copy. Neither is falsely described as satisfying the full constant-space followup. [Original solution](../../solutions/wave-strict-324.md).

## Hard transfer: local constraints without rearrangement

[135. Candy](https://leetcode.com/problems/candy/) is Hard/free. Ratings stay in their original positions. It asks for the minimum positive assignment that gives more candies to a higher-rated neighbor. This contrasts with wave swapping: labels change, ratings do not. Hint 1: derive the minimum required by the left neighbor alone. Hint 2: do the same from the right. Hint 3: satisfy both lower bounds with the maximum and prove every feasible assignment must meet them. [Original solution](../../solutions/wave-candy-135.md).

## Review after implementation

Explain each precondition before coding. Compare actual output properties, not a single example permutation when multiple outputs are accepted. Check multiset preservation separately. Check strict failure without mutation in the library. Use long arithmetic for a no-average oracle. Distinguish in-place modification from constant auxiliary space. Earlier practice does not complete any later source row automatically.
