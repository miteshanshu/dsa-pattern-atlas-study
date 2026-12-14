# Heap Frontier Practice

![Diagram: heap-frontier-practice](../07-sorting-algorithms/diagrams/heap-frontier-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three separate repeated-extremum problems"] --- B["1046: remove two maxima; reinsert difference"]
 B --- C["215: retain only the largest k values"]
 C --- D["502: release affordable projects; take best profit"]
```

</details>

These are verified free LeetCode problems, checked against their live statements and Java starters. Their solutions are original local implementations. Passing local tests is not a claim of online acceptance or a claim that I personally solved them before.

## Easy: Last Stone Weight, 1046

[Problem](https://leetcode.com/problems/last-stone-weight/) | [Explanation and native Java](../solutions/stone-reduction-1046.md)

The statement repeatedly changes the set and asks for the two current maxima. A max heap fits that update pattern. There are 1 to 30 positive stones, each at most 1000. Hint 1: sorting once cannot account for a new difference. Hint 2: remove both maxima before inserting a nonzero difference. Hint 3: each round reduces the number of stones by at least one, so there are O(n) rounds.

## Medium: Kth Largest Element in an Array, 215

[Problem](https://leetcode.com/problems/kth-largest-element-in-an-array/) | [Explanation and native Java](../solutions/bounded-selection-215.md)

The rank counts duplicate occurrences, not distinct keys. There are at most 100000 values in[-10000, 10000], with 1 <= k <= n. Hint 1: only k values need to survive. Hint 2: keep the smallest survivor at the root. Hint 3: replace it only when the incoming value is larger. A size-k min heap supplies that threshold without sorting the whole array.

## Hard: IPO, 502

[Problem](https://leetcode.com/problems/ipo/) | [Explanation and native Java](../solutions/capital-frontier-502.md)

At most k distinct projects can be chosen. Each has a capital threshold and a nonnegative pure profit. Capital is not spent; profit is added after completion. n, k <= 100000, initial capital and requirements <= 10^9, profits <= 10000, answer fits signed int. Hint 1: separate eligibility from desirability. Hint 2: sort by threshold and release every newly affordable project once. Hint 3: choose maximum profit among released, unchosen projects. The heap is data management; the exchange argument proves the greedy decision.

## Compare the patterns

1046 needs a changing max frontier with reinsertion. 215 needs a bounded min frontier with controlled admission. 502 needs a sorted one-way eligibility cursor plus a max frontier. None requires the whole input to be sorted by heap sort. [Heap construction](../patterns/bottom-up-heap-construction.md) and [root extraction](../patterns/shrinking-root-extraction.md) explain the shared mechanics; [the comparison](../comparisons/heap-sort-and-priority-frontiers.md) explains when not to fully sort.

For each solution, reproduce its official examples, prove its invariant, state mutation behavior and count auxiliary storage. Then test all equal values, boundary sizes and duplicate extrema. Preserve independent expected results rather than comparing two implementations that share the same heap bug.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
