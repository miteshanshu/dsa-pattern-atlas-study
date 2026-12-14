# Practice

Two problems carry this row's reading into a second and a third job. Both are free on LeetCode and both were checked against the practice index before any page was written.

## 2054. Two Best Non-Overlapping Events

Medium. Each event has a start, an end and a value, and the task is the largest total value of at most two events that do not overlap.

This one is where the plain scan stops being enough. Taking the best event by value and then the best that fits around it can miss, because a cheaper first event can leave room for a second. What survives is the ordering: sort by end, and for each event ask for the best single event that finishes strictly before it starts. That prefix best is a table over the sorted ends, so each question is a binary search.

The row's examples print `q2054 first 4 brute 4`, `q2054 second 5 brute 5` and `q2054 third 3 brute 3`. The second example is the one that shows why the plain greedy pick fails: the single wide event is worth 5, and every pair is worth 4.

Note the touching rule. Two events that meet at an endpoint, such as 1-2 and 2-3, do overlap here, which is the opposite of the balloon problem where a shared point means one arrow bursts both. The row's tests pin both rules.

Read more: [the solution](../solutions/two-best-non-overlapping-events-2054.md).

## 1326. Minimum Number of Taps to Open to Water a Garden

Hard. A tap at position i waters the closed interval around it, and the task is the fewest taps whose watered intervals cover the whole garden from 0 to n.

This is the same greedy as the row's scan, read from the other side. Each tap becomes the furthest right end reachable from the positions it covers, and then the reading walks the garden one reach at a time, always opening the tap that extends the covered prefix furthest. When no tap reaches past the covered prefix, the garden cannot be watered and the answer is minus one.

The row's examples print `q1326 first 1 brute 1`, `q1326 second -1 brute -1` and `q1326 third 3 brute 3`. The second example is the gap case: taps that reach only their own point leave the garden between them dry.

Read more: [the solution](../solutions/minimum-number-of-taps-to-open-to-water-a-garden-1326.md).

## What the two have in common

Both are about intervals and both are decided by an end. The balloon row sorts by right end and shoots there; the tap problem sorts by covered prefix and extends it as far as one tap allows. The event problem sorts by end too, and asks a prefix question instead of a greedy pick.

The lesson worth carrying is that the sort key is the technique. Sort by the end and the greedy choice becomes forced; change the question and the same sort still answers it, sometimes with a table instead of a single pass.

## Where to go next

- [The ledger](../worked-examples/mna-ledger.md)
- [The readings side by side](../comparisons/mna-forms.md)
- [Interval stabbing with a greedy shot](../../patterns/interval-stabbing.md)
- [Chapter 21](../README.md)

![Diagram: the practice route](../diagrams/mna-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One sort by the right end] --> B[Shoot at the first end left]
    B --> C[Ask for the best value before a start]
    C --> D[Extend the covered prefix furthest]
    D --> E[Check each job by search]
```

</details>
