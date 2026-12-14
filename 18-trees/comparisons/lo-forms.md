[Trees](../README.md) | [Repository root](../../README.md)

# Size against marker

## Two ways to find the end of a level

Both forms read the same levels. One counts the queue, the other marks it.

| Question | Size form | Marker form |
| --- | --- | --- |
| How a level ends | A count taken first | A marker taken out |
| Extra entries | None | One per level |
| Largest queue on the lesson | Three | Four |
| What it needs from the queue | Nothing | Room for an empty entry |

## Reading the table on the lesson tree

The six-node tree answers `[[1], [2, 3], [4, 5, 6]]` both ways. The size form's queue never holds more than three, which is the widest level; the marker form's holds four, because the marker sits with the nodes. The marker form also pushes three markers, one for each level.

The difference is small on a small tree and grows with the number of levels: a marker per level is one extra entry per level, which matters when the tree is a chain, where every level holds one node and the marker doubles the queue.

## Which one to write

Write the size form unless the language or the problem makes it awkward. Write the marker form when the walk is expressed as a stream of entries and the level boundary is part of the stream, which is how some published solutions present it.

## Where it goes wrong

- Comparing the two by levels alone and never checking the queue's largest size, which hides a marker that was pushed twice.
- Assuming the marker form is cheaper because it does not count, when it adds an entry per level.
- Assuming the size form is always available, when the queue cannot be measured.

![Diagram: count or mark](../diagrams/lo-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two ways to find a level's end] --> B[Count the queue's size]
  B --> C[Or push a marker]
  C --> D[The size needs no extra entry]
  D --> E[The marker needs one null per level]
```

</details>
