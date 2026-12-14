[Stack](../README.md) | [Repository root](../../README.md)

# 2293. Min Max Game

## What the problem asks

An array whose length is a power of two is reduced in rounds. In each round a new array is half as long: its even positions take the minimum of the next pair and its odd positions take the maximum, and the process stops when one value is left.

The official contract is at https://leetcode.com/problems/min-max-game/ and the examples are eight values that reduce to `1` and a single value that is already the answer.

## Three hints, in order

- Each round depends only on the round before it, so the array can be replaced by the new one.
- The parity of the new index decides the operation, not the parity of the original position.
- The length halves every round, so there are as many rounds as there are bits in the length.

## The solution

The loop copies nothing that it does not need. Each round allocates the next array, fills it by pairs, and replaces the current array, and the loop ends when the length is one.

```java
    public static int minMaxGame(int[] nums) {
        int[] current = nums.clone();
        while (current.length > 1) {
            int[] next = new int[current.length / 2];
            for (int i = 0; i < next.length; i++) {
                int a = current[2 * i];
                int b = current[2 * i + 1];
                next[i] = i % 2 == 0 ? Math.min(a, b) : Math.max(a, b);
            }
            current = next;
        }
        return current[0];
    }
```

## Complexity

Each round halves the array, so the work is the sum of the halved lengths, which is linear in the original length, and the extra space is the largest round, which is half the array.

## Where it goes wrong

- Taking the minimum of every pair, which ignores the odd positions.
- Using the original index parity after the first round.
- Assuming the length is even without checking the single value case.
- Reusing one array in place, which overwrites values that the next pair still needs.

![Diagram: halving the array](../diagrams/ms-solution-2293.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Halve the array"]
 A --> B["Even pair takes the minimum"]
 B --> C["Odd pair takes the maximum"]
 C --> D["One value remains"]
```

</details>

