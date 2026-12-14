[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 20. IPO / Project Selection

## The problem in one line

A project needs some capital to start and adds some profit to the capital once it is finished, so sort the projects by what they need, keep a max heap of the profits of everything affordable right now, and fund the largest profit each round: funding it only makes more projects affordable, so the heap never has to be reconsidered.

## The two readings

| Reading | Keeps | Work |
| --- | --- | --- |
| a sort and a max heap | the profits of the affordable projects | projects times log of projects |
| a scan every round | every project, looked at again | rounds times projects |

The sort and heap reading orders the projects once by the capital they need, walks that order with one pointer, and pushes the profit of every project the pointer passes. The scan reading never sorts and never uses a heap: each round it looks at every project and takes the best affordable one that has not been funded.

## On the lesson runs

| Case | Capital |
| --- | --- |
| two rounds | 4 |
| three rounds | 6 |
| nothing affordable | 0 |
| one project to start with | 6 |
| one round only | 5 |
| a thousand projects | 8948 |

| Case | Rounds | Scans |
| --- | --- | --- |
| two rounds | 2 | 6 |
| three rounds | 3 | 9 |
| nothing affordable | 0 | 3 |
| one project to start with | 2 | 6 |
| one round only | 1 | 3 |
| a thousand projects | 200 | 200000 |

A round is one project funded. The thousand-project run pushed every project once and took 200 out of the heap, and the scan reading looked at all thousand projects in each of its 200 rounds. Both readings reached the same capital on every case, including the one where nothing was affordable and no round happened.

## The code

```java
        for (int round = 0; round < k; round++) {
            while (at < n && required[order[at]] <= cash) {
                heap.add(profits[order[at]]);
                pushes++;
                at++;
            }
            if (heap.isEmpty()) {
                break;
            }
            cash += heap.poll();
            pops++;
            rounds++;
        }
```

The pointer is the whole reading. Every project is pushed at most once, at the moment the capital reaches what it needs, and the heap front is the largest profit among everything affordable, so the round has nothing to compare beyond one heap read.

## What it costs

The sort costs the projects times the logarithm of the projects, and each project is pushed and popped at most once, which costs the logarithm of the heap for each. The scan reading needs no sort and no heap, but it looks at every project in every round, which is rounds times projects. On a thousand projects with 200 rounds the sort and heap reading pushed 1000 projects and popped 200, where the scan reading looked at 200000 projects.

![Diagram: sort by need, heap the affordable, fund the largest](../diagrams/20-ipo-project-selection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort by the capital needed] --> B[Push every project now affordable]
  B[Push every project now affordable] --> C[Front is the largest profit]
  C[Front is the largest profit] --> D[Fund it and add the profit]
  D[Fund it and add the profit] --> E[More projects become affordable]
```

</details>

## Where to read next

- [Why the largest affordable profit is right](../explanations/ipo-frontier.md)
- [The reading without a heap](../explanations/ipo-scan.md)
- [Sort and heap or a scan](../comparisons/ipo-forms.md)
- [The ledger of this row](../worked-examples/ipo-ledger.md)
- [Practice route](../problem-sets/ipo-practice.md)
- [The guide this row writes](../../patterns/sorting-max-heap.md)
