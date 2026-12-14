[Trees](../README.md) | [Repository root](../../README.md)

# Three outputs of one walk

| | Listing | Reading | Steps |
| --- | --- | --- | --- |
| Keeps | every value | one string | only directions |
| Grows by | one value | one letter | one letter |
| Copies at | every leaf | every leaf | every match |
| Answers | all paths | the smallest | the route |

## What stays the same

All three push something on the way down and undo it on the way back, so each node is visited once and the buffer never holds more than the depth. The [ledger](../worked-examples/walk-ledger.md) walks one tree through them.

## What changes

The listing keeps the values themselves, so a leaf copies a list. The reading builds one string per path and compares them. The steps keep only left and right, and the answer is assembled from two such recordings.

![Diagram: three outputs](../diagrams/walk-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Listing copies the buffer] --> B[A string builds one reading]
  B --> C[The directions keep only steps]
  C --> D[All three unwind the same way]
```

</details>
