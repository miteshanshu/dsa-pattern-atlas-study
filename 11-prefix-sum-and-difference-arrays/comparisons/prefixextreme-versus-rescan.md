# Precomputed extremes against rescanning

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Two shapes for the same questions

The direct way answers each question by scanning every element before or after the position: no setup, cost O(n) per question. The precomputed arrays pay O(n) once and then answer each question from one cell. For a question at every position, rescanning costs O(n^2) and the arrays cost O(n).

## Where each side wins

- One question about one position: the scan reads only what it needs, and building an array costs more. Scanning wins.
- A question at every position: this is problem 915 at its limit, where `n = 10^5` and a pairwise check of every cut is on the order of `10^10` comparisons. The two passes are `2 * 10^5` steps. The arrays win.
- A tiny input: problem 2908 has at most fifty elements, so three nested loops of about `2 * 10^4` triples would also pass. The lesson uses the arrays because they are the shape the larger problems need, and says so.
- A running value instead of an array: problem 1014 reads each best partner once and moves on, so one variable replaces the array and the space is O(1). Keep the array when a position needs to be read more than once or out of order.
- A middle range: the arrays cannot answer it, because a maximum has no inverse. Scanning or a different structure is needed.

## The space cost is small

Each array adds `n` cells of `int`, which at `n = 10^5` is `400 000` bytes. Problem 915 needs only the suffix minimum array, with the prefix maximum kept as a running value, and problem 2908 keeps two arrays.

![Diagram: the two methods](../diagrams/prefixextreme-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One position: scan it"] --> B
 B["Every position: one pass builds a side"] --> C
 C["One variable when read once"] --> D
 D["Middle range: arrays do not apply"]
```

</details>


## Measured against the tests

Every claim here is checked by oracles, not clocks. The test classes compare each array with a rescan on random arrays, compare the cut with a check of every pair, run the three problem methods against direct triple, pair and cut checks, and run each problem at its limits once to show it completes.
