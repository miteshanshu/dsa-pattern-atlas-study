[Linked List](../README.md) | [Repository root](../../README.md)

# Four ways to merge k chains

## The forms

- Heap of one head per chain. Poll the smallest, attach it, push its successor. The taught route for Min Heap.
- Divide and conquer. Halve the set, merge each half, merge the two results with the two-chain merge. The taught route for Divide and Conquer.
- Sequential fold. Merge the chains one at a time into a growing answer. The shortest code and the one the row measures so that it can be compared.
- Sort every value. Read all values into one array, sort, build a new chain. This is the reference the other three are checked against, not a form the row teaches.

![Diagram: Four ways to merge k chains](../diagrams/mk-compare.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Heap route"]
 A --> B["Divide route"]
 B --> C["Sequential fold"]
 C --> D["Same values"]
 D --> E["Different comparisons"]
```

</details>

## What the demo measures

On one, four, seven and two, five, eight and three, six, nine, all three chain forms return one through nine.

- Heap route: nine polls, nine pushes, nine writes.
- Divide route: twelve comparisons, fourteen writes.
- Sequential fold: thirteen comparisons, sixteen writes.

## Reading the numbers

The heap route's counts are the shape of its cost, not its comparison count: the comparisons happen inside the heap and the row counts polls and pushes instead, because those are the operations the caller can reason about. Every value is polled once and pushed once, so the work is one logarithmic operation per value plus k for the seeding.

The divide route's twelve comparisons on nine nodes across three chains is N times log k in miniature: two rounds, and each node compared once per round in the worst case. The sequential fold's thirteen is larger on this tiny example and grows much faster with k, because the growing answer is walked again by every later merge.

## Which one to use

- k large and chains short: the heap. The divide route's log k rounds still touch every node per round, and the heap touches each value once.
- k small and chains long: either, and the divide route is often faster in practice because it makes no heap operations at all.
- Chains arriving over time: the heap, because it only ever holds one node per chain and does not need the whole set.
- A stability requirement among equal values: the divide route, which inherits the two-chain merge's rule that the left chain wins a tie.

## The form that is not a route

Reading every value into an array and sorting it is linear in N log N and allocates the array and a new chain. It is the reference because it is obviously correct, and it is not an answer to this question because it neither relinks nor streams.
