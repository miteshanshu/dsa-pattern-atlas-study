[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 476. Number Complement

## What the problem asks

A number is given, and the question is the value with every bit of its own binary form flipped, with no leading zero counted.

The official contract is at https://leetcode.com/problems/number-complement/ and its examples answer `2` and `0`.

## Three hints, in order

- Find the number's own width by shifting it right until nothing is left.
- Take the complement inside a mask of that width, which is what keeps the answer small.
- Answer one for zero, which has no bits and therefore no width.

## The solution

```java
    public static int findComplement(int num) {
        if (num < 0) {
            throw new IllegalArgumentException("the number is zero or more");
        }
        int width = 0;
        int held = num;
        while (held != 0) {
            width++;
            held >>= 1;
        }
        if (width == 0) {
            return 1;
        }
        return Bits.not(num, width);
    }
```

The width is found from the number itself, and the complement is taken inside it. That is the row's lesson used once: a complement without a width would turn every bit of the machine's word, which is not what the problem means.

## What it costs

- One pass over the number's own width, at most thirty steps.
- No table and no extra memory.
- One mask, built from the width the walk found.

## What the tests check

- Both official examples, which answer 2 and 0.
- A single high bit, which answers 1, an all-ones number, which answers 0, and zero, which answers 1.
- A negative number, refused.
- The agreement with a bit by bit complement on five hundred random numbers.

![Diagram: find the width, flip inside it](../diagrams/bm-solution-476.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Find the width"]
 A --> B["Flip inside it"]
 B --> C["Answer the value"]
```

</details>
