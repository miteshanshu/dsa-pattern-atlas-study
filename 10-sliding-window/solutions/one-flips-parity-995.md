# 995. Minimum Number of K Consecutive Bit Flips

[Sliding Window](../README.md) | [Repository root](../../README.md)

[Official problem](https://leetcode.com/problems/minimum-number-of-k-consecutive-bit-flips/)

## The operation changed

Official input length is 1 through 100000 and 1 <= k <= n. One operation toggles every bit of a contiguous width-k block. The output is the minimum number of operations needed to make the whole array ones, or -1. The statement calls nums binary. This is not a budget of k individual zero repairs.

Process positions left to right. odd records whether an odd number of earlier chosen blocks still cover i. Apply expires[i] before reading the effective bit. Effective value is nums[i] xor odd. If it is one, no new block is needed. If it is zero, start a flip at i, toggle odd and schedule the parity expiration at i+k when that index is inside the array.

Why forced? Once all earlier positions are fixed, a new block starting later cannot change i. A new block starting earlier would alter an already fixed earlier prefix; in the left-to-right representation, the parity of starts at each position is uniquely determined. Repeating the same start twice cancels and never helps a minimum solution. Therefore a zero at i forces exactly one start there. If k > n-i, it cannot fit and no solution exists. This proves both impossibility and minimality, not merely a plausible greedy choice.

For [0,1,0] and k=1, start at 0 and 2, giving 2. For [1,1,0] and k=2, the last zero cannot be fixed, so return -1. For [0,0,0,1,0,1,1,0] and k=3, starts 0,4,5 give 3. Their overlapping parity must expire at the correct positions. Recording expiration at i+k-1 would end a flip one bit too early.

The boolean expiration array and original input are separate, so the input is not mutated. Time is O(n), working space O(n). Fit is checked as k > n-i before computing i+k, avoiding unchecked addition. Independent tests compare against shortest paths on every state through length 10 and literal physical toggling on random arrays. These are local checks, not an online verdict.

## Complete original native Java

```java
class Solution {
    public int minKBitFlips(int[] nums, int k) {
        boolean[] expires = new boolean[nums.length];
        boolean odd = false;
        int operations = 0;
        for (int i = 0; i < nums.length; i++) {
            odd ^= expires[i];
            if ((nums[i] ^ (odd ? 1 : 0)) == 0) {
                if (k > nums.length - i) return -1;
                operations++;
                odd = !odd;
                if (i + k < nums.length) expires[i + k] = !expires[i + k];
            }
        }
        return operations;
    }
}
```

The [exact native file](../native/one-flips-parity-995/Solution.java) and [packaged adapter](../src/main/java/atlas/window/practice/flips/FlipParity995.java) are tested separately from the reusable core. Return to the [hint-first route](../problem-sets/one-flips-practice.md).

## Visual reasoning

![Diagram: 995. Minimum Number of K Consecutive Bit Flips](../diagrams/one-flips-parity-995.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
A["At i, remove an expiring flip"] --> B["Effective bit = original xor active parity"]
B --> C["One: advance without a new flip<br/>Zero: a start at i is forced"]
C --> D["For a forced start, check k against n-i"]
D --> E["Too short: return impossible<br/>Fits: toggle parity; expire at i+k"]
E --> F["Continue through the remaining indices"]
```

</details>

The [editable diagram](../diagrams/one-flips-parity-995.mmd) and [SVG export](../diagrams/one-flips-parity-995.svg) keep this argument separate from the other guides.
