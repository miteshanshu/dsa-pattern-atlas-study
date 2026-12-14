[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Practice route: a painting and a garden

## The two problems

| Problem | Asks |
| --- | --- |
| 1943 Describe the Painting | cut painted segments into pieces with colour sums |
| 2251 Number of Flowers in Full Bloom | count the flowers open when each person arrives |

Both are free on LeetCode, one Medium and one Hard. Neither is a timetable, and that is why they are paired with this row: one turns the endpoints into events with a value attached, and the other asks the count at many instants instead of the largest count.

## The order to try them

1. Read [why a count is enough](../explanations/mnp-sweep.md) and write the sweep from memory.
2. Read [a departure at the arrival instant](../explanations/mnp-ties.md) and decide, in a sentence, which convention the row's own loop uses.
3. Solve 1943, then say what its events carry and why two pieces with the same sum stay apart.
4. Solve 2251, then say which end of a bloom is included and which comparison that forces.
5. Come back to [the comparison](../comparisons/mnp-forms.md) and say which of the four readings each problem needs.

## On the official examples

1943 paints 1 to 4 with colour 5, 4 to 7 with colour 7 and 1 to 7 with colour 9, and the finished painting is 1 to 4 at 14 and 4 to 7 at 16. Its second example gives 1 to 7 with 9, 6 to 8 with 15 and 8 to 10 with 7, and the painting is cut into four pieces of 9, 24, 15 and 7. Its third gives two pairs that each cover 1 to 4 and 4 to 7, and the painting is two pieces of 12 and 12, not one piece of 12 over the whole line.

2251 has four flowers and people arriving at 2, 3, 7 and 11, and the counts are 1, 2, 2 and 2. Its second example has a flower that lives for a single day and two people arriving on that day, and the counts are 2, 2 and 1.

## What to watch for

The first mistake is the boundary. 1943's segments are half-closed, so a piece ends where the next begins, and merging two pieces because their sums match is wrong even though the number looks right. 2251's bloom includes its last day, so a flower whose last day is the arrival day counts, and subtracting ends with the wrong comparison loses it.

The second is grouping. In 1943 every event at the same coordinate has to be applied before the next piece is written, or the piece between them is described with half of its colour.

The third is the order of the answers. 2251 asks for one count per person in the order the people were given, not in the order of their times, so the times may not be sorted in place without carrying their positions.

![Diagram: The order to try the practice in](../diagrams/mnp-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Write the sweep from memory] --> B[Decide the boundary convention]
  B[Decide the boundary convention] --> C[Solve 1943]
  C[Solve 1943] --> D[Solve 2251]
  D[Solve 2251] --> E[Say which convention each statement uses]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/06-minimum-platforms.md)
- [Describe the Painting](../solutions/describe-the-painting-1943.md)
- [Number of Flowers in Full Bloom](../solutions/number-of-flowers-in-full-bloom-2251.md)
- [The ledger of this row](../worked-examples/mnp-ledger.md)
