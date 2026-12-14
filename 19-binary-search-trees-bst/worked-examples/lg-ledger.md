[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the eighth row

Every number below is printed by the row's demo, which walks three shapes and runs both practice problems on their official examples.

## The lesson tree

Seven values are built in the order fifty, thirty, seventy, twenty, forty, sixty and eighty, and the mirror walk returns eighty, seventy, sixty, fifty, forty, thirty and twenty.

| Question | Answer | Visits | Pushes |
| --- | --- | --- | --- |
| k = 1 | 80 | 1 | 3 |
| k = 3 | 60 | 3 | 4 |
| k = 7 | 20 | 7 | 7 |
| k = 4, recursive | 50 | 4 | not counted |
| The first three values | 80, 70, 60 | 3 | not counted |
| k = 3, sorted instead | 60 | 7 | not counted |

## The chain and the refusals

| Shape | Question | Answer | Visits | Pushes |
| --- | --- | --- | --- | --- |
| 1 to 7 in order | k = 1 | 7 | 1 | 7 |
| 1 to 7 in order | k = 7 | 1 | 7 | not counted |
| The lesson tree | k = 0 | refused | none | none |
| The lesson tree | k = 8 | refused | none | none |
| Empty | k = 1 | refused | 0 | none |

The chain is the worst shape for this walk: its largest value is seven nodes away, so the first visit costs seven pushes.

## The two problems

| Problem | Example | Answer |
| --- | --- | --- |
| 1038 | the nine-value tree | 30, 36, 21, 36, 35, 26, 15, 33, 8 |
| 1038 | two values | 1, 1 |
| 703 | the first stream | 4, 5, 5, 8, 8 |
| 703 | the second stream | 7, 7, 7, 8 |

On the lesson tree the transform gives the root two hundred and sixty, which is fifty plus the two hundred and ten above it, and the leftmost value three hundred and fifty, which is the total of the whole tree.

![Diagram: the ledger](../diagrams/lg-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The kth largest costs k visits] --> B[A right chain is the worst shape]
  B --> C[The root becomes its own value plus the larger ones]
  C --> D[The leftmost value becomes the total]
  D --> E[A heap keeps the kth largest of a stream]
```

</details>

## Where to read next

[The practice route](../problem-sets/lg-practice.md) uses the mirror walk on two real problems, and [the note](../notes/08-kth-largest-element.md) explains the rule behind the counts.
