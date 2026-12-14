# Why the sum of the positive changes is the answer

## The upper bound

Write d(i) for the change from day i to day i plus one, the price on the later day minus the price on the earlier one.

A trade that buys on day a and sells on day b earns the price at b minus the price at a, and that difference is the sum of the changes from a to b. Nothing about the trade depends on the prices in between, which is why the changes are the right unit.

A strategy holds at most one share, so on any given day it either holds a share or it does not, and the change for that day is credited to the profit at most once. Summing over the whole series, the profit is at most the sum of the changes that are positive, because the negative changes can only take away from it.

That gives the bound: no strategy earns more than the sum of the positive changes.

## The construction

Buy at the first day of every maximal rising stretch and sell at its last day. Every positive change is then collected exactly once, every negative change is skipped, and the total is exactly the sum of the positive changes.

The construction is legal because the stretches do not overlap: a rising stretch ends on the day before a falling one begins, so the share is sold before the next purchase. Selling and buying on the same day is allowed by the statement and would not change the total anyway, since a same-day round trip earns zero.

Bound and construction meet, so the answer is the sum of the positive changes. That is the whole proof, and it is why this row needs no table and no search.

## What the proof does not cover

The argument uses two properties that the problem statement gives and that a change of problem can take away.

If a fee is charged per trade, skipping a small rise can beat collecting it, and the sum stops being the answer. If a cooldown forces a day of waiting after a sale, adjacent rises cannot always both be collected. If the number of trades is capped, a cap forces a choice between rises, which is the practice page's second problem.

The bound half of the argument survives all three: the profit is still at most the sum of the positive changes. What breaks is the construction, and with it the equality.

## What the row checks

Every price series up to length five over the values 1, 2 and 3 is compared with a search that tries buying, selling and waiting on every day, and so are two hundred random series. The peak reading is compared with the same search on every one of those cases.

![Diagram: the sum of the positive changes](../diagrams/stp-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[A trade earns the changes inside it] --> B[One share collects each change once]
    B --> C[So the profit is at most the positive changes]
    C --> D[Buy each rising stretch and sell its end]
    D --> E[That earns exactly the bound]
```

</details>
