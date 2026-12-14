[Linked List](../README.md) | [Repository root](../../README.md)

# One reorder, call by call

## The lesson chain

The chain is one, two, three, four, five. Five nodes, so the middle is the third node and the back half is two nodes long.

![Diagram: The ledger of the five node chain](../diagrams/ro-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Middle walk: 4 moves"]
 A --> B["Cut after the third node"]
 B --> C["Reverse two nodes: 2 writes"]
 C --> D["Merge two pairs: 4 writes"]
 D --> E["10 moves, 7 writes"]
```

</details>

## Step one: find the middle

Both pointers start on the first node. Each round moves the slow pointer one node and the fast pointer two, while the fast pointer and its next reference both exist.

Two rounds: slow reaches the second and third nodes while fast reaches the third and fifth. The fast pointer is on the last node with no next reference, so the walk stops and the slow pointer stands on the third node, which holds three. Four moves.

## Step two: cut and reverse

The cut writes nothing into the third node's next reference, so the front half ends there and the back half is the chain of two nodes, four and five. One write.

The reversal of those two nodes is one write each: four's next reference becomes nothing and five's next reference becomes four. The back half now reads five, then four. Two writes and two moves.

## Step three: merge

One pointer walks the front half, the other the reversed back half.

- Pair one: the front node holds one, the back node holds five. Save two and four, then one points at five and five points at two.
- Pair two: the front node holds two, the back node holds four. Save three and nothing, then two points at four and four points at three.

Four writes and four moves, and the back half has run out. The chain reads one, five, two, four, three, and the third node's next reference is still nothing, so the chain ends there.

The totals for the route are ten moves and seven writes.

## The other rows the demo prints

- The array route answers the same order in ten moves and five writes, with five new nodes.
- The stack route answers it in twelve moves and five writes, with two references held.
- The even chain, one, two, three, four, answers one, four, two, three in eight moves and seven writes by splitting, and in ten moves and five writes by stack.
- A single node and an empty chain cost nothing at all.
- Two nodes cost three moves and four writes.

## The two practice problems by hand

Problem 1470 with the array two, five, one, three, four, seven and n equal to three. The first half is two, five, one and the second is three, four, seven, so the answer takes two, then three, five, then four, one, then seven: two, three, five, four, one, seven.

Problem 557 with the sentence Let's take LeetCode contest. The words are turned round one at a time and keep their places: s'teL, ekat, edoCteeL, tsetnoc.

## What the numbers mean

The ledger is the row's evidence that the three steps compose: the middle walk finds the cut, the reversal turns the back half round, and the merge writes both sides into the new order. Every node is written once by the merge or once by the reversal, and none is allocated.
