[Queue](../README.md) | [Repository root](../../README.md)

# Practice: One Pass, Two Shapes

## What the two problems ask

- 853, Car Fleet, gives cars on a road with starting miles and speeds, and asks how many groups arrive at the target together, where a faster car behind a slower one can never pass it.
- 1695, Maximum Erasure Value, asks for the largest sum of a stretch of an array whose values are all distinct.

Neither is a sliding-window maximum on its face, and both are one-pass problems in which a value's fate is decided when a later value arrives.

## Why they belong to this row

- In 853 the cars have to be visited from the target backwards, and a car's arrival time decides whether it joins the group in front of it, which is the same compare-and-drop decision the line makes.
- In 1695 the window's left edge moves whenever a repeat arrives, which is the same expiry the line performs at the front.
- Both keep a single running fact, an arrival time in one and a sum in the other, rather than a container of candidates.

## How to approach 853

- Sort the cars by starting mile, from the one nearest the target to the farthest.
- For each car in that order, compute its arrival time as the distance left divided by its speed.
- A car whose arrival time is not later than the slowest group ahead of it joins that group, and a later one starts a new group.
- Count the groups that start.

## How to approach 1695

- Slide a right end across the array, adding each value to a set and to a running sum.
- While the value at the right end is already in the set, remove values from the left end and subtract them.
- After the shrink, the window has distinct values, and its sum is a candidate answer.
- Keep the largest sum seen.

## What the tests check

- All official examples of both problems.
- A car that catches up and one that does not, for 853.
- A single value, an array with all distinct values and an array where every value repeats, for 1695.

## What to say about the cost

- 853 sorts once, so its cost is the sort plus one pass.
- 1695 moves each end forward only, so it is linear in the array's length.
- Neither looks at a window twice, which is the habit this row is teaching.


![Diagram: one pass, two shapes](../diagrams/sw-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["853 keeps arrival times"]
 A --> B["1695 keeps a distinct window"]
 B --> C["Both use one pass"]
```

</details>
