[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The three questions and the boundary

## The same sort answers three questions

| Question | Answer |
| --- | --- |
| how many can stay | the intervals kept |
| how many must go | the intervals minus the kept |
| how many points | the points placed |

All three sort by the end and walk the list once. What changes is what the reading remembers and what it counts: the kept reading remembers the last end and counts what it kept, the removal reading subtracts that count from the list, and the point reading remembers the last point and counts the points it placed.

## Where the boundary falls

| Problem | Test |
| --- | --- |
| keep the most intervals | start at or after the last end |
| remove the fewest | start at or after the last end |
| the fewest points | start after the last point |
| the longest chain | start strictly past the last end |

The first two are the same problem twice, so they share a test. The third asks whether one point is inside two closed intervals at once, and a shared endpoint is inside both, so its test is strict. The fourth asks for a chain, where a pair follows only when it starts strictly past the other's end, so its test is strict as well, for a different reason: a chain is an ordered list of pairs, not a set of intervals.

## What that means in practice

A pair of intervals that touch, `[1, 2]` and `[2, 3]`, is the smallest input that separates the conventions. Keeping intervals: both stay, 0 removed. Points: one point at 2 serves both. Chain: one pair only, because `[2, 3]` does not start strictly past 2. Three different answers, 0, 1 and 1, from the same two rows.

So the comparison is never a detail to pick by habit. It comes from the question: is the endpoint inside the object, and does one object have to come strictly after another.

## The two failure shapes

Sorting by the start instead of the end is the first failure. On `[1, 10]`, `[2, 3]` and `[3, 4]` the start order puts `[1, 10]` first, keeps it, and blocks both of the others, giving 1 where the answer is 2.

Writing the comparison the other way round is the second. On `[1, 2]` and `[2, 3]` a strict keep removes one interval and reports 1 where the answer is 0, and a non-strict point reading reports 1 where the answer is 2.

![Diagram: One sort and three questions](../diagrams/mno-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One sort by the end] --> B[Keep what starts at or after the last end]
  B[Keep what starts at or after the last end] --> C[Place a point at each end missed]
  C[Place a point at each end missed] --> D[The kept count gives the removals]
  D[The kept count gives the removals] --> E[The points are the arrows]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/03-maximum-non-overlapping-intervals.md)
- [Why the removal count is a subtraction](../explanations/mno-removals.md)
- [The fewest points that touch every interval](../explanations/mno-stabbing.md)
- [The ledger of this row](../worked-examples/mno-ledger.md)
- [Sort by Ending Time](../../patterns/sort-by-ending-time.md)
