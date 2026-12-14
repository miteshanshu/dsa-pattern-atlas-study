# Difference Array Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution and by the class of this row. The statements, examples and constraints come from the saved official records; every problem is free, and no online verdict is claimed. The saved records carry no Java method templates, so the method names are our own.

- [1893 Check if All the Integers in a Range Are Covered](https://leetcode.com/problems/check-if-all-the-integers-in-a-range-are-covered/) (Easy): the coverage-check form; count the coverage of a small universe and scan the asked span.
- [3355 Zero Array Transformation I](https://leetcode.com/problems/zero-array-transformation-i/) (Medium): the feasibility form; an index can fall exactly as many times as queries cover it.
- [1589 Maximum Sum Obtained of Any Permutation](https://leetcode.com/problems/maximum-sum-obtained-of-any-permutation/) (Medium): the frequency form; coverage counts decide where each value belongs.

Honest edges. Problem 1109, corporate flight bookings, problem 1094, car pooling, problem 1854, maximum population year, and problem 2381, shifting letters II, are already implemented in the Handbook, so none is repeated here. Problem 370, range addition, is a paid problem in the official catalogue, and only free problems are selected; the saved record confirms it. The direct range-update problems of the official catalogue are Easy and Medium, so no Hard problem was selected; the three picks cover the coverage-check, feasibility and frequency forms. Problem 3356, the zero array sequel, layers a binary search over the same coverage comparison and stays Medium, so it is named here rather than selected.

![Diagram: the practice set](../diagrams/diffarray-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1893: is every integer covered?"] --> B
 B["3355: does coverage reach each value?"] --> C
 C["1589: pair largest value with largest frequency"] --> D
 D["Hints below, solutions at the end"]
```

</details>


## Hints

### 1893 Check if All the Integers in a Range Are Covered (Easy)

<details>
<summary>Hint 1</summary>
The universe is small: every value stays between 1 and 50. Treat each range as a +1 update over its span and build the coverage of the whole universe.
</details>

<details>
<summary>Hint 2</summary>
Mark `diff[start] += 1` and `diff[end + 1] -= 1`, then one prefix walk counts how many ranges cover each value.
</details>

<details>
<summary>Hint 3</summary>
The answer is a scan of the asked span for a zero. Give the marks array one extra cell so a range ending at 50 still has a home for its end mark.
</details>

### 3355 Zero Array Transformation I (Medium)

<details>
<summary>Hint 1</summary>
Each query can lower any covered index by one, and an index can never fall more times than queries cover it. Compute the coverage of every index.
</summary>

<details>
<summary>Hint 2</summary>
Index i can reach zero exactly when its coverage is at least nums[i]. One comparison per index settles the whole array.
</details>

<details>
<summary>Hint 3</summary>
Queries and length reach 10^5, and a single index can be covered by every query. Keep the coverage in long.
</details>

### 1589 Maximum Sum Obtained of Any Permutation (Medium)

<details>
<summary>Hint 1</summary>
The score regroups by index: each index contributes its placed value times the number of requests covering it. Coverage frequencies first, placement second.
</details>

<details>
<summary>Hint 2</summary>
Sort the frequencies and the values, then pair largest with largest; a swap argument shows no arrangement does better.
</details>

<details>
<summary>Hint 3</summary>
Frequencies reach 10^5 and values reach 10^5, so a product reaches 10^10. Multiply in long and reduce modulo 1e9 + 7 at the end.
</details>

## Order

Do 1893 first to see coverage answer a question by itself, then 3355 to compare coverage against demands, then 1589 to turn frequencies into placements. The [ledger](../worked-examples/diffarray-ledger.md) traces the batch and the walk by hand, and the three solutions ([1893](../solutions/covered-ranges-1893.md), [3355](../solutions/zero-array-transform-3355.md), [1589](../solutions/max-permutation-sum-1589.md)) embed the byte-for-byte sources each harness checks.
