[Stack](../README.md) | [Repository root](../../README.md)

# The rule that replaces two values with one

## The invariant

After every token has been read, the stack holds one value for each subtree that has been fully read and not yet used by an operator to its left. Reading from the right end guarantees that those values are exactly the two sides an operator needs when it arrives.

## The two steps

- An operand pushes its value, which adds one waiting value.
- An operator pops its left side first and its right side second, applies itself, and pushes one value, which removes one waiting value.

The count of waiting values never goes below zero, and a valid expression ends with exactly one.

## Why the direction is not a detail

Read from the left, the same string would need a parse: an operator arrives before its operands, so nothing can be applied yet. Read from the right, every operator arrives after both of its sides, so the pass never has to look ahead. That is the whole reason the direction and the stack belong together.

## What the rule refuses

- An operator with fewer than two values waiting, which means the string was not a single prefix expression.
- More than one value left at the end, which means the string was several expressions in a row.
- An unknown token, which is neither a number nor one of the four operators.

![Diagram: the rule in four steps](../diagrams/pe-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read from the right end"]
 A --> B["An operator takes the top two"]
 B --> C["Left side is popped first"]
 C --> D["The result takes their place"]
```

</details>

