[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 136. Single Number

## What the problem asks

An array is given where every value appears twice except one, and the question is that value, in linear time and constant extra space.

The official contract is at https://leetcode.com/problems/single-number/ and its examples answer `1`, `4` and `1`.

## Three hints, in order

- A value XOR-ed with itself is zero.
- Zero XOR-ed with a value is that value.
- Fold the whole array into one running number.

## The solution

```java
    public static int singleNumber(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (nums.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
        int running = 0;
        for (int value : nums) {
            running ^= value;
        }
        return running;
    }
```

The guard refuses a missing or empty array before the fold, because an empty array has no single value and returning zero would be a wrong answer rather than a refusal.

## What it costs

- One pass over the array.
- One number of memory.
- Constant extra space, which is exactly what the problem asks for.

## What the tests check

- All three official examples.
- A zero single, a negative single, and a single at the edge of the constraint range.
- The agreement with the counting route on five hundred random arrays, and the refusals.

![Diagram: fold and return](../diagrams/xr-solution-136.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Array] --> B[Running zero]
  B --> C[XOR each value]
  C --> D[Return running]
```

</details>
