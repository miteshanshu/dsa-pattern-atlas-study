[Linked List](../README.md) | [Repository root](../../README.md)

# Three routes and their costs

All three routes answer the same chain, and the row measures each of them on the seven node chain one through seven with a shift of three. The numbers are the demo's and the tests assert them.

![Diagram: Same order, different costs](../diagrams/rt-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three routes"]
 A --> B["Circle and cut"]
 B --> C["Copy and rebuild"]
 C --> D["Reverse three times"]
 D --> E["Same order, costs differ"]
```

</details>

## Circle and cut

The route counts the chain, reduces the shift by the count, joins the last node to the head, walks to the node before the new head and cuts there.

- Nine moves and two writes, one count pass.
- Two writes whatever the length and whatever the shift.
- No new nodes and no extra storage beyond four references.
- The only route that changes the chain in place, and the only one whose cost does not grow with the shift.

## Copy and rebuild

The route reads the values into an array, writes them into the rotated positions and builds a new chain from them.

- Fourteen moves and twenty one writes, seven of them into the array, seven into the rotated array and seven into new nodes.
- Seven new nodes, so the answer does not share a node with the input.
- Any position is reachable by index, so no walk is needed to find the cut.
- The route is the simplest to check by eye and the most expensive in writes.

## Reverse three times

The route turns the whole chain round, then turns the first shift nodes round and the rest round, which leaves the rotation.

- Twenty five moves and nineteen writes.
- Three reversals of the whole chain's worth of nodes, plus the joins between them.
- No new nodes, but the chain is rewritten twice over.
- The route reuses a technique the chapter already has, and it is the expensive one here.

## Which one to write

- Write the circular route when the chain may change and the writes matter, which is the usual case for a rotation.
- Write the array route when the answer must not share nodes with the input, or when the values are easier to reason about than the references.
- Write the three reversal route only when the chapter's reversal lesson is the tool at hand and the write count is not the question.

The row's honest finding is that the circular route wins on both counts here, and the thing it pays is a count pass that cannot be skipped. That is not always true: on a chain whose length is already known the circular route is two writes and no count, and on an array the copy route is a single pass.

## The same chain at other shifts

- A shift of one: eleven moves and two writes, because the walk to the new tail is the longest one.
- A shift of six: six moves for the count and one step of walk, so eight moves and two writes.
- A shift of seven: six moves and no writes, because the shift reduces to zero.
- A shift of nine: ten moves and two writes, which is the same as a shift of two.
- A shift of zero: no moves and no writes at all.
