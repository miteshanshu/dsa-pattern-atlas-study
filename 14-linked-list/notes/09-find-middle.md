[Linked List](../README.md) | [Repository root](../../README.md)

# Find Middle

## The row and what it asks

This row is the ninth of the chapter and the third about moving along a chain. It is mapped to the technique Slow-Fast Pointers. The previous lesson turned the chain round with calls; this one never changes the chain at all. It answers a question about where the middle is, and it answers it by moving two references at different speeds.

## The two references

One reference, slow, takes one step at a time. The other, fast, takes two. Both start at the head. When fast can no longer take two steps, slow is standing on the middle, because slow has covered exactly half of what fast covered. Nothing is counted and nothing is stored, so the chain is read once and the answer costs one reference of extra space.

The chain three, one, four, one, five shows it in the counters: two slow steps, four fast steps, three tests of the fast reference and a widest gap of two. A walk that counts the length first costs five steps to count and two more to reach the middle; this one costs two.

![Diagram: Find middle](../diagrams/09-find-middle.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two references at the head"]
 A --> B["Slow takes one step"]
 B --> C["Fast takes two"]
 C --> D["Fast runs out first"]
 D --> E["Slow stands on the middle"]
```

</details>

## Which middle

A chain with an even number of nodes has two middles. The call this row uses answers the second of the two, so four nodes answer the third node and five nodes answer the third node as well. A second form answers the first of the two, which differs only in the test at the top of the loop: it stops one step earlier. Both forms are in the lesson and both are checked against an array on four hundred random chains.

The parity of the chain falls out of the same loop: fast ends on nothing when the length is even and on the last node when it is odd. A third call reports that flag without counting anything.

## Splitting at the middle

The middle is also the place where a chain is cut in two. The split call finds the middle, saves its next reference as the right half, and sets the middle's next reference to nothing. On three, one, four, one, five that gives three, one, four and one, five, and it changes exactly one link.

That is the step the first practice problem uses to build a balanced tree, and it is worth noticing that the cut is the only write this row makes to a chain.

## Where the numbers come from

The lesson chain is three, one, four, one, five. The demo prints the middle, the first middle, the length, the parity and the split for it, then prints the middle of every chain from zero to six nodes so the even and odd cases sit side by side. It ends with the agreement of the three calls with an array reference over three hundred random chains, three answers each.

## The guide this row uses

The mapped technique already had a guide before this row, so no new guide is created here: patterns/slow-fast-pointers.md is reused and this row is registered against it. That guide was written for the array form, where the two references are a read position and a write position, and it says so. This row uses the same idea with a different meaning for the two roles, one reference reading every node and the other covering twice the distance, and the lesson page says plainly which parts of the guide apply and which do not.

## What it does not promise

It does not promise that fast will never overshoot. The loop tests the fast reference and its next reference before every pair of steps, which is the whole reason a chain of one node makes no step at all. It does not promise a write-free split: the split writes one link. And it does not answer which of two middles a caller wants, which is why the lesson carries both forms rather than one.
