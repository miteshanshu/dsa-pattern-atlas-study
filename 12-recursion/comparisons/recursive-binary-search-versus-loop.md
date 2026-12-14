# Halving by recursion, halving by a loop, and a scan

[Recursion](../README.md) | [Repository root](../../README.md)

## Three shapes for the same search

- A scan: look at every position in order until the target is found.
- Recursive halving: a call for each range, passing the range as arguments.
- Looped halving: one loop that keeps `low` and `high` in two variables.

All three give a correct answer on sorted data. The tests compare `indexOf` and `firstAtLeast` with a scan on every sorted array of up to 6 values from 0 to 3 and every target from -1 to 4, and compare `firstTrue` with a scan on 3000 random ranges.

## Where each shape wins

The scan needs no order, and for a small array it is simple and fast enough. Halving needs order and wins on a large range. The recursive form and the loop make the same looks at the same positions. The recursive form keeps the range in the arguments, so the state is easy to read, and the answer returns by the calls. The loop uses no stack, so it has no depth to think about, but the depth here is at most 31 for a range of a billion. Java does not turn the last call into a jump, so the recursive form uses the stack, and the loop is the choice when a range could be far larger.

## The cost

| Shape | Looks for 7 values | Looks for 1000 values | Looks for 10^9 values |
| --- | --- | --- | --- |
| Scan | up to 7 | up to 1000 | up to 10^9 |
| Halving, most looks | 3 | 10 | 30 |
| Halving, most calls | 4 | 11 | 31 |

The calls are one more than the looks, because the last call is on an empty range.

![Diagram: the three shapes](../diagrams/recursive-binary-search-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A scan: n looks"] --> B
 B["Recursion: log n calls"] --> C
 C["A loop: log n looks"] --> D
 D["Both halve the range"] --> E
 E["Both need sorted data"]
```

</details>

## Measured against the tests

The call counts are checked against the trace for every size from 0 to 300 and every target. The three practice classes are compared with different methods: a loop that adds rows for 441, a fold with xor for 540, and a count of the factors of 5 for 793.
