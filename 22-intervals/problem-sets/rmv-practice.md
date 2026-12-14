# Practice: one taxi and one conference

## 2008. Maximum Earnings From Taxi

Rides are given as start, end and tip, and a ride pays its length plus its tip. A driver may take rides one after another, and a ride that starts when another ends is fine. The question is the best total earnings.

The rides are intervals and the earnings are their weights, so this is the weighted choice over intervals with the half-open boundary. The official examples are a single ride from 2 to 5 with a tip of 4, which pays 7, and six rides on a twenty-point road, which pay 20. Both are checked in the row's tests.

The interesting part is the boundary: 1 to 2 followed by 2 to 3 is allowed here, and the row's tests state that with a pair of zero-tip rides that pay 2 between them.

## 1751. Maximum Number of Events That Can Be Attended II

Events are given as start, end and value, at most k of them can be attended, and two events cannot both be attended if one starts before the other ends. The question is the largest total value.

This is the same weighted choice with the closed boundary and a budget. The official examples are three events with a budget of two, which answer 7; the same three with a heavier middle event, which answer 10; and four one-day events with a budget of three, which answer 9. All three are checked, along with the case where the budget is larger than the number of events, which must give the unbudgeted answer.

## Why these two

Both are free and both are new to the atlas. 435 Non-overlapping Intervals is the canonical problem for this row but an earlier row already uses it, so the practice comes from the two weighted neighbours instead. Between them they show the two things the sort does not settle on its own: which boundary the problem uses, and whether a weight or a budget changes the choice from greedy to a program.

## What the checks add

The taxi answer is checked against the official examples and against the half-open reading of the same weights; the events answer is checked against the official examples, against the unbudgeted answer at a large budget, and against a pair of touching events that cannot both be attended. The harness repeats the weighted comparisons on three hundred random collections.

![Diagram: practice](../diagrams/rmv-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Rides are weighted intervals] --> B[Touching is allowed]
    B --> C[Events are weighted intervals]
    C --> D[Touching is not allowed]
```

</details>
