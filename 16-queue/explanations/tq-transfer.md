[Queue](../README.md) | [Repository root](../../README.md)

# One Transfer per Value

## The claim

A queue built from two stacks costs one transfer per value over its whole life, however the calls are arranged. A single poll can move many values at once, so the cost of that poll is not constant, but the cost per value is.

That is what amortised means: the expensive step is charged to the values it moves rather than to the call that triggered it, and each value is moved at most once.

## Why a value cannot cross twice

A value enters the inbox when it is offered. It leaves the inbox only when the queue turns the inbox over, and the turn moves every value in it, so the inbox is empty afterwards. From then on the value sits in the outbox until it is polled, and the outbox is only ever filled from an inbox that is empty.

A value therefore crosses at most once, and the total number of transfers over any sequence of calls is at most the number of offers.

## The worst call and the average call

- The worst poll moves every value that is waiting in the inbox, which is linear in the size of the queue at that moment.
- The average poll over a run of offers and polls moves at most one value, because the transfers are bounded by the offers.
- A peek costs the same as a poll when the outbox is empty, and one read when it is not.

A reader who measures one call can conclude the queue is slow. A reader who measures a run sees a constant per value, which is the honest answer.

## The lesson, counted

The lesson offers `1`, `2`, `3` and polls once, which turns three values over. It then offers `4`, peeks, and polls three more times, and the last poll turns one value over.

- Four offers and four transfers: every value crossed exactly once.
- The first poll moved three values, which is the expensive call.
- The last poll moved one value, which is the cheap one.

## Why the same accounting appears elsewhere

Any structure that moves a value a bounded number of times has this shape: a stack that removes a pattern, a monotonic stack that drops values it has passed, a heap that sifts a value down one path. The cost of the worst call is not the cost of the structure; the number of moves per value is.

## Where it goes wrong

- Turning the inbox over on every poll, which moves values that have already crossed and breaks the bound.
- Turning it over when the outbox is not empty, which breaks the order rather than the cost.
- Claiming a constant worst case, which the single expensive poll contradicts.
- Claiming a linear average, which ignores that every value crosses once.
- Measuring only the total time and concluding that the queue is quadratic because one call was.


![Diagram: the transfer, once per value](../diagrams/tq-transfer.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Fill only when the outbox is empty"]
 A --> B["Move every value across"]
 B --> C["Then read the outbox"]
```

</details>
