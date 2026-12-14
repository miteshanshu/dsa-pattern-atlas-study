# Retire a start at its first sufficient end

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Why one forward left boundary is enough

Fix a start s and let e(s) be its first sufficient exclusive end, if it exists. With nonnegative values, adding earlier values cannot reduce the sum. Therefore e(s) cannot be later than e(s+1), whenever both exist. The first-feasible ends form a nondecreasing frontier. Zeros allow equal first ends, so the statement is non-strict.

The scan reaches an end and retires each currently sufficient left start. It records that range first. Before this right value was added, the remaining window was insufficient. Removing nonnegative leading values cannot make that earlier window sufficient. Thus the current end is the first sufficient end for each start retired now. Even the weaker statement that an equal-or-shorter sufficient range was already recorded is enough to protect the optimum.

## Two reasons to discard work

A retired start has already supplied its best possible length. A later end is longer, even if its sum is larger. This uses the minimum-length objective, not a claim that the old range stops being valid.

At a fixed end, once the current sum is below target, every later start removes only nonnegative values. Those starts are also insufficient. There is no need to try them until a new right value arrives. This uses the nonnegative domain, not the objective alone.

Together these claims cover every optimal pair. Its start is either inspected at its end or was retired at an earlier sufficient end. The latter candidate is no longer, so the global optimum is never missed.

## Ties and target zero

For equal lengths, an earlier exclusive end also means an earlier start. The direct end-ordered scan can preserve the first equal length, but the shared helper explicitly compares starts so the quadratic and prefix methods follow the same rule. The width method searches starts in ascending order at the winning width.

For target zero, every nonempty range is sufficient. The guard left <= right permits a one-item candidate, then stops at the empty range instead of removing beyond the current end. Empty input never enters the loop. This extends the contract beyond official 209's positive target without weakening the nonempty promise.

## Work bound

There are n right insertions and at most n left removals. Each candidate retires one start. The trace's total candidate count is at most n, although there are n(n+1)/2 possible ranges. One iteration can retire many starts, so a per-right constant-work claim is wrong. The total is linear after validation. See the [ledger](../worked-examples/target-sum-ledger.md) and [contract](target-contract-and-overflow.md).

## Visual explanation

![Diagram: Retire a start at its first sufficient end](../diagrams/target-first-feasible-frontier.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before insertion, remaining positive-target sum is insufficient"] --> B
 B["Add one right value"] --> C
 C["Each sufficient start records its earliest useful end"] --> D
 D["Retired start cannot become shorter at a later end"] --> E
 E["First insufficient remainder blocks every later start"] --> F
 F["Each start retires at most once"]
```

</details>

[Diagram source](../diagrams/target-first-feasible-frontier.mmd) | [Sliding Window](../README.md)
