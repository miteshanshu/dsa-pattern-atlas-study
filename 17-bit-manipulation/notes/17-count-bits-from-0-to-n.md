[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 17. Count Bits From 0 to N

## The problem in one line

Every value from zero to n can have its set bits counted in one pass, because a value's count is one bit more, or the same, as the count of a smaller value that is already known.

## Why it works

Take any value above zero. Halving it drops its lowest bit, and that bit is either zero or one, so the count of the value is the count of its half plus that bit. The half is always smaller, so it was filled earlier in the same pass. That is the whole idea: the table fills from zero upward, and each cell reads one cell that is already finished.

The other route removes the lowest set bit instead of halving. Clearing the lowest set bit of a value leaves a smaller value with exactly one fewer one, so its count plus one is this value's count. Both routes fill the same table, cell by cell, and neither ever recounts a value from scratch.

The point of the table is that counting each value on its own costs one step per bit of that value, while filling the table costs one step per value in total. On a limit of a million, that is a million steps instead of twenty million.

## Two routes to the same table

- [Halving the value](../explanations/cb-halving.md) and adding its lowest bit.
- [Clearing the lowest set bit](../explanations/cb-drop.md) and adding one.

The [comparison](../comparisons/cb-forms.md) puts them side by side, and the [worked ledger](../worked-examples/cb-ledger.md) fills the table from zero to five.

## The code

```java
    /** Halves each value: the count of i is the count of i >> 1 plus its lowest bit. */
    public static int[] byHalving(int n) {
        require(n);
        int[] counts = new int[n + 1];
        for (int value = 1; value <= n; value++) {
            counts[value] = counts[value >> 1] + (value & 1);
        }
        return counts;
    }
```

## Where it goes wrong

- Reading `counts[value >> 1]` before that cell is filled, which happens when the loop runs downward.
- Adding the shifted value instead of the dropped bit, which turns the table into a sum.
- Starting the table at one, which leaves zero without its count.
- Counting every value from scratch inside the loop, which is correct and throws away the point of the table.

![Diagram: each count from a smaller one](../diagrams/17-count-bits-from-0-to-n.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Zero to five] --> B[One cell per value]
  B --> C[Each cell from a smaller one]
  C --> D[Halve: shift and add the low bit]
  D --> E[Or clear the lowest bit and add one]
  E --> F[Every count in one pass]
```

</details>
