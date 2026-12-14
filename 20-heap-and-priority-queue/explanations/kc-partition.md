[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# How a partition keeps the near side

## The k nearest sit in the first k places

A partition picks a pivot distance and moves every nearer point to its left. Once the pivot has been placed, the points to its left are exactly the ones nearer than it, so if the pivot lands inside the first k places, the first k places hold the k nearest points, in some order.

The reading therefore asks for the place numbered k minus one, which is the same question the kth smallest row asked. A partition that lands the pivot beyond that place keeps the left side; one that lands before it keeps the right side.

| After a round | What is known |
| --- | --- |
| the pivot's place is k minus one | the first k places are the k nearest |
| the pivot's place is beyond it | the answer is on the left |
| the pivot's place is before it | the answer is on the right |

## Why the answer needs sorting afterwards

The partition promises which points are in the answer, not the order inside it. The problem allows any order, so the row sorts the k places only to make the answer stable and easy to compare with the heap reading.

## What it changes

The partition rearranges the array of points it is given, which the caller has to accept. On the lesson points with a k of one it took four comparisons and three swaps to place the nearest point first.

![Diagram: keep the near side](../diagrams/kc-partition.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Pick a pivot distance] --> B[Move nearer points to its left]
  B --> C[The pivot sits where its distance belongs]
  C --> D[Compare that place with k minus one]
  D --> E[Keep only the side that holds the first k]
```

</details>

## Where to read next

- [Why a max heap of the k nearest](kc-heap.md)
- [Heap, partition or a full sort](../comparisons/kc-forms.md)
- [The ledger of this row](../worked-examples/kc-ledger.md)
