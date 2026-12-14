[Linked List](../README.md) | [Repository root](../../README.md)

# The merge contract

## What the function promises

Given two chains that are each sorted in non-decreasing order, it returns one chain holding every node of both, sorted, with equal values keeping the left chain's node first. It does that by rewriting `next` references on the nodes it was given.

## What the caller must supply

- Two chains that end. The merge walks until one of them runs out, and a chain that loops never runs out.
- Two chains that are each sorted. The merge does not check, and cannot: checking costs a full pass and the answer would already be wrong by then.
- Two chains that do not share nodes. A node in both inputs would be placed twice or would make the answer loop, and neither is a merge.

![Diagram: The merge contract](../diagrams/mg-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Both chains sorted"]
 A --> B["Nodes are relinked, not copied"]
 B --> C["The caller's heads are rewritten"]
 C --> D["Equal values keep the left one first"]
 D --> E["The dummy is never returned"]
```

</details>

## What the caller loses

Both input heads. After the call the nodes belong to the answer, and their references are the answer's references. A caller that needs either chain again must copy it before the call. This is the sharpest part of the contract and the easiest to miss, because the two chains are passed by value as references and it looks as though the originals survive.

The merged answer's head is `dummy.next`, not `dummy`. The dummy is a local node that exists to make the loop uniform, and returning it would put a node with an invented value at the front of the answer. Returning `tail` instead of `dummy.next` is the other half of the same mistake: `tail` is the last node placed, not the first.

## What it does not promise

- No new nodes. A caller that needs the inputs untouched wants a copying merge, which is a different function with a different cost.
- No ordering beyond sortedness. Stability is promised for equal values across the two chains, and nothing is promised about nodes that compare equal inside one chain, since the merge never reorders within a chain.
- Nothing about the dummy's value. It is a placeholder and must not be read.

## How the contract is checked

The tests check the values at every position, the stable order of equal values, that the answer reuses the input nodes rather than copying them, that an empty side returns the other side unchanged, and that both empty sides return nothing. The reference implementation reads the two chains into arrays and merges the arrays, so it agrees with the merge on values without sharing its method.
