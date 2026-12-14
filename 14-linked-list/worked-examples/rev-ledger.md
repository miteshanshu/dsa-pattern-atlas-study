[Linked List](../README.md) | [Repository root](../../README.md)

# The ledger of one reversal

## The list

The chain holds three, one, four, one, five. Its size is five and it is built once for each call below, because every call here changes the chain. Each number is a count of nodes visited and next references written during one call.

## The whole chain

The first pass visits the three, saves the one, points the three at nothing, and moves on. The second visits the one, saves the four, points the one at the three. The third visits the four, saves the one, points the four at the one. The fourth visits the one, saves the five, points the one at the four. The fifth visits the five, saves nothing, points the five at the one, and the loop ends because current is nothing.

Five visits and five writes, and the answer is five, one, four, one, three. Reversing that answer again costs the same five and five and returns the chain it started as.

## A segment from the second node

The walk first steps once to stand on the node before the segment, so the one at position two is the segment's first node and the three is the node to join in front. Four nodes are then reversed with the same loop, and the segment is joined at both ends: the three points at the five, and the one that was at position two points at nothing.

Five visits and six writes, and the answer is three, five, one, four, one. The two writes beyond the four nodes are the joins, which is why a segment costs two more than the nodes it holds.

## A segment of one node

Positions three to three are reversed. Two visits reach the node before it, one visit reverses the single node, and two writes join it back, so three visits and three writes, and the chain comes back as it was. A caller that reverses a range of one node pays three writes for no visible change, and the ledger prints the number rather than leaving it at zero.

## Groups of two

Each group is measured before it is reversed. The first group is two visits to measure and two to reverse, and the second is the same, and then one visit measures the leftover node and stops, because a group of one is shorter than two. Nine visits in all.

The writes are two for the first group plus one to join its last node to the rest, two for the second group plus one to join it in front, and one more to join its last node to the leftover. Seven writes, and the answer is one, three, one, four, five, with the five where it started.

## Groups of one

A group of one is measured in one visit, reversed in one visit and joined with two writes, so five nodes cost ten visits and fourteen writes and the chain does not change at all. This is the call that shows the measure is not free: the same answer as doing nothing costs twice the length in visits.

## The form that moves values

The by-values form copies the five values, swaps the two pairs, and writes four values back into the nodes it already has. Four value writes and no link writes. The array it answers is the same as the whole-chain reversal, and the nodes are not: the third node still holds the four, where the link forms would leave it holding the one.

![Diagram: The ledger](../diagrams/rev-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Five nodes, one walk"]
 A --> B["reverse: 5 steps, 5 writes"]
 B --> C["reverseFrom 2 5: 5 and 6"]
 C --> D["Groups of 2: 9 steps, 7 writes"]
 D --> E["By values: no link write"]
```

</details>

## What the ledger says

The cost of a reversal is the number of nodes it visits plus two joins for every segment it splices. The whole chain has no join, a segment has two, and a group has two for every group after the first. The measure is a second visit for every node, which is why groups of one cost double and change nothing. And the form that moves values is the only one that leaves the nodes in place, which is a different promise and not a cheaper one.
