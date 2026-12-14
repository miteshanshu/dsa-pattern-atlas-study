[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Case | Jumps |
| --- | --- |
| 2, 3, 1, 1, 4 | 2 |
| 2, 3, 0, 1, 4 | 2 |
| one index | 0 |
| 1, 0, 0 | -1 |
| a thousand indexes | 477 |

| Case | Steps | Levels |
| --- | --- | --- |
| 2, 3, 1, 1, 4 | 3 | 3 |
| a thousand indexes | 999 | 478 |

A step is one index the walk read. The lesson takes 3 because the walk closes level two at index 3 and stops, so index 4 is never read; the thousand-index run takes 999 because the last index is covered by the level before it.

## The levels of the lesson

| Level | Range |
| --- | --- |
| zero jumps | 0 to 0 |
| one jump | 1 to 2 |
| two jumps | 3 to 4 |

Three ranges, two jumps. The printed ranges are what the level expansion returns, and they are the shortest-path search written out: every index of the array sits in exactly one of them, and the level number is the fewest jumps that reach it.

## The dead end

| Case | Reached | Jumps |
| --- | --- | --- |
| 1, 0, 0 | no | -1 |

The array 1, 0, 0 reaches index 1 and stops there, because its jump is zero and nothing else is reachable. The walk reports minus one rather than the two levels it closed before giving up, so that an unreachable array cannot be mistaken for a two-jump answer.

## The two practice readings

| Problem | Answers |
| --- | --- |
| 45 | 2, 2 |
| 1024 | 3, -1, 2 |

The jump game answers 2 for both official examples. The clips answer 3 for the six-clip example, minus one for the pair that cannot cover five seconds, and 2 for two clips that meet end to start.

Both are checked against searches rather than against a second copy of the reading: the jump game against the fewest jumps to every index, and the clips against every subset of the clips.

## What the ledger is for

Every number here is a print from the compiled code. The pair that matters most is the lesson's three steps against its three levels, because together they show the walk stopping as soon as the last index is covered, and the printed ranges, because they are the argument of this row made visible.

![Diagram: The demo cases and the levels](../diagrams/rng-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The demo cases] --> B[The lesson takes two jumps]
  B[The lesson takes two jumps] --> C[Its levels are three ranges]
  C[Its levels are three ranges] --> D[A thousand indexes take 477]
  D[A thousand indexes take 477] --> E[The search agrees]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/08-jump-game-ii.md)
- [Three readings of the same count](../comparisons/rng-forms.md)
- [Practice route: jumps and clips](../problem-sets/rng-practice.md)
- [Why every level is a range](../explanations/rng-levels.md)
