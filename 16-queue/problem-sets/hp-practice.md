[Queue](../README.md) | [Repository root](../../README.md)

# Practice: The Largest Pile and the Ladder Budget

## How these were chosen

Both problems are free on LeetCode, neither had been used in either repository, and each needs one heap read at one end: one takes the largest value repeatedly and one keeps the smallest of a set of climbs that a budget has to cover.

## 2558. Take Gifts From the Richest Pile

Every second the largest pile is chosen and replaced by the floor of its square root. The question is what is left after `k` seconds.

- The official examples answer `29` for the piles `25`, `64`, `9`, `4`, `100` with four seconds, and `4` for four piles of one with four seconds.
- A max heap answers the largest pile at the root, so each second is one poll and one offer.
- The value that goes back in is smaller than the value that came out, so the heap is not disturbed for long: the new value sifts down a short way at most.

Read the solution: [2558. Take Gifts From the Richest Pile](../solutions/take-gifts-from-the-richest-pile-2558.md).

## 1642. Furthest Building You Can Reach

Each building is higher or lower than the last. A climb can be paid with bricks or with a ladder, and a drop costs nothing. The question is how far the walk gets.

- The official examples answer `4`, `7` and `3`.
- The climbs paid with ladders are kept in a min heap, so the smallest of them is always the one to hand back to the bricks when a cheaper climb arrives.
- The heap holds at most as many climbs as there are ladders, which is what keeps the choice of which climbs to fund correct.

Read the solution: [1642. Furthest Building You Can Reach](../solutions/furthest-building-you-can-reach-1642.md).

## How to work them

Write down what the heap holds before writing the loop: the largest piles, or the climbs already paid with ladders. Then run the official examples before the random cases. For 2558, say what the largest pile is at the start of each second. For 1642, say what the heap holds after each climb and how many bricks are left.


![Diagram: two problems, one heap each](../diagrams/hp-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2558 takes the largest pile"]
 A --> B["1642 keeps the ladder climbs"]
 B --> C["Both read one end only"]
```

</details>
