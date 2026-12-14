# The ledger

The ledger records what the demo prints, case by case, so every number in the row can be traced to a run.

## The cases

| Case | Content | Steps |
| --- | --- | --- |
| lesson 1, 2, 3 with 1, 1 | 1 | 2 |
| enough 1, 2 with 1, 2, 3 | 2 | 2 |
| one big cookie 3 | 1 | 1 |
| a gap 10, 9, 8, 7 | 2 | 4 |
| a hundred children | 98 | 100 |
| a thousand children | 934 | 1000 |

## What each case shows

The lesson is the smallest case where a cookie is thrown away: the second cookie of size 1 cannot feed the child who wants 2, so it is discarded and the walk stops with one content child after two moves.

The enough case is the opposite: every child is fed and one cookie is never touched, because the walk stops when the children run out rather than when the jar does.

The one big cookie case is the choice the row argues about. A single cookie of size 3 could feed the child who wants 1, 2 or 3, and all three feed exactly one child, so spending it on the smallest child is never worse.

The gap case is where the count stops being obvious: two of four cookies are large enough for somebody, and two children are fed, not four. The two greediest children go without, and no assignment of those four cookies does better.

The two large cases are drawn from a fixed seed, so the page and the tests carry the same numbers rather than two runs that happen to look similar. A hundred children with a hundred cookies drawn from one to fifty leave two unfed; a thousand drawn from one to a thousand leave sixty-six unfed.

## The readings agree

Every case also prints the binary-search reading's count, and the small cases print the exhaustive search's count. All three agree everywhere, which is what the ledger is for: a table of numbers that one reading alone could have got wrong.

## What the ledger does not record

It does not record which children were fed, because the row never needs that. Two plans can feed the same number of children with different children, and the gap case is the smallest example: feeding 7 and 8 or 8 and 7 is the same answer.

![Diagram: the ledger](../diagrams/asg-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The demo cases"] --> B["The lesson throws a cookie away"]
 B --> C["The enough case leaves one unused"]
 C --> D["One big cookie still feeds one"]
 D --> E["The gap feeds two of four"]
 E --> F["A thousand children feed 934"]
```

</details>

[Editable diagram](../diagrams/asg-ledger.mmd).

## Where to read next

- [The row](../notes/11-assign-cookies.md)
- [The three readings](../comparisons/asg-forms.md)
- [The practice](../problem-sets/asg-practice.md)
