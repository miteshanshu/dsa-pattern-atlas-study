# The four questions side by side

![Diagram: four questions about the same stretch](../diagrams/icv-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Ask for a count of steps] --> B[Rounds over an array]
    B[Rounds over an array] --> C[Ask for a count of ranges]
    C[Ask for a count of ranges] --> D[Stretch over ranges]
    D[Stretch over ranges] --> E[Ask only whether it is reachable]
    E[Ask only whether it is reachable] --> F[The furthest reach alone]
    F[The furthest reach alone] --> G[Ask how much is covered]
```

</details>

## Four questions, four readings

| Reading | What it keeps | The question |
| --- | --- | --- |
| Rounds | Round end and reach | How many steps |
| Stretch | Furthest end inside | How many ranges |
| Reach | Furthest index | Can it be reached |
| Union | Merged ends | How much is covered |

The first two are the same expansion over different inputs, and both count. The third is the same walk with the count thrown away, so it answers reachability only. The fourth does not expand anything: it merges the ranges once and adds their lengths, so it answers a total rather than a count.

## When each one is the answer

Ask for a number of steps or ranges and the expansion is the reading, with the round boundaries kept. Ask only whether a target can be reached and the furthest reach is enough. Ask how much of a line a set of ranges covers and the merge is the reading, because nothing has to be chosen.

## Where the readings are confused

A walk that counts the times the reach grows counts the wrong thing, and a merge that is asked for a count of ranges has no way to choose between them. The reach of the walled array is index 3 while the count of steps is minus one, which is the difference in one line.

## Where to read next

- [The array reading](../explanations/icv-jumps.md)
- [The range reading](../explanations/icv-clips.md)
- [The ledger of cases](../worked-examples/icv-ledger.md)
