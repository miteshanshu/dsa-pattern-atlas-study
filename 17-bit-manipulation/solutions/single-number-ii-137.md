[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 137. Single Number II

## What the problem asks

A list is given where every value appears exactly three times except one, and the question is that one, in linear time and constant space.

The official contract is at https://leetcode.com/problems/single-number-ii/ and its examples answer `3` and `99`.

## Three hints, in order

- Ask about each of the thirty-two positions with a mask.
- Count how many values have that bit, and keep the bit when the count is not divisible by three.
- Answer the value those bits build, and refuse a missing or empty list.

## The solution

```java
    public static int singleNumber(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("at least one number is required");
        }
        int answer = 0;
        for (int position = 0; position < 32; position++) {
            int mask = 1 << position;
            int count = 0;
            for (int value : nums) {
                if ((value & mask) != 0) {
                    count++;
                }
            }
            if (count % 3 != 0) {
                answer |= mask;
            }
        }
        return answer;
    }
```

Every triple contributes three to a position's count, so the remainder after three is exactly the single value's bit. Building the answer from those bits costs thirty-two passes and one number, which is the constant space the problem asks for.

## What it costs

- Thirty-two passes over the list, so linear time with a small constant.
- One number of memory, which is constant space.
- No map, no sorting and no second list.

## What the tests check

- Both official examples, which answer 3 and 99.
- A single value, a negative single, and a list whose triple is zero.
- A missing list and an empty list, refused.
- The agreement with a counted answer on five hundred random lists.

![Diagram: each position, the count, the remainder](../diagrams/cl-solution-137.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Ask each position"]
 A --> B["Count the ones"]
 B --> C["A count not divisible by three"]
```

</details>
