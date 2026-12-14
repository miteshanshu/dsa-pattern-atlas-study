[Linked List](../README.md) | [Repository root](../../README.md)

# 1470 Shuffle the Array

## What the problem asks

An array of two n holds two halves of length n, and the answer interleaves them: first element of the first half, first of the second, second of the first, second of the second. The official statement is at https://leetcode.com/problems/shuffle-the-array/ and the method name shuffle is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The element at position i of the first half is nums at i, and the element at position i of the second half is nums at i plus n.

</details>

<details>
<summary>Hint two</summary>

The answer has one slot for each of the two halves in turn, so a single index into the answer can be advanced twice per round.

</details>

<details>
<summary>Hint three</summary>

Write into a new array rather than into the input, because the reads from the second half would otherwise overwrite values that have not been read.

</details>

## The approach

One index walks the two halves together, and one index walks the answer. Each round writes the first half's element, then the second half's element, and both answer positions advance.

![Diagram: One from each half](../diagrams/ro-solution-1470.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two read positions"]
 A --> B["One from the first half"]
 B --> C["One from the second half"]
 C --> D["Write both, then move on"]
```

</details>

## The code

```java
class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] out = new int[2 * n];
        int at = 0;
        for (int i = 0; i < n; i++) {
            out[at++] = nums[i];
            out[at++] = nums[i + n];
        }
        return out;
    }
}
```

## Cost

One pass over the first half, so the time is linear in n and the answer array is the only extra space, which the problem requires anyway. The official constraint allows n up to five hundred.

## What the tests check

All three official examples, the shortest case of one element in each half, and two hundred random arrays against a reference that reads both halves by index.

## Where it fits the row

This is the row's merge step alone. The row merges two halves of one chain, one from the front and one from the reversed back half; here the two halves are already in one array and the merge is the whole problem. The bookkeeping is the same two pointers, and there is no cut and no reversal to do.
