[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Removing an item from a state

## The operation

Removing item i is `mask & ~(1 << i)`. The complement has a zero at that bit and ones everywhere else, so the and clears that bit and keeps the rest.

## The lesson

- State ten is `1010`, holding item one and item three.
- Remove item one, whose bit is two: the complement of two is all ones except that bit.
- Ten and-ed with it is eight, `1000`, which holds item three alone.

## Why it is safe to repeat

The and with a complement is idempotent too: removing an item that is not there leaves the state as it was. A set does not complain about removing something absent.

## Where it goes wrong

- Removing with a plain subtraction, which borrows into the bits below.
- Removing with an and of the bit instead of its complement, which keeps only that item.
- Using a complement that is not restricted to the state's width, when the state is meant to be narrow.

![Diagram: ten and the complement of two is eight](../diagrams/st-remove.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[State ten is one zero one zero] --> B[Remove item one]
  B --> C[And with the complement of two]
  C --> D[State eight is one zero zero zero]
```

</details>
