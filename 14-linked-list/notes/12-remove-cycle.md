[Linked List](../README.md) | [Repository root](../../README.md)

# Remove Cycle

## The row and what it asks

This row is the twelfth of the chapter and the sixth about moving along a chain. It is mapped to the technique Cycle Detection + Pointer Updates. The two rows before it answered whether a chain loops and where the loop begins. This one acts on that answer: it breaks the loop and leaves a chain that ends.

The write is the point of the row. Detection is a read-only business, and every row so far has been able to say that it changed nothing. This one changes exactly one reference, and the lesson is about which reference, why only one is enough, and what the chain looks like afterwards.

![Diagram: Remove cycle](../diagrams/12-remove-cycle.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Loop found by the two rates"]
 A --> B["Find the loop's first node"]
 B --> C["Walk to the node that points at it"]
 C --> D["Set that one reference to nothing"]
 D --> E["The chain ends again"]
```

</details>

## Detection then one write

The first phase is the row before this one: a tortoise takes one step, a hare takes two, and a meeting proves the loop. The second phase finds the loop's first node by walking one reference from the head and one from the meeting node until they agree.

The write is not at that first node. It is at the node that points at it, which is the loop's last node. Finding it means walking round the loop from the entry until a node's next reference is the entry again, and setting that reference to nothing. One write, and the loop is gone.

Cutting at the entry instead would be wrong, and the demo shows why: on the sample chain the entry is the second node, so a cut at the entry would throw away every node before it. The node to cut is the one whose next reference closes the loop, not the one the loop starts with.

## Two routes to the same cut

The second route measures the loop first, then aligns two references. It counts the loop's length by walking round from the meeting node, moves one reference that many steps ahead of the head, and then advances both until they stand on the same node, which is the entry. The rest is the same walk round the loop to find the closing link.

Both routes cut the same reference and leave the same chain. The demo prints the work each one does on the sample: three walk steps for the entry route and seven for the length route, because the length route measures the loop before it can align anything.

## What the counters say

Every loop position on the sample chain costs one write and leaves three, two, zero, minus four in order, with no loop left. The entry is three at the head, two at the second node, zero at the third and minus four at the last. A straight chain costs no write at all and answers nothing, which is the case a caller has to handle rather than assume away.

## Where the numbers come from

Every number here is printed by the demo, which runs the checked implementation in the lesson's package. Its last line compares five answers on two hundred random chains with a reference that knows where the loop was placed: one thousand agreements. The suite adds twenty tests, ten on the remover and ten on the two practice problems.

## The guide this row uses

The mapped label had no guide, so one is created: patterns/cycle-detection-pointer-updates.md. It is written for the cut itself and points at the two rows before this one for the detection and the entry.

## What it does not promise

It does not promise that the chain is unchanged: it writes one reference, and a caller that needs the loop kept has to copy the chain first. It does not promise anything about a chain whose loop it cannot reach, which cannot happen in a chain walked from the head. And it does not promise to free nodes: every node stays in the chain, so nothing is collected and nothing is lost.
