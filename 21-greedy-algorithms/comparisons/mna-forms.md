# The readings side by side

Three readings answer the same question about a set of intervals. They differ in what they carry and in what they show.

| Reading | Carries | Cost |
| --- | --- | --- |
| End-sorted scan | the last shot | sort and one pass |
| Chain table | one number per balloon | sort, binary search, one pass |
| Every point set | nothing | exponential |

| Reading | Shows |
| --- | --- |
| End-sorted scan | the answer, by an exchange on the first unhit balloon |
| Chain table | why the answer is that number, as a largest disjoint set |
| Every point set | that no smaller answer exists, by exhaustion |

## When each one is the right one

The scan is the reading to reach for first. It is one pass over sorted intervals, it keeps a single number, and its argument is the exchange in the other page.

The chain table is the reading to reach for when the question is why rather than how. It turns the answer into a property of the intervals themselves: the largest number of them that cannot share a point. That property survives changes the scan does not, which is why it is worth knowing even though it is slower.

The search is the reading the checks use. It tries every set of candidate points, smallest first, and it is the only one that cannot be wrong about this question.

## What they share

All three agree on the lesson, on the touching case, on the nested case, on three balloons apart and on two hundred random sets. They also share a shape: each looks at the interval that ends first and decides something about it, either where to shoot, whether to chain it, or which point to try.

The difference is what that first end is used for. To the scan it is a place to shoot, to the chain table it is a place to stop looking, and to the search it is just another candidate.

## A case that separates them

Three balloons that touch, 1 to 2, 2 to 3 and 3 to 4, need 2 arrows. The scan says so directly. The chain table says so by finding a chain of two, and the chain is not unique: 1 to 2 with 3 to 4 is one, and either of those with nothing else is another. That non-uniqueness is the reason the table is worth reading rather than just running.

![Diagram: the readings side by side](../diagrams/mna-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Three readings of one question] --> B[End-sorted scan]
    B --> C[Chain table]
    C --> D[Every point set, by search]
    D --> E[All three agree on every small case]
```

</details>
