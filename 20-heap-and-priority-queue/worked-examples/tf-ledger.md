[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of the ninth row

## What this page records

Every number here comes from running the row's code. The lesson arrays are small on purpose, and the thousand-value run draws from two hundred values so that the counts are spread out.

## The lesson arrays

| Array | k | Answer | Heap | Buckets |
| --- | --- | --- | --- | --- |
| 1, 1, 1, 2, 2, 3 | 2 | 1, 2 | 2 / 5 | 5 |
| 4, 4, 6, 6, 8 | 2 | 4, 6 | 2 / 5 | 5 |
| 1, 1, 2, 2, 3 | 3 | 1, 2, 3 | 3 / 8 | 6 |
| 7, 7 | 1 | 7 | 0 / 2 | 2 |

The heap column is comparisons and moves, and the bucket column is moves only, because the bucket reading makes no comparison.

## The thousand values

With a k of ten the answer is the same in both readings: 107, 22, 65, 97, 195, 23, 49, 66, 94 and 110. The heap made 339 comparisons and 111 moves, and the buckets made 207 moves.

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 1481 | 5, 5, 4 with a budget of 1 | 1 value left |
| 1481 | 4, 3, 1, 1, 3, 3, 2 with a budget of 3 | 2 values left |
| 2190 | 1, 100, 200, 1, 100 with a key of 1 | 100 |
| 2190 | 2, 2, 2, 2, 3 with a key of 2 | 2 |

Both are checked on random input: the removals against the cheapest counts taken in order, and the follower against a map of the values that follow the key.

![Diagram: the ledger of the counts](../diagrams/tf-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Three counts: three, two and one] --> B[Both readings answer 1 and 2]
  B --> C[A tie puts the smaller value first]
  C --> D[The bucket reading makes no comparison]
  D --> E[A thousand values cost 339 comparisons in the heap]
```

</details>

## Where to read next

- [Why a bounded heap of the counts](../explanations/tf-heap.md)
- [Why a bucket array needs no comparison](../explanations/tf-buckets.md)
- [Practice route](../problem-sets/tf-practice.md)
