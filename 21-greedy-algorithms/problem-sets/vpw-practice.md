# Practice

Two problems carry this row's reading into a second and a third job. Both are free on LeetCode and both were checked against the practice index before any page was written.

## 1249. Minimum Remove to Make Valid Parentheses

Medium. The string holds brackets and letters, and the task is to delete the fewest brackets so that the brackets left balance, keeping the letters in order.

The reading is the balance counter with a record of what to drop. Left to right, a closing bracket that arrives with nothing open cannot be kept, so it is marked. Right to left, an opening bracket that is never closed cannot be kept either, so it is marked. Everything unmarked is the answer.

The row's own example prints `q1249 first lee(t(c)o)de removals 1`, `q1249 second ab(c)d removals 1` and `q1249 third  removals 4`, where the third string leaves nothing.

The minimum is the interesting part. Each marked bracket had no partner at the moment it was judged, and a bracket with no partner has to go in every valid answer, so no answer removes fewer. The checks confirm it by search on every string of brackets and letters up to length five.

Read more: [the solution](../solutions/minimum-remove-to-make-valid-parentheses-1249.md).

## 32. Longest Valid Parentheses

Hard. The string holds only brackets, and the task is the length of its longest balanced substring.

The reading is the two-pass counter. Left to right, count openings and closings, and take the length whenever the two are equal; restart both counters whenever closings outnumber openings, since no balanced run can cross that point. Right to left, do the same with the roles swapped, which catches the runs that end with openings left over.

The demo prints `q32 first 2 brute 2`, `q32 second 4 brute 4` and `q32 third 0 brute 0`. The middle one is `)()())`, where the run measures four and the trailing closing bracket ends it.

Read more: [the solution](../solutions/longest-valid-parentheses-32.md).

## What the two have in common

Both are the same counter as the row's own problem, with the wildcard removed and a different question asked at the end. The row decides whether some reading balances; 1249 decides which brackets to drop so that one does; 32 measures the longest stretch that already does.

That is the shape worth remembering: the counter is the technique, and the problem only changes what is recorded while counting.

## Where to go next

- [The ledger](../worked-examples/vpw-ledger.md)
- [The readings side by side](../comparisons/vpw-forms.md)
- [Greedy min-max balance](../../patterns/greedy-min-max-balance.md)
- [Chapter 21](../README.md)

![Diagram: the practice route](../diagrams/vpw-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One counter, three jobs] --> B[Decide if a string balances]
    B --> C[Drop the brackets that cannot pair]
    C --> D[Measure the longest run]
    D --> E[Check each job by search]
```

</details>
