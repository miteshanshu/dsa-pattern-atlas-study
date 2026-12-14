[Stack](../README.md) | [Repository root](../../README.md)

# The lesson expression, one character at a time

## The script

Five characters: `2`, `3`, `+`, `4`, `*`. The stack holds the values that have been read and not yet used, and the answer is the single value left at the end.

## One character at a time

- Character zero, `2`. A value, so it is pushed. The stack is `2`.
- Character one, `3`. Pushed above it. The stack is `2 3`.
- Character two, `+`. It pops the `3` as the right operand and the `2` as the left, adds them and pushes `5`. The stack is `5`.
- Character three, `4`. Pushed. The stack is `5 4`.
- Character four, `*`. It pops the `4` and the `5`, multiplies them and pushes `20`. The stack is `20`.

## What the ledger shows

- Five reads, one per character.
- Five pushes: three digits and two computed results.
- Four pops, two per operator.
- One value waiting at the end, which is the answer twenty.

## The character worth noticing

The `+` is the only character that changes the height of the stack downwards, and it does so after the two values it needs are already there. That is the whole difference from the infix rows: the operator never waits, because its operands are always behind it.

## Where the counts come from

The reads are the length. The pushes equal the reads, because every character pushes exactly one value. The pops are twice the operators, and the waiting count is the pushes minus the pops, which is one for a valid expression.

![Diagram: Five characters, five pushes, four pops](../diagrams/ev-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Five characters"]
 A --> B["Five pushes"]
 B --> C["Four pops"]
 C --> D["Gives 20"]
```

</details>

