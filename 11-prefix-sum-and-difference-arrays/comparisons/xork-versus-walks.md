# Prefix XOR map versus walking every run

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

Two honest ways to answer XOR questions over runs, and when each is right.

## The direct walks

Count the runs with XOR `k` by fixing a start, extending the end, and folding each value into a running XOR. Problem 1915 extends with a ten-slot count array and checks oddness. Problem 1371 checks evenness. Problem 1829 re-XORs the shrinking array and tries every `k` below `2^maximumBit`. Each walk is short to write and uses constant space, and each looks at every pair of boundaries, so the cost grows with the square of the length, times ten for the parity checks of 1915.

## The map

Keep the running XOR, or the parity mask, and a map of earlier states. Each step is one lookup for the count row, eleven for 1915, one for 1371, and the per-query answer of 1829 falls out of a running total that loses its last value by folding it out. The whole answer is one pass.

![Diagram: Prefix XOR map methods](../diagrams/xork-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count runs with XOR k: one map"] --> B
 B["1915: ten-bit mask, count too"] --> C
 C["1371: five-bit mask, keep earliest"] --> D
 D["1829: query answers, remove from the end"]
```

</details>


## Side by side

| Method | Build | Per step | Extra space | Best when |
| --- | --- | --- | --- | --- |
| Walk | none | O(length) once per start | O(1) | one question, short input |
| Map | O(n) | O(1) lookups | O(states) | counts and best lengths |
| Stored prefix (previous row) | O(n) | O(1) per range | O(n) | many range questions |

The stored prefix of the [previous lesson](../notes/10-prefix-xor.md) answers range questions; it does not count, because a count would still scan every earlier boundary. The map is the counting twin.

## Where the two meet

The tests in this row run both. On 3000 random inputs per method, the class must match the walks exactly, and the standalone classes must match both on 30,000 more. The walk stays the referee precisely because it is too slow to ship.
