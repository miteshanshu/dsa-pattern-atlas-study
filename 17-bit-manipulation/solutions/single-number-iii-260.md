[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 260. Single Number III

## What the problem asks

A list is given where every value appears exactly twice except two, and the question is those two values, in any order.

The official contract is at https://leetcode.com/problems/single-number-iii/ and its first example answers `3` and `5`, with `[5, 3]` also accepted.

## Three hints, in order

- XOR every value, which cancels the pairs and leaves the two singles XOR-ed together.
- Isolate the lowest set bit of that result, which is a mask that separates the two singles.
- XOR the values again into two groups by that bit, and answer the two groups in order.

## The solution

```java
    public static int[] singleNumber(int[] nums) {
        if (nums == null || nums.length < 2) {
            throw new IllegalArgumentException("at least two numbers are required");
        }
        int both = 0;
        for (int value : nums) {
            both ^= value;
        }
        if (both == 0) {
            throw new IllegalArgumentException("the two single numbers must differ");
        }
        int lowest = both & -both;
        int first = 0;
        int second = 0;
        for (int value : nums) {
            if ((value & lowest) == 0) {
                first ^= value;
            } else {
                second ^= value;
            }
        }
        return first <= second ? new int[] {first, second} : new int[] {second, first};
    }
```

The lowest set bit is isolated by and-ing the XOR with its own negation, which is a mask and a complement in one step. That bit must be set in exactly one of the two singles, so the second pass splits them, and the order is fixed so the answer is stable.

## What it costs

- Two passes over the list, so linear time.
- Two numbers of memory and a mask, so constant space.
- No map and no sorting, which the problem's follow-up asks for.

## What the tests check

- The first official example, which answers 3 and 5, and the two small ones, which answer -1 and 0, and 0 and 1.
- A missing list, a list of one and a list whose singles are equal, refused.
- The agreement with a counted answer on five hundred random lists.

![Diagram: xor, isolate, partition](../diagrams/cl-solution-260.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Xor every value"]
 A --> B["Isolate the lowest bit"]
 B --> C["Partition and xor again"]
```

</details>
