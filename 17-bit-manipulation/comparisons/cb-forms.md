[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Two routes to every count

| Route | Steps | Reads per cell | When to use it |
| --- | --- | --- | --- |
| Halve the value | One per value | The half's count and the low bit | The stated problem |
| Clear the lowest set bit | One per value | One count, and a constant one | When clearing is in use |

## What separates them

The halving route reads a cell at half the index, which is easy to reason about and works for any limit. The clearing route reads a cell whose index is the value with its lowest one removed, which is at most the value minus one, so it also fills upward, and it adds a plain one because exactly one bit was removed.

## What they share

Both fill one cell per value, so both cost linear time and the same table of memory. Both answer the same table, which the tests check on every value to sixty-four and on three hundred random limits, and the oracle that counts each value from scratch agrees.

## Where it goes wrong

- Comparing the two by their step count, which is the same for both.
- Choosing either route and then recounting each value inside the loop.
- Assuming the table saves memory, when it is the memory the route spends to save time.

![Diagram: halve, or clear](../diagrams/cb-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count every value to five] --> B[Halve: shift and add]
  B --> C[Drop lowest: clear and add one]
  C --> D[Both fill the same table]
```

</details>
