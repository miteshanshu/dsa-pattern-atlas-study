[Linked List](../README.md) | [Repository root](../../README.md)

# Why the length comes first

## A chain cannot be cut from the end

The answer to a rotation is a cut: the chain is cut k places before its end and the two pieces swap. Cutting needs the node before the cut, and that node is measured from the end of the chain, which a chain cannot walk to. A chain walks forwards only, so a position counted from the end is not reachable without knowing the end.

The count is the answer to that. One walk to the last node answers the length, and the length turns a position from the end into a position from the head: the node before the cut is the one at length minus shift minus one steps from the head.

## The count is also a reduction

The same number does a second job. A chain moved by its own length is unchanged, so the shift is taken modulo the length before anything else happens.

- A shift of zero stays zero, and the route returns the chain without writing.
- A shift equal to the length reduces to zero, and the count is the only work done.
- A shift larger than the length reduces to the remainder, which is why nine places on a seven node chain costs exactly what two places costs.
- A shift smaller than the length is already the remainder.

Without the reduction the route would have to walk past the end and come back, which a chain cannot do.

![Diagram: Count, reduce, then walk](../diagrams/rt-length.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count the chain first"]
 A --> B["k modulo the length"]
 B --> C["Zero? nothing to do"]
 C --> D["Else walk n minus k"]
```

</details>

## What the count costs

The count is one move per node after the first, so a chain of seven costs six moves and ends with the last node in hand. The route keeps that last node rather than counting and starting again, which is why the count and the circle are written together: the walk that measures the chain ends on the node that has to be joined to the head.

On the seven node lesson chain with a shift of three, the whole route costs nine moves: six for the count, three for the walk to the new tail. A shift of one costs eleven, because the walk to the new tail is the longest one possible. A shift that reduces to zero costs six, which is the count alone.

## The count is not a second pass

Counting the chain and then walking to the cut is not two passes over the whole chain. The count walks the whole chain once, and the second walk stops at the new tail, which is length minus shift minus one nodes in. When the shift is large the second walk is short, and when the shift is small it is nearly the whole chain.

So the route is at most two passes and at least one, and the worst case is a shift of one. The array route does not have that worst case, because it can index any position, and the comparison page says so.

## When the length is already known

If a caller already holds the length, the count can be skipped, and the route becomes the two writes alone. Nothing in the row assumes that, because a chain does not carry its length: the count is what a bare chain costs, and it is the honest price of the technique.
