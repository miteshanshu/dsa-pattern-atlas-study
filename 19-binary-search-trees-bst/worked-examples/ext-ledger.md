[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the fifth row

Every number below is printed by the row's demo, which reads the two edges of three shapes.

## The lesson tree

Seven values are built in the order fifty, thirty, seventy, twenty, forty, sixty and eighty.

| Question | Answer | Steps |
| --- | --- | --- |
| Smallest | 20 | 2 |
| Largest | 80 | 2 |
| Left edge | 50, 30, 20 | 2 |
| Right edge | 50, 70, 80 | 2 |
| Both ends | 20 and 80 | 4 together |
| Recursive smallest | 20 | 2 |
| Recursive largest | 80 | 2 |

## The chain and the root

| Tree | Question | Answer | Steps |
| --- | --- | --- | --- |
| 1 to 7 in order | Smallest | 1 | 0 |
| 1 to 7 in order | Largest | 7 | 6 |
| 1, 2, 3 | Smallest | 1 | 0 |
| Empty | Smallest | refused | none |

The chain's smallest value is its root, so it costs nothing, and its largest value is six edges away.

![Diagram: the ledger](../diagrams/ext-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The lesson ends in two steps each] --> B[A chain has a free end]
  B --> C[A root that is an end costs nothing]
  C --> D[An empty tree has no end]
```

</details>

## Where to read next

[The practice route](../problem-sets/ext-practice.md) uses the extremes on two real problems, and [the note](../notes/05-find-minimum-and-maximum.md) explains the rule behind the counts.
