[Patterns](../README.md) | [Repository root](../README.md)

# Bitmasking

## Central idea and why it works

A subset of n items is a decision per item, and n bits hold those decisions, so one number names the subset. That number is also an index: a table of two to the n entries holds one value per subset, which is what makes subset dynamic programming possible. Every subset operation is then a bit operation on that one number: add with or, remove with and and a complement, test with and, toggle with xor, count with the machine's popcount.

The rules:

- Number the items from zero, so item i is bit i.
- Add with or, never with addition.
- Remove with and and the complement of the bit, never with subtraction.
- Keep the state inside the width of the type that holds it.

## Complexity and when to choose it

One number per state and constant time per operation, with a state space of two to the n. Choose it when the item count is small enough for the state space to fit in memory, and when a table must be indexed by the subset itself.

## Template implementation

The row's engine: the state space, one mask per subset.

```java
    /** Every state of a space of n items, which is every mask from zero to two to the n minus one. */
    public static List<Integer> states(int items) {
        require(items);
        List<Integer> masks = new ArrayList<>(1 << items);
        for (int mask = 0; mask < (1 << items); mask++) {
            masks.add(mask);
        }
        return masks;
    }
```

## Where it goes wrong

- Numbering items from one, which shifts every bit.
- Removing with subtraction, which borrows into other bits.
- Using a shift to test a bit of a value whose sign bit is set.
- Running past about twenty items, where two to the n stops fitting an `int`.

![Diagram: one number names the subset](diagrams/bitmasking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Subset of items] --> B[One bit per item]
  B --> C[Add with or]
  C --> D[Remove with and and complement]
  D --> E[Test with and]
  E --> F[One number names the subset]
```

</details>
