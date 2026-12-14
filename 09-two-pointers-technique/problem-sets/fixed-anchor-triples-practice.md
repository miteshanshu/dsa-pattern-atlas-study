# Choose the state before moving the pair

[Two pointers](../README.md) | [Repository](../../README.md)

Official statements, current difficulty, free access and Java starters were checked on 27 November 2026. Existing [Medium 15 unique triples](../../problem-sets/three-sum-zero.md) and [Medium 16 closest sum](../../problem-sets/three-sum-closest.md) are linked unchanged. They are not new implementations or extra completed source rows. The three new exercises below test a narrower monotone search, occurrence counting and a state-generation transfer.

## Easy 2367 Number of Arithmetic Triplets

[Official problem](https://leetcode.com/problems/number-of-arithmetic-triplets/) gives strictly increasing values and a positive difference. Return the number of i&lt;j&lt;k with both adjacent value differences equal to diff. Strict increase means each requested value has at most one occurrence. Fix the first value, then seek first+diff and first+2 times diff with monotone forward cursors. This is not a license to use the same cursors on arbitrary duplicate input.

<details>
<summary>Hint 1: use the input promise</summary>

A fixed first value determines both later values exactly. Strict increase makes their positions unique if present.

</details>

<details>
<summary>Hint 2: keep targets increasing</summary>

As first advances, both requested values increase. A cursor never needs to retreat to a smaller value. Keep second after first and third after second.

</details>

<details>
<summary>Hint 3: count only after both checks</summary>

A cursor may reach the first value above its target. Test equality and both array bounds before crediting one triple.

</details>

Read the [separate arithmetic solution](../solutions/arithmetic-2367.md) for its proof, official examples and native code.

## Medium 923 3 Sum With Multiplicity

[Official problem](https://leetcode.com/problems/3sum-with-multiplicity/) asks for every occurrence triple i&lt;j&lt;k, modulo 1000000007. Distinct value output is not enough. With [1,1,2,2,2,2] and target 5, the answer is 12, notone. Sorting preserves occurrence multiplicity, but equal anchors must remain.

<details>
<summary>Hint 1: keep position ownership</summary>

Fix every sorted anchor position and search only its suffix. Equal values at different anchor positions own different triples.

</details>

<details>
<summary>Hint 2: count the endpoint runs</summary>

For a matching pair with different values, multiply the two equal-value run lengths. If both endpoint values are equal, every pair in the remaining suffix works.

</details>

<details>
<summary>Hint 3: separate local and global arithmetic</summary>

Use long for run products, add choose(width,2) for one equal run, and reduce the accumulated answer modulo the requested constant.

</details>

Read the [separate multiplicity solution](../solutions/multiplicity-923.md). Its native method does not call the BigInteger library and uses the official small numeric bounds.

## Hard 2035 Partition Array Into Two Arrays to Minimize Sum Difference

[Official problem](https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/) asks for two equal-cardinality groups, not three selected values. This is transfer practice: generate subset-sum states, fix the selected-count pairing, then use a closest cross-list pair walk. A sum-only state loses the cardinality requirement. The whole algorithm is meet-in-the-middle with exponential half-state generation, not a linear Three Sum solution.

<details>
<summary>Hint 1: preserve the missing constraint</summary>

Choose exactly n elements for the first group. If k come from the first half, exactly n-k must come from the second half.

</details>

<details>
<summary>Hint 2: enumerate two small halves</summary>

Each half has at most 15 values. Group its subset sums by selected count. Pair only complementary counts and sort each bucket.

</details>

<details>
<summary>Hint 3: avoid division and record before discarding</summary>

For chosen sum s and total T, minimise abs(2 times s-T). With one increasing and one decreasing bucket pointer, record this difference before the monotone move. Zero is optimal.

</details>

Read the [separate partition solution](../solutions/partition-2035.md) for full state construction and numeric limits. It does not complete later partition or meet-in-the-middle source entries.

## Local verification boundaries

Each new native class compiled independently. Easy 2367 and Medium 923 each passed 30000 seeded independent queries. Hard 2035 passed 12000 short whole-mask equal-cardinality queries, all three official examples and 30-value numeric boundaries. All eight official examples across the new set pass. Medium 923 also checks 3000 equal values and modular reduction. Packaged adapters differ only by package and class declaration.

Two new JUnit classes add ten methods. Core tests cover 69200 exhaustive/seeded queries and duplicate/boundary cases; practice tests independently enumerate arithmetic and sum triples or equal-cardinality whole masks. Two full clean Java 17 validations each pass 1462 tests in 193 suites across all 35 modules, in five bounded nonoverlapping selections. No failures, errors or skips. These are local results, not online acceptance claims.

For revision, explain which input promise lets the Easy cursors persist across first positions, why the ordinary Three Sum suffix resets across anchors, and why the Hard selected-count bucket must survive state generation. Return to the [main note](../notes/04-three-sum.md) if any of those sound interchangeable.

![Diagram: fixed-anchor-triples-practice](../diagrams/fixed-anchor-triples-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A{"Equal group sizes?"} -->|Yes| B["2035 count buckets, then pairs"]
 A -->|No| C{"Exact later values?"}
 C -->|Yes| D["2367 monotone targets"]
 C -->|No| E["923 occurrence run counts"]
```

</details>

[Editable diagram](../diagrams/fixed-anchor-triples-practice.mmd).
