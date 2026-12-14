# Choose an identity query, not a value intersection

[Chapter](../README.md) | [Repository](../../README.md) | [Main note](../notes/18-find-intersection-of-linked-lists.md)

## The same answer with different costs

All four methods return the first shared object or null on finite stable chains. None requires sorted values. None changes links. Validation is part of the checked contract, not an uncounted preprocessing step.

| Method | Time | Space | Fit |
| --- | --- | --- | --- |
| Nested | O(m+n+mn) checked | O(1) | Direct baseline, small inputs |
| Identity set | Expected O(m+n) | O(m+1) | Stored references |
| Align lengths | O(m+n) | O(1) | Equal distance to null |
| Path switching | O(m+n) | O(1) | Cancel lengths without counters |

Expected hash costs are not worst-case guarantees. The aligned version uses long counters and checked increments, so arithmetic overflow is not silently wrapped. The switching query does not need counters; the small diagnostic trace does.

## Choosing a method is not a pipeline

Do not run the nested search, build the identity set, align lengths and finally switch paths as consecutive stages. They are alternative queries. Cycle validation is a real prerequisite for the checked methods; the trusted native 160 instead receives that guarantee from its judge contract.

Two sorted array ranges with equal integers pose a value problem. Comparing their element objects or indices is not a substitute for value equality. Linked structural intersection is the opposite: equal integers are insufficient. [Earlier merging of sorted arrays](../notes/12-merge-two-sorted-arrays.md) also uses a different contract: ordered values and output positions, not shared node identity.

## No mutation shortcut

Temporarily wiring one tail to its head can reduce intersection to cycle entry, but it changes a graph shared by both callers. An early return, exception or concurrent observer complicates restoration. This repository's read-only API does not use that reduction. It validates cycles without changing the graph, and rejects them for the finite-chain query.

A cycle can also make the phrase first shared node ambiguous between two heads: they may enter a common cycle at different nodes. The current API deliberately does not define an arbitrary answer there. [Floyd's entry solution](../solutions/reference-entry-142.md) answers a different well-defined question for one head.

## Revision questions

Which method is easiest to debug if memory is available? What fact allows tail-distance alignment? Why does the switching loop need the original heads rather than current cursor variables as reset targets? Which checked operations still traverse when both heads are identical? What extra state makes a trace nonconstant-space? Why is no heap, sorting or slow-fast middle calculation useful for selecting the shared suffix node?


## Visual reasoning

![Diagram: Choose an identity query, not a value intersection](../diagrams/reference-meeting-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Choose ONE alternative query]
 B[Nested scans: direct baseline]
 C[OR identity set: extra memory]
 D[OR align lengths: count first]
 E[OR switch paths: no counters]
 A ~~~ B
 B ~~~ C
 C ~~~ D
 D ~~~ E
```

</details>
