[Queue](../README.md) | [Repository root](../../README.md)

# Levels, Not Branches

## The shape of the family

Every binary string has exactly two children, its text with `0` appended and its text with `1` appended. The whole family is a binary tree whose root is `1`, and the tree's levels are the numbers of the same bit length: level one holds `1`, level two holds `10` and `11`, level three holds `100` to `111`.

Numeric order is exactly the order of a level-by-level walk of that tree, which is why a queue produces the numbers in order.

## Why a queue gives that order

A queue hands out the oldest value first. The seed is the oldest, then its two children, then their four children, and at every point the values waiting are the ones generated but not yet written. Because children are always appended behind, the waiting values are always in the order they were generated, which is the order of the walk.

## Why a stack would not

A stack hands out the newest value first, so it would follow one branch all the way down before coming back to the other. On this family that produces `1`, `11`, `111`, `1111` and so on, which is not numeric order and not even finite.

That difference is the whole point of the row: the same family, two containers, two completely different orders.

## What the levels cost

- Generating `n` values touches one level of parents and one level of children at a time.
- The line's peak is the widest level plus the level being built, so the space is small even for a large count.
- The time is linear in the count, because every value is enqueued once and dequeued once.

## Where this is used again

The same walk generates lock states in the practice problem, where the children of a state are its four wheels turned one step either way. The tree there is a graph with cycles, so it also needs a set of seen states, which the binary tree does not.


![Diagram: level by level](../diagrams/gb-levels.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Level k holds k-bit numbers"]
 A --> B["Each parent has two children"]
 B --> C["The order is level by level"]
```

</details>
