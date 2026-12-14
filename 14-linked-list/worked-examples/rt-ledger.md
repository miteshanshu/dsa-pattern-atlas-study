[Linked List](../README.md) | [Repository root](../../README.md)

# One rotation, call by call

The chain is one through seven, the shift is three, and the route is the circular one. Every step below is what the demo prints and what the tests assert.

![Diagram: Seven nodes, shift three](../diagrams/rt-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seven nodes, k three"]
 A --> B["Count: six moves"]
 B --> C["Join and cut: two writes"]
 C --> D["Walk: three moves"]
 D --> E["Answer 5 6 7 1 2 3 4"]
```

</details>

## The count

The route starts on the head and walks until a node has no next reference.

- Steps: one to two, two to three, three to four, four to five, five to six, six to seven.
- That is six moves, and the node in hand is the seven, which is the last node.
- The length is seven, so the shift of three is already smaller than the length and needs no reduction.

## The ring

The last node is pointed at the head, which is one write. The chain is now a ring: one, two, three, four, five, six, seven, and the seven points back at the one.

Nothing has changed about the order yet. The ring is what makes the wrap free: the nodes that have to come back at the front are already joined to the front.

## The walk to the new tail

The cut is length minus shift minus one steps from the head, which is seven minus three minus one, so three steps.

- One step: the two.
- Two steps: the three.
- Three steps: the four.

The node in hand is the four, and the node after it is the five, which is the new head.

## The cut

The four is pointed at nothing, which is the second write. The answer is five, six, seven, one, two, three, four.

The ring is gone and the chain has seven nodes, which the tests check by counting the answer and comparing it with the count before the rotation.

## The tally

- Count: six moves.
- Ring: one write.
- Walk: three moves.
- Cut: one write.
- Total: nine moves and two writes, one count pass.

## The other shifts on the same chain

- Shift of one: eleven moves and two writes, answer seven, one, two, three, four, five, six.
- Shift of seven: six moves and no writes, because the shift reduces to zero after the count.
- Shift of nine: ten moves and two writes, answer six, seven, one, two, three, four, five.
- Shift of zero: no moves and no writes.
- Two nodes and a shift of one: one move and two writes, answer two, one.
- A single node: no moves and no writes, whatever the shift.
