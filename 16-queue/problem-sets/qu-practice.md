[Queue](../README.md) | [Repository root](../../README.md)

# Practice: A Queue With Three Ends and a Queue of Voters

## How these were chosen

Both problems are free on LeetCode, neither had been used in either repository, and both are answered by keeping ordinary queues and doing one careful thing with the ends. Neither needs a heap, a tree or a graph, so both belong to this row rather than to a later one.

1670 asks for a queue that can add and remove at the front, the middle and the back. 649 asks for a vote in which the earlier senator bans a later one, which is exactly a queue of positions.

## 1670. Design Front Middle Back Queue

The class has to support four pushes and three pops, and the middle is defined as the frontmost of the two middle positions when the size is even.

- The official example pushes `1` at the back, `2` at the back, then `3` and `4` at the middle, and pops front, middle, middle, back, front for the answers `1`, `3`, `4`, `2` and `-1`.
- The middle rule is the part that trips people: pushing `6` into `1, 2, 3, 4, 5` gives `1, 2, 6, 3, 4, 5`, and popping the middle of `1` to `6` returns `3`.
- A single list with an index cannot answer all three ends cheaply, so the row keeps two deques and one rule about which side holds the extra value.

Read the solution: [1670. Design Front Middle Back Queue](../solutions/design-front-middle-back-queue-1670.md).

## 649. Dota2 Senate

Every senator acts in position order, and the first action available is to ban one senator of the other party. A banned senator never acts again, so the question is which party runs out first.

- The official examples answer `Radiant` for `RD` and `Dire` for `RDD`.
- Each party keeps a queue of its own positions. Two positions are compared, the smaller one acts, and its senator goes to the back of its queue with its position increased by the length of the string, which stands for the next round.
- The losing senator is simply not put back, which is the ban.

Read the solution: [649. Dota2 Senate](../solutions/dota2-senate-649.md).

## How to work them

Write the queue calls first and check the official examples before adding anything else. For 1670, trace the size after every call and say which half holds the extra value. For 649, trace one round of `RDD` by hand and write down which position acts and which one is dropped.


![Diagram: two problems, two queues](../diagrams/qu-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1670 keeps a front and a back half"]
 A --> B["649 bans from the other queue"]
 B --> C["Both are plain queues"]
```

</details>
