[Linked List](../README.md) | [Repository root](../../README.md)

# Practice for a gap between two pointers

## The picks

- 1052 Grumpy Bookstore Owner, Medium, free. A window of exactly the given length slides once, and the best gain over the calm total is the answer.
- 2134 Minimum Swaps to Group All 1's Together II, Medium, free. A window as long as the number of ones slides around a circle, and the best window decides the swaps.

Both are new to this repository and to the handbook, and both were read from their official statements before anything was written.

## Why these two and not the row itself

Problem 19 is the row, and it is already used in this repository. The other problems that remove a node by position on a chain are taken too: 61 Rotate List, 1721 Swapping Nodes in a Linked List and 2130 Maximum Twin Sum of a Linked List are all in this repository, and 2487 and 3217 are used here as well.

The free-and-unused list for the linked-list topic is short, and none of what is left holds two pointers a fixed distance apart. So the picks keep the mechanism and change the structure: a window whose two ends are held exactly k apart, slid once over an array.

That is the row's shape moved off a chain, and it is stated here rather than dressed up as a chain problem.

## What 1052 asks of the window

The minutes the owner is calm already count, so the technique can only buy the minutes that are grumpy. A window of exactly the given length is the only freedom, and the best gain is the largest sum of grumpy customers inside any such window.

The two pointers are the window's ends, exactly the given length apart, and they move one step at a time. The gain is updated by adding the minute that enters and removing the minute that leaves, which is the array version of moving both pointers by one.

The failure mode is the one the row warns about: an off-by-one in the gap, so the window is one minute short or one minute long, and the answer is wrong by exactly one minute's customers.

## What 2134 asks of the window

The ones must end up together, so they must occupy some window as long as the number of ones. The best such window already holds the most ones, and the answer is the count of ones minus that best.

The array is circular, so the window walks two copies of it. The gap is the number of ones, which is only known after one count, and the window then slides one step at a time around the circle.

The failure mode is the wrap: a window that starts near the end and runs past the last index, which is exactly the case the third official example turns on.

## How to check yourself

For 1052, a window as long as the day must buy every customer, and a day with nobody grumpy must answer the calm total. For 2134, an array of only zeros or only ones must answer zero, and a set of ones already touching across the end must answer zero too. Both are in the tests.

## What is not covered

Neither pick relinks a node, so neither practices the write that drops a node from a chain. That write is covered by the row's own tests, which assert the full answer for the head, the tail, a single node, duplicates and two hundred random chains.

![Diagram: The two practice windows](../diagrams/rn-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1052 fixed window of minutes"]
 A --> B["Slide both ends one step"]
 B --> C["2134 window as long as the ones"]
 C --> D["Slide around the circle"]
```

</details>

## Where to read the solutions

- [1052 Grumpy Bookstore Owner](../solutions/grumpy-bookstore-owner-1052.md)
- [2134 Minimum Swaps to Group All 1's Together II](../solutions/minimum-swaps-to-group-all-1s-together-ii-2134.md)
