# Retired rows and strict boundary contributions

![Diagram: sorted-pair-boundary-ledger](../diagrams/sorted-pair-boundary-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Strict target one: equality rejects the rightmost five] --> B[Minus four with two accepts five partners]
 B --> C[Two rightmost twos fail for minus one]
 C --> D[First minus one with zero accepts two partners]
 D --> E[Second minus one with zero accepts one partner]
 E --> F[Eight pairs strictly below one]
```

</details>

[Editable source](../diagrams/sorted-pair-boundary-ledger.mmd).

[Chapter](../README.md) | [Source note](../notes/03-pair-sum-in-sorted-array.md) | [Repository](../../README.md)

Use sorted [-4,-1,-1,0,2,2,5], target 1. I track which pairs have been charged instead of listing every pair in the answer. The legal candidates start with first position smaller than second position.

## Strict below-target count

At (0,6), -4+5=1. Equality is not below one. Retire right position 6 without adding. Every other remaining first value is at least -4, so a pair ending at that 5 cannot qualify.

At (0,5), -4+2=-2. Every partner from position 1 through 5 qualifies with -4. Add five, then retire first position 0. Pair (0,6) was already rejected, and no later row will have first position 0.

At (1,5), -1+2=1. Reject right 5. At (1,4), the sum is still 1, so reject right 4. At (1,3), -1+0=-1. Add the two partners at 2 and 3, then retire left 1. At (2,3), -1+0=-1 adds one. Left now meets right. Total 5+2+1=8.

## Inclusive count and exact difference

For <=1, the initial (0,6) equality accepts all six partners of -4 and retires left 0. The new (-1,5)sum is 4, so right 6 retires. At (1,5), -1+2=1 accepts four partners. At (2,5), the same equality accepts three. At (3,5),0+2=2 rejects right 5 and then 4. Total 6+4+3=13. Exact-target multiplicity is 13-8=5.

Those five pairs are one occurrence of (-4,5)and four occurrences of (-1,2). Both -1 positions can choose either 2 position. The original source row asks about sorted pair search; this counting extension explains the equality contract rather than completing a later source row.

## Witness tie order

The endpoint equality appears immediately at (0,6). The lower-bound-per-first witness also returns (0,6) here because 5 has only one occurrence. On [0,0,0]with target 0, the endpoint method returns (0,2), while the first-index/second-index method returns (0,1). A test comparing those records would be wrong unless both algorithms promised the same tie rule.

## Actual compiled Java 17 output

```text
Any witness for 1: Pair[left=0, right=6]
First witness for 1: Pair[left=0, right=6]
Index pairs below 1: 8
Index pairs in [1, 1]: 5
All index pairs: 21
```

This output came from [SortedPairQueriesDemo](../src/main/java/atlas/twopointers/SortedPairQueriesDemo.java), using the tested staged source. The final 21 is the total number of distinct-position pairs in seven occurrences,7&#42;6/2. It is not a count of distinct values. All input bytes remain unchanged.

For revision, explain every rejected column and accepted row without saying only that the sum must get bigger or smaller. Then change the target to Long.MIN_VALUE and Long.MAX_VALUE. No int pair can cross those endpoints, but the comparisons still behave correctly without subtracting from them.
