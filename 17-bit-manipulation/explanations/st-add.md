[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Adding an item to a state

## The operation

Adding item i to a state is `mask | (1 << i)`. The or sets that bit and leaves every other bit as it was, which is why adding an item that is already there changes nothing.

## The lesson

- State two is `0010`, which holds item one.
- Add item three, whose bit is eight: two or eight is ten, `1010`.
- Ten holds item one and item three.

## Why it is safe to repeat

The or is idempotent: doing it twice gives the same state. That is what makes it the right operation for a set, where adding an element that is already present is not an error and does not change the set.

## Where it goes wrong

- Adding with a plain addition, which carries into the next bit when the bit is already set.
- Adding with an or of the item number instead of its bit.
- Assuming the state must grow by one bit each time, when adding an existing item changes nothing.

![Diagram: two or eight is ten](../diagrams/st-add.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[State two is zero zero one zero] --> B[Add item three]
  B --> C[Or with eight]
  C --> D[State ten is one zero one zero]
```

</details>
