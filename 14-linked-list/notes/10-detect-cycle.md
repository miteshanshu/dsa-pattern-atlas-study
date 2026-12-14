[Linked List](../README.md) | [Repository root](../../README.md)

# Detect Cycle

## The row and what it asks

This row is the tenth of the chapter and the fourth about moving along a chain. It is mapped to the technique Floyd's Tortoise and Hare. The three rows before it walked a chain once, twice or from both ends, and none of them had to answer a question about a chain that never ends. This one does. Given a chain, it answers whether following the next references eventually returns to a node already visited.

The answer has to come without marking nodes and without storing them. A chain of a million nodes would make either of those cost a million extra units, and the question only asks for one bit. Two references moving at different speeds answer it with two references and nothing else.

## The two references

Both start at the head. The tortoise takes one step per round and the hare takes two. If the chain ends, the hare reaches the end first, because it covers twice the distance, and the walk stops. If the chain loops, the hare enters the loop first and then goes round it faster than the tortoise, so the distance between them shrinks by one node per round inside a loop of fixed size. It cannot shrink forever without reaching zero, so they meet on a node. A meeting is the proof of a loop, and reaching the end is the proof that there is none.

![Diagram: Detect cycle](../diagrams/10-detect-cycle.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two references at the head"]
 A --> B["Tortoise takes one step"]
 B --> C["Hare takes two"]
 C --> D["Hare reaches the loop"]
 D --> E["Both meet inside it"]
 E --> F["Meeting proves a cycle"]
```

</details>

## Reading the counters

The lesson chain is three, one, four, one, five, and the demo prints the same chain twice. Straight, it reports no cycle after two tortoise steps, four hare steps and five tests of the hare. With the last node pointing back at the second node, it reports a cycle after four tortoise steps and eight hare steps.

Those counts are worth reading carefully. The straight chain stops after five tests because the hare leaves the chain: the tests that matter are whether the hare is real and whether its next reference is real, and the walk stops the first time either answer is no. Nothing is counted beyond the end of the chain, which is exactly why a one node chain makes no step at all.

## Finding the start and the length

The same walk answers two more questions, and both are used by later rows. To find the start of the loop, keep the meeting node, put one reference back at the head and leave the other on the meeting node, then advance both one step at a time. They meet at the loop's first node. On the looped chain that is the one, reached after five tortoise steps and nine hare steps counted across both phases.

To measure the loop, stand on the meeting node and walk round until the same node comes back, counting nodes. On the same chain the answer is four, because the loop holds the second, third, fourth and fifth nodes. The demo prints the start and the length for a loop placed at each of the five possible positions, and the two answers move together: five and one at the head, four and two at the second node, three and three at the third, two and four at the fourth, one and five at the last.

## Where the numbers come from

Every number in this page is printed by the demo, which runs the checked implementation in the same package as the lesson. The last line of the demo is the agreement count: three hundred random chains, four answers each, compared with a reference that knows where the loop was placed, twelve hundred agreements and no disagreements. The suite adds twenty three tests, twelve on the detector and eleven on the three practice problems.

## The guide this row uses

The mapped label had no guide before this row, so one is created: patterns/floyd-tortoise-and-hare.md. It is written for the chain form, because that is where the technique is usually met, and it says where the same walk applies to a number sequence and to an array of indices.

## What it does not promise

It does not promise that the meeting node is the start of the loop; it is only some node inside it, and finding the start needs the second phase. It does not promise the loop's length without walking it. It does not detect a chain that ends by pointing at a node that was freed or replaced, which is a memory question rather than a shape question. And it does not tell you which node repeats when a chain has been given a value that appears twice, unless the chain's shape is the only thing you asked about.
