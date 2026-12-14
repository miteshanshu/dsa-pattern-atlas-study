[Linked List](../README.md) | [Repository root](../../README.md)

# 1670 Design Front Middle Back Queue

## What the problem asks

A queue that takes pushes and pops at the front, the middle and the back, with minus one from an empty queue. The official example pushes one at the front, two at the back, three at the middle and four at the middle, reads one, four, three, two, pops the front, the middle and the back for one, three and two, and then finds the queue empty. The official statement is at https://leetcode.com/problems/design-front-middle-back-queue/ and the class and method names are the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The middle is only cheap if the queue is kept as two halves whose sizes are within one of each other.

</details>

<details>
<summary>Hint two</summary>

Push into the half the position belongs to, then move at most one element across to restore the size rule.

</details>

<details>
<summary>Hint three</summary>

Both halves are deques, so the front of the queue is the front of the first half and the back is the back of the second.

</details>

## The solution

Two deques hold the front half and the back half, and every operation ends with a balance step that moves at most one element so that the front half is never longer than the back half and the back half is never more than one longer. That single rule puts the middle at one end of a half, so the middle operations are a poll or an offer and never a walk.

A push at the front goes to the front of the first half, a push at the back to the back of the second, and a push at the middle into the shorter half. A pop at the front comes from the first half when it has anything, a pop at the back from the second, and a pop at the middle from the first half's back when the halves are the same size, which is the lower of the two middles, or from the second half's front otherwise.

![Diagram: Two halves, one size rule](../diagrams/oe-solution-1670.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two deques, two halves"]
 A --> B["Keep the sizes apart"]
 B --> C["Push into its half"]
 C --> D["Balance after each call"]
```

</details>

## Complexity

Every operation is constant time: a deque offer or poll at either end, plus at most one move across the halves in the balance step. The space is one entry per element.

## Where it goes wrong

- Keeping one list and walking to the middle, which makes every middle operation linear.
- Forgetting to balance after a pop, which lets the halves drift and puts the middle in the wrong place.
- Taking the middle from the wrong half on an even count, which returns the upper middle where the lower is expected.
- Popping from the front half when it is empty instead of from the second half.
