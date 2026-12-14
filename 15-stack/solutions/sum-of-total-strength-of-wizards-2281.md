[Stack](../README.md) | [Repository root](../../README.md)

# 2281 Sum of Total Strength of Wizards

## What the problem asks

An array of strengths, and the answer is the sum over every contiguous group of the smallest strength in the group times the total of the group, taken modulo one billion and seven. The official statement is at https://leetcode.com/problems/sum-of-total-strength-of-wizards/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Every subarray is counted once by the position of its leftmost smallest value, so each position needs the range of subarrays in which it plays that part.

</details>

<details>
<summary>Hint two</summary>

That range is bounded by the nearest strictly smaller value on the left and the nearest smaller or equal value on the right, and each bound comes from one monotonic stack pass.

</details>

<details>
<summary>Hint three</summary>

Adding the totals of all the subarrays in a range is a sum of prefix sums, so a prefix of the prefix sums gives each position its whole contribution in one step.

</details>

## The solution

Two passes fill the bounds, and one pass over the bounds adds every contribution. Both passes use the same decreasing stack with a different comparison, which is what keeps each subarray counted once.

```java
    public static int totalStrength(int[] strength) {
        int n = strength.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Deque<Integer> waiting = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!waiting.isEmpty() && strength[waiting.peek()] >= strength[i]) {
                waiting.pop();
            }
            left[i] = waiting.isEmpty() ? -1 : waiting.peek();
            waiting.push(i);
        }
        waiting.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!waiting.isEmpty() && strength[waiting.peek()] > strength[i]) {
                waiting.pop();
            }
            right[i] = waiting.isEmpty() ? n : waiting.peek();
            waiting.push(i);
        }
        long[] sums = new long[n + 1];
        for (int i = 0; i < n; i++) {
            sums[i + 1] = (sums[i] + strength[i] % MOD) % MOD;
        }
        long[] doubled = new long[n + 2];
        for (int i = 1; i <= n + 1; i++) {
            doubled[i] = (doubled[i - 1] + sums[i - 1]) % MOD;
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            long endsRight = (right[i] - i) % MOD;
            long endsLeft = (i - left[i]) % MOD;
            long sumRight = (doubled[right[i] + 1] - doubled[i + 1] + MOD) % MOD;
            long sumLeft = (doubled[i + 1] - doubled[left[i] + 1] + MOD) % MOD;
            long inner = (endsLeft * sumRight % MOD - endsRight * sumLeft % MOD + MOD) % MOD;
            total = (total + strength[i] % MOD * inner) % MOD;
        }
        return (int) total;
    }
```

The two comparisons are not interchangeable. The left pass pops greater or equal so the bound is strictly smaller, and the right pass pops strictly greater so the bound is smaller or equal. That split is what gives each subarray exactly one leftmost smallest position, including when the smallest value repeats.

## Complexity

Three passes over the array, each linear, so the time is the length and the space is the length for the bounds and the prefix sums.

## Where it goes wrong

- Using the same comparison on both sides, which counts subarrays twice when the smallest value repeats.
- Multiplying before taking the modulo, which overflows a long on a long array of large strengths.
- Summing subarray totals one by one, which is quadratic and unnecessary.
- Confusing the prefix of the prefix sums with the prefix sums, which shifts every range by one.
- Treating the answer as an int without the modulo, which is wrong on any large case.

![Diagram: A stack for the left bound](../diagrams/pg-solution-2281.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A stack for the left bound"]
 A --> B["A stack for the right bound"]
 B --> C["Prefix sums add the spans"]
 C --> D["Each wizard counted once"]
```

</details>

