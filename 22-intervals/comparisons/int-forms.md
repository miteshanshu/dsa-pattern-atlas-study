# The readings side by side

## What each one keeps

| Reading | What it keeps | The shared stretch |
| --- | --- | --- |
| Closed | Every shared instant | Later start to earlier end |
| Half open | Only a real stretch | Start before end |
| Count | How many stretches | No stretch kept |
| Length | How long they are | End minus start |

## Where they agree

All four readings come off the same walk, so they never disagree about which intervals meet. They differ only in what they keep.

## Where they differ

The closed reading keeps a single shared point and the half-open reading drops it, which is the whole difference between the lesson's six stretches and its three. The count and the length are read off the same list, so a shared point adds one to the count and nothing to the length.

## Which one to reach for

When the statement says intervals touch, the closed reading is the one that matches it. When the statement says a stretch must have length, the half-open reading is. The count and the length are readings of the same walk, never separate algorithms.

## Where to read next

- [The walk](../explanations/int-walk.md)
- [Two pointers for ordered streams](../../patterns/two-pointer-ordered-merge.md)

![Diagram: the readings](../diagrams/int-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Closed: every shared instant] --> B[Half open: only a real stretch]
    B[Half open: only a real stretch] --> C[Count: how many]
    C[Count: how many] --> D[Length: how long]
```

</details>
