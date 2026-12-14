# The three readings

The row reads the same count three ways, and the differences are the point: one is the reading to remember, one shows the count does not depend on the scan order, and one is the check.

## The walk

Sort both rows, then advance a pointer over children and a pointer over cookies. When the cookie fits the child both move and the child is content; when it does not, only the cookie moves.

| Reading | Work | Use |
| --- | --- | --- |
| the walk | two sorts, one pass each | the answer |
| the search | two sorts, a search per child | the same count |
| exhaustive | the assignments | the check |

The walk is the one to remember because every move discards something for good and nothing needs to be revisited.

## The search

Feed children smallest first and binary-search the sorted jar for the smallest cookie still available that fits, moving a floor past each cookie spent. The count is the same as the walk's on every case the row tests, including three hundred random rows.

The search is worth writing once because it separates two things the walk does at the same time: choosing which child to feed and finding the cookie for it. In the walk the two decisions are one pointer move, and seeing them apart makes it clear that the choice of child is forced by the sort.

## The exhaustive search

Try every assignment of cookies to children and keep the largest count of content children. It costs the number of assignments rather than the number of cookies, which is why it is only used on tiny rows.

It earns its place by agreeing with the walk everywhere the row can afford to run it. A reading that is wrong is usually wrong on a two-child row, and the search covers every such row.

![Diagram: three readings of one count](../diagrams/asg-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One count, three readings"] --> B["The walk spends the smallest cookie that fits"]
 B --> C["The search looks the cookie up"]
 C --> D["The exhaustive search tries every assignment"]
 D --> E["All three agree on every small row"]
```

</details>

[Editable diagram](../diagrams/asg-forms.mmd).

## What the three do not differ in

They do not differ in the answer, and they do not differ in what they assume: all three need both rows sorted, or the notion of the smallest cookie that fits has no meaning. Sorting is the shared cost, and it is the reason the row is filed under sorting plus two pointers rather than under plain greed.

## Where to read next

- [The ledger](../worked-examples/asg-ledger.md)
- [Why the smallest cookie that fits](../explanations/asg-smallest-that-fits.md)
- [The row](../notes/11-assign-cookies.md)
