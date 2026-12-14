[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 698. Partition to K Equal Sum Subsets

## What the problem asks

A list of values and a number of groups are given, and the question is whether the values can be split into that many non-empty groups with equal sums.

The official contract is at https://leetcode.com/problems/partition-to-k-equal-sum-subsets/ and its examples answer `true` and `false`.

## Three hints, in order

- If the total does not divide by the number of groups, no split exists at all.
- Each value is either placed or not, so the placed values are a mask.
- The cell can hold how full the current group is, reset to zero when a group closes.

## The solution

```java
    public static boolean canPartition(int[] values, int groups) {
        require(values, groups);
        int total = 0;
        for (int value : values) {
            total += value;
        }
        if (total % groups != 0) {
            return false;
        }
        int target = total / groups;
        int size = values.length;
        int[] reachable = new int[1 << size];
        java.util.Arrays.fill(reachable, -1);
        reachable[0] = 0;
        for (int mask = 0; mask < reachable.length; mask++) {
            if (reachable[mask] < 0) {
                continue;
            }
            for (int item = 0; item < size; item++) {
                if ((mask & (1 << item)) != 0) {
                    continue;
                }
                int running = reachable[mask] + values[item];
                if (running > target) {
                    continue;
                }
                int next = mask | (1 << item);
                if (running == target) {
                    running = 0;
                }
                if (reachable[next] < running) {
                    reachable[next] = running;
                }
            }
        }
        return reachable[reachable.length - 1] == 0;
    }
```

A cell holds how full the open group is, and a value that would overflow it is refused, which keeps every group within the target. When a group reaches the target the running sum resets, so the sweep always knows where it stands inside the current group, and the answer is whether the full mask ends on a boundary.

## What it costs

- One table of two to the number of values, and one transition per unused value per mask.
- No sorting and no recursion, which keeps the order of the values irrelevant.
- Memory that doubles with each extra value, which the problem's small limit allows.

## What the tests check

- Both official examples, a single group, and one value per group.
- Five equal values into two groups, which cannot balance, and the same array into a single group, which can.
- The agreement with placing every value into every group on two hundred random arrays.
- A group count above the number of values, and an empty list, both refused.

![Diagram: a running sum, reset at a boundary](../diagrams/md-solution-698.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Each mask placed] --> B[A running group sum]
  B --> C[Reset when a group fills]
  C --> D[The full mask must close]
```

</details>
