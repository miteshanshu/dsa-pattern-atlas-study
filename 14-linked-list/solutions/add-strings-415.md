[Linked List](../README.md) | [Repository root](../../README.md)

# 415 Add Strings

## What the problem asks

Two non-negative integers arrive as strings, and the answer is their sum as a string, without converting either to a number and without a big-integer library. The official statement is at https://leetcode.com/problems/add-strings/ and the method name addStrings is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Addition starts at the last digit, so both pointers start at the end of their strings rather than the front.

</details>

<details>
<summary>Hint two</summary>

The strings may be different lengths, so a pointer that has run out contributes zero and the other keeps going. The loop ends only when both have run out and the carry is zero.

</details>

<details>
<summary>Hint three</summary>

The digits are appended from the last to the first, so reverse the answer at the end, or write into an array from the back.

</details>

## The approach

One pointer per string, both starting on the last character. Each step reads the digit under each pointer, using zero when that pointer has run out, adds the carry, appends the digit and keeps the carry. The loop continues while either pointer is live or the carry is set.

![Diagram: Adding from the last digit](../diagrams/fi-solution-415.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pointers at both last digits"]
 A --> B["Add the digits and the carry"]
 B --> C["Stop when both run out"]
 C --> D["Reverse the answer"]
```

</details>

## The code

```java
class Solution {
    public String addStrings(String num1, String num2) {
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int carry = 0;
        StringBuilder out = new StringBuilder();
        while (i >= 0 || j >= 0 || carry > 0) {
            int left = i >= 0 ? num1.charAt(i) - '0' : 0;
            int right = j >= 0 ? num2.charAt(j) - '0' : 0;
            int sum = left + right + carry;
            out.append((char) ('0' + sum % 10));
            carry = sum / 10;
            i--;
            j--;
        }
        return out.reverse().toString();
    }
}
```

## Cost

One step per digit of the longer string, plus one for a final carry, so the time is linear in the longer length and the answer takes linear space.

## What the tests check

All three official examples, a carry that adds a digit, and two hundred random pairs against big integer addition.

## Where it fits the row

The two pointers start at different distances from the front, which is exactly the difference the row measures and removes. Here the difference is handled by letting each pointer run out on its own string instead of counting first.
