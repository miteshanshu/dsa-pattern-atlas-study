# The touching rule and equal ends

## The rule

Two intervals overlap when one starts strictly before the other ends. Touching, where an interval starts exactly where the previous one ended, is not an overlap, so [1, 2] and [2, 3] both stay and the case removes nothing.

The comparison in the code is the rule written down: an interval is kept when its start is greater than or equal to the end of the last one kept.

## What goes wrong without it

If the comparison were strict, an interval starting exactly at the previous end would be counted as an overlap, and the touching case would answer one removal instead of none. That is an off-by-one in the answer, not in the count of steps, so it survives every test that only checks the number of intervals scanned.

The same boundary decides the second reading: an interval overlaps only when its start is strictly less than the carried end, so the touching pair is clear there too.

## Equal ends and equal intervals

Three copies of [1, 2] are three intervals with the same start and the same end. The first is kept, and the other two start at 1, which is before the kept end of 2, so both are removed. The answer is two, and the exhaustive search agrees.

Equal ends need no special case: the sort on the right end breaks ties on the left end, and any order among intervals that end at the same point gives the same count, because none of them can follow another.

## Why the rule is stated rather than assumed

The two problems in this row use the same boundary in different ways. Counting covered intervals treats an interval that merely touches as not covered, and picking points treats the endpoints as inside the interval, so the same list of intervals can need the rule stated once and then read two different ways.

![Diagram: the touching rule](../diagrams/nov-touching-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Start before the kept end] --> B[Overlap, so one goes]
    B --> C[Start at the kept end]
    C --> D[Clear, so keep it]
    D --> E[Touching counts as clear]
```

</details>
