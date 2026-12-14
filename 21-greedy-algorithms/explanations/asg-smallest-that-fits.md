# Why the smallest cookie that fits

The walk has one decision to make and it looks like a choice: when a cookie would please the child in front of it, is it better spent now or saved for a greedier child later?

## The decision

Spend it now. The child in front of the pointer is the least greedy child still waiting, so any cookie that pleases it also pleases every child after it. A cookie saved for a greedier child can only be used on that child or another of the same size, while a cookie spent on the smallest child frees nothing that the others needed.

## The exchange

Suppose a plan gives cookie c to some greedier child and leaves the smallest child waiting, while some other cookie d goes to the smallest child, or the smallest child goes unfed. Swap the two: c pleases the smallest child because it already pleased a greedier one, and d pleases the greedier child only if d is at least as large as c. When d is smaller, the plan that fed the greedier child with c and starved the smallest child was no better than feeding the smallest child with c, because both plans feed one child.

Repeating that swap turns any best plan into one that agrees with the walk on its first cookie without feeding fewer children. The same argument applies at every step, so the walk's choice is never worse than a best plan's.

## The cookie that fits nobody

The other half of the decision is what to do with a cookie too small for the smallest unfed child. Nothing can use it: the smallest unfed child is the easiest to please, so every child still waiting is at least as greedy. Discarding it costs no content child and keeps the pointer honest.

![Diagram: the smallest cookie that fits](../diagrams/asg-smallest-that-fits.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The child in front is the least greedy"] --> B["A cookie that pleases it pleases the rest"]
 B --> C["Spending it here frees nothing others needed"]
 C --> D["Swapping never feeds fewer children"]
 D --> E["A cookie too small for it fits nobody"]
 E --> F["So it is discarded, not saved"]
```

</details>

[Editable diagram](../diagrams/asg-smallest-that-fits.mmd).

## What the argument does not say

It does not say the walk feeds every child it could, only that it feeds as many as any assignment does. Which children are fed can differ between two plans with the same count: in the gap case, feeding 7 and 8 or feeding 8 and 7 is the same count, and no plan feeds three.

## Where to read next

- [Why the count is the most there is](asg-optimal-count.md)
- [The three readings](../comparisons/asg-forms.md)
- [The row](../notes/11-assign-cookies.md)
