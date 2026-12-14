# The practice route

![Diagram: the two practice routes](../diagrams/isb-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[495 Teemo Attacking] --> B[Covered seconds, each counted once]
    B[Covered seconds, each counted once] --> C[Merge by the next attack]
    C[Merge by the next attack] --> D[3111 Minimum Rectangles]
    D[3111 Minimum Rectangles] --> E[Each point is an interval of width w]
    E[Each point is an interval of width w] --> F[One rectangle per uncovered point]
```

</details>

## 495. Teemo Attacking

Attack times and a duration, and the total seconds covered. Each attack covers a stretch, and the next attack cuts the stretch short when it lands inside it, so the total is the union length with touching stretches counted once.

[The solution](../solutions/teemo-attacking-495.md)

## 3111. Minimum Rectangles to Cover Points

Points and a width, and the fewest rectangles of that width that cover every point. The height never decides anything, so each point becomes an interval of width w and the fewest rectangles is the fewest points that stab those intervals. The left edge goes at the first point not yet covered, and every point within w of it is skipped.

[The solution](../solutions/minimum-rectangles-to-cover-points-3111.md)

## Why these two

Every stabbing problem the chapter would reach for is already used by an earlier row: 452 is the arrows problem, 757 is the set intersection problem, 2848 is the cars problem, and 252 and 253 are subscription only. So the picks carry the rule itself in both directions. 495 is the closed reading, where touching stretches count once, which is exactly the boundary decision a point at an end relies on. 3111 turns the same question around: the choices are the intervals of width w and the points are what has to be stabbed, and the answer is the same end-sorted rule with the roles swapped. Both are free in the official catalogue, checked on the day this row was written, and both are new to the atlas.

## Where to read next

- [The stabbing rule](../explanations/isb-points.md)
- [The three questions side by side](../comparisons/isb-forms.md)
- [Interval stabbing with a greedy shot](../../patterns/interval-stabbing.md)
