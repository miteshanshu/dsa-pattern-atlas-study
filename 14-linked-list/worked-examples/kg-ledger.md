[Linked List](../README.md) | [Repository root](../../README.md)

# One k group pass, call by call

The chain is one through eight, k is three, and the route is the in place one. Every step below is what the demo prints and what the tests assert.

![Diagram: Group by group on eight nodes](../diagrams/kg-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Eight nodes, k three"]
 A --> B["Detect: nine moves"]
 B --> C["Rewire: six moves"]
 C --> D["Eight writes"]
 D --> E["Answer 3 2 1 6 5 4 7 8"]
```

</details>

## Before the first group

A dummy node is put in front of the chain, so the first group has a node before it like every other group. The chain is dummy, one, two, three, four, five, six, seven, eight.

- Count: three steps from the dummy land on the three, so the first group is one, two, three and it is full.
- Borrow: the node after the group is the four, and it becomes the first value of the behind reference.
- Rewire: one points at four, two points at one, three points at two, and the behind reference ends on the three.
- Join: the dummy is pointed at the three.

The chain is now dummy, three, two, one, four, five, six, seven, eight. Three writes inside the group and one join, and six moves so far counting the three from the count.

## The second group

- The node before the group is the one, which is the last node of the first group, and it is kept for the join.
- Count: three steps from the one land on the six, so the second group is four, five, six.
- Borrow: the node after the group is the seven.
- Rewire: four points at seven, five points at four, six points at five, and the behind reference ends on the six.
- Join: the one is pointed at the six.

The chain is now dummy, three, two, one, six, five, four, seven, eight.

## The third count, which fails

- The node before the group is the four, and the node after it is the seven.
- Count: one step lands on the seven, one more on the eight, and one more on nothing.
- The reference is nothing, so the group is short, and the route stops with nothing written.

The two node tail keeps its own order, which is the rule this row exists for. The failing count costs three moves, and it is the only work done on the tail.

## The tally

- Counts: three, three, three. Nine moves.
- Rewiring: three moves per group, six moves, and three writes per group, six writes.
- Joins: one write per group, two writes.
- Total: fifteen moves and eight writes, two groups reversed.

The answer is three, two, one, six, five, four, seven, eight.

## The other sizes on the same chain

- k of two: four groups, seventeen moves and twelve writes, answer two, one, four, three, six, five, eight, seven.
- k of eight: one group, seventeen moves and nine writes, answer eight, seven, six, five, four, three, two, one.
- k of one: the route returns the chain as it came, with no moves and no writes.

## A five node chain with k of three

Five nodes, one through five, k of three. The first count lands on the three, the group is rewired, and the join writes the dummy to the three. The next count steps from the one onto the four, onto the five, and onto nothing, so the last two nodes stay where they are.

The answer is three, two, one, four, five, for nine moves and four writes and one group. That is the case the tests use to check that a tail is left alone on a chain that is not a multiple of k.
