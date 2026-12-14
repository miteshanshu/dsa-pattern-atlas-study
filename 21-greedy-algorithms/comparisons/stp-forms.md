# The readings side by side

Three readings answer the same question about a price series. They differ in what they keep and in what they can be adapted to.

| Reading | Keeps | Cost |
| --- | --- | --- |
| Sum of changes | one total | one pass, constant space |
| Valley and peak walk | the buy and sell days | one pass, constant space |
| Every strategy | nothing | exponential in the days |

| Reading | Shows |
| --- | --- |
| Sum of changes | the answer, as an upper bound that is reached |
| Valley and peak walk | the trades that reach it |
| Every strategy | that nothing earns more |

## When each one is the right one

The sum is the reading to reach for when only the total is wanted and the problem is exactly this one: one share, no fee, no cooldown, no cap.

The walk is the reading to reach for when the trades have to be named, and it is the starting point when the problem grows a fee or a cooldown, because those conditions act on individual trades rather than on a total.

The search is the reading the checks use. It tries buying, selling and waiting on every day, which is the only one of the three that cannot be wrong about this question.

## What they share

All three agree on the lesson, on flat prices, on falling prices, on a single rise, on one day and on an empty series, and on two hundred random series. They also share a shape: each walks the days once, and each decides nothing that it has to undo later.

The difference is what a rise means to them. To the sum it is a number to add, to the walk it is a stretch to hold, and to the search it is one of three choices on a day.

## Where the agreement ends

The three agree only while the problem keeps its shape. A fee per trade breaks the sum reading's equality while leaving its bound intact, and the walk can still be adapted. A cap on the number of trades breaks both, which is why the practice page's second problem needs a table rather than either reading here.

That is the useful thing to carry from this comparison: an agreement between readings is evidence about this problem, not a licence to assume the same answer when the statement changes.

![Diagram: the readings side by side](../diagrams/stp-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Three readings of one question] --> B[Sum of the changes]
    B --> C[Valley and peak walk]
    C --> D[Every strategy, by search]
    D --> E[All three agree on every small case]
```

</details>
