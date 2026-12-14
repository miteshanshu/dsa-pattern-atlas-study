[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Three readings of the same count

## One count, three readings

| Reading | Holds | Work |
| --- | --- | --- |
| the level walk | two numbers | the indexes, once |
| a level expansion | the range of the level | the indexes, once |
| a search | the fewest jumps to every index | the indexes, times the jumps |

All three answer the fewest jumps, and the row checks the first against the third on hundreds of random arrays. They differ in what they keep, and the difference decides which one to write.

## The level walk

Two numbers: where the current level ends and how far it reaches. It is the shortest reading and the one to write under time pressure, and it answers the count without ever naming the ranges.

## The level expansion

It names the ranges. Each round expands one range into the next and prints both, which costs the same time and one array per level. It is the reading to write when the answer has to explain itself, because the printed ranges are the shortest-path search written out.

## The search

It computes the fewest jumps to every index by trying every jump from every index, so it costs the indexes times the jumps. It is the check rather than the answer, and it is the only one of the three that stays correct when the question changes to the fewest jumps from an arbitrary start.

## Where the previous row's number sits

The furthest reach alone is not one of these three. It answers whether the end can be reached, and the row's own lesson shows why it cannot answer the count: the furthest reach is 8 on 2, 3, 1, 1, 4 while the fewest jumps is 2. What the reach contributes here is the second of the walk's two numbers.

## Which one a problem needs

Ask what the answer has to say. A number of jumps needs the level end. A list of ranges needs the expansion. A count from every possible start needs the search. All three are the same expansion of overlapping stretches, so none of them contradicts the others, and the row's tests compare them on the same arrays.

![Diagram: Three readings and what each keeps](../diagrams/rng-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One walk over the indexes] --> B[A level-by-level expansion]
  B[A level-by-level expansion] --> C[A search over every jump]
  C[A search over every jump] --> D[All three give the same count]
  D[All three give the same count] --> E[They differ in work and in space]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/08-jump-game-ii.md)
- [Why every level is a range](../explanations/rng-levels.md)
- [Why the furthest reach cannot count the jumps](../explanations/rng-count.md)
- [The ledger of this row](../worked-examples/rng-ledger.md)
- [Greedy Range Expansion](../../patterns/greedy-range-expansion.md)
