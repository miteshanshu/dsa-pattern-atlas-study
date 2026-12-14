# 350 Intersection of Two Arrays II

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

Given two integer arrays, return their intersection. Each value must appear in the result as many times as it appears in both arrays, and the order of the result does not matter. Both arrays hold between 1 and 1000 values, each between 0 and 1000.

![Diagram: Intersection of two arrays](../diagrams/combination-sum-ii-solution-350.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort both arrays"] --> B
 B["Two pointers"] --> C
 C["Equal values"] --> D
 D["Keep one and advance both"] --> E
 E["Otherwise advance the smaller"] --> F
 F["Every common value once"]
```

</details>

## Approach

Sort both arrays. Walk them with one pointer each. When the values are equal, keep the value and advance both pointers, which is what lets a value appear as often as the smaller count allows. When the values differ, advance the pointer that holds the smaller value, because the larger value cannot be matched by anything before the other pointer.

```java
import java.util.Arrays;

/** Exact judge adapter for LeetCode 350. */
class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int[] first = nums1.clone();
        int[] second = nums2.clone();
        Arrays.sort(first);
        Arrays.sort(second);
        int[] buffer = new int[Math.min(first.length, second.length)];
        int i = 0;
        int j = 0;
        int size = 0;
        while (i < first.length && j < second.length) {
            if (first[i] < second[j]) {
                i++;
            } else if (first[i] > second[j]) {
                j++;
            } else {
                buffer[size++] = first[i];
                i++;
                j++;
            }
        }
        return Arrays.copyOf(buffer, size);
    }
}
```

## Why it is correct

After sorting, the values of each array are non-decreasing, so a value that is smaller than the other pointer's value cannot appear later in its own array either, and the pointer that holds it can move on without losing a match. When the values are equal, the pair is a common value, and advancing both pointers keeps the counts right: a value that appears three times in one array and twice in the other is kept twice. The loop ends when one array runs out, and every value kept is a value of both arrays with a count no larger than either count, so the result is exactly the multiset intersection.

## Cost

Sorting costs the larger array length times its logarithm, and the walk costs the sum of the two lengths. The extra space is the buffer for the result, which is at most the shorter length. Sorting both arrays changes neither array of the caller, because the method works on copies.

## Edges

Arrays with no common value give an empty array, which the tests check with 1 and 2. Values that appear many times are limited by the smaller count, which the random cases cover. A value of 0 is a normal value and is kept like any other.

## What is checked

The tests run the two official examples and the empty case, and they compare the class against a count map on 200 random pairs with values from 0 to 6. The follow-up questions of the official statement, about already sorted arrays and about limited memory, are not solved on this page. No online judge verdict is claimed.
