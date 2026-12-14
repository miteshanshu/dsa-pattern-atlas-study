# Choose the answer identity before skipping equal values

[Two pointers](../README.md) | [Repository](../../README.md)

The same sorted values can support several correct answers. A bug starts when duplicate handling belongs to a different answer than the one requested. Four zeros are enough to expose it.

## Unique value triples

Return [0,0,0] once. Three distinct positions are still required, but their identities disappear from the output. Repeated anchor values and endpoint values can be skipped after their first complete representation. The unchanged [ThreeSums class](../../04-arrays/src/main/java/atlas/arrays/ThreeSums.java) returns immutable canonical triples in lexicographic order. Its result can contain quadratically many different value triples, so output storage is not constant.

Do not remove duplicate values from input before searching. Three zeros are needed to create [0,0,0]. Positional skips preserve enough later copies; global deduplication does not. Read the unchanged [Arrays note](../../04-arrays/notes/16-three-sum.md) for its proof and exact code.

## Occurrence count

Count every i&lt;j&lt;k position triple. Four zeros give choose(4,3)=4. Equal anchors must remain. Exact suffix equality adds a product of unequal endpoint-run sizes or choose(width,2) when both endpoint values coincide. A strict-below query instead credits right-left partners whenever the largest current pair qualifies.

The new [FixedAnchorTriples class](../src/main/java/atlas/twopointers/FixedAnchorTriples.java) returns an exact BigInteger count and never mutates input. Medium 923 requests a residue modulo 1000000007 and has much smaller numeric limits. Its separate native class uses that specific contract. Returning a residue from the exact library would silently change the answer.

## Existence and original-index witnesses

A boolean existence query can stop at its first equality. Enumeration and counting cannot. An original-index witness needs occurrence identity preserved through sorting, for example value/index records, followed by a clearly stated tie rule. Sorted offsets are not original positions. A total occurrence count needs no such witness because a permutation gives a bijection of selected occurrence sets.

If only one witness is required and expected hash behaviour is acceptable, index-aware hashing may avoid sorting and naturally retain positions. Its duplicates and tie order still need a contract. A hash table is not a substitute for reasoning about which earlier positions are eligible.

## Closest sum

The unchanged [3Sum Closest solution](../../problem-sets/three-sum-closest.md) keeps one best sum. It evaluates the current sum before discarding an endpoint. Below target, every smaller current partner is no closer than the boundary just checked; above target, the symmetric argument applies. Equality can stop because distance zero is optimal. The library's tie extension chooses the smaller sum, while the official problem promises a unique solution.

Do not stop an exact enumeration merely because closest search can stop. Do not compute Math.abs(sum-target) for an arbitrary long target without checking subtraction bounds. The existing closest library intentionally takes an int target; this row's exact count compares directly with a long target and avoids distance arithmetic.

## How to choose

For output of value triples, use value-deduplicating enumeration. For a number of occurrence triples, retain multiplicity. For a single match, stop only when the requested witness contract is met. For closest sum, use a distance certificate and tie rule. For a bounded interval count, use two proven boundaries. These are alternatives, not stages that every solution should run.

A sorted pair walk still requires an ordered relation in every branch. Negative numbers are allowed; unordered values are not. A contiguous-subarray objective is outside this family. The [fixed-anchor pattern](../patterns/fixed-anchor-counting.md), [ledger](../worked-examples/fixed-anchor-count-ledger.md) and [practice route](../problem-sets/fixed-anchor-triples-practice.md) let the same small arrays test each contract.

![Diagram: triple-output-and-duplicate-rules](../diagrams/triple-output-and-duplicate-rules.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph A["Four zero occurrences: alternatives"]
 direction TB
 B["Unique values: one triple"]
 C["Occurrence count: four"]
 E["Existence: true"]
 F["Closest sum to zero: zero"]
 end
```

</details>

[Editable diagram](../diagrams/triple-output-and-duplicate-rules.mmd).
