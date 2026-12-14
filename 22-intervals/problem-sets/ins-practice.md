# Practice: one search and one walk

## 436. Find Right Interval

Each interval has a right interval: another interval that starts at or after this one ends, chosen so that its start is the smallest such start. The answer is the index of that interval in the list as it was given, or -1 when there is none.

The answer depends only on the starts, so the starts are sorted once and each interval searches them for the first one that is not before its end. The original index has to travel with the interval through the sort, because the answer is a position in the input rather than in the sorted order. The last official example shows why: 1 to 4, 2 to 3 and 3 to 4 answer -1, 2 and -1, and the 2 is the position of 3 to 4 in the input, which the sorted order would not give.

The official examples are a single interval, which answers -1; the three intervals 3 to 4, 2 to 3 and 1 to 2, which answer -1, 0 and 1; and the nested three, which answer -1, 2 and -1. All three are checked in the row's tests against a reading that compares every pair.

## 228. Summary Ranges

A sorted list of numbers is written as its runs of consecutive values, each run as "start->end" or as the value alone when the run has one member.

This is the same carried-end walk the insert uses, with a different boundary: a run continues while the next value is exactly one past the carried end, where the insert continues while the next start is no later than it. One pass is enough for the same reason, because the list is ordered and nothing later can reach back.

The official examples are 0, 1, 2, 4, 5, 7, which answer 0->2, 4->5 and 7; and 0, 2, 3, 4, 6, 8, 9, which answer 0, 2->4, 6 and 8->9. Both are checked, along with an empty list, a single value and a run that spans negative numbers.

## Why these two

Both are free, both are new to the atlas, and 57 Insert Interval, which is the row's own problem, is already used by an earlier row. Between them they show the two things an ordered list is good for: searching for the first item that is not before a value, and walking once to collect neighbours that step by one.

## What the checks add

The right interval is checked against a reading that compares every pair on the official cases and on two hundred random cases, and the runs are checked against a walk that groups by the step from the previous value. The harness repeats both on three hundred cases each.

![Diagram: practice](../diagrams/ins-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort the starts once] --> B[Search for the first start]
    B --> C[Walk the values for runs]
    C --> D[Both read an order]
```

</details>
