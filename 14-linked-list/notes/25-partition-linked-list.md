[Linked List](../README.md) | [Repository root](../../README.md)

# Partition Linked List

## The row and what it asks

This row is the twenty fifth of the chapter and the nineteenth about moving along a chain. The source maps it to one technique label, Two Dummy Lists, and that name is the whole route: instead of sorting the chain or rebuilding it, the walk builds two chains at once, one holding the nodes below a value and one holding the nodes at or above it, and joins them at the end.

The question is a chain, a value x, and an answer that is the same nodes with every node below x before every node at or above x, keeping the order each group already had. That last clause is what makes the row more than a sort: a sort would answer any order, and this asks for the one order that a stable partition gives. No node is created for the answer and no node is dropped, so the answer holds the same nodes in a different order of links.

The row's own problem, 86 Partition List, is already held in this chapter's solution set, so the practice slots go to two problems that walk a structure without partitioning a chain.

![Diagram: Two parts, joined at the end](../diagrams/25-partition-linked-list.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values below x first"]
 A --> B["Order kept inside each part"]
 B --> C["Two dummies, two tails"]
 C --> D["Join the parts at the end"]
 D --> E["One pass, eight writes"]
```

</details>

## Why two dummies rather than one chain

The obvious attempt partitions in place: walk the chain, and when a node belongs at the front, cut it out and splice it in after the last small node. That works and it needs the splice to remember where the boundary is, which is exactly what a second chain keeps for free.

Two dummy nodes make the boundary a tail reference instead of a search. One dummy is the head of the small part and one is the head of the big part, and each has a tail that the walk appends to. A node below x is attached to the small tail, any other node to the big tail, and neither part is ever walked again. The dummies exist so that the first node of each part is attached by the same code as every later node, which removes the empty part case entirely.

## The lesson chain

Six nodes, one, four, three, two, five and two, with x of three. Three of them are below three, the one, the two and the last two, and three are at or above it, the four, the three and the five. The answer is one, two, two, four, three, five.

The chain is chosen so that the value three appears in the middle and again as an equal: the three is not below three, so it goes to the second part, and the two at the end stays after the two that came before it. Both are the cases a route that sorts values instead of partitioning links gets wrong.

## Three routes and what they cost

A pass is one walk over the input chain, a link write is one assignment to a next reference, and a value write is one assignment to a node's value, which is the unit the ledger uses for the rest of the chapter.

- The two dummy route walks once, attaches each node to one of two tails and joins the parts. One pass, eight link writes, nothing remembered.
- The count then place route counts the small nodes, writes every node into an array at its place, and relinks the array in order. Three passes, six link writes, one reference remembered per node.
- The move the values route reads the values out, partitions the values, and writes them back into the nodes where they are. Two passes, no link write at all, six value writes, one value remembered per node.

The two dummy route is the answer the row teaches: the fewest passes and no memory, at the price of two extra writes, one for the join and one to end the big part. The other two routes are the ones to recognize: one pays memory and passes for a shorter relink, the other leaves the chain's shape untouched and moves the values instead.

## What the answer has to keep true

- Every node below x comes before every node at or above x, checked by walking the answer once.
- The order inside each part is the order the nodes had, checked against an order read from the original without touching a link.
- The node count does not change, and no node is copied, checked by reference rather than by value.
- A node equal to x belongs to the second part, not the first.
- An empty chain, a chain that is all small and a chain that is all big are all answered without a special case.

## The shape of the work

- An empty chain: two dummies, no attachment, and an empty answer.
- One node below x or at or above it: one attachment and the join.
- Every node below x: the big part is empty, and the join writes the small tail to nothing.
- Every node at or above x: the small part is empty, and the answer starts at the big dummy's next.
- Values equal to x scattered through the chain: each one goes to the second part in the order it was met.
- A chain already partitioned: the answer is the same order, and the route still makes every write.
