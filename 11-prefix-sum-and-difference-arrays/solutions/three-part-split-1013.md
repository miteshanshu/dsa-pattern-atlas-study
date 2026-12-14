# Solution: Partition Array Into Three Parts With Equal Sum (1013)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1013](../diagrams/splitpoint-solution-1013.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Total must split into thirds"] --> B
 B["Prefix sum reaches a third"] --> C
 C["Then reaches two thirds"] --> D
 D["Third part keeps an element"]
```

</details>

## Problem and contract

[Problem 1013](https://leetcode.com/problems/partition-array-into-three-parts-with-equal-sum/) asks whether `arr` can be split into three non-empty contiguous parts with equal sums. Official examples: `[0, 2, 1, -6, 6, -7, 9, 1, 2, 0, 1]` gives `true`, `[0, 2, 1, -6, 6, 7, 9, -1, 2, 0, 1]` gives `false`, and `[3, 3, 6, 5, -2, 2, 5, 1, -9, 4]` gives `true`. Official constraints: `3 <= arr.length <= 5 * 10^4` and `-10^4 <= arr[i] <= 10^4`.

## Approach

If the parts have equal sums, the total is three times that sum, so a total that is not divisible by three gives false. Let `third` be a third of the total. The first part must end where the prefix sum is `third`, and the second where it is `2 * third`. The earliest first cut leaves the most room, so the scan takes it, then looks for a later prefix sum of `2 * third` before the last element, which keeps the third part non-empty. The sum of the whole array is at most `5 * 10^8`, which fits in an `int`.

## Native code

```java
/** Standalone solution: two cuts where the prefix sum reaches a third and then two thirds of the total. */
public final class ThreePartSplit {
    public boolean canThreePartsEqualSum(int[] arr) {
        int total = 0;
        for (int x : arr) total += x;
        if (total % 3 != 0) return false;
        int third = total / 3;
        int run = 0;
        boolean firstCut = false;
        for (int i = 0; i < arr.length - 1; i++) {
            run += arr[i];
            if (!firstCut) {
                if (run == third) firstCut = true;
            } else if (run == 2 * third) {
                return true;
            }
        }
        return false;
    }
}
```

## Complexity

O(n) time and O(1) space.

## What was tested

The official examples above, a full-limit input of 50000 random values and one of 50000 zeros, and 4000 random arrays of three to eleven elements with values from -2 to 2 against a check of every pair of cuts, in the module tests, plus 30000 random cases from a separate harness.

## Mistakes to avoid

- Stopping the scan at the last element: the loop ends one before it so the third part has an element.
- Testing the second cut at the same position as the first: the middle part must be non-empty, so the second cut comes after the first.
- Counting parts that reach `third` and accepting three or more: the scan here takes explicit cuts instead, which keeps the parts non-empty.
