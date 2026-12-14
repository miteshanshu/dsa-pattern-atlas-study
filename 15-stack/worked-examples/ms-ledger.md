[Stack](../README.md) | [Repository root](../../README.md)

# The lesson sequence, step by step

## The operations

Push `5`, push `2`, push `7`, read the minimum, pop, read the minimum, pop, read the minimum.

## The auxiliary form

- Push `5`: values `[5]`, minimums `[5]`, minimum `5`.
- Push `2`: values `[5, 2]`, minimums `[5, 2]`, minimum `2`.
- Push `7`: values `[5, 2, 7]`, minimums `[5, 2]`, minimum `2`.
- Pop: removes `7` from the values, the minimum stack is untouched, minimum `2`.
- Pop: removes `2` from both, minimum `5`.

## The encoded form

- Push `5`: entry `5`, minimum `5`.
- Push `2`: entry `2 * 2 - 5 = -1`, minimum `2`.
- Push `7`: entry `7`, minimum `2`.
- Pop: entry `7` is positive, so the value is `7`, minimum `2`.
- Pop: entry `-1` is negative, so the value is the current minimum `2` and the old minimum is `2 * 2 - (-1) = 5`.

## The totals

Three pushes, two pops and three minimum reads, with one value left in both forms. The scan reference answers the same three minimums by walking a list of one, two and one values.

## The practice problems beside it

- `2293` halves `[1, 3, 5, 2, 4, 8, 2, 2]` three times and ends at `1`.
- `2293` on `[3]` answers `3` without halving anything.
- `2671` answers `true` after two adds of the same number, and `false` after an add and a delete of a single number.

![Diagram: the lesson ledger](../diagrams/ms-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push 5, 2, 7"]
 A --> B["Minimum is 2"]
 B --> C["Pop 7"]
 C --> D["Pop 2"]
 D --> E["Minimum is 5"]
```

</details>

