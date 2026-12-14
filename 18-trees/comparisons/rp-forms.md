[Trees](../README.md) | [Repository root](../../README.md)

# References against slots

## Two ways to say where a child is

Both forms describe one tree. The pointer form says where a child is by following a reference; the array form says it by arithmetic on a position. The choice is decided by the shape of the tree, not by preference.

| Question | Pointer form | Array form |
| --- | --- | --- |
| Where is a child | One reference | Twice the slot |
| What a gap costs | Nothing | One slot |
| What a deep chain costs | One link per edge | A doubling per level |
| What a shape change costs | A reference moved | A whole array rewritten |

## Reading the table on the lesson tree

The seven-value tree is complete, so both forms are cheap for it. In the pointer form the root holds two references and the four leaves hold none, which is six links for six edges. In the array form the seven values fill seven slots with no gap, and the parent of slot six is found by one subtraction and a division rather than by a walk.

The sparse tree of four slots and three values shows the difference. In the pointer form it is three nodes and two links, and the gap costs nothing. In the array form it is four slots, because the value three must stay at slot three for its parent to be slot one. The gap is the price of arithmetic.

## Which one a question wants

A problem hands you the pointer form when it hands you a tree, because that is how a tree is built and returned. The array form appears when a structure is deliberately complete, as in a heap, or when a question asks about positions rather than shapes, as in a column or a level index. Converting between them is one walk either way, so a question that is easier in the other form is answered by converting first.

## Where it goes wrong

- Using the array form for a lopsided tree, where the slots explode and the arithmetic saves nothing.
- Trimming the array by value count instead of by widest index, which silently changes the shape.
- Assuming the two forms cost the same to update, when moving one node rewrites a whole array.

![Diagram: two ways to write one tree](../diagrams/rp-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two ways to write one tree] --> B[References follow the shape]
  B --> C[Slots follow the position]
  C --> D[References cost one link per edge]
  D --> E[Slots cost one place per position]
```

</details>
