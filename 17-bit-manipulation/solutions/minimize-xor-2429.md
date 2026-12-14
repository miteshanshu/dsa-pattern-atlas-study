[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 2429. Minimize XOR

## What the problem asks

Two positive numbers are given, and the answer is the value that has as many set bits as the second and makes the XOR with the first as small as possible.

The official contract is at https://leetcode.com/problems/minimize-xor/ and its examples answer `3` and `3`.

## Three hints, in order

- The answer must have exactly as many set bits as the second number has.
- A set bit where the first number has one makes the XOR zero at that position, which is the best it can be.
- So take the first number's high bits first, then fill the lowest bits it lacks.

## The solution

```java
    public static int minimizeXor(int num1, int num2) {
        if (num1 < 0 || num2 < 0) {
            throw new IllegalArgumentException("negative input " + num1 + " " + num2);
        }
        int wanted = Integer.bitCount(num2);
        int result = 0;
        int left = wanted;
        for (int bit = 30; bit >= 0 && left > 0; bit--) {
            if ((num1 & (1 << bit)) != 0) {
                result |= 1 << bit;
                left--;
            }
        }
        for (int bit = 0; bit <= 30 && left > 0; bit++) {
            if ((num1 & (1 << bit)) == 0) {
                result |= 1 << bit;
                left--;
            }
        }
        return result;
    }
```

The first loop walks the bits from the top and keeps every bit the first number already has, while bits remain to spend. The second loop walks from the bottom and spends what is left on bits the first number lacks, which costs the least because the lowest bits are the cheapest.

## What it costs

- At most sixty-two steps, which is constant.
- Two numbers of memory.
- No search over candidates, which a brute force would need.

## What the tests check

- Both official examples, and the bit count of both answers.
- The agreement with a search over every candidate on five hundred random pairs.
- A negative input, refused.

![Diagram: keep the high bits, fill the low ones](../diagrams/pr-solution-2429.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[num1 and num2] --> B[Count the bits num2 needs]
  B --> C[Keep the high bits of num1]
  C --> D[Fill the low bits it lacks]
  D --> E[Return the value]
```

</details>
