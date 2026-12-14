[Linked List](../README.md) | [Repository root](../../README.md)

# The ledger of one recursive reversal

## The list

The chain holds three, one, four, one, five. Its size is five and it is built once for each call below, because every call changes the chain. A call is one frame of the recursion and a write is a next reference assigned.

## The plain recursion

The calls go down the chain first: the three, the one, the four, the one, the five. The fifth call finds nothing after its node and answers that node, which is the new head. Then the frames come back one at a time, and each makes its two writes: the one at position four points the five at itself and clears its own next, the four points the one at itself and clears its own next, and so on up to the three.

Five calls, eight writes and a stack five frames deep. The two writes that are missing from a count of ten belong to the last node, which has nothing after it and therefore writes nothing.

## The accumulator form

The calls go down the chain and carry the reversed part with them: the three is put in front of nothing, the one in front of the three, the four in front of the one, the one in front of the four, and the five in front of that. The sixth call is handed nothing and answers the chain it was carrying.

Six calls, five writes and a stack six frames deep. The form writes once per node and pays one more frame than the plain form, which is the trade: one write saved per node for one frame more.

## The first two nodes

The first k form with a count of two reverses the three and the one and leaves the four, the one and the five where they were, and the last node it rewired points at the four. Two calls, two writes, a stack two frames deep.

A count of zero and a count of one both make one call and write nothing, and the chain comes back as it was. A count larger than the chain stops at the last node, so the whole chain turns round in five calls and eight writes.

## The single node and the empty chain

A single node makes one call, answers itself and writes nothing. The empty chain makes one call, answers nothing and writes nothing. Both are worth printing, because a recursion that always reaches nothing before it stops has to pay for that frame even when there is nothing to do.

## The three practice calls

The digit addition answers seven, zero, eight from two, four, three and five, six, four, and it grows to eight digits when seven nines are added to four nines, because the last carry becomes a node. The reordering answers one, five, two, four, three from one to five, and one, four, two, three from one to four. The flattening answers one to six from the tree one, two, five with three and four under the two and six under the five.

![Diagram: The ledger](../diagrams/rec-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Five nodes"]
 A --> B["reverse: 5 calls, 8 writes"]
 B --> C["accumulator: 6 calls, 5 writes"]
 C --> D["first 2: 2 calls, 2 writes"]
 D --> E["Depth is the length"]
```

</details>

## What the ledger says

The recursion pays a frame per node and a call for the empty chain, and the plain form pays two writes per node while the accumulator form pays one. The first k form pays only for the nodes it rewires, and a count larger than the chain is the whole chain. None of the forms is cheaper than the loop in time; the loop is the only one that costs no stack.
