# Two Sum: choosing between three approaches

[Two Sum](https://leetcode.com/problems/two-sum/), LeetCode 1, Easy. Official statement and metadata verified on 22 November 2026.

## Recognition and required output

The input is not promised to be sorted. The answer must contain original indices, and one element cannot be used twice. Those details decide which optimisations are valid. Equal values at different indices are allowed.

## Increasing hints

1. Start with every pair of distinct indices and test the sum.
2. For a current value v, the partner must equal target minus v.
3. A map of previously seen values can answer that complement query. Query before insertion so one index is not paired with itself.

## Original solution and dry runs

For `[3,2,4]` with target 6, enumeration checks sums 5, 7 and then 6. The valid original indices are 1 and 2. The baseline is O(n²) time and O(1) auxiliary space excluding its two-index output. It is useful for small inputs and as an oracle.

The map approach begins empty. Value 3 needs 3, which is absent, so store 3 at index 0. Value 2 needs 4, also absent, so store 2 at index 1. Value 4 needs 2, now found at index 1. Return indices 1 and 2. Every stored entry belongs to an earlier position, so the returned indices are distinct. If a solution ends at the current index, its earlier partner is already available.

Hash lookup gives expected O(n) total time under suitable hashing behaviour, with O(n) stored state. Do not call that an unconditional worst-case guarantee. The implementation calculates the complement in long and only looks up a value if it fits int.

Sorting is another valid approach, but sorting bare values loses their original positions. Instead sort `(value, originalIndex)` records. The copied records become `(2,1), (3,0), (4,2)`. Endpoint values 2 and 4 match, and the records recover indices 1 and 2. Sorting takes O(n log n) time and O(n) additional storage here. The pointer scan itself is linear. The copy preserves the caller's array.

## Implementation and limits

[AtlasPractice.java](../01-programming-fundamentals/src/main/java/atlas/basics/AtlasPractice.java) contains `twoSumBrute`, `twoSumHash` and `twoSumSorted`. All return an empty array when no solution exists, an extension beyond the original one-solution promise. All reject null. Tests cover duplicates, no solution, arithmetic wraparound, preservation of input and 1,000 deterministic random cross-checks.

Use hashing when original indices and expected linear time matter. Use sorted pointers when ordering already exists or the sorting cost is acceptable. Keep enumeration when constraints are small or simplicity is the priority.

[Two pointers](../patterns/two-pointers.md) | [Enumeration](../patterns/nested-enumeration.md) | [Root](../README.md)
