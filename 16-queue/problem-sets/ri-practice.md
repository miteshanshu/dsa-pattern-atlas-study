[Queue](../README.md) | [Repository root](../../README.md)

# Practice: The Ring as a Class and a Ring of Friends

## How these were chosen

Both problems are free on LeetCode, neither had been used in either repository, and both are answered by modular index arithmetic on a fixed ring: one asks for the circular queue itself as a class, and one replays a counting game around a circle of friends.

## 622. Design Circular Queue

The class has to keep `k` cells, offer at the back, poll at the front, and answer the front and the rear without removing anything, with `-1` for an empty queue.

- The official example takes `1`, `2` and `3` into three cells, refuses `4`, answers `3` as the rear, reports full, dequeues, then takes `4` and answers `4` as the rear.
- The rear is the cell before the tail, which is `(head + size - 1) % k`, and that single expression is where the modulo earns its place.
- A full queue refuses rather than growing, so the size and the capacity are again two different numbers.

Read the solution: [622. Design Circular Queue](../solutions/design-circular-queue-622.md).

## 1823. Find the Winner of the Circular Game

Friends stand in a circle and every `k`-th one leaves, with the count resuming at the next friend. The last friend left wins.

- The official examples answer `3` for five friends and a count of two, and `1` for six friends and a count of five.
- A queue replays it directly: rotate `k - 1` times, then remove the front, which is the friend who leaves.
- The same answer comes from the recurrence `winner = (winner + k) % i` folded from two friends up, which is the modulo again in its shortest form.

Read the solution: [1823. Find the Winner of the Circular Game](../solutions/find-the-winner-of-the-circular-game-1823.md).

## How to work them

Write the index expressions first and check them on paper: the next cell, the rear, and the rotation. Then run the official examples before the random cases. For 622, say what the head and the size are after every call. For 1823, trace one full circle for five friends and a count of two.


![Diagram: two problems, two rings](../diagrams/ri-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["622 is the ring as a class"]
 A --> B["1823 rotates a ring of friends"]
 B --> C["Both count with a modulo"]
```

</details>
