[Linked List](../README.md) | [Repository root](../../README.md)

# Why a walk is the whole answer

## The claim

A search in a chain is correct exactly when the loop visits every node it must and stops only when it may. Every call in this lesson is that one argument with a different stopping rule, and the counters are the argument made visible.

## What each call assumes

- Find the first match assumes that stopping on the first equal value is the answer, which is why the loop leaves at that node and not at the next.
- Count and last match assume that no node can be skipped, because a later node can change both answers.
- Find from a start assumes that the nodes before the start are visited but not compared, which is why the counters differ there.
- Sorted search assumes the chain is in order, and the early stop is only sound because of it.
- The smallest and the largest assume the answer is a position, so the loop has to keep the position and not only the value.
- The sentinel assumes the chain can be extended for the length of one call and restored afterwards.

## Why this is the invariant

Call the invariant this: before the loop body runs on a node, every node before it has been read and none of them is the answer the call is looking for, or the loop would have stopped. Two things can break it. Stopping before the node that holds the answer cuts the answer off, and that is the mistake of the early stop in a chain that is not sorted. Skipping a node that could hold the answer breaks it just as quietly, and that is the mistake of moving the walk forward by two.

The invariant is also why the sorted search is safe: the chain being in order means that once a value is larger than the target, no later node can hold it, so the loop may stop without breaking the invariant. On an unsorted chain the same stop is wrong, and the counters of the two searches are identical, which is why the tests check the answers and not only the steps.

## The mistake this row is about

The mistake looks like a wrong answer rather than a broken structure. A search that stops too early answers with a position that is too small, or with no match where there is one, and nothing raises an error. On a small list the difference is one number, so the tests use random chains and compare every answer with an array reference rather than checking a few hand written cases.

## What the invariant does not say

It does not say the chain is unchanged, which is the sentinel's business, and it says nothing about a chain that is being changed while it is read. It does not cover a search by position, where the walk counts instead of comparing, and it does not promise that two equal values can be told apart.

![Diagram: The invariant](../diagrams/sel-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Every node before the current one was read"] --> B["None of them was the answer"] --> C["The loop may stop on the match"] --> D["Stopping early on an unsorted chain is wrong"] --> E["Skipping a node breaks it quietly"]
```

</details>

## Where it is checked

The tests compare every call with an array reference on five families of two hundred random calls, so a wrong stop shows up as a wrong position, and a walk that visits more nodes than the chain holds is asserted against directly. The ledger page walks the same loop on one chain by hand, and the comparison page puts the six shapes side by side.
