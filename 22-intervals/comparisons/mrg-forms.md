# Three readings of the same union

## One technique, three checks

| Reading | What it does |
| --- | --- |
| One scan | Sorts, carries the open piece, absorbs |
| Repair | Joins any two intervals that share a point, until none are left |
| Marking | Colours every covered point |

The scan is the technique. The repair reading is the definition written out: a union is what is left when nothing that shares a point is still apart. The marking reading colours points, which is the definition of coverage rather than of a union.

## Why the marking reading cannot decide a merge

Covered points do not say where one piece ends. Intervals 2 to 3 and 4 to 10 colour 2 through 10 between them, and a marking sees one unbroken run of coloured integers, but the union is two pieces because 3 and 4 are different points and no interval covers both. The marking reading is still the right check on how many points are covered; it is the wrong check on how many pieces there are.

## What decides between the scan and the repair

The repair reading is the one to reach for when the definition is in doubt and the collection is small, because it needs no argument. The scan is the one to reach for in a program, because the repair repeats its joins and the scan does not.

## What the row checks

The scan is compared with the repair reading on every triple from a small pool of six intervals and on two hundred random collections, and the covered count is compared with a marking. The harness repeats all of it on three hundred collections and adds the insert, checked against the repair reading on the appended list.

![Diagram: three readings](../diagrams/mrg-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One scan: absorb] --> B[Repair: join pairs]
    B --> C[Marking: colours points]
    C --> D[Marking cannot merge]
```

</details>
