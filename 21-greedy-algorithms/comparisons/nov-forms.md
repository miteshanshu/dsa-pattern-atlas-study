# The three readings

The row reads the same question three ways. All three answer with the same count on every case the demo prints.

| Reading | Sorts on | Counts |
| --- | --- | --- |
| keep by end | right end | removals as skipped intervals |
| erase by start | left end | removals as overlaps |
| every subset | nothing | the best kept set, by search |

## When each one is the right tool

The first reading is the one to reach for: it sorts once, scans once, and the exchange argument says why it cannot be beaten. It is also the reading that extends to the variants, because the state it carries is a single point.

The second reading is worth knowing because it answers the same question while scanning starts, which is what the counting variants need. When the question becomes how many overlaps exist rather than which intervals to drop, this is the shape of the answer.

The subset search is not a solution at all: it is the check. It tries every subset of the list, keeps the ones that do not overlap, and returns the largest. It runs only on small lists, and it is what makes the other two readings tested rather than asserted.

## What the search proves

Two hundred random sets of two to eight intervals agree with the first reading, and the second reading agrees on the same sets. The search is also what caught the nested case: [1, 10] over three short intervals costs one removal, and a reading that dropped the short intervals would disagree with the search at once.

![Diagram: the three readings](../diagrams/nov-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One question] --> B[Keep by right end]
    B --> C[Erase by left end]
    C --> D[Every subset as the check]
    D --> E[Same count on every case]
```

</details>
