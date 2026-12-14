[Linked List](../README.md) | [Repository root](../../README.md)

# Why the loop keeps three references

## The claim

A reversal is correct exactly when the part of the chain already reversed stays reachable from its new head and the part not yet reversed stays reachable from current. Three references are the smallest set that holds both facts at once.

## What each call assumes

- The whole-chain reversal assumes that previous is the head of the reversed part and that current is the first node of the part still to do.
- A segment reversal assumes the same inside the segment, plus two nodes outside it: the node before the segment and the node after it, which are the two joins.
- A group reversal assumes that the node before the group is known, so the reversed group can be joined to it, and that the node after the group is saved before the group is cut.
- The by-values form assumes nothing about references, which is exactly why it is a different technique and not a variant of this one.

## Why this is the invariant

Call the invariant this: before the loop body runs, every node before current has been reversed, previous is the last of them, every node from current onward is untouched, and the chain of untouched nodes is still whole. Two things can break it. Repointing current before saving next loses every node after current, and the chain silently becomes shorter. Joining a reversed segment at only one end leaves the tail of the segment pointing into the reversed part, and the chain becomes a loop or loses its end.

## The mistake this row is about

The mistake is a lost tail rather than a wrong answer. During this row's build, the group reversal joined the reversed group to the node before it and forgot to join the group's last node to the node after it, so a chain of ten nodes came back with eight. Nothing threw, the first two groups were right, and only the array comparison showed it. The same mistake in a search answers a wrong position, but here it changes the length of the chain, which is why every call in this row is checked against an array and every result is checked to end on nothing.

The second mistake is quieter. A group that is not reversed has its last node as the place to join from, not its first. Using the first node cut off the two nodes that followed it, and again only the comparison showed it.

![Diagram: The invariant](../diagrams/rev-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Everything before prev is reversed"]
 A --> B["prev is its last node"]
 B --> C["curr is the first unreversed"]
 C --> D["next is saved before the write"]
 D --> E["No node is lost"]
```

</details>

## What the invariant does not say

It does not say the chain is unchanged, because a reversal changes every link it touches. It says nothing about a chain that is shared, and a caller that holds a reference into the middle of a chain sees the reversed order after the call. It does not cover the by-values form, which keeps every link and moves every value, and it does not say anything about a chain that is circular.

## Where it is checked

The tests compare every call with an array reference on random chains, check that a reversal ends on nothing, check that a reversed chain reversed again is the chain it started as, and check the two practice calls that must leave their chain alone. The ledger page walks one chain by hand, and the comparison page puts the four forms side by side.
