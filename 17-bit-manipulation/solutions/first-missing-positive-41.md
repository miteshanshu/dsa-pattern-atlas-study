[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 41. First Missing Positive

## What the problem asks

An unsorted array is given, and the question is the smallest positive value it does not hold, in linear time and constant extra space.

The official contract is at https://leetcode.com/problems/first-missing-positive/ and its examples answer `3`, `2` and `1`.

## Three hints, in order

- An array of length n can only answer between one and n plus one.
- Put every value that belongs in the range at its own index, swapping until it is there.
- Walk the indices and the first one holding another value gives the answer.

## The solution

```java
    public static int firstMissingPositive(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("missing values");
        }
        int length = nums.length;
        for (int i = 0; i < length; i++) {
            while (nums[i] > 0 && nums[i] <= length && nums[nums[i] - 1] != nums[i]) {
                int other = nums[i] - 1;
                int swap = nums[i];
                nums[i] = nums[other];
                nums[other] = swap;
            }
        }
        for (int i = 0; i < length; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return length + 1;
    }
```

This problem is the contrast to the lesson's route. Folding finds a missing value only when the range is known in advance and every value in it appears once; here values may be negative, repeated or larger than the length, so the array is rearranged instead, and each swap puts one value where it belongs.

## What it costs

- One pass of placements and one pass of checking, with each swap settling one value.
- No extra array, which the constant-space rule demands.
- Linear time, because a value is swapped at most once.

## What the tests check

- All three official examples, one element, a repeated value and an all-negative array.
- The agreement with a marking search on five hundred random arrays.
- A missing array, refused.

![Diagram: place, walk, answer the index plus one](../diagrams/ms-solution-41.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values] --> B[Place each value at its own index]
  B --> C[Walk the indices]
  C --> D[First index holding another value]
  D --> E[That index plus one]
```

</details>
