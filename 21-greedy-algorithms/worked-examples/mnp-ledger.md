[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The ledger of this row

## What the demo printed

| Case | Platforms |
| --- | --- |
| the lesson timetable | 3 |
| one train | 1 |
| three trains in one window | 3 |
| no trains | 0 |

| Reading | Lesson | Thousand |
| --- | --- | --- |
| two pointers | 10 | 1967 |
| events | 12 | 2000 |
| buckets | 2001 | 1061 |

A step is one pointer move or one event applied. The lesson's six trains take 10 pointer steps, and the event reading takes 12 because it applies both endpoints of every train. The bucket reading takes 2001 because it reads the clock from zero to the last departure, and on the thousand-train run it takes 1061 for the same reason, which is fewer than either of the others because that clock is narrow.

## The tie

| Reading | The pair at 910 |
| --- | --- |
| closed at both ends | 2 |
| the handover | 1 |

The pair is a train arriving at 910 while another leaves at 910. The demo prints both numbers from the same timetable, which is the row's reminder that the comparison, not the input, decides the answer.

## The thousand trains

| Reading | Platforms |
| --- | --- |
| two pointers | 46 |
| events | 46 |
| buckets | 46 |
| the search | 46 |

A thousand trains arrive within the first thousand instants and each stays between one and sixty of them. All four readings agree on 46, and the search over the arrival instants is what makes that agreement worth something: it counts the trains present at every arrival without using any of the three readings.

## The two practice readings

| Problem | Answers |
| --- | --- |
| 1943 | 14 and 16; 9, 24, 15 and 7; 12 and 12 |
| 2251 | 1, 2, 2, 2; 2, 2, 1 |

The painting answers are the three official examples, and the garden answers are the two. Both are checked against slow searches rather than against a second copy of the reading: the painting against a cut of the line at every endpoint with the colours added one by one, and the garden against a count over every flower for every person.

## What the ledger is for

Every number here is a print from the compiled code. The two that matter most are the pair of tie answers, because they are the row's whole point in two lines, and the thousand-train agreement, because four readings that share no code path landing on 46 is the check that the count is a fact about the timetable rather than about one implementation.

![Diagram: The demo cases and the tie](../diagrams/mnp-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The demo cases] --> B[Six trains need three platforms]
  B[Six trains need three platforms] --> C[A tie needs two or one]
  C[A tie needs two or one] --> D[A thousand trains need forty six]
  D[A thousand trains need forty six] --> E[The search agrees]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/06-minimum-platforms.md)
- [Four ways to count the same instant](../comparisons/mnp-forms.md)
- [Practice route: a painting and a garden](../problem-sets/mnp-practice.md)
- [A departure at the arrival instant](../explanations/mnp-ties.md)
