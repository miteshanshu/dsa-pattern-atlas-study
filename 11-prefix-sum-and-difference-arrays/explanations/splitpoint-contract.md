# The contract of the SplitPoint class

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## What the class promises

- `prefixBestSubarray(a)` returns a `long` array of the same length where cell `i` is the largest sum of a non-empty run inside `a[0..i]`. It rejects a null array, and an empty array gives an empty result.
- `suffixBestSubarray(a)` returns a `long` array of the same length where cell `i` is the largest sum of a non-empty run inside `a[i..n - 1]`. It rejects a null array, and an empty array gives an empty result.
- `bestAtCut(left, right)` returns the largest `left[k - 1] + right[k]` over the cuts `1 <= k < n`. It rejects null arrays, arrays of different lengths, and lengths below two.
- `bestCut(left, right)` returns the smallest cut that reaches that largest value.
- `bestTwoSubarrays(a)` returns the largest total of two non-overlapping non-empty runs, the first before the second. It rejects a null array and an array with fewer than two elements. `bestTwoSubarraysCut(a)` returns the smallest cut that reaches it.
- Sums are `long`, so a sum of many large values does not overflow.
- `SplitPointOracle` rescans: `bestRunIn` tries every run inside a range, `bestTwoRunsByPairs` tries every pair of runs, and `bestTwoRunsByCuts` rescans both sides at every cut.

## What the problem methods promise

- `canThreePartsEqualSum(arr)` answers problem 1013 with two cuts found by one pass of prefix sums.
- `goodDaysToRobBank(security, time)` answers problem 2100 with the days in increasing order.
- `minimumDifference(nums)` answers problem 2163 as a `long`, with one heap on each side.

![Diagram: the contract](../diagrams/splitpoint-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reject a null array"] --> B
 B["Each cell is one best value"] --> C
 C["Two sides need two elements or more"] --> D
 D["Sums are long"] --> E
 E["Cut value is left plus right"]
```

</details>


## What the class does not promise

No runs that must keep a gap, and no sides that depend on each other. No updates: changing an element means rebuilding both arrays. No timing claim: the tests check answers against direct searches, not speed. No online verdict: the saved official records carry no Java method templates, so the method names are our own.
