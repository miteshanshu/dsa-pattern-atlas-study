[Linked List](../README.md) | [Repository root](../../README.md)

# Find Cycle Starting Point

## The row and what it asks

This row is the eleventh of the chapter and the fifth about moving along a chain. It is mapped to the technique Floyd's Cycle Detection. The row before it answered whether a chain loops. This one answers where the loop begins, and it answers with a second walk rather than with a second structure.

The question is harder than it looks. The node where the two references meet is inside the loop but it is almost never the loop's first node. On the official example's chain, three, two, zero, minus four with the last node pointing at the second node, the walk meets on a node that is one step past the entry.

## The two phases

The first phase is the row before this one: a tortoise takes one step and a hare takes two until they stand on the same node. The second phase keeps that meeting node, puts one reference back at the head and leaves the other where it is, then advances both one step at a time. They meet at the loop's first node.

The reason is arithmetic rather than luck. If the tail holds t nodes and the loop holds m, then at the meeting the tortoise has walked t plus r steps and the hare has walked twice that, and the difference is a whole number of turns round the loop. Both references are therefore t steps short of the entry, counted in opposite directions from where they stand, so a walk of t steps from the head and a walk of t steps from the meeting node arrive at the entry together.

![Diagram: Find cycle starting point](../diagrams/11-find-cycle-starting-point.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Meet inside the loop"]
 A --> B["Put one reference at the head"]
 B --> C["Leave one on the meeting node"]
 C --> D["Advance both one step"]
 D --> E["They meet at the loop's entry"]
```

</details>

## Reading the counters

The demo prints the same chain at every loop position. Straight, it answers no after two tortoise steps, four hare steps and three tests. With the loop at the second node it answers yes after three tortoise steps and six hare steps, and the second phase then takes exactly one step, which is the tail's length. With the loop at the third node the second phase takes two steps, at the fourth three, and at the head none.

That last case is worth pausing on: when the loop starts at the head, the meeting node is already the entry, so the second phase makes no step at all and the answer comes back immediately. The tail's length and the second phase's step count are the same number in every case, which is the invariant written as a count.

## The loop's length and the tail's length

The loop's length is measured by standing on the meeting node and walking round until the same node returns: four at the head, three at the second node, two at the third, one at the last. The tail's length is the second phase's step count. Together they add up to the chain's length plus one, because the entry node is counted in both.

## Where the numbers come from

Every number here is printed by the demo, which runs the checked implementation in the lesson's package. Its last line compares four answers on three hundred random chains with a reference that knows where the loop was placed: twelve hundred agreements and none the other way. The suite adds twenty two tests, twelve on the detector and ten on the two practice problems.

## The guide this row uses

The mapped label had no guide of its own, so one is created: patterns/floyd-cycle-detection.md. It is written for the entry question, and it points at the guide of the row before this one for the first phase, which is where the two meet.

## What it does not promise

It does not promise the entry when the chain has no loop: there is nothing to find and the call answers nothing. It does not promise that the meeting node is anywhere near the entry, and the counters show the distance can be the whole tail. It does not promise anything about a chain that is changed while the walk runs, and it says nothing about values: two nodes holding the same number are still two nodes.
