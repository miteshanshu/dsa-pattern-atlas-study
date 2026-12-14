[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 868. Binary Gap

## What the problem asks

A positive integer is given, and the question is the longest distance between two neighbouring set bits in its binary form, and zero when there is no pair.

The official contract is at https://leetcode.com/problems/binary-gap/ and its examples answer `2`, `0` and `2`.

## Three hints, in order

- Ask about each position from zero up to the value's width, with a mask of one bit.
- Remember the last position that answered set, and the longest distance seen so far.
- Answer the longest distance, and answer zero when fewer than two positions were set.

## The solution

```java
    public static int binaryGap(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("the number is at least one");
        }
        int width = 0;
        int held = n;
        while (held != 0) {
            held >>= 1;
            width++;
        }
        int best = 0;
        int previous = -1;
        for (int position = 0; position < width; position++) {
            int mask = Mask.bit(position);
            if ((n & mask) == mask) {
                if (previous >= 0 && position - previous > best) {
                    best = position - previous;
                }
                previous = position;
            }
        }
        return best;
    }
```

The width is measured first, so the walk asks only about positions the value can have. Each question is a mask and an and, and the position is remembered when it answers set. The distance is the difference between two neighbouring set positions, which is what the problem calls the distance, and the largest one seen is the answer.

## What it costs

- One pass over the value's positions, which is at most thirty-one steps.
- Two numbers of memory, one for the last set position and one for the best distance.
- No string and no table, so the answer never leaves the value's own bits.

## What the tests check

- All three official examples, which answer 2, 0 and 2.
- One and two, which answer 0, and three and six, which answer 1.
- A value with a single bit at position twenty-nine and another at zero, which answers 29.
- Zero and a negative number, refused.
- The agreement with a written-out bit string on five hundred random numbers.

![Diagram: ask each position, remember the last](../diagrams/kb-solution-868.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Ask each position"]
 A --> B["Remember the last set bit"]
 B --> C["The longest distance wins"]
```

</details>
