[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 1879. Minimum XOR Sum of Two Arrays

## What the problem asks

Two arrays of the same length are given, and the second may be rearranged so that the sum of the pairwise xors is as small as possible.

The official contract is at https://leetcode.com/problems/minimum-xor-sum-of-two-arrays/ and its examples answer `2` and `8`.

## Three hints, in order

- A rearrangement is a pairing, so the answer is a cheapest assignment.
- The columns of that assignment are the second array's positions.
- Which columns are taken is a mask, and the number of taken columns says which row is next.

## The solution

```java
    public static int minimumXORSum(int[] first, int[] second) {
        if (first == null || second == null || first.length == 0 || first.length != second.length) {
            throw new IllegalArgumentException("lengths differ");
        }
        int size = first.length;
        int[][] cost = new int[size][size];
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                cost[row][column] = first[row] ^ second[column];
            }
        }
        return (int) MaskDpWalk.assign(cost).best();
    }
```

The cost of pairing one value with another is their xor, so the table's cells hold the cheapest sum of xors so far, and the cell for the full mask holds the answer. Building the cost grid costs one xor per pair, and the table costs one transition per unused column per mask.

## What it costs

- One xor per pair to build the costs, then a table of two to the length cells.
- One transition for every mask and every column it does not hold.
- Memory that doubles with each extra value, which is why the length is small.

## What the tests check

- Both official examples, a single value, and equal arrays that answer zero.
- Mismatched lengths and empty arrays, both refused.
- The agreement with trying every arrangement outright on two hundred random arrays.

![Diagram: costs, masks, the full mask](../diagrams/md-solution-1879.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Every pairing cost] --> B[Mask of columns taken]
  B --> C[Add the next column]
  C --> D[The full mask is the answer]
```

</details>
