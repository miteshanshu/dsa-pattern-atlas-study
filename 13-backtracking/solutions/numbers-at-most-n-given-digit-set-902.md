# 902 Numbers At Most N Given Digit Set

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

Given a sorted array of digits and an integer n, return how many positive integers no larger than n can be written using those digits, with each digit usable as often as wanted. The digits are sorted in non-decreasing order, n is between 1 and 10 to the 9, and the set holds at most 9 digits.

![Diagram: Digit set numbers](../diagrams/combination-sum-solution-902.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Shorter numbers first"] --> B
 B["Power of the set size"] --> C
 C["Then the length of n"] --> D
 D["Count digits below each one"] --> E
 E["Stop when no digit matches"] --> F
 F["Add one for n itself"]
```

</details>

## Approach

Split the numbers into the ones with fewer digits than n and the ones with the same number of digits. A number with fewer digits has no bound to respect, so every position may be any digit of the set, which gives the size of the set to the power of the length. For the numbers with the same length, walk the digits of n from the left: at each position count the set digits smaller than the digit of n, and multiply by the free choices for the remaining positions. If no set digit equals the digit of n, the walk stops, because no number can follow that prefix. If every digit of n is in the set, n itself is one more number.

```java
/** Exact judge adapter for LeetCode 902. */
class Solution {
    public int atMostNGivenDigitSet(String[] digits, int n) {
        String limit = Integer.toString(n);
        int length = limit.length();
        int base = digits.length;
        long total = 0;
        for (int len = 1; len < length; len++) {
            total += power(base, len);
        }
        for (int i = 0; i < length; i++) {
            char here = limit.charAt(i);
            int smaller = 0;
            boolean equal = false;
            for (String digit : digits) {
                char d = digit.charAt(0);
                if (d < here) {
                    smaller++;
                } else if (d == here) {
                    equal = true;
                }
            }
            total += (long) smaller * power(base, length - i - 1);
            if (!equal) {
                return (int) total;
            }
        }
        return (int) (total + 1);
    }

    private long power(int base, int exponent) {
        long result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }
}
```

## Why it is correct

Every number no larger than n either has fewer digits than n, or has the same number of digits and is smaller than n, or is n itself. The three parts of the count cover exactly those cases. In the second part, a number with the same length is counted at the first position where it differs from n: it must hold a smaller digit there, and its remaining positions are free. That position is unique for every such number, so no number is counted twice, and the walk stops exactly when no number can share the prefix of n.

## Cost

The work is one pass over the digits of n, and inside it one pass over the digits of the set, so the time is the number of digits of n times the size of the set, which is at most 10 times 9. The powers are computed by a small loop, so the space is constant. The answers themselves are never built, which is what makes the 10 to the 9 case possible.

## Edges

The set 7 with n equal to 8 gives 1, because 7 is the only number. The set 1, 3, 5, 7 with n equal to 100 gives 20: four one digit numbers, sixteen two digit numbers, and no three digit number no larger than 100. The set 1, 4, 9 with n equal to 10 to the 9 gives 29523, which is the sum of 3 to the 1 up to 3 to the 9, and the same length part adds nothing because the set holds no digit below 1 and no digit equal to 0, so the walk stops at the second digit of the bound.

## What is checked

The tests run the three official examples, including the 10 to the 9 case, and compare the class against a loop over every number up to n on 200 random cases with n up to 5000. The large case is checked against the official answer only, because a loop to 10 to the 9 cannot run. No online judge verdict is claimed.
