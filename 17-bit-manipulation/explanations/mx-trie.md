[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# The binary trie

## What the trie holds

One node per bit level, and two children per node, one for a zero and one for a one. Inserting a value walks its bits from the top and creates the branch it needs. The path to any value is the value's bits in order.

## Asking for a partner

Walk the query value's bits from the top and, at each bit, prefer the child that differs from the bit. That child exists exactly when some stored value has the opposite bit there, which is the bit that makes the XOR one at this level. Take it when it is there, and take the same bit when it is not.

## What it costs

Thirty-one levels per value to insert and thirty-one to query, so the work is linear in the values times the width, with one node per new prefix. The tree is the price of being able to add values and answer queries in any interleaving, which is what the harder problem of the pair needs.

## Where it goes wrong

- Inserting from the low bit, which makes the query prefer low bits.
- Querying a value that was never inserted.
- Reading the answer from the node instead of accumulating the bit that was won.

![Diagram: insert, then ask for the opposite](../diagrams/mx-trie.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Insert each value bit by bit] --> B[One branch per bit value]
  B --> C[Ask each value for its best partner]
  C --> D[Take the opposite bit when it exists]
  D --> E[The XOR found]
```

</details>
