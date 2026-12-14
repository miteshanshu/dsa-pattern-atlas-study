[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 14. Subset State Representation

## The problem in one line

A subset of n items is a number of n bits, one bit per item, so the whole state space is every mask from zero to two to the n minus one and every subset operation is a bit operation.

## Why it works

Choosing a subset is deciding, for each item, whether it is in or out, and a bit says exactly that. The mask is therefore a complete description of the subset, and it is also an index: a table of size two to the n can hold one value per subset, which is what subset dynamic programming uses.

The four operations are the whole vocabulary. Adding an item or-s in its bit, removing it and-s with the complement of that bit, testing it and-s with the bit, and toggling it xors the bit. None of them touches another item's bit, so each is a constant-time change to the state.

## Two ways to hold a subset

- [A mask](../explanations/ss-add.md) is one number, and its operations are bit operations.
- An array of flags is one boolean per item, and its operations are indexed writes.

The [comparison](../comparisons/ss-forms.md) puts them side by side, and the [worked ledger](../worked-examples/ss-ledger.md) walks a four-item state space.

## The code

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

- Numbering the items from one instead of zero, which shifts every bit by one place.
- Removing an item with a plain subtraction, which borrows into other bits.
- Using `>>` instead of a mask test on a value whose sign bit is set.
- Running a state space past about twenty items, where two to the n stops fitting an `int`.

![Diagram: four items, sixteen states](../diagrams/14-subset-state-representation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Four items] --> B[Sixteen states]
  B --> C[One bit per item]
  C --> D[Add, remove, test, toggle]
  D --> E[State names the subset]
```

</details>
