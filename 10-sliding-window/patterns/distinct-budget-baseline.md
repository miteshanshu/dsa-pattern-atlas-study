# Start every range before sharing work

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Straightforward approach

Fix a start and extend its end while maintaining counts. Stop as soon as support exceeds K. Any longer range with that same start still contains those K+1 types, so it cannot become valid again. Try every start and keep only strictly longer witnesses.

This is a maintained per-start baseline, not a cubic rebuild of every frequency map. On all-equal input with K 1, the inner scans visit n+(n-1)+...+1 positions. Expected time is O(n squared), with O(min (n, K+1)) transient keys. Empty and K 0 may finish much sooner; this does not change the worst case.

## Why it is correct

Every valid nonempty interval has a start. At that start, the extension reaches its end before hitting an invalid prefix. A failed extension cannot hide a later valid range with the same start, because adding more values cannot remove a present type. Thus all possible maximum intervals are considered. Visiting starts in increasing order and updating only for larger lengths preserves earliest ties.

## Repeated work to remove

Starts 0 and 1 both recount most of [1, 2, 1, 2, 1]. The optimized [repair scan](distinct-budget-shrink.md) keeps the end moving and subtracts expired copies instead. The discarded-start proof matters more than the superficial nested-loop count.

The exact quadratic method is in [DistinctBudgetWindow](../src/main/java/atlas/window/DistinctBudgetWindow.java). Test it against independently sorted segments or pair enumeration, rather than treating it as the only oracle. [Boundary tests](distinct-budget-contract.md) include full-int keys, zero budgets and ownership.

## Worked contrast

For [1, 2, 1, 3], K 2, start 0 checks 1, 12, 121 and rejects 1213. Start 1 checks 2, 21 and rejects 213. Start 2 checks 1 and 13. Start 3 checks 3. Best [0, 3) has length 3. The optimized scan obtains the same best without restarting its right boundary.

## Revision

Explain why first failure allows a break. Name an input attaining quadratic visits. Distinguish a maintained map from rebuilding one per candidate. Compare the [binary feasibility alternative](distinct-budget-feasibility.md), which is valid but slower than one repair scan.

## Visual explanation

![Diagram: Start every range before sharing work](../diagrams/distinct-budget-baseline.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose an original start"] --> B
 B["Extend and update one local count map"] --> C
 C["Stop on first support above K"] --> D
 D["Record longer valid interval"] --> E
 E["Repeat for next start"] --> F
 F["Identify repeated suffix work"]
```

</details>

[Editable diagram source](../diagrams/distinct-budget-baseline.mmd).
