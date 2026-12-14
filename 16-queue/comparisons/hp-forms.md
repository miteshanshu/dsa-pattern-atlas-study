[Queue](../README.md) | [Repository root](../../README.md)

# A Heap, a Sorted Block and a Library Queue

## Three ways to answer the smallest value

All three answer the smallest value first. They differ in what they cost to keep, and in how much of the order they actually know.

## The heap

- One block, a size, and the rule that a parent beats its children.
- An offer and a poll each cost the height of the tree, which is the logarithm of the size.
- The block is not sorted, and only the root is in its final place.
- The block grows by doubling and copies its values in place, so the tree's shape survives the growth.

## The sorted block

- Every value is in its final place, so the smallest is at index zero and the second smallest at index one.
- An offer into a sorted block costs a shift of everything larger, which is linear.
- A poll is one read and a shift of everything after it, which is also linear.
- Reading the `k` smallest values is a prefix, which is the one thing the sorted block does better.

## The library priority queue

- The container grows and orders itself, and both calls are logarithmic.
- There is no block to size, no growth to write and no sift to get wrong.
- The mechanism is the library's, so the code says less about what the order costs.
- It is the reference the two heaps are checked against, which is the best use of it in a lesson.

## The lesson, all three

The lesson takes `5`, `3`, `8`, `1`, `9`, `2` and asks for the values in order.

- A min heap offers six values with four sifts up and drains them with four sifts down, for fifteen comparisons in all.
- A sorted block would move values on almost every offer: inserting `3` shifts one value, `1` shifts three, and the total is more moves than the heap's sifts.
- A library priority queue answers the same order without any of the counts.

## Choosing between them

Choose the heap when the smallest or the largest value has to be available at every step and the rest of the order does not matter. Choose the sorted block when every prefix of the order is needed, which is what sorting is for. Choose the library queue when the order is the point and the mechanism is not.

## One line about the queue

A heap is a queue with a rule instead of an arrival order. The first value out is the extreme one, and the values behind it are only as ordered as they need to be for that to stay true.


![Diagram: three containers, one answer first](../diagrams/hp-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A heap orders only the root"]
 A --> B["A sorted block orders every cell"]
 B --> C["Both answer the smallest first"]
```

</details>
