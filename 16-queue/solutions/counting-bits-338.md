[Queue](../README.md) | [Repository root](../../README.md)

# 338. Counting Bits

## What the problem asks

For every number from zero to `n`, how many ones are in its binary form.

The official contract is at https://leetcode.com/problems/counting-bits/ and its examples answer `0 1 1` for `n` of two and `0 1 1 2 1 2` for `n` of five.

## Three hints, in order

- A number's binary form is its half's form with one bit added, so the count for a number comes from the count for half of it.
- That last bit is one exactly when the number is odd.
- Half of a number is always smaller, so one pass upward fills the whole array.

## The solution

```java
    public int[] countBits(int n) {
        int[] counts = new int[n + 1];
        for (int value = 1; value <= n; value++) {
            counts[value] = counts[value >> 1] + (value & 1);
        }
        return counts;
    }
```

Zero is left at zero, which is the base case, and every later entry reads an entry that was filled earlier in the same pass.

## What it costs

- One pass over the numbers, so linear time.
- One array of `n + 1` entries, so linear space.
- No built-in bit count, which the contract asks for.

## What the tests check

- Both official examples and `n` of zero.
- Every count up to a thousand against the built-in bit count, which is allowed in a test even though the answer may not use it.


![Diagram: half plus the last bit](../diagrams/gb-solution-338.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Half the number"]
 A --> B["Add its last bit"]
 B --> C["One pass upward"]
```

</details>
