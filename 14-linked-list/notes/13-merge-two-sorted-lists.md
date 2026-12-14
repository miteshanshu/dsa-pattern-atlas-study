[Linked List](../README.md) | [Repository root](../../README.md)

# Merge Two Sorted Lists

## The row and what it asks

This row is the thirteenth of the chapter and the seventh about moving along a chain. It is mapped to the technique Two Pointers + Dummy Node. Two chains arrive, each already sorted in non-decreasing order, and the answer is one chain holding every node of both, still sorted. Nothing is copied: the nodes that arrive are the nodes that leave, rewired.

The technique is small and it is the reason this row exists. The first node of the answer is whichever head is smaller, and every later node is attached to the last node placed. Those are two different kinds of step, and a dummy node removes the difference: the first node is attached exactly like the rest, so the loop has one shape and the special case disappears.

![Diagram: Merge two sorted lists](../diagrams/13-merge-two-sorted-lists.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two sorted chains"]
 A --> B["Compare the two heads"]
 B --> C["Attach the smaller to tail"]
 C --> D["Advance that chain only"]
 D --> E["One chain ends"]
 E --> F["Link the survivor"]
 F --> G["Return dummy.next"]
```

</details>

## The loop, and the one line after it

A dummy node is made with any value, since it is never read as part of the answer. `tail` starts at the dummy. While both chains still have a node, compare the two heads, attach the smaller to `tail.next`, advance only that chain, and move `tail` onto the node just attached. When one chain runs out, the other chain is already sorted and every one of its values is at least `tail`'s value, so the whole remainder is attached with one reference. The answer is `dummy.next`.

The line after the loop is where most wrong answers die. A loop that stops when one chain ends has placed only the nodes it took; the nodes it did not take are still sitting in their chain and are not reachable from the dummy unless something links them. One reference does it, and forgetting it truncates the answer at the shorter chain.

## Why the survivor link is safe

Attaching the remainder in one step looks like it skips comparisons, and it does. It is still correct because of two facts. The remainder is a chain that is already sorted, so its internal order needs no work. And its first node was compared and not chosen, which means its value is at least the value just placed, so it belongs after `tail` and so does everything behind it.

This is the same argument every merge makes, and it is the reason a merge costs at most one comparison per node taken, not one per pair of nodes.

## Equal values

The comparison is `<=`, not `<`. When the two heads are equal the left chain's node is taken first, so the merge is stable: equal values keep the order they had in their own chains. Switching to `<` still produces a sorted answer, which is why the fault is easy to ship, and the tests here pin the stable order with two nodes of the same value.

## What the counters say

On the lesson's chains, one, two, four and one, three, four, the merge takes five comparisons and writes six references: one per node taken in the loop, plus the one that attaches the last remaining node. Choosing the first node by hand instead of through a dummy writes five: the dummy's one extra write is exactly the write that attaches the answer to the dummy, which is the price of having no special case. The recursive form also writes five.

Two empty chains cost no write and return nothing. One empty chain costs one write, because the surviving chain still has to be attached to the dummy. Those numbers are printed by the demo and checked by the tests, not estimated.

## What the row does not promise

It does not promise that the inputs survive. The nodes are reused and their references are rewritten, so a caller that still holds either head now holds part of the answer, and a caller that needs both chains afterwards has to copy them first. It does not promise a new chain either: a merge that must not touch its inputs has to build nodes, and that is a different function.

It also says nothing about chains that are not sorted. A merge of two unsorted chains produces something sorted only by accident, and the row's reference does not defend against it.

## Where the numbers come from

Every count in this note is printed by the demo, which runs the checked implementation in the lesson's package. The suite adds twenty tests, ten on the merge and ten on the two practice problems, and the standalone natives pass 1,300 checked cases from a separate harness.

## The guide this row uses

The mapped label had no guide, so one is created: patterns/two-pointers-dummy-node.md. It is written for the dummy itself, since the two pointers here are ordinary and the dummy is what the row is teaching.
