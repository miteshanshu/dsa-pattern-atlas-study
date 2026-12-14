[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 2172. Maximum AND Sum of Array

## What the problem asks

An array and a number of slots are given, each slot holds at most two values, and the question is the largest sum of each value and-ed with its slot number.

The official contract is at https://leetcode.com/problems/maximum-and-sum-of-array/ and its examples answer `9` and `24`.

## Three hints, in order

- The state is which values are already placed, so a mask of the values is enough.
- Slots are filled in order, and each may take zero, one or two values, because a gap in the slots is allowed.
- Keep the best score per mask after each slot.

## The solution

```java
    public static int maximumANDSum(int[] nums, int numSlots) {
        if (nums == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (numSlots <= 0 || 2 * numSlots < nums.length) {
            throw new IllegalArgumentException("slots do not fit the values");
        }
        int n = nums.length;
        int full = (1 << n) - 1;
        int[] best = new int[full + 1];
        Arrays.fill(best, -1);
        best[0] = 0;
        for (int slot = 1; slot <= numSlots; slot++) {
            int[] next = Arrays.copyOf(best, best.length);
            for (int mask = 0; mask <= full; mask++) {
                if (best[mask] < 0) {
                    continue;
                }
                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) != 0) {
                        continue;
                    }
                    int one = mask | (1 << i);
                    int score = best[mask] + (nums[i] & slot);
                    if (score > next[one]) {
                        next[one] = score;
                    }
                    for (int j = i + 1; j < n; j++) {
                        if ((mask & (1 << j)) != 0) {
                            continue;
                        }
                        int two = one | (1 << j);
                        int pair = score + (nums[j] & slot);
                        if (pair > next[two]) {
                            next[two] = pair;
                        }
                    }
                }
            }
            best = next;
        }
        return best[full];
    }
```

The outer loop is over slots and the inner loop over masks, and each slot either stays empty, takes one unused value, or takes two. That shape is what makes an empty slot legal: a table that filled slots in a fixed order could not reach the second official example's answer.

## What it costs

- One pass per slot over every mask, and every pair of unused values inside it.
- Two tables the size of the mask space, one for the previous slot and one for the current.
- Quadratic in the array length inside each mask, which the small constraints allow.

## What the tests check

- Both official examples, one value in one slot, and two values in one slot.
- The refusals of a missing array, a zero slot count and more values than the slots can hold.
- The agreement with an independent placement search on five hundred random arrays.

![Diagram: mask of placed values, slots in order](../diagrams/ss-solution-2172.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values and slots] --> B[Mask of placed values]
  B --> C[Each slot takes two]
  C --> D[Add value and slot]
  D --> E[Keep the best per mask]
```

</details>
