# The contract of the PrefixExtreme class

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## What the class promises

- `prefixMax(a)` and `prefixMin(a)` return an array of the same length where cell `i` is the largest or smallest of `a[0..i]`. They reject a null array, and an empty array gives an empty result.
- `suffixMax(a)` and `suffixMin(a)` return an array of the same length where cell `i` is the largest or smallest of `a[i..n - 1]`. They reject a null array, and an empty array gives an empty result.
- `smallestSplit(a)` returns the smallest left length `k` with `1 <= k < n` where every element of `a[0..k - 1]` is at most every element of `a[k..n - 1]`, or `-1` when there is none. An array with fewer than two elements returns `-1`. It rejects a null array.
- The arrays hold `int` values, since an extreme is one of the elements. The class never subtracts two cells.
- `PrefixExtremeOracle.maxOf` and `minOf` rescan the range and reject a negative start, an inverted range and an end past the array.

## What the problem methods promise

- `minimumSum(nums)` answers problem 2908: the smallest mountain triplet sum, or `-1`.
- `maxScoreSightseeingPair(values)` answers problem 1014: the largest pair score, from one running value and no array.
- `partitionDisjoint(nums)` answers problem 915: the smallest left length. The official statement guarantees a valid split, so the method has no case for a missing one.

![Diagram: the contract](../diagrams/prefixextreme-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reject a null array"] --> B
 B["Each cell is one extreme"] --> C
 C["Never subtract two cells"] --> D
 D["Empty array gives an empty result"] --> E
 E["Split returns -1 when none"]
```

</details>


## What the class does not promise

No middle ranges: the arrays answer prefix and suffix questions only. No updates: changing an element means rebuilding. No timing claim: the tests check answers against direct scans and pair checks, not speed. No online verdict: the saved official records carry no Java method templates, so the method names are our own.
