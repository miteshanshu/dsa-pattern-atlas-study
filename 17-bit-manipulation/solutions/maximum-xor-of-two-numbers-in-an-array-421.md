[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 421. Maximum XOR of Two Numbers in an Array

## What the problem asks

An array is given, and the question is the largest XOR of any two of its values, allowing a value to be paired with itself.

The official contract is at https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/ and its examples answer `28` and `127`.

## Three hints, in order

- A one at a high bit beats every combination of lower bits.
- So decide the answer bit by bit from the top.
- At each bit, keep it as one only when two prefixes exist that XOR to the prefix you would need.

## The solution

```java
    public static int findMaximumXOR(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (nums.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
        int best = 0;
        for (int bit = 30; bit >= 0; bit--) {
            best <<= 1;
            Set<Integer> prefixes = new HashSet<>();
            for (int value : nums) {
                prefixes.add(value >>> bit);
            }
            int wanted = best | 1;
            for (int prefix : prefixes) {
                if (prefixes.contains(prefix ^ wanted)) {
                    best = wanted;
                    break;
                }
            }
        }
        return best;
    }
```

The prefixes are the values shifted down to the current bit, and the wanted prefix is the answer so far with a one appended. Two prefixes that XOR to it are exactly the pair that would win the bit, so the set membership test is the whole decision.

## What it costs

- Thirty-one passes over the array.
- A set of prefixes per pass.
- Linear in the values times the width, which is far cheaper than every pair.

## What the tests check

- Both official examples, one value, two equal values and zero against three.
- The agreement with comparing every pair on five hundred random arrays.
- A missing array and an empty array, refused.

![Diagram: prefixes, wanted prefix, the bit kept](../diagrams/mx-solution-421.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values] --> B[Prefixes per bit]
  B --> C[Wanted prefix]
  C --> D[Both prefixes present: keep the one]
  D --> E[Otherwise keep the zero]
```

</details>
