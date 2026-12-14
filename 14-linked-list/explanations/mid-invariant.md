[Linked List](../README.md) | [Repository root](../../README.md)

# Why slow is the middle

## The claim

Before every pair of steps, slow has taken k steps and fast has taken 2k, and both started at the head. So slow is k nodes from the head and fast is 2k nodes from the head, which is exactly twice as far. When fast can no longer take two steps, it is either on the last node or one past it, so 2k is the length or one less than it, and k is the middle.

![Diagram: The invariant](../diagrams/mid-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Slow has walked half"]
 A --> B["Fast has walked all"]
 B --> C["Fast is at or past slow"]
 C --> D["The gap never closes"]
 D --> E["So slow is the middle"]
```

</details>

## What each call assumes

- The chain is finite. A chain with a cycle never runs out, so fast never stops and the call never answers.
- The fast reference is tested before it is advanced, and its next reference is tested before that one is followed. Without both tests a chain of one node would read past its end.
- The two references start at the same node. Starting fast one node ahead changes which of the two middles the call answers, and that is the only difference between the two forms.

## Why the invariant is enough

The invariant is a statement about distance, not about values, so it holds whatever the chain holds. Each pair of steps adds one to k and two to the distance fast has covered, which keeps the relation exact. The loop ends when fast cannot move two steps, and at that point the distance is the length or one less than it. The relation then fixes slow's position without any counting.

## The mistake this row is about

The mistake is testing only the fast reference. A loop that reads the fast reference's next reference without testing it first throws on a chain of even length, because fast lands on nothing and then reads its next reference. The lesson's counters show the difference: a chain of four nodes makes three tests of the fast reference and stops, where the careless loop would make a fourth and throw.

## Where it is checked

The tests check the counters of every form on the lesson chain, the middle of every chain from zero to six nodes, the first middle beside the second, the parity flag, the split, the agreement with an array reference on four hundred random chains, and that the middle call leaves the chain unchanged.
