[Stack](../README.md) | [Repository root](../../README.md)

# Practice: Two Problems That Rotate a Queue

## How these were chosen

Both problems are free on LeetCode, neither had been used in either repository, and both turn on the same idea this row teaches: a queue that has to be walked around to reach the value that matters.

The first asks for the structure itself. The second hides the structure inside a game with a deck of cards.

## 225. Implement Stack using Queues

The problem asks for a class with `push`, `pop`, `top` and `empty`, built from queues, and its follow-up asks whether one queue is enough.

- The two-queue form is the one the statement describes.
- The one-queue form answers the follow-up.
- Both are in the package, and the practice class is the one-queue form.

Read the solution: [225. Implement Stack using Queues](../solutions/implement-stack-using-queues-225.md).

## 950. Reveal Cards In Increasing Order

A deck is revealed by taking the top card, then moving the next top card to the bottom, until nothing is left. The problem asks for an ordering that reveals the cards in increasing order.

The trick is to run the reveal backwards over the sorted values: queue the empty positions, place each value in the position at the front, then move the next position to the back. That is the same rotation as this row's stack, used to fill slots instead of to remove values.

Read the solution: [950. Reveal Cards In Increasing Order](../solutions/reveal-cards-in-increasing-order-950.md).

## How to work them

- Write the queue operations down first, before writing any code, so the rotation count is visible.
- For 225, decide where the cost goes before writing `push` and `pop`, and say so in a comment.
- For 950, trace the reveal on four cards by hand, then check that the placement reproduces it.
- Run the examples in both problems and the two-card case for 950 before trusting either answer.

![Diagram: what each problem practises](../diagrams/qs-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["225 builds the stack"]
 A --> B["950 replays the reveal"]
 B --> C["Both rotate a queue"]
```

</details>
