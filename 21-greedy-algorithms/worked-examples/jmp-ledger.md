[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Case | Reaches the end |
| --- | --- |
| 2, 3, 1, 1, 4 | yes |
| 3, 2, 1, 0, 4 | no |
| one index | yes |
| 0, 1 | no |
| 1, 1, 1, 1, 1 | yes |

| Case | Reach | Steps |
| --- | --- | --- |
| 2, 3, 1, 1, 4 | 4 | 2 |
| 3, 2, 1, 0, 4 | 3 | 4 |
| one index | 0 | 0 |
| 1, 1, 1, 1, 1 | 4 | 4 |
| a thousand indexes | 1000 | 998 |

A step is one index the walk read, counting the index it was stuck on. The lesson takes 2 because the second index already promises four places, and the zero case takes 4 because the walk reads the first four indexes before it tries to move past the reach.

## The furthest reach

| Case | Furthest reach |
| --- | --- |
| 2, 3, 1, 1, 4 | 8 |
| 3, 2, 1, 0, 4 | 3 |

The lesson's furthest reach is 8, past the end of a five-index array, because the index at 3 promises four more. The walk stops at 4, the last index, and never reads that promise; the separate reading keeps walking the frontier and reports 8. The two numbers are different questions, which is why the row prints both.

## The thousand indexes

| Reading | Reaches the end |
| --- | --- |
| the frontier walk | yes |
| the search | yes |

A thousand indexes with jumps of one to three are walked in 998 steps and the search agrees. The last two indexes are never read, because the reach covers the last index two steps before the walk arrives there.

## The two practice readings

| Problem | Answers |
| --- | --- |
| 55 | true, false |
| 1871 | true, false, true |

The first jump game answers true for 2, 3, 1, 1, 4 and false for 3, 2, 1, 0, 4. The window game answers true for 011010 with jumps of two to three, false for 01101110 with the same jumps, and true for 0000 with jumps of exactly one.

Both are checked against searches rather than against a second copy of the reading: the first against a marking of every reachable index, and the second against the same marking done by expanding every reachable position in full.

## What the ledger is for

Every number here is a print from the compiled code. The pair that matters most is the reach and the steps on the lesson, because together they show the reading stopping early rather than reading the array to the end, and the furthest reach of 8 on the same array, because it shows how far the two questions are apart.

![Diagram: The demo cases and the reach](../diagrams/jmp-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The demo cases] --> B[The lesson reaches in two steps]
  B[The lesson reaches in two steps] --> C[A zero stalls at index three]
  C[A zero stalls at index three] --> D[A thousand indexes take 998 steps]
  D[A thousand indexes take 998 steps] --> E[The search agrees]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/07-jump-game-i.md)
- [Three readings of the same question](../comparisons/jmp-forms.md)
- [Practice route: a jump game and a window](../problem-sets/jmp-practice.md)
- [Why one number is enough](../explanations/jmp-reach.md)
