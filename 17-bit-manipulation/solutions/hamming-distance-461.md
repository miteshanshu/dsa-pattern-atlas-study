[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 461. Hamming Distance

## What the problem asks

Two numbers are given, and the question is how many bit positions hold different bits in the two.

The official contract is at https://leetcode.com/problems/hamming-distance/ and its examples answer `2` and `1`.

## Three hints, in order

- XOR the two numbers, which leaves a one in exactly the positions that differ.
- Count the ones in that value by clearing the lowest one each time, which visits only the ones.
- Answer the count, and refuse a negative number on either side.

## The solution

```java
    public static int hammingDistance(int left, int right) {
        if (left < 0 || right < 0) {
            throw new IllegalArgumentException("both numbers are zero or more");
        }
        int differing = left ^ right;
        int count = 0;
        while (differing != 0) {
            differing &= differing - 1;
            count++;
        }
        return count;
    }
```

The XOR is the whole idea: after it, the problem is a count of ones. Clearing the lowest one at a time costs one step per difference rather than one per position, which is why the loop is written that way rather than as a walk over thirty bits.

## What it costs

- One XOR and one step per set bit of the result.
- No table and no extra memory.
- At most thirty steps, because the row never reads past the width it allows.

## What the tests check

- Both official examples, which answer 2 and 1.
- Equal numbers, which answer 0, a zero against a one, which answers 1, and the widest pair, which answers 30.
- A negative number on either side, refused.
- The agreement with a position by position count on five hundred random pairs.

![Diagram: xor, count, answer](../diagrams/bm-solution-461.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Xor the two numbers"]
 A --> B["Count what is left"]
 B --> C["That count is the distance"]
```

</details>
