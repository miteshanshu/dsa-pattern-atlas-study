# Practice the distinct proof before weakening it

[Searching chapter](../06-searching-algorithms/README.md) · [Repository](../README.md)

Two current free Medium tasks match this row. Official statements, Java signatures, constraints and examples were checked on 24 November 2026. Both use length 1 through 5000 and integer values/targets from -10000 through 10000. The generic library separately allows empty arrays and full int values. No Easy or Hard problem is added only to fill a difficulty slot. Local tests are not an online accepted submission.

## 33 Search in Rotated Sorted Array

[Official problem](https://leetcode.com/problems/search-in-rotated-sorted-array/) asks for the physical index of target or -1. The original array was strictly increasing and may have been rotated. All values are distinct. The required query runtime is O(log n). Java uses `public int search(int[] nums, int target)`.

First write a scan and explain why it returns the right coordinate. Then find a counterexample to ordinary midpoint comparison on a rotation. Finally add sorted-half identification and derive the endpoint inequalities rather than recalling them without a reason.

Hint 1: after midpoint equality fails, at least one half is still ordered. Hint 2: its endpoint values define which target values could occur there. Hint 3: exclude the tested midpoint on either update. Check singleton match/miss, both two-value rotations, target at each endpoint, no rotation, every rotation and absent values inside/outside the range.

## 81 Search in Rotated Sorted Array II

[Official problem](https://leetcode.com/problems/search-in-rotated-sorted-array-ii/) changes the premise to nondecreasing order with duplicates. It asks for boolean membership. Java uses `public boolean search(int[] nums, int target)`. The official follow-up asks how duplicates affect runtime.

Start with `[1,0,1,1,1]`. Explain why the distinct branch can discard 0. If low,mid,high all equal a known non-target value, removing the endpoints cannot remove the answer. That safe update may remove only two entries. This is why the duplicate method has linear worst-case time rather than a guaranteed logarithmic bound.

Hint 1: test midpoint equality before handling ties. Hint 2: a false midpoint equality makes tied endpoints safe to discard. Hint 3: after the tie case, use the ordered-half ranges. Test all equal present/absent arrays, one hidden distinct value, long repeated blocks and a target present at several physical positions.

## Review before solutions

State the candidate invariant and the physical-coordinate contract. Distinguish absence from insertion position. Identify when structure is assumed versus checked. Compare duplicate membership, any match and first match. Work through the present and absent examples by hand, then check the original solutions and isolated local harness. A passing example is evidence about that example, not a replacement for the interval proof.

![Diagram: Practice the distinct proof before weakening it](diagrams/rotated-search-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["33: unique keys, return physical index"] --> N1
 N1["Prove half elimination and strict shrink"] --> N2
 N2["Check all rotations and endpoint matches"] --> N3
 N3["81: repeated keys, return membership"] --> N4
 N4["Check midpoint before trimming equal endpoints"] --> N5
 N5["Explain linear worst case with hidden value"]
```

</details>

## Related teaching

[Main note](../06-searching-algorithms/notes/09-search-in-rotated-sorted-array.md) · [Modified search](../patterns/rotated-search-modified-binary-search.md) · [Sorted half](../patterns/rotated-search-sorted-half-identification.md) · [Worked trace](../worked-examples/rotated-search-present-missing-and-ties.md) · [Comparison](../comparisons/rotated-search-scan-pivot-and-duplicates.md) · [Solutions](../solutions/rotated-search-33-and-81.md)
