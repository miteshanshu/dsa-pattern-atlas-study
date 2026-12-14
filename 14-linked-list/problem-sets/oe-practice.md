[Linked List](../README.md) | [Repository root](../../README.md)

# Practice for the odd even row

## What the row already holds

The row's own problem, 328 Odd Even Linked List, is already in this chapter's solution set, so no practice slot is spent on it. The two picks below rearrange links, which is what the row trains, and neither reorders a chain, which this page says plainly.

## Pick one: 1670 Design Front Middle Back Queue, Medium

A queue with pushes and pops at the front, the middle and the back. The official example pushes one at the front, two at the back, three at the middle and four at the middle, reads the queue as one, four, three, two, and then pops the front, the middle and the back for one, three and two.

The lesson is that two halves kept in a fixed size relation answer all three positions in constant time: a push goes into one half and a rebalance moves at most one element. The official statement is at https://leetcode.com/problems/design-front-middle-back-queue/ and the class and method names FrontMiddleBackQueue, pushFront, pushMiddle, pushBack, popFront, popMiddle and popBack follow the official template. On an even count the lower of the two middle elements is the one the middle operations use.

## Pick two: 1110 Delete Nodes And Return Forest, Medium

A binary tree and a list of values, and the answer is the forest left after those nodes are removed, as the roots of the remaining trees. The official examples are the tree one to seven without three and five answering three trees, one, two and four, then six, then seven, and the tree one, two with three under the two and four answering one tree.

The lesson is that removing a node rearranges links: the parent's link to it is cleared, and its children become roots of their own trees. The official statement is at https://leetcode.com/problems/delete-nodes-and-return-forest/ and the method name delNodes follows the official template.

![Diagram: Two problems that rearrange links](../diagrams/oe-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1670 keeps two halves"]
 A --> B["1110 cuts a tree apart"]
 B --> C["Both rearrange links"]
 C --> D["Neither reorders a chain"]
```

</details>

## How the two fit the row

Both rearrange links rather than values. 1670 moves elements between two halves so that the middle stays reachable in constant time, and 1110 clears a parent's link and promotes the children it cut off. Neither reorders a chain, so neither practices the row's odd and even walk.

## What to do

1. Write 1670 with two deques and a rebalance, and check the official example by hand before running anything.
2. Write 1110 as a post-order walk that returns whether the node survives, and check the first official example.
3. Change 1670 to one list and count what each middle operation costs.
4. Change 1110 to collect every node and filter afterwards, and compare what that costs.
