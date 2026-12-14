# 18. Remove K Digits

## The problem in one line

Remove k digits from a number and keep the rest in their order, so that the number left is as small as possible.

## The two readings

A digit costs more the further left it sits, so a digit is worth dropping the moment the digit after it is smaller. The stack reading keeps the digits it has decided to keep, and pops the top while the top is larger than the digit being read and removals remain. When the scan ends with removals left over, they come off the end, because what is left is already non-decreasing. Leading zeros go at the end, and an empty answer is zero.

The second reading chooses one place at a time. The next digit is the smallest digit in the window of the next k+1 positions, and everything in front of it inside the window is removed, which uses up exactly that many removals. It is the same answer read as a choice of positions rather than as a stack.

## On the lesson runs

The lesson is 1432219 with three removals. The 4 goes because 3 follows it, the second 3 goes because 2 follows it, and one more 2 goes the same way, which leaves 1219.

10200 with one removal keeps 200: the 1 goes and the leading zero that follows is dropped at the end.

10 with two removals removes everything, and the answer is zero rather than an empty string.

112 with one removal keeps 11, because the digits are equal and no pop is worth making.

12345 with two removals keeps 123: the digits only rise, so the removals come off the end.

A single 9 with no removals stays 9.

Two hundred random numbers agree with the exhaustive search over every set of removals, and a hundred digits with forty removals keep fifty-five digits.

## The code

The stack reading, which is the one the row is built around:

```java
    /** The smallest number left after removing k digits, from the stack reading. */
    public static String remove(String num, int k) {
        if (k >= num.length()) {
            return "0";
        }
        StringBuilder kept = new StringBuilder();
        int left = k;
        for (int i = 0; i < num.length(); i++) {
            char digit = num.charAt(i);
            while (left > 0 && kept.length() > 0 && kept.charAt(kept.length() - 1) > digit) {
                kept.setLength(kept.length() - 1);
                left--;
            }
            kept.append(digit);
        }
        while (left > 0) {
            kept.setLength(kept.length() - 1);
            left--;
        }
        return trim(kept.toString());
    }
```

## What it costs

One pass over the digits, with each digit pushed and popped at most once, so the time is linear in the length of the number and the extra space is the kept digits.

## Where to read next

- [Why the pop is the greedy step](../explanations/rkd-stack.md)
- [The window reading](../explanations/rkd-window.md)
- [The readings side by side](../comparisons/rkd-forms.md)
- [The ledger](../worked-examples/rkd-ledger.md)
- [Practice](../problem-sets/rkd-practice.md)
- [Monotonic stack with a greedy pop](../../patterns/monotonic-stack-greedy.md), the guide for this reading
- [Chapter 21](../README.md)

![Diagram: remove k digits](../diagrams/18-remove-k-digits.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Read the digits in order] --> B[Keep them on a stack]
    B --> C[Pop while the top is larger and removals remain]
    C --> D[Trim the tail if removals are left]
    D --> E[Drop leading zeros]
```

</details>
