[Linked List](../README.md) | [Repository root](../../README.md)

# What the detector promises

## The contract

The detector takes a chain and answers one of two things: there is no cycle, because the hare ran out of chain; or there is a cycle, because the two references stood on the same node. It never changes the chain, never allocates a node and never reads a value.

![Diagram: The contract](../diagrams/cyc-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: a chain"]
 A --> B["Empty chain has no cycle"]
 B --> C["Both references start at head"]
 C --> D["Test fast and fast next"]
 D --> E["Return true on a meeting"]
 E --> F["Return false when fast ends"]
```

</details>

## Each call, exactly

- hasCycle answers a boolean. An empty chain answers false without a step. A single node with no next reference answers false after one test.
- meetPoint answers the node where the two references met, or nothing when there is no cycle. It is the same walk as hasCycle with the node kept instead of a flag.
- cycleStart answers the first node of the loop, or nothing when there is no cycle. It runs the walk, then walks one reference from the head and one from the meeting node until they agree.
- cycleLength answers the number of nodes in the loop, or zero when there is no cycle. It stands on the meeting node and walks round until it returns.

The three derived calls repeat the first phase rather than sharing it, which costs a second walk of the same chain and keeps each call usable on its own. The demo counts the steps of each call separately, and the counts in this page are those printed counts.

## What the chain must be

The chain must be built from nodes that are either real or nothing. The detector cannot tell a chain that ends from a chain whose last reference points at a node the program no longer owns, and it makes no attempt to check. It also assumes that a node's next reference is not changed by another thread while the walk runs, because the walk reads each reference it follows and a change mid-walk can turn a straight chain into a loop or the reverse.
