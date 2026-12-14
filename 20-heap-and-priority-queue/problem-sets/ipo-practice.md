[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: the best of what is affordable, and the room that frees first

The project problem itself is premium, so this row practices the reading on two free problems where a sort fixes an order and a heap keeps the best of what that order has made available.

## 1383. Maximum Performance of a Team

Hard. A team of at most k engineers performs the sum of its speeds times the smallest efficiency in it. Sorting by efficiency from the largest down makes the engineer under consideration the least efficient one, and a min heap keeps the k largest speeds seen so far.

- Take the speeds 2, 10, 3, 1, 5, 8 with the efficiencies 5, 4, 3, 9, 7, 2 and a k of two, where the best performance is 60.
- Then the same engineers with a k of three and a k of four, where the answers are 68 and 72.
- Then say why the heap holds speeds and the efficiency comes from the sorted order.

## 2402. Meeting Rooms III

Hard. Every meeting takes the free room with the lowest number, and a meeting that finds no free room waits for the room that frees first. Sorting by start time fixes the order of arrival, a min heap of free room numbers gives the lowest one, and a heap keyed by the time a room frees releases rooms in the order they come free.

- Take two rooms with the meetings 0 to 10, 1 to 5, 2 to 7 and 3 to 4, where room 0 hosts the most.
- Then three rooms with the meetings 1 to 20, 2 to 10, 3 to 5, 4 to 9 and 6 to 8, where room 1 hosts the most.
- Then say why a meeting that waits keeps its own length rather than the length of the room's last meeting.

## The order to try them

1. Read [why the largest affordable profit is right](../explanations/ipo-frontier.md) and write the pointer and heap loop from memory.
2. Solve 1383, then say what the sorted order makes true about every team considered.
3. Read [the reading without a heap](../explanations/ipo-scan.md), then solve 2402.
4. Come back to [the row](../notes/20-ipo-project-selection.md) and say what all three problems have in common.

![Diagram: the practice route](../diagrams/ipo-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[1383 sorts by efficiency] --> B[2402 sorts by start time]
  B[2402 sorts by start time] --> C[Both keep a heap of what is open]
```

</details>

## Where to read next

- [Maximum Performance of a Team](../solutions/maximum-performance-of-a-team-1383.md)
- [Meeting Rooms III](../solutions/meeting-rooms-iii-2402.md)
- [The guide this row writes](../../patterns/sorting-max-heap.md)
