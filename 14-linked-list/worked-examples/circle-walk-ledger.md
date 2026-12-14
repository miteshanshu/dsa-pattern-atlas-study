[Linked List](../README.md) | [Repository root](../../README.md)

# The ledger of one circle

## The circle

The circle is three, one, four: three nodes, the head at three, and the last node pointing back at three. There is no nothing anywhere in the chain.

## Building it

Each value is added after the last node. The first node becomes the head and points at itself, which is the single node case; the second and third are spliced in behind the last node, two writes each, and the circle stays closed.

## The readings

- Size starts at three, visits three, one and four, and stops when it arrives back at three. Three steps, no write, answer three.
- Sum visits the same three nodes but stops after the size has been reached. Three steps, answer eight.

## The insert of six after the last node

- The last node is four, and its next reference is the head, three.
- The new node takes that reference, so it points at three. One write.
- Four takes the new node. Two writes.
- The circle reads three, one, four, six, and no tail field had to be updated.

## The removal after the head

- The node in hand is the head, three, and its successor is one.
- Three is pointed past one, at four. One write.
- The successor was not the head, so the head stays where it is.
- The circle reads three, four, six.

## The rotation by two

- The size is three, so the shift is two.
- The walk moves size minus shift, which is one step, from the head to four.
- The head becomes four. One write.
- The circle reads four, six, three, and not a single link was touched.

## The single node and the empty circle

The circle seven answers a rotation by five with no step and no write, because five modulo one is zero. A removal after its only node empties the list in one write, because the node was its own successor.

The empty circle answers sum with zero in no steps, and a rotation returns immediately.

## The turn based removal

- The circle is one, two, three, four, five and the count is two.
- Counting from the node before the head, the second node is two, and it leaves. The order is two.
- Counting from one again, the second node is four. The order is two, four.
- Counting from five, the second node is one. The order is two, four, one.
- Counting from three, the second node is five. The order is two, four, one, five.
- The circle is three alone, and the survivor is three.

## What the ledger says

Every count on this page is a count of nodes visited or fields written, and the shape shows where the circle is cheap: an insert and a removal are one or two writes with no tail field, and a rotation is a single write to the head after a short walk. What it costs is that no walk can end on its own, so the size is part of the code and not only of the answer.

![Diagram: The ledger](../diagrams/circle-walk-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Build three, one, four"] --> B["Insert six after the last"] --> C["Remove after the head"] --> D["Rotate by two"] --> E["Every second node leaves"]
```

</details>
