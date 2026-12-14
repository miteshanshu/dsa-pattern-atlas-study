[Linked List](../README.md) | [Repository root](../../README.md)

# One palindrome, call by call

## The lesson chain

The chain is one, two, three, four, three, two, one. Seven nodes, so the middle is the fourth node and the second half is four nodes long.

![Diagram: The ledger of the lesson chain](../diagrams/cp-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Slow and fast: 6 moves"]
 A --> B["Middle is the fourth node"]
 B --> C["Reverse the tail: 4 writes"]
 C --> D["Four comparisons to the end"]
 D --> E["Restore: 4 more writes"]
```

</details>

## Step one: find the middle

Both pointers start on the first node. Each round moves the slow pointer one node and the fast pointer two, and the round runs while the fast pointer and its next reference both exist.

Three rounds: slow reaches the second, third and fourth nodes while fast reaches the third, fifth and seventh. The fast pointer is on the last node with no next reference, so the walk stops and the slow pointer stands on the fourth node, which holds four. Six moves.

## Step two: reverse the second half

The reversal starts at that node and walks to the end, which is four nodes: four, three, two, one. Each node's next reference is pointed at the node before it, so the fourth node's reference becomes nothing and the old last node becomes the new head of the tail. Four writes, four moves.

The chain now reads one, two, three, then from the fourth node backwards: four, three, two, one, and the tail's own order from the middle outwards is one, two, three, four.

## Step three: compare the halves

One pointer walks from the head, the other from the reversed tail.

- One against one, equal.
- Two against two, equal.
- Three against three, equal.
- Four against four, equal, and this is the middle node compared with itself.

Four comparisons and eight moves. The walk stops when the tail pointer runs out, which happens after the middle pair.

## Step four: restore

Reversing the tail again puts the chain back as it arrived: four writes and four moves. The totals for the route are twenty-two moves, eight writes and four comparisons.

## The other rows the demo prints

- Even chain, one, two, three, three, two, one: true at eighteen moves, six writes and three comparisons, and three writes without the restore.
- Broken chain, one, two, three, four, two, one: false on the third comparison, where three meets four.
- Single node: true, four moves, two writes.
- Two equal nodes: true, two writes.
- Two different nodes: false on the first comparison.

## The two practice problems by hand

Problem 345 with IceCreAm. The vowels are I, e, e and A, in that order, and reversing them gives A, e, e, I, so the answer is AceCreIm. Two swaps, seven steps.

Problem 131 with aab. The first cut after a is a palindrome, then after the next a, then b, which gives a, a, b. The cut after aa is a palindrome, then b, which gives aa, b. The cut after aab is not a palindrome. Seven palindrome checks in all.

## What the numbers mean

The ledger is the row's evidence that the route answers by the definition and not by luck: every pair the definition names is compared once, the middle pair is compared with itself, and the restore puts the chain back. The moves are the price of building the second end out of the first.
