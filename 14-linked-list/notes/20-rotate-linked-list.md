[Linked List](../README.md) | [Repository root](../../README.md)

# Rotate Linked List

## The row and what it asks

This row is the twentieth of the chapter and the fourteenth about moving along a chain. The source maps it to one technique, Length Calculation + Circular Linking, and that is the whole route: count the chain, reduce the shift by that count, join the last node to the first so the chain becomes a ring, walk to the new last node, and cut there.

The question is a chain and a number k, and the answer is the chain moved k places to the right, with the nodes that fall off the end coming back at the front. No value is copied and no node is created.

A chain does not know how long it is, and the cut position is measured from the end, so the length has to be counted before anything can be cut. That is why the row's two halves are named together: the count is not a preliminary, it is the number the whole route is built on.

![Diagram: Seven nodes moved three places](../diagrams/20-rotate-linked-list.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seven nodes, shift three"]
 A --> B["Count the chain"]
 B --> C["Join tail to head"]
 C --> D["Walk to the new tail"]
 D --> E["Cut; answer 5 6 7 1 2 3 4"]
```

</details>

## Why the chain becomes a circle

Moving the last k nodes to the front is the same as cutting the chain k places before its end and swapping the two pieces. Cutting needs the node before the cut, and that node is counted from the end, which a chain cannot walk backwards to find.

The circle removes the counting from the end. Joining the last node to the first makes one closed ring, and walking forward from the head lands on the new last node after exactly the length minus the shift minus one steps. The ring also makes the wrap itself free: the nodes that fall off the end are already joined to the front, because the last node now points at the head.

So the route is two writes whatever the length and whatever the shift: one to close the ring, one to open it at the new tail.

## The length, and the shift it makes small

The count is a walk to the last node, and it answers the length. The shift is then reduced by that length, because moving a chain by its own length changes nothing. A shift of seven on a chain of seven is no work at all beyond the count, and a shift of nine on the same chain is a shift of two.

That reduction is why the row is one technique rather than two: the count is what turns an arbitrary k into a position the route can walk to.

## What the other routes cost

The row measures two other routes on the same chain, and both are worse here, which is worth saying plainly.

- The circular route: nine moves and two writes on the seven node chain with a shift of three.
- The array route: fourteen moves and twenty one writes, and seven new nodes.
- The three reversal route: twenty five moves and nineteen writes, and it turns the chain round twice on the way.

The array route pays for the copy and the rebuild, and the reversal route pays two reversals of the whole chain for a job that is really one cut. The circular route is cheaper in both moves and writes here, and its write count does not grow with the chain at all. What it spends instead is a count pass that cannot be skipped, because the cut position depends on the length.

The [comparison page](../comparisons/rt-forms.md) sets the three side by side and says when each is the right one to write.

## The edges

- A shift of zero: the chain is handed back with no moves and no writes, because there is nothing to move.
- A single node: the same, and the answer is that node.
- A shift that is a multiple of the length: the count runs, the shift reduces to zero, and nothing is written.
- A shift larger than the length: it is reduced, and the cost is the same as the reduced shift.
- A negative shift: refused, and the chain comes back untouched, because the question does not define a left rotation here.
- Two nodes and a shift of one: one move and two writes, which is the smallest rotation that does anything.

## Where it goes wrong

- Walking to the cut from the head without counting, which lands on the wrong node when the shift is larger than the length.
- Cutting before closing the ring, which loses the nodes that should come back at the front.
- Closing the ring and forgetting to cut it, which leaves a chain that never ends.
- Walking length minus shift steps instead of length minus shift minus one, which cuts one node too late.
- Reducing the shift by the length after the ring is closed instead of before, which makes the walk start from the wrong place.
- Building the answer with new nodes when the question only asks for a different order.
- Rotating left when the question says right, which produces the mirror order.

## What to read next

- [Why the length comes first](../explanations/rt-length.md) takes the count and the reduction on their own.
- [The circle and the cut](../explanations/rt-circle.md) follows the two writes that do the work.
- [Three routes and their costs](../comparisons/rt-forms.md) compares them on measured numbers.
- [One rotation, call by call](../worked-examples/rt-ledger.md) walks the seven node chain to the new order.
- [Practice](../problem-sets/rt-practice.md) holds two problems that use a length and a ring without a chain.
- The shared guide [Length calculation and circular linking](../../patterns/length-circular-linking.md) writes the technique once for any chain.
- The earlier lesson [Circular Linked List](03-circular-linked-list.md) is the ring itself, without the cut.
