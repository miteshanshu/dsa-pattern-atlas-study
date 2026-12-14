# Prefix XOR versus walking every range

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

Two honest ways to answer XOR questions over runs, and when each is right.

## The direct walk

Answer each query by XOR-ing its values one at a time. O(length) per query, O(1) extra space, nothing stored. For one question about one range, this is the right answer, and it is exactly what the oracle in this row does, which is why the tests trust it as the referee. At the 30,000 queries of problem 1310 over 30,000 values, the walks add up to hundreds of millions of steps.

## The stored prefix

Build `pre[j]`, the XOR of the first `j` values, in one pass. Every later query is two lookups and one XOR: O(n) build, O(1) per query, O(n) space. This is the walk the lesson teaches.

## Why not a window with two edges

A window with two moving edges needs the aggregate to move in one direction as an edge moves, so a shrink rule exists. XOR does not: adding a value can flip any bit either way, and removing it flips the same bits back. The [divisible comparison](divisible-versus-window.md) makes the same point for sums with negative values.

## Side by side

| Method | Build | Per query | Extra space | Best when |
| --- | --- | --- | --- | --- |
| Walk each range | none | O(length) | O(1) | one or two questions |
| Prefix XORs | O(n) | O(1) | O(n) | many questions, fixed array |

The prefix pays its build once and wins when questions repeat. The walk pays nothing and wins when they do not.

## Where the two meet

The tests in this row run both. On 3000 random query batches the prefix answers are required to match the direct walks, and on 3000 random arrays the triplet count from the boundary map is required to match a triple loop that computes both halves of every split.

![Diagram: the two methods](../diagrams/prefixxor-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Question: XORs over runs of one array"] --> B
 B["Walk: XOR each range directly"] --> C
 C["O(length) per query, O(1) space"] --> D
 D["Prefix: boundaries cancel"] --> E
 E["O(1) per query after O(n) build"]
```

</details>

[Editable diagram](../diagrams/prefixxor-methods.mmd).
