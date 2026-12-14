# 670 Maximum Swap

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

The input is a number from zero to one hundred million. The answer is the largest number that swapping two digits, at most once, can make.

![Diagram: Take the rightmost better digit](../diagrams/unique-permutations-solution-670.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Digits of the number"] --> B["Record the last position of each digit"]
 B --> C["Read from the left"]
 C --> D["Find a larger digit to the right"]
 D --> E["Take its rightmost copy"] --> F
 F["Swap once and stop"]
```

</details>

## Approach

A swap helps only when a larger digit waits somewhere to the right of the position being read, and the earliest such position gives the biggest gain. For each position from the left, look for the largest digit that is bigger than the digit there and that has a position to the right. When several copies of that digit wait to the right, the rightmost copy is the one to swap, because swapping it leaves the earlier copies of the same digit where they were. One pass records the last position of each digit, so the search for that position costs nothing.

```java
class Solution { public int maximumSwap(int num) { char[] digits = Integer.toString(num).toCharArray(); int[] last = new int[10]; for (int i = 0; i < digits.length; i++) { last[digits[i] - '0'] = i; } for (int i = 0; i < digits.length; i++) { for (int d = 9; d > digits[i] - '0'; d--) { if (last[d] > i) { char held = digits[i]; digits[i] = digits[last[d]]; digits[last[d]] = held; return Integer.parseInt(new String(digits)); } } } return num; } }
```

## Cost

One pass to record the last positions and at most ten checks per digit, so the work is linear in the number of digits and the memory is ten positions. The number is at most nine digits long, so the pass is trivial.

## What the tests check

The official cases of 2736 and 9973, the single digit case, zero, a case where the best swap is not the first larger digit, a rejected negative, every number from zero to two thousand against a pair-by-pair method, and 2000 random numbers against the same method. The practice page says the choice of the rightmost copy is the whole idea.
