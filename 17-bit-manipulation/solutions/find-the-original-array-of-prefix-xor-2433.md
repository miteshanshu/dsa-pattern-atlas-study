[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 2433. Find The Original Array of Prefix Xor

## What the problem asks

An array of prefix folds is given, and the question is the array that produced it.

The official contract is at https://leetcode.com/problems/find-the-original-array-of-prefix-xor/ and its examples answer `[5,7,2,3,2]` and `[13]`.

## Three hints, in order

- The first prefix is the first value of the array.
- Two neighbouring prefixes differ by exactly one value, because the shared part cancels.
- So each later value is the previous prefix XOR-ed with the current one.

## The solution

```java
    public static int[] findArray(int[] pref) {
        if (pref == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (pref.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
        int[] arr = new int[pref.length];
        arr[0] = pref[0];
        for (int i = 1; i < pref.length; i++) {
            arr[i] = pref[i - 1] ^ pref[i];
        }
        return arr;
    }
```

The first value has nothing before it, so it is the first prefix. Every other value is recovered by cancelling the prefix it shares with its neighbour, which is the same identity the missing-number route uses, read backwards.

## What it costs

- One pass over the prefix array.
- One array for the answer, which is the required output.
- Linear time, and no second pass.

## What the tests check

- Both official examples, a single zero and a two-value case.
- The round trip on five hundred random arrays: build the prefixes, rebuild the array, compare.
- A missing array and an empty array, refused.

![Diagram: first value, then two prefixes at a time](../diagrams/ms-solution-2433.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Prefix array] --> B[First value is the answer's first]
  B --> C[Each next is two prefixes XOR-ed]
  C --> D[Return the array]
```

</details>
