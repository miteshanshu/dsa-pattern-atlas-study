[Linked List](../README.md) | [Repository root](../../README.md)

# Three forms and what each costs

## The lesson numbers

On a chain of one through nine with the third node from the end removed, the demo prints these numbers, and the tests assert them.

- Two pass: fifteen moves, one write, two passes.
- Gap: sixteen moves, one write, one pass.
- Values: nine moves, eight writes, two passes.

A move is one pointer step, a write is one reference assigned, and a pass is one traversal of the chain from end to end.

![Diagram: Three forms of the same removal](../diagrams/rn-compare.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two pass: length then walk"]
 A --> B["Gap: one pass, two pointers"]
 B --> C["Values: copy out and rebuild"]
 C --> D["Same answer, different costs"]
```

</details>

## Why the gap costs one move more

The two-pass route spends the length of the chain counting and then walks to the node before the drop. The gap route spends n plus one moves setting the gap and then moves two pointers to the end.

Both touch the chain about twice. The gap route pays one extra move because its lead walks one node past the end, and it saves the entire counting pass, which is the part that cannot be done on a stream.

So the honest statement is not that the gap is cheaper. It is that the gap trades one pointer move for one fewer pass, and that the trade matters exactly when a second pass is impossible or expensive.

## Why the value route looks cheap

Nine moves is one per value, because reading an array costs one step per element. Eight writes is one per survivor, because every survivor becomes a new node.

The route is the right one when the nodes cannot be relinked: an immutable chain, a chain shared with a caller, or a language whose list is a value. It is the wrong one when the nodes are yours to change, because it allocates the whole answer again.

## Choosing between them

- Use the gap when the chain can be read once and the nodes can be relinked. That is the interview case and the row's technique.
- Use the two-pass route when the length is already known or cheap, and when one fewer pointer move matters more than a second pass.
- Use the value route when the input must survive, or when there are no pointers to move.
- Never use the value-copy trick of overwriting a node with its successor, which cannot remove the last node.

## The costs grow the same way

All three are linear in the length. The gap and the two-pass routes are about two moves per node, the value route is one move and one write per node. Nothing here is logarithmic or quadratic, and the comparison is about constants and passes, not about a better complexity class.
