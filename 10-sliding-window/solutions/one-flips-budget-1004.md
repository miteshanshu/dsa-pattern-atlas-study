# 1004. Max Consecutive Ones III

[Sliding Window](../README.md) | [Repository root](../../README.md)

[Official problem](https://leetcode.com/problems/max-consecutive-ones-iii/)

## Jump using the forbidden positions

Official input is binary, length 1 through 100000 and 0 <= k <= n. One operation changes a chosen zero to one. The answer is a length, not the modified array. The core source develops a repaired scalar counter; this separate native stores zero indices to make left jumps visible.

Append each encountered zero to zeroAt. The live queue is [head,tail). If its size exceeds k, the oldest live zero must leave; set left to that zero's index plus one and advance head. Only one zero can be newly excessive per appended bit, so one queue removal suffices here. This is not the lazy scalar if rule: the jump skips every intervening one and removes the excess zero immediately, leaving a valid window.

Before the append the live zero count is at most k. After it, the count grows by at most one. Removing the oldest excess zero gives the earliest feasible new start because every earlier start still includes that forbidden zero. Therefore right-left+1 is the longest valid range ending here. Taking its maximum is optimal.

For the first official example, zeros occur at 3,4,5,10. With k=2, the zero at 5 forces left to 4. The later zero at 10 forces left to 5, yielding final length 6. The second official example gives 10. k=0 makes every zero a separator; k>=the total zero count allows the whole input.

Each bit is inspected once and each zero enters and leaves the queue once. Time is O(n), but the allocated zeroAt array is O(n) space. The input is not mutated. Do not borrow the scalar implementation's O(1) working-space claim.

## Complete original native Java

```java
class Solution {
    public int longestOnes(int[] nums, int k) {
        // Jump beyond the oldest forbidden zero when a new one exhausts the budget.
        int[] zeroAt = new int[nums.length];
        int head = 0, tail = 0, left = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) zeroAt[tail++] = right;
            if (tail - head > k) left = zeroAt[head++] + 1;
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
```

The [exact native file](../native/one-flips-budget-1004/Solution.java) and [packaged adapter](../src/main/java/atlas/window/practice/flips/FlipBudget1004.java) are tested separately from the reusable core. Return to the [hint-first route](../problem-sets/one-flips-practice.md).

## Visual reasoning

![Diagram: 1004. Max Consecutive Ones III](../diagrams/one-flips-budget-1004.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
A["Append right; enqueue its index if zero"] --> B["Live zero count exceeds k?"]
B --> C["Exclude oldest queued zero"]
C --> D["left = excluded index + 1"]
D --> E["Queue and current range are immediately valid"]
E --> F["Record right-left+1"]
```

</details>

The [editable diagram](../diagrams/one-flips-budget-1004.mmd) and [SVG export](../diagrams/one-flips-budget-1004.svg) keep this argument separate from the other guides.
