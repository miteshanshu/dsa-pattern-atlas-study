# One pair, all pairs and distinct value pairs

The equation can stay the same while the required answer changes. I settle the output before choosing the data structure.

[Pair-count lesson](../08-hashing/notes/06-count-pairs-with-given-sum.md) | [Two Sum](../08-hashing/notes/05-two-sum.md) | [Repository](../README.md)

![Diagram: pair count output contracts](../08-hashing/diagrams/pair-count-output-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Same input: four copies of 3<br/>Target is 6"]
 B["Existence: true<br/>One witness: one index pair"]
 C["Unordered index count: 6<br/>Ordered distinct-index count: 12"]
 D["Distinct value-pair count: 1<br/>Maximum disjoint pair count: 2"]
 A ~~~ B
 B ~~~ C
 C ~~~ D
```

</details>

## Read the index contract

Take [3, 3, 3, 3] and target 6. An existence query says true. One-witness Two Sum returns one pair of different indices. Counting unordered index pairs returns 6. Counting ordered distinct-index pairs returns 12. Counting unique unordered value pairs returns 1. The maximum number of disjoint pairs is 2. A list of all unordered index pairs contains six records, not one record with a larger count.

These answers disagree because they are different questions, not because one algorithm is more accurate. A set suffices for existence, but loses multiplicity. A value-to-index map can recover one witness. A frequency map counts how many choices share a value. A frequency map for disjoint pairing must consume choices rather than leave them all available. An output list needs storage proportional to the records it returns.

## Prefix counts versus full frequencies

The compiled prefix method charges a pair at its later index. Only earlier occurrences are visible, so the current element is never reused. Equal values work without a separate half-target branch. No final division is needed.

A full-frequency method sees all positions at once. For two different complementary values with frequencies a and b, their unordered pairs number a&#42;b. Process that value pair only once. If a value is its own complement, choose two distinct occurrences, a(a-1)/2. Multiplying a&#42;a would include self-pairs and both orientations. Scanning every value in the full map and adding every partner frequency repeats unequal pairs unless the algorithm explicitly removes that duplication.

Both can give expected linear time in the number of input positions under ordinary hash assumptions. They have different states and proofs. Mixing the contribution rule of one with the update order of the other creates subtle errors.

## Hashing versus sorted runs

Prefix hashing is useful for unsorted input, a fixed target and an unchanged array. It takes expected O(n) time, O(u) entries and no sorting. An adversarial collision pattern is outside an unconditional constant-time claim, so describe the assumption.

Sorted runs give an ordered search space. Once copied and sorted, increasing the left endpoint increases or preserves the sum, and decreasing the right endpoint decreases or preserves it. This ordering proves the discard rules. On a match, multiply unequal run sizes or choose two from one equal run. A simple one-step advance after a match would miss duplicate combinations.

The compiled alternative takes O(nlogn) time and O(n) auxiliary space because it protects input order. The scan alone uses O(1) state. If a separate contract allowed mutation, it could avoid this copy, but that would be a different method. Do not quietly trade away caller order to advertise a smaller space bound.

Sorting is not required before prefix hashing. The two methods are alternatives. Original index identities need not be preserved for a scalar count, but every occurrence must survive the sort. A distinct-values collection would not preserve multiplicity.

## Counting is not enumeration

A scalar total can summarize a quadratic number of pairs. Any method that actually outputs all those records needs at least proportional output time. That lower bound does not apply to a scalar count. The [community discussion](https://stackoverflow.com/questions/76600801/find-ordered-pairs-is-array-with-given-sum-but-array-has-duplicate-values) asks for ordered output, so its formulas and storage claims cannot be pasted into an i<j counter unchanged.

Return to [the library](../08-hashing/src/main/java/atlas/hashing/CountPairs.java) when the required contract is fixed. Use direct enumeration for small cases and checking. Use prefix frequencies for expected linear counting. Use sorted runs when ordered comparisons or an already sorted copy are useful. Use explicit output records only when records are actually requested.

## Transfer without carrying the wrong rule

[2006](../08-hashing/solutions/difference-pairs-2006.md) still counts i<j, but a positive gap has two possible partners. [454](../08-hashing/solutions/four-sum-count-454.md) chooses one index from each of four arrays. [982](../08-hashing/solutions/and-triples-982.md) chooses ordered indices independently from one array and permits them to be equal. Their shared feature is frequency-weighted summaries. Their index restrictions are not shared.

Revision: give all six answers for four equal values. Explain why a scalar result can be small storage even when its value is quadratic. State whether an algorithm preserves order and whether repeated positions are allowed before choosing its formula.
