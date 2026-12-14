[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Two walks on one tree

| Walk | Does | Costs |
| --- | --- | --- |
| Insert | Writes a path | One step per bit |
| Count below | Reads branches | One step per bit |

## What separates them

Inserting writes: it creates the branches a value needs and adds one to every count on its path. Counting reads: it walks the limit's bits and adds branch counts, and it never changes the tree, so the same tree answers any number of questions.

## What they share

Both decide one bit per step and never look at a value's other bits, so both cost the width rather than the number of values. Both are checked against comparing every pair on hundreds of random arrays, and the pairs in a range are two counts and a subtraction, not a new structure.

## Where it goes wrong

- Counting before inserting the value being compared, which misses pairs with itself in the wrong direction.
- Rebuilding the tree for every question, when one tree answers them all.
- Assuming the two walks cost the same in practice, when counting is done once per value and inserting once in total.

![Diagram: insert, then count](../diagrams/bt-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count pairs in a range] --> B[Insert, then count below]
  B --> C[Two limits, one subtraction]
```

</details>
