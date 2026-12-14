# Prefix frequency, positions and pair counts

[Hashing](../README.md) | [Repository](../../README.md) | [Main note](../notes/07-subarray-sum-equals-k.md)

![Diagram: prefix frequency index and pair counts](../diagrams/prefix-frequency-index-and-pair-counts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Existence<br/>Set of earlier prefix values"]
 B["Exact count<br/>Frequency of each earlier prefix"]
 C["Longest length<br/>Earliest eligible prefix position"]
 D["All intervals<br/>Lists of starts and output-sensitive work"]
 A ~~~ B
 B ~~~ C
 C ~~~ D
```

</details>

A complement lookup does not tell me what the stored value should be. I choose that from the answer's identity. The same HashMap operations can maintain very different facts.

## Values versus boundaries

[Pair counting](../notes/06-count-pairs-with-given-sum.md) stores earlier input values. Current value x needs k-x, and a match identifies two positions whose values add to k. Subarray counting stores earlier prefix values. Current prefix s needs s-k, and a match identifies the entire interval between boundaries. Using k-s instead of s-k changes the algebra.

For input [1, 1, 1], target 2, unordered value-pairs count 3, but contiguous subarrays count 2. The pair(0, 2) skips the middle position and is not a two-element contiguous range. Prefix boundaries represent contiguity because subtraction cancels an entire earlier prefix, not arbitrary selected values.

## Output selects metadata

Existence can retain a set. One witness can retain one earlier index. Exact count requires a frequency. Longest length requires an earliest eligible index and a separate update rule. Listing all ranges requires all eligible positions and at least as much work as the output size. Do not report a count's expected linear runtime for a listing that can contain quadratic output.

For three zeros at target 0, count is 6, maximum length is 3 and existence is true. The map key is zero in every case, but the correct stored value is different. A frequency cannot recover every individual boundary, and a first-index map discards the multiplicity needed by the count.

## Online order versus offline frequencies

A whole-array frequency product can count pairs in independent input domains, such as the two-array split in 454. Prefix boundaries are one ordered domain. Earlier and later cannot be exchanged for a signed nonzero target. For values [1,-1], target 1, the prefixes [0, 1, 0] have two zeros and one one. Product 2 would count two, but only the first zero occurs before the one. The correct answer is 1.

At target 0, both prefix values must be equal. Choosing any two occurrences gives exactly one increasing boundary pair, so choose(f, 2) works for each group. This special symmetry does not justify the product for nonzero targets. An online query-before-record scan handles both cases without a special formula.

## Hashing versus a window

A prefix-frequency method handles signed integers because cancellation needs no monotonicity. A shrinking sum window requires a separate domain guarantee. With nonnegative inputs, atMost(k)-atMost(k-1) can count exact sums, including zeros. A plain one-match-per-end window still undercounts multiple starts. With negatives, even the at-most window proof fails.

All these scans may have linear-looking outer loops. State the assumptions and stored information before comparing complexity. Hashing uses O(n) auxiliary state in the worst case. A valid nonnegative window can use constant state. A quadratic running-sum baseline uses constant state and works with signed values, which makes it a useful oracle.

Follow the [contract](../patterns/ordered-prefix-frequency-contract.md), [ledger](../worked-examples/subarray-prefix-count-ledger.md) and [practice distinctions](../problem-sets/prefix-count-practice.md). Later longest, XOR and equal-prefix rows remain separate teaching work.
