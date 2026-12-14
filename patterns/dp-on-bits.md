[Patterns](../README.md) | [Repository root](../README.md)

# Dynamic Programming on Bits

## Central idea and why it works

A value's set bits are not independent of its neighbours: halving a value drops one bit, and clearing its lowest set bit removes exactly one one. Both of those moves land on a smaller value, so the count for a value can be read from a count that was already computed. Filling from zero upward turns that observation into a table built in one pass, where each cell costs one addition and no cell is ever recounted.

The rules:

- Fill from zero upward, because every read points at a smaller index.
- Halve with an unsigned shift and add the bit that fell off.
- Or clear the lowest set bit and add one, which removes exactly one one.
- Pay for the table once and answer every later question by lookup.

## Complexity and when to choose it

One step per value, so linear time and a table of the limit's size, against one pass per bit of each value for counting separately. Choose it when several counts are wanted, when a range of counts is wanted, or when a later step would otherwise recount the same values, and prefer counting a single value directly when that is all the question asks.

## Template implementation

The row's engine: the table, filled upward from a value's half.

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

- Reading a cell before it is filled, which happens when the loop runs downward.
- Adding the half instead of the half's count.
- Adding one for zero, whose lowest set bit does not exist.
- Building the table and then recounting values from scratch anyway.

![Diagram: one bit away from a solved value](diagrams/dp-on-bits.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A smaller value is already solved] --> B[One bit is added or removed]
  B --> C[So this count comes from that one]
  C --> D[Fill zero upward once]
  D --> E[Every value counted in one pass]
```

</details>
