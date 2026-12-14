[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Three readings of the same question

## One question, three summaries

| Reading | Holds | Work |
| --- | --- | --- |
| the frontier walk | the furthest reach | the indexes, once |
| a search | a flag per index | the indexes, times the jumps |
| a window count | a flag and a count | the indexes, once |

All three answer whether the last index can be reached, and the row checks the first against the second on hundreds of random arrays. They differ in what they carry about the reachable set, and that difference is what decides which one a problem needs.

## The frontier walk

It carries one number because the reachable set is a stretch. It is the fastest reading here and the simplest to write, and it fails the moment the reachable set stops being a stretch.

## The search

It carries a flag per index and marks every index a reachable one can land on. It makes no assumption about the shape of the set, so it stays correct when a smallest jump length appears, and it costs the indexes times the jumps because each reachable index is expanded in full.

## The window count

It carries a flag per index and one count, and it is the search made cheap for the case where the places an index can come from are a window that slides. Every index is still decided once, but the decision reads a count instead of the whole window, so the cost falls back to the indexes once.

## Which one a problem needs

The question to ask is what the reachable set looks like. If a jump can land anywhere up to its length, the set is a stretch and one number describes it. If a smallest jump length or a blocked position can put holes in it, the set needs a flag per index, and the reading needs a way to answer the window question cheaply, which is the count.

The row's own two problems sit on either side of that line. The first has a stretch and the walk. The second has holes and the count, and the same question, whether the end is reachable, is answered by both.

![Diagram: Three summaries of the reachable set](../diagrams/jmp-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One number for a stretch] --> B[A search for a set]
  B[A search for a set] --> C[A window count for skips]
  C[A window count for skips] --> D[All of them answer the same question]
  D[All of them answer the same question] --> E[They differ in work and in what they hold]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/07-jump-game-i.md)
- [Why one number is enough](../explanations/jmp-reach.md)
- [When the reachable set is not a stretch](../explanations/jmp-window.md)
- [The ledger of this row](../worked-examples/jmp-ledger.md)
- [Maximum Reach Tracking](../../patterns/maximum-reach-tracking.md)
