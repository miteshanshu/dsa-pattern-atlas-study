[Linked List](../README.md) | [Repository root](../../README.md)

# 2134 Minimum Swaps to Group All 1's Together II

## What the problem asks

The array holds only zeros and ones and is circular, so the first and last positions are neighbours. A swap exchanges two positions. Return the smallest number of swaps that puts every one in one unbroken block.

The official statement is at https://leetcode.com/problems/minimum-swaps-to-group-all-1s-together-ii/ and the method name minSwaps is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Count the ones first. Wherever the block ends up, it has to be exactly that long, because every one has to be inside it.

</details>

<details>
<summary>Hint two</summary>

Inside the block, every zero is a swap with a one from outside. So the swaps needed for a block is the number of zeros it holds, and the answer is the block with the fewest zeros.

</details>

<details>
<summary>Hint three</summary>

The array is circular, so a block may run past the last position. Walk the window over two copies of the array, which is the same as wrapping the index modulo the length.

</details>

## The approach

Count the ones, which fixes the window's width. Slide a window of that width around the circle and keep the most ones any window holds. The answer is the count of ones minus that best, because every one outside the best window costs one swap with a zero inside it.

The window's ends are the number of ones apart and move one step at a time, and the wrap is handled by reading the array modulo its length.

![Diagram: The window of 2134 around the circle](../diagrams/rn-solution-2134.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count the ones"]
 A --> B["Window as long as the count"]
 B --> C["Most ones already inside"]
 C --> D["Ones minus the best window"]
```

</details>

## The code

```java
class Solution {
    public int minSwaps(int[] nums) {
        int ones = 0;
        for (int value : nums) {
            ones += value;
        }
        if (ones == 0 || ones == nums.length) {
            return 0;
        }
        int n = nums.length;
        int inWindow = 0;
        for (int i = 0; i < ones; i++) {
            inWindow += nums[i];
        }
        int best = inWindow;
        for (int end = ones; end < n + ones - 1; end++) {
            inWindow += nums[end % n];
            inWindow -= nums[(end - ones) % n];
            best = Math.max(best, inWindow);
        }
        return ones - best;
    }
}
```

## Cost

One pass to count the ones and one pass of the window over the circle, so the time is linear in the length and the extra space is constant. The window is placed once per starting position, which on the second official example is nine positions.

## What the tests check

All three official examples, an array of only zeros and an array of only ones, and one hundred random arrays against a reference that counts the zeros in every window from every start. The third official example is the wrap case, where the ones already touch across the end.

## Where it fits the row

The row's gap is a distance held constant while both pointers move. Here the distance is the number of ones, which is only known after one count, and the slide is one step at a time. The wrap is what makes it harder than the row: the lead pointer leaves the array and comes back at the front.
