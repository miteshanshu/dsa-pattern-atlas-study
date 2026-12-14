# Fix a value position only when that is the missing state

[Two pointers](../README.md) | [Repository](../../README.md)

Three Sum and equal-cardinality partition both end in an ordered pair question, but their outer reductions are different. Recognising the pair walk is useful only after preserving the constraints that make each pair legal.

## One occurrence anchor

For Three Sum, fix one sorted position i. The remaining two positions must lie after it. A suffix interval encodes distinct-position ownership. One anchor leaves only an additive pair relation. This gives O(n squared) pointer work after sorting.

Changing output from unique values to occurrence counts changes equality handling, not the legality of anchor&lt;left&lt;right. See [output contracts](triple-output-and-duplicate-rules.md). Changing the problem to four selected values needs another fixed position or another algorithm, and is deliberately left for the next source row.

## A selected-count bucket

Hard 2035 asks for exactly n selected elements out of 2 n. Fixing one element does not encode how many selections remain. A sum near half the total may come from the wrong number of elements. For [-36,36], the empty subset has sum 0 and would suggest difference 0, but each side must contain one element. The correct difference is 72.

Split the input into two halves of n. Enumerate each half's subset sums, grouped by selected count. For every k, pair left[k] only with right[n-k]. Every allowed first partition appears in exactly one such pair of buckets. The other partition is its complement. Comparing 2 times chosenSum with total avoids fractions and negative integer rounding.

After sorting both paired buckets, use one increasing and one decreasing pointer to approach total/2. Record absolute difference before discarding. A below-total boundary is the largest currently available partner for that left, so smaller partners cannot improve on the difference just recorded. The symmetric rule applies above total. Exact equality returns 0. This is closest pair search over generated states, not a direct three-element sum algorithm.

## Cost of generating the search space

Each half has 2^n subsets. Iterative sums reuse mask&(mask-1), then bucket by bitCount. Total state generation is O(2^n); bucket sorting is bounded by O(n times 2^n). Across all paired buckets, pointer scans inspect O(2^n) states because each bucket participates once. Overall O(n times 2^n) time and O(2^n) storage, with n&lt;=15 in the official problem. The complete solution is not linear in the original input length.

The [separate Hard solution](../solutions/partition-2035.md) includes the full native implementation, numeric bounds and an independent whole-mask oracle. It is transfer practice, not a claim to finish later meet-in-the-middle or partition source rows.

## Recognition test

Ask what must be fixed so that the remaining candidates obey one monotone relation. In Three Sum it is the earliest selected position. In Hard 2035 it is a selected-count pairing after state generation. In Easy 2367 the strict increasing input gives two increasing exact target searches. None of these replaces the other unchanged.

If required constraints are missing from the state, faster searching can make the wrong answer arrive faster. First account for distinct positions, cardinality, contiguity and output identity. Only then use sorted order to retire candidates. The [main note](../notes/04-three-sum.md) and [practice route](../problem-sets/fixed-anchor-triples-practice.md) show these differences with runnable tests.

![Diagram: fixed-anchor-versus-cardinality-state](../diagrams/fixed-anchor-versus-cardinality-state.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["What makes a candidate legal?"] --> B["Three positions"]
 A --> C["Exactly n selections"]
 B --> D["Fix earliest position"]
 D --> E["Pair inside its suffix"]
 C --> F["Generate subset sums by count"]
 F --> G["Pair count k with n-k"]
 G --> H["Closest cross-list pair"]
```

</details>

[Editable diagram](../diagrams/fixed-anchor-versus-cardinality-state.mmd).
