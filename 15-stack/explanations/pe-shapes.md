[Stack](../README.md) | [Repository root](../../README.md)

# The three expression shapes

## A single operation

`+ 2 3` is the smallest useful prefix expression: one operator, two operands. The pass pushes `3`, pushes `2`, and the `+` pops the left side `2` and the right side `3` and pushes `5`. Two operands, one operator, one answer.

## A chain

`- + 5 * + 1 2 4 3` is a chain of five operators and five operands. Read from the right, the innermost pair `1 2` is added first, then multiplied by `4`, then added to `5`, and finally the outermost `-` takes away `3`. The answer is `14`, and the work is the length of the string.

## A nested pair

`* + 2 3 4` is the lesson expression: a product whose left side is a sum and whose right side is the number four. The sum is reduced first because it sits deeper in the string, which is the shape a reader should learn to see at a glance.

## The shapes that show the order

- `- 7 4` gives three and `- 2 7` gives minus five, so the pop order is visible in the answer.
- `* 3 - 1 2` gives minus three, so a subtraction on the right side runs before the product.
- `/ 6 2` gives three, and a zero divisor is refused rather than guessed.

![Diagram: the three shapes](../diagrams/pe-shapes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A single operation"]
 A --> B["A chain"]
 B --> C["A nested pair"]
```

</details>

