[Stack](../README.md) | [Repository root](../../README.md)

# 456 132 Pattern

## What the problem asks

An array of integers, and the answer is whether some three positions in order hold a smaller value, then a larger one, then a value between the two. The official statement is at https://leetcode.com/problems/132-pattern/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The middle value is the hard one, because it has to be larger than something before it and larger than something after it, so read from the right and keep the candidates for the middle.

</details>

<details>
<summary>Hint two</summary>

A decreasing stack from the right holds the middle candidates, and a value larger than the top replaces it, which pushes the old top down into the best third seen so far.

</details>

<details>
<summary>Hint three</summary>

The largest value ever popped is the best third, because a third only has to be below the middle and above the first, so any later value below it completes the pattern at once.

</details>

## The solution

One pass from the right, one stack and one running third.

```java
    public static boolean find132pattern(int[] nums) {
        Deque<Integer> middle = new ArrayDeque<>();
        int third = Integer.MIN_VALUE;
        for (int i = nums.length - 1; i >= 0; i--) {
            if (nums[i] < third) {
                return true;
            }
            while (!middle.isEmpty() && middle.peek() < nums[i]) {
                third = middle.pop();
            }
            middle.push(nums[i]);
        }
        return false;
    }
```

The check happens before the push, so the current value can be the first of the pattern and never its own middle.

## Complexity

One pass with one push and at most one pop per element, so the time is the length of the array and the space is the largest number of middle candidates, which is the length for a falling array.

## Where it goes wrong

- Reading from the left and keeping the middle, which needs both a smaller value behind and a larger one ahead.
- Keeping the smallest popped value instead of the largest, which misses the third that leaves room for the first.
- Checking for the pattern after the push, which lets one element play two roles.
- Popping with greater than or equal, which lets equal values pass as a strict middle.
- Comparing the third with the middle instead of with the current value, which never fires.

![Diagram: Walk from the right](../diagrams/tr-solution-456.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk from the right"]
 A --> B["Keep the middles"]
 B --> C["The best third pops"]
 C --> D["A lower value completes"]
```

</details>

