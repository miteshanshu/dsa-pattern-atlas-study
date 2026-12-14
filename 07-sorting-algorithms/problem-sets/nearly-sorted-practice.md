# Practice three different heap candidate rules

[Sorting chapter](../README.md) | [Repository root](../../README.md)

![Diagram: nearly-sorted-practice](../diagrams/nearly-sorted-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Independent heap practice contracts"]
 space
 B["Easy 1046: Last Stone Weight<br/>Max-heap operation warm-up only"]
 space
 C["Medium GFG: Nearly Sorted<br/>Direct k + 1 candidate min heap"]
 space
 D["Hard 23: Merge k Sorted Lists<br/>One head per sorted run<br/>Not the displacement-window proof"]
```

</details>

## Easy: 1046 Last Stone Weight

[Official problem](https://leetcode.com/problems/last-stone-weight/) | [Original solution](../solutions/nearly-1046.md)

A limited heap-operation warm-up. Choose two largest live weights, smash and possibly reinsert a difference. This uses a max heap, not the min-heap displacement proof. The input is tiny, so a repeated-sort reference is easy to verify.

Hints: keep all live weights first. Sort them to establish the simulation. Then replace repeated sorting with a max heap, removing two before deciding whether a nonzero difference must return. Equal weights both disappear.

## Medium: Nearly Sorted

[Official GFG problem](https://www.geeksforgeeks.org/problems/nearly-sorted-1587115620/1) | [Original solution](../solutions/nearly-gfg.md)

This is the direct source-row problem. Every element is at most k positions from its sorted position. The current Java function is `void nearlySorted(int[] arr,int k)`, and it mutates arr. Do not submit an older ArrayList-returning signature from another version.

Hints: identify where the first answer could originate. Keep k+1 candidates, not only k. Emit the minimum and admit one unread value. Prove the write index remains behind the read index. Drain the same heap after input ends.

## Hard: 23 Merge k Sorted Lists

[Official problem](https://leetcode.com/problems/merge-k-sorted-lists/) | [Original solution](../solutions/nearly-23.md)

A different frontier application. Each sorted list contributes one current head; a later node cannot be smaller than that head. Advancing the winning list replaces just one candidate. This is not a displacement window and does not complete the next source row about merging arrays.

Hints: compare a direct scan across all current heads with a min heap. Insert only nonnull heads. After removing one node, retain its following pointer before linking it to the output. Decide whether nodes are copied or reused. The native solution reuses disjoint acyclic input nodes, mutating their links while leaving the heads array entries unchanged.

## What has actually been checked

Official difficulty, current statements and native Java signatures were checked. All three native classes compile separately. Independent random oracles, seven official examples and five native boundary inputs pass, including a million-element direct array and 10000 list nodes. There is no online acceptance or personal-solving claim. The [main note](../notes/12-sort-nearly-sorted-array.md) states the broader library's explicit contracts.
