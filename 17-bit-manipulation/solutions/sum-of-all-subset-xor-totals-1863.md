[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 1863. Sum of All Subset XOR Totals

## What the problem asks

An array is given, and the question is the sum of the XOR totals of all its subsets.

The official contract is at https://leetcode.com/problems/sum-of-all-subset-xor-totals/ and its examples answer `6` and `28`.

## Three hints, in order

- Enumerate the subsets by mask and add each subset's XOR.
- Every bit that appears in any value appears in exactly half of the subsets.
- So the answer is the OR of all values, shifted left by one place per value after the first.

## The solution

```java
    public static int subsetXORSum(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (nums.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
        int or = 0;
        for (int value : nums) {
            or |= value;
        }
        return or << (nums.length - 1);
    }
```

The enumeration would be two to the n subsets; the identity gives the same sum in one pass, because a bit that appears anywhere contributes to half the subsets and each contribution is that bit's value.

## What it costs

- One pass over the array.
- One number of memory.
- Linear time, where the enumeration is exponential.

## What the tests check

- Both official examples, a single zero and a single value.
- The agreement with the mask walk on five hundred random arrays, which adds every subset's XOR directly.
- A missing array and an empty array, refused.

![Diagram: OR the values, shift, return](../diagrams/mk-solution-1863.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values] --> B[OR every value]
  B --> C[Shift left by one place per free value]
  C --> D[Return the sum]
```

</details>
