# Five recurrences side by side

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the shapes](../diagrams/recursion-tree-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["LINEAR: height n, width 1"] --> B
 B["HALVING: height log n, width 1"] --> C
 C["SPLIT: height log n, same work per level"] --> D
 D["FIBONACCI: width grows with the level"] --> E
 E["NESTED: work shrinks by one per level"]
```

</details>

## What each tree looks like

- LINEAR. A chain. The width is 1 and the height is n, so the work is n + 1. For n = 100 there are 101 calls.
- HALVING. A chain that is short. The height is the number of halvings. For n = 1024 there are 11 calls and the height is 10.
- SPLIT. A balanced tree with a pass in every inner call. For n = 1024 there are 2047 calls, the height is 10, and the work is 10240, which is 10 levels of 1024.
- FIBONACCI. A tree that is wide at the bottom. For n = 20 there are 21891 calls and the height is 19.
- NESTED. A chain with a pass at each call. For n = 100 there are 101 calls and the work is 5050.

## Same total, different reason

LINEAR and HALVING both do 1 unit of work in each call, and their totals differ only in the height. SPLIT and NESTED both do passes over the input, and their totals differ in the width: NESTED has one call per level and the passes get shorter, and SPLIT has many calls per level and the passes get shorter by the same factor that the calls get more numerous.

## What to compute

- The height, to tell the stack and the number of levels.
- The width of a level, to tell how many calls share the level.
- The work of one call, to tell how the level work grows.
- The product, summed over the levels.

## Measured against the tests

The tests compare the recursive profile with a level by level count for 800 random shapes and sizes. They check the closed forms: n + 1 calls for LINEAR, floor of log2 of n plus 1 calls for HALVING, n times k for SPLIT when n is 2 to the power k, 2 F(n + 1) - 1 calls for FIBONACCI, and n times n plus 1 over 2 for NESTED. The lesson claims no times. A table of counts is a fact about the sizes that were run.
