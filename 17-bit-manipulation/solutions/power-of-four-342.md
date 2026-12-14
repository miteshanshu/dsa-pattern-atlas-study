[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 342. Power of Four

## What the problem asks

An integer is given, and the question is whether it is four raised to a whole power.

The official contract is at https://leetcode.com/problems/power-of-four/ and its examples answer `true`, `false` and `true`.

## Three hints, in order

- A power of four is a power of two, so it has exactly one bit set.
- That bit sits at an even position, counting from zero at the low end.
- Answer true only when both hold, and answer false for zero and for negative numbers.

## The solution

```java
    public static boolean isPowerOfFour(int n) {
        if (n <= 0) {
            return false;
        }
        boolean single = (n & (n - 1)) == 0;
        boolean evenPosition = (n & EVEN_POSITIONS) != 0;
        return single && evenPosition;
    }
```

The first test takes one away and ands, which clears the lowest set bit: the answer is zero only when there was exactly one bit. The second test ands the value with the even places, which keeps the bit only when it sits at position zero, two, four or another even place. Both hold for one, four, sixteen and the largest power of four, and each fails for a number that is one or the other but not both.

## What it costs

- Two ands and two comparisons, whatever the number.
- No loop, no recursion and no table, which answers the follow-up the problem asks for.
- One mask of even places, which is a constant.

## What the tests check

- All three official examples, which answer true, false and true.
- Zero and a negative number, which answer false.
- Four, which answers true, and eight and two, which answer false.
- The largest power of four, which answers true, and the largest integer, which answers false.
- The agreement with a division by four on five hundred random numbers.

![Diagram: one bit, at an even place](../diagrams/kb-solution-342.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Exactly one bit"]
 A --> B["And with the even places"]
 B --> C["True only if both hold"]
```

</details>
