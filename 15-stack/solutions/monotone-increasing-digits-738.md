[Stack](../README.md) | [Repository root](../../README.md)

# 738 Monotone Increasing Digits

## What the problem asks

An integer, and the answer is the largest number no larger than it whose digits never decrease from left to right. The official statement is at https://leetcode.com/problems/monotone-increasing-digits/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Only one place can shrink. Walk from the left and stop at the first digit that is larger than the one after it, because everything before that pair already rises.

</details>

<details>
<summary>Hint two</summary>

At that place the digit has to come down by one, and everything after it becomes a nine, which is the largest tail that keeps the number no larger than the input.

</details>

<details>
<summary>Hint three</summary>

Lowering the digit can break the rise before it, so walk back to the left while the digit before is larger, lowering as you go, and only then write the nines.

</details>

## The solution

Find the first descent, step back, then fill nines.

```java
    public static int monotoneIncreasingDigits(int n) {
        char[] digits = Integer.toString(n).toCharArray();
        int marker = digits.length;
        for (int i = digits.length - 1; i > 0; i--) {
            if (digits[i - 1] > digits[i]) {
                digits[i - 1]--;
                marker = i;
            }
        }
        for (int i = marker; i < digits.length; i++) {
            digits[i] = '9';
        }
        return Integer.parseInt(new String(digits));
    }
```

The walk back is what makes the third official example work: three three two descends at the second digit, and lowering it gives three two two, which still descends, so the first digit also comes down and the answer is two nine nine.

## Complexity

The digits are walked twice at most, once to find the descent and once to fill the tail, so the time is the number of digits and the space is the digit array, which is the log of the number.

## Where it goes wrong

- Writing the nines before stepping back, which leaves a number that still descends.
- Lowering only the first digit of the descent, which gives three two two instead of two nine nine.
- Returning the input when no descent is found, without checking the walk back, which is right but hides the reason.
- Treating a single digit as a special case, which the walk already handles.
- Using a string comparison instead of a digit comparison, which compares characters and not values.

![Diagram: First descent, then nines](../diagrams/kd-solution-738.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Find the first descent"]
 A --> B["Drop that digit"]
 B --> C["The rest become nines"]
```

</details>

