[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 2859. Sum of Values at Indices With K Set Bits

## What the problem asks

A list of numbers and a count are given, and the question is the sum of the values whose index has exactly that many set bits.

The official contract is at https://leetcode.com/problems/sum-of-values-at-indices-with-k-set-bits/ and its examples answer `13` and `1`.

## Three hints, in order

- Walk the indices from zero to the end of the list.
- Count each index's set bits by asking about each position with a mask of one bit.
- Add the value when the count matches, and refuse a negative count or a missing value.

## The solution

```java
    public static int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        if (nums == null) {
            throw new IllegalArgumentException("a list of values is required");
        }
        if (k < 0) {
            throw new IllegalArgumentException("k is zero or more");
        }
        int sum = 0;
        for (int index = 0; index < nums.size(); index++) {
            if (countBits(index) == k) {
                Integer value = nums.get(index);
                if (value == null) {
                    throw new IllegalArgumentException("a value must not be null");
                }
                sum += value;
            }
        }
        return sum;
    }
```

The count is a mask per position and an and, which is the read this chapter's earlier row taught, and it is used here to decide whether an index belongs. The walk over the list is the only loop, and the sum is built as it goes, so nothing is stored.

## What it costs

- One pass over the list, and thirty-one questions per index, which is constant per index.
- One running sum, and no second list.
- The count is a helper, so the same question is asked in one place.

## What the tests check

- Both official examples, which answer 13 and 1.
- An empty list, a count of zero, and a count past every index.
- A missing list, a negative count and a missing value, refused.
- The agreement with a written-out count of each index's ones on five hundred random lists.

![Diagram: a mask for each position, the values that match](../diagrams/st-solution-2859.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A mask for each position"]
 A --> B["Count the ones of an index"]
 B --> C["Add the values that match"]
```

</details>
