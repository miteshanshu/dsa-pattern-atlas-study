# Two Sum practice

![Diagram: two sum practice contracts](../diagrams/two-sum-practice-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Practice alternatives by contract"]
 B["1 Easy: original indices<br/>Unsorted prefix lookup"]
 C["167 Medium: sorted input<br/>One-based constant-space scan"]
 D["805 Hard: equal averages<br/>Complementary subset states"]

 A ~~~ B ~~~ C ~~~ D
```

</details>

[Main note](../notes/05-two-sum.md) | [Complement Lookup](../../patterns/two-sum-complement-lookup.md) | [Hashing](../README.md) | [Repository](../../README.md)

These official statements, difficulty labels, free access and Java starters were checked on 26 November 2026. Each solution is original. No online submission or personal acceptance is claimed. The harder exercise changes the state being matched, not just the size of an ordinary two-element input.

## Easy: 1 Two Sum

[Official problem](https://leetcode.com/problems/two-sum/) | [Solution](../solutions/pair-indices-1.md)

Return two distinct original indices in an unsorted array. Exactly one solution is promised, and either output order is accepted. This practises prefix complement lookup with a value-to-index map. Negative values and duplicates are allowed. Sorting values alone loses the required coordinates.

Hint 1: fix the later position and write the only value that can partner it. Hint 2: remember only earlier positions. Hint 3: query before insertion so one value cannot pair with itself. The native solution uses long subtraction and refuses a missing answer outside the official promise.

## Medium: 167 Two Sum II - Input Array Is Sorted

[Official problem](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | [Solution](../solutions/sorted-indices-167.md)

The array is already sorted in nondecreasing order. Return one-based indices with constant extra space. This practises choosing an alternative when ordered input makes a hash map unnecessary. There is exactly one answer and one position cannot be used twice.

Hint 1: inspect the smallest and largest remaining values. Hint 2: when their sum is too small, prove why the low value has no possible partner in that range. Hint 3: move exactly the boundary ruled out by that proof, and convert indices to one-based only at return.

## Hard: 805 Split Array With Same Average

[Official problem](https://leetcode.com/problems/split-array-with-same-average/) | [Solution](../solutions/equal-average-805.md)

Partition every input element into two nonempty arrays with equal averages. Current bounds are length at most 30 and values from 0 through 10000. This practises exact transformed sums, meet-in-the-middle enumeration and complement lookup over subset states. It is an advanced transfer. The main Two Sum library is not a direct solution.

Hint 1: equate a selected subset's average with the whole array's average without floating point. Hint 2: transform value x to n*x-total. Hint 3: split into two halves and match opposite subset sums. Hint 4: preserve enough subset-size information to reject selecting nothing or everything even when several subsets have the same sum.

## Revision route

For 1, explain distinct positions and original indices. For 167, explain the monotone elimination and memory bound. For 805, prove the transformation, half-subset recurrence and forbidden-size filtering. Compare one stored earlier index with a bitset of attainable subset sizes: each is enough only for the output contract it represents. These exercises do not mark later source rows complete.
