[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 2. Activity Selection

## The problem in one line

A room holds one activity at a time, so the most activities it can host is the most that do not overlap, and sorting by the time each activity ends and taking every one whose start is at or after the last end answers it: an activity that finishes earlier leaves at least as much room for the rest as any other.

## The two readings

| Reading | Keeps | Work |
| --- | --- | --- |
| a sort and one end time | the end of the last activity taken | activities times log of activities |
| a sort and a table of totals | the best total up to every end | activities times log of activities |

The first reading is the greedy one: sort by the end, walk the list, and take an activity whenever it starts at or after the end of the last one taken. The second sorts by the same key and keeps a table, because with weights the activity that ends first is not always the one worth taking.

## On the lesson runs

| Case | Greedy | Table |
| --- | --- | --- |
| the lesson activities | 4 | 4 |
| one activity | 1 | 1 |
| two overlapping | 1 | 1 |
| two in a row | 2 | 2 |
| a thousand activities | 181 | 181 |

| Case | Steps |
| --- | --- |
| the lesson activities | 11 |
| one activity | 1 |
| two overlapping | 2 |
| two in a row | 2 |
| a thousand activities | 1000 |

A step is one activity the reading looked at, so the greedy steps are the activities in the list. The table matches the greedy count on every unweighted case, which is the claim the exchange argument makes, and the weighted case is where the two part company.

## The code

```java
        for (int[] activity : byFinish) {
            steps++;
            if (activity[0] >= lastEnd) {
                taken++;
                lastEnd = activity[1];
            }
        }
```

The comparison is at or after, so an activity may start at the moment another ends. The lesson pair 1 to 2 and 2 to 3 can both be taken, which is what the row means by not overlapping.

## What it costs

The sort costs the activities times the logarithm of the activities, and the pass after it is one look per activity, so the whole reading is the sort. The table costs one backward walk per activity in the plain version, which is the activities squared, and a binary search over the ends in the version the practice uses, which is the activities times the logarithm of the activities again.

![Diagram: sort by the end and take what fits](../diagrams/02-activity-selection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the activities by the time they end] --> B[Take the first one]
  B[Take the first one] --> C[Take the next that starts after that end]
  C[Take the next that starts after that end] --> D[An early end leaves the most room]
```

</details>

## Where to read next

- [Why the earliest end is safe](../explanations/asl-end.md)
- [When a weight changes the reading](../explanations/asl-weights.md)
- [The count or the table](../comparisons/asl-forms.md)
- [The ledger of this row](../worked-examples/asl-ledger.md)
- [Practice route](../problem-sets/asl-practice.md)
- [The guide this row writes](../../patterns/sort-by-ending-time.md)
