[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Case | Sweets |
| --- | --- |
| ratings 1, 0, 2 | 5 |
| ratings 1, 2, 2 | 4 |
| ratings 1, 3, 4, 5, 2 | 11 |
| one child | 1 |
| sixty children | 99 |
| a thousand children | 2019 |

| Case | Steps |
| --- | --- |
| ratings 1, 0, 2 | 4 |
| sixty children | 118 |
| a thousand children | 1998 |

A step is one child a pass looked at, so the lesson's four is two passes over the two gaps of a three-child array, and the thousand's 1998 is two passes over 999 gaps.

## The peak, side by side

| Case | Bounds |
| --- | --- |
| from the left | 1, 2, 3, 4, 1 |
| from the right | 1, 1, 1, 2, 1 |
| the answer | 1, 2, 3, 4, 1 |

The peak is ratings 1, 3, 4, 5, 2. The left pass pushes the rising side up to four and leaves the falling child at one; the right pass pushes the falling child up to two and leaves the rising side at one; the answer is the larger of the two at every child, which totals 11.

## The lesson and the level pair

| Case | Sweets each |
| --- | --- |
| ratings 1, 0, 2 | 2, 1, 2 |
| ratings 1, 2, 2 | 1, 2, 1 |

The lesson shows the left pass failing on its own: from the left the first child would get one sweet, and the rule needs two. The level pair shows the equal neighbours: the two children rated 2 have no constraint between them, so the second one keeps one sweet and the total is four rather than five.

## The two practice readings

| Problem | Answers |
| --- | --- |
| 941 | false, false, true |
| 376 | 6, 7, 2 |

The mountain answers false for a falling pair, false for a rise with a repeated value, and true for a rise and a fall. The wiggle answers 6 for the alternating example, 7 for the longer one, and 2 for a strictly rising run, where the longest alternating subsequence is any pair.

Both are checked against searches rather than against a second copy of the reading: the mountain against a check of every possible peak and both of its slopes, and the wiggle against the longest alternating subsequence computed by trying every earlier element.

## What the ledger is for

Every number here is a print from the compiled code. The three rows of the peak are the row's argument in numbers, and the sixty-child run is the case the search can still check, which is why it is in the ledger and the thousand-child run is not.

![Diagram: The demo cases and the two bounds](../diagrams/cdy-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The demo cases] --> B[The lesson takes five sweets]
  B[The lesson takes five sweets] --> C[A level pair takes four]
  C[A level pair takes four] --> D[The peak takes eleven]
  D[The peak takes eleven] --> E[The search agrees on all of them]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/10-candy-distribution.md)
- [Three readings of the same total](../comparisons/cdy-forms.md)
- [Practice route: a mountain and a wiggle](../problem-sets/cdy-practice.md)
- [Why the larger bound is the fewest](../explanations/cdy-bounds.md)
