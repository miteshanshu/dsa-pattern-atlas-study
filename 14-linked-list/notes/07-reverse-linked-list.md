[Linked List](../README.md) | [Repository root](../../README.md)

# Reverse Linked List

## The row and what it asks

This row is the seventh lesson of the chapter and the first that changes the shape of the chain rather than the values in it. The source row is Reverse Linked List with one technique, Three-Pointer Technique. The name is the method: three references move along the chain together, the node behind is pointed back at the node before it, and the reference that would otherwise be lost is saved first.

## The three references

The loop keeps three things. The reference called previous points at the node that has just been reversed, or at nothing before the first pass. The reference called current points at the first node that has not been touched. The reference called next holds what follows current, and it is read before anything is written.

The order is the whole technique. Save next, point current back at previous, move previous up to current, move current up to next. Written the other way round, the chain is cut at the first node and the rest of it is unreachable, and nothing raises an error, because a chain is only references and losing one is not an exception.

## One chain, four calls

The demo runs four calls on the chain three, one, four, one, five, and every number below is printed by it.

- Reverse the whole chain. Five nodes are visited and five next references are written, and the answer is five, one, four, one, three.
- Reverse positions two to five. One node is walked past, four are reversed, so five visits and six writes, because the segment has to be joined back at both ends. The answer is three, five, one, four, one.
- Reverse positions three to three. Three visits and three writes, and the chain comes back unchanged. A segment of one node still pays the two joins, which is the cost a caller does not see.
- Reverse in groups of two. Nine visits and seven writes, because each group is measured before it is reversed, and the leftover node stays where it is. The answer is one, three, one, four, five.

A single node costs one visit and one write, and the empty chain costs nothing at all.

![Diagram: The three references](../diagrams/07-reverse-linked-list.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["prev, curr and next"]
 A --> B["Save next first"]
 B --> C["Point curr back"]
 C --> D["Advance both"]
 D --> E["curr empty: prev is the head"]
```

</details>

## The two counters

A step is a node visited, whether it is reversed or only measured. A write is a next reference that is assigned. Both are printed for every call, and the pair is what tells the four calls apart: the whole chain costs one step and one write per node, a segment costs the walk to its start and two extra writes, and a group costs a measure and a reverse for every node.

There is a third counter for the form that writes no link at all. The by-values form copies the values into an array, reverses the array and writes the values back, so it reports four value writes on the five node chain and zero next writes. It answers the same array as the whole-chain reversal, and it is a different answer for anyone else holding a reference into the chain, because the nodes stay where they are and only their values move.

## What the row does not promise

It does not promise a cheaper answer than a walk. A chain has no way to reach its last node except through the ones before it, so a reversal reads every node it changes. It does not allocate a second chain, and the reversal of a chain in place is visible to every other reference that points into it. It does not sort, does not copy the nodes, and it says nothing about reversing by recursion, which is the next lesson and a different way to reach the same order.

## Where the numbers come from

The demo prints every number above and the official examples of the three practice problems. The tests check the same counters call by call, and an array reference agrees with the chain on five families of two hundred random rounds of the whole-chain reversal, a segment reversal, groups of one to four, the by-values form, the growing-group problem and the two other practice problems. The standalone natives pass 2,865 checked cases from a separate harness, and every call is also checked for the chain it leaves behind: a reversal ends on nothing, and the two practice calls that must leave their chain alone do leave it alone.
