# 485. Max Consecutive Ones

[Sliding Window](../README.md) | [Repository root](../../README.md)

[Official problem](https://leetcode.com/problems/max-consecutive-ones/)

## Zero budget means uninterrupted runs

The official input is a nonempty binary array of at most 100000 values. The return type is int. With no flips, every zero separates valid runs. Keep run as the length of the current suffix of ones. A one extends that suffix; a zero makes it zero. best is the largest run seen.

Inductively run is correct after each value because those are the only two binary possibilities. Every maximal run ends either before a zero or at the array end, and best is updated on every value, so none is missed. Time is O(n) and extra working space O(1). The native trusts official inputs and does not claim the reusable core's copied whole-input validation.

For [1,1,0,1,1,1], run is 1,2,0,1,2,3 and best ends at 3. For [1,0,1,1,0,1], the best is 2. All zeros return 0; all ones return n. A zero must reset the current run, not the historical best.

## Complete original native Java

```java
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int run = 0, best = 0;
        for (int bit : nums) {
            run = bit == 1 ? run + 1 : 0;
            best = Math.max(best, run);
        }
        return best;
    }
}
```

The [exact native file](../native/one-flips-run-485/Solution.java) and [packaged adapter](../src/main/java/atlas/window/practice/flips/FlipRun485.java) are tested separately from the reusable core. Return to the [hint-first route](../problem-sets/one-flips-practice.md).

## Visual reasoning

![Diagram: 485. Max Consecutive Ones](../diagrams/one-flips-run-485.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
A["Read the next binary value"] --> B["One: extend the current run<br/>Zero: reset the current run to 0"]
B --> C["After either case, update historical best"]
C --> D["Example current runs<br/>1, 2, 0, 1, 2, 3"]
D --> E["Return historical best 3"]
```

</details>

The [editable diagram](../diagrams/one-flips-run-485.mmd) and [SVG export](../diagrams/one-flips-run-485.svg) keep this argument separate from the other guides.
