# Sort Colors 75 with the promised domain

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Task, reasoning and boundaries

The official Medium 75 task has 1..300 values, each 0,1 or 2, and a void same-array signature. It forbids library sorting and asks for a one-pass constant-space follow-up. Those promises justify the final else being 1. This native class does not claim checked behavior for invalid input.

A repeated-adjacent-insertion baseline is quadratic worst case. Counting three frequencies and rewriting is linear with constant words but two phases. DNF keeps [0,low) zero, [low,mid) one, [mid,high] unknown and [high+1,n) two. A zero swap imports a known one or self, so low and mid both advance. A two swap imports an unknown item, so only high decreases. Accepting 1 advances mid.

On [2,0,2,1,1,0], the first high swap imports 0. Accept both zeros, then another high swap imports 1. Accept both ones. The result is [0,0,1,1,2,2]. The other official example [2,0,1] becomes [0,1,2]. Each branch consumes one unknown occurrence, so n iterations and at most n swap calls give Theta(n) time and O(1) auxiliary state.

The [exact adapter](../src/main/java/atlas/twopointers/adapters/Colors75.java) differs only by package/class wrapping. [Tests](../src/test/java/atlas/twopointers/ThreeClassPracticeTest.java) use both official examples and exhaustive ternary inputs through length 8. Other lesson tests cover missing colors, singleton, all equal and a large helper extension. Native judge behavior remains scoped to official valid input. No online acceptance is claimed.

Never advance mid after a high swap. [1,2,0] is a counterexample. Never use mid<high;[1,0] needs the last unknown classified. A general int array requires pivot comparison or domain validation rather than treating every other value as 1. This scalar sorting result does not promise stable labeled payload order. [Practice hints](../problem-sets/flag-boundary-practice.md).

## Complete standalone Java 17 source

```java
class Solution {
    public void sortColors(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;
        while (mid <= high) {
            if (nums[mid] == 0) {
                int saved = nums[low]; nums[low++] = nums[mid]; nums[mid++] = saved;
            } else if (nums[mid] == 2) {
                int saved = nums[mid]; nums[mid] = nums[high]; nums[high--] = saved;
            } else mid++;
        }
    }
}
```

![Diagram: colors 75](../diagrams/colors-75.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2,0,2,1,1,0"] --> B["First high swap<br/>0,0,2,1,1,2"]
 B --> C["Accept both zeros"]
 C --> D["Second high swap<br/>0,0,1,1,2,2"]
 D --> E["Accept both ones<br/>mid crosses high"]
```

</details>

[Editable diagram](../diagrams/colors-75.mmd) | [SVG](../diagrams/colors-75.svg)
