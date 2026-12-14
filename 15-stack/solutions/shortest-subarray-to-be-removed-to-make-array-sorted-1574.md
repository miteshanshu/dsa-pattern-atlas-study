[Stack](../README.md) | [Repository root](../../README.md)

# 1574 Shortest Subarray to be Removed to Make Array Sorted

## What the problem asks

An array, and the answer is the length of the shortest subarray whose removal leaves the rest non-decreasing. The removal may be empty. The official statement is at https://leetcode.com/problems/shortest-subarray-to-be-removed-to-make-array-sorted/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Whatever is kept is a prefix and a suffix of the array, and each of the two must already be non-decreasing on its own, because removal cannot reorder anything.

</details>

<details>
<summary>Hint two</summary>

The longest non-decreasing suffix starts where the order last breaks when read from the right, so the search can begin with that suffix and only ever move its start to the right.

</details>

<details>
<summary>Hint three</summary>

Grow the prefix one position at a time and move the suffix start right until the prefix's last value fits under the suffix's first, then the removal is the gap between them, and the smallest gap over all prefixes is the answer.

</details>

## The solution

The pass finds the suffix start, then walks the prefix forward while moving the suffix start right.

```java
    public static int findLengthOfShortestSubarray(int[] arr) {
        int n = arr.length;
        int start = n - 1;
        while (start > 0 && arr[start - 1] <= arr[start]) {
            start--;
        }
        if (start == 0) {
            return 0;
        }
        int best = start;
        for (int end = 0; end < n; end++) {
            if (end > 0 && arr[end - 1] > arr[end]) {
                break;
            }
            while (start < n && arr[start] < arr[end]) {
                start++;
            }
            best = Math.min(best, start - end - 1);
        }
        return best;
    }
```

The `start` pointer never moves left, which is what keeps the whole pass linear, and the early return covers an array that is already sorted.

## Complexity

Two passes that each move one pointer forward, so the time is the length of the array and the space is constant.

## Where it goes wrong

- Comparing the prefix's last value with the suffix's first with the wrong strictness, which keeps a pair that is out of order.
- Moving the suffix start back to the left, which turns the pass quadratic and can revisit a position twice.
- Forgetting the empty removal, which returns one for an array that is already sorted.
- Stopping the prefix at the first break without considering a later prefix that fits an earlier suffix start.
- Removing a middle block only, which misses that the kept part must be a prefix and a suffix.

![Diagram: Find where order breaks](../diagrams/dt-solution-1574.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Find where order breaks"]
 A --> B["Keep a sorted prefix"]
 B --> C["Move the suffix start"]
 C --> D["The smallest gap wins"]
```

</details>

