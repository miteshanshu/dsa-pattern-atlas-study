# Valid windows and remembered lengths are different states

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Same output length, different invariant

The ordinary frequency scan repairs until valid after each read. It can return an actual best witness, show settled valid traces, and count all valid suffixes. A length-only variant grows its candidate width only after a valid extension and otherwise expires one position. Its current width never decreases, but its actual contents may be invalid.

For [1, 1, 2], K 1, the length-only candidate grows to width 2 on the first two 1 s. Adding 2 would create width 3 with two types, so it expires one 1 and keeps width 2. Its final suffix [1, 2] is invalid. The returned number 2 is still right because a valid width 2 was witnessed earlier. That is not permission to return final indexes [1, 3).

## Why the length-only number can work

Induct on processed endpoints. The retained width is the best valid length already witnessed. One new token can increase the optimum by at most one: removing that last token from any new valid interval leaves a previously seen valid interval. If the width+1 candidate is valid, the optimum grows. Otherwise it cannot grow, because that candidate is the only interval of that larger width ending here. Keeping the old width while expiring one position maintains a candidate for the next endpoint, not necessarily a valid current range.

Its map can accumulate many distinct values in a wide invalid candidate, so the ordinary scan's O(K+1) live-support bound does not transfer. It also cannot add candidate width to a valid-suffix count. This lesson implements the fully repaired version because its witness and counting contracts need actual validity.

## Distinct budget versus multiplicity cap

[1, 1, 1] fits distinct K 1, but violates per-key frequency cap 1. [1, 2, 3] fits per-key cap 1, but violates distinct K 1. Fruit 904 limits types. Frequency 2958 limits copies of every type. In 2958, only the incoming key can newly violate a previously valid window; shrinking until that key fits is enough. The count-map size may still be n.

## Longest versus exact count

At-most validity is hereditary under removal. Exactly-K validity is not. Native 992 uses two complete at-most counts and subtracts them, because every range with at most K-1 types is also in the at-most-K set. This alternate practice solution preserves earlier simultaneous-frontier code and does not complete source 10.10.

## Choosing the route

Use the [full repair](../patterns/distinct-budget-shrink.md) for valid witnesses, per-endpoint traces and suffix counts. Use [binary feasibility](../patterns/distinct-budget-feasibility.md) only when a true-prefix length predicate is useful and its extra scans are acceptable. State token units before choosing a text representation. Neither a Java char map nor a C++char map alone means Unicode scalar or visible character handling.

## Visual explanation

![Diagram: Valid windows and remembered lengths are different states](../diagrams/distinct-budget-state-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Need an actual valid witness or suffix count"] --> B
 B["Fully repair support before measuring"] --> C
 C["Need only a best length number"] --> D
 D["Length-only candidate may remain invalid"] --> E
 E["Multiplicity cap counts copies not types"] --> F
 F["Exact count subtracts nested at-most sets"]
```

</details>

[Editable diagram source](../diagrams/distinct-budget-state-contracts.mmd).
