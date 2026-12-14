[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to get the prefix form

## The forms

- A right to left stack pass, where the comparison is flipped from the postfix rule and the answer is the working string reversed.
- A recursive descent that parses the expression and writes each operator in front of its two sides.
- A two step route: convert to postfix with the previous row's pass, then reverse the string.

## On the lesson

- The right to left pass reads five characters, makes two pushes and two pops, and keeps at most two operators waiting.
- The recursive descent reads the same five characters, keeps no explicit stack, and writes each operator when its own level of precedence finishes.
- The two step route reads five characters in the postfix pass and then one more pass to reverse the six character result.

## What separates them

The right to left pass keeps the whole rule in one comparison inside the loop, which is why the flip from the postfix rule is visible in a single line. The recursive descent keeps the precedence in the shape of the code instead of a table, so there is no stack to reason about and no reversal at the end.

The two step route is the one to reach for when a postfix pass already exists, because prefix is postfix reversed and nothing else has to change. Its cost is an extra pass and a second string, and its risk is forgetting that the reversal is what makes it correct.

## When each is the answer

- The right to left pass when the input is a flat string and the rule should be visible.
- The recursive descent when the grammar has several levels and the code should read like the grammar.
- The two step route when a postfix conversion is already written and trusted.
- A real parser when the grammar has alternatives, functions or types, where none of these routes is enough.

![Diagram: Three routes, one order](../diagrams/ost-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Right to left stack"]
 A --> B["Recursive descent"]
 B --> C["Both give one order"]
```

</details>

