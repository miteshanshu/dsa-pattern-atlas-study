[Stack](../README.md) | [Repository root](../../README.md)

# The lesson expression, one character at a time

## The script

Five characters: `a`, `+`, `b`, `*`, `c`. The output is built left to right, and the stack holds the operators that are waiting.

## One character at a time

- Character zero, `a`. It is an operand, so the output is `a`. The stack is empty.
- Character one, `+`. The stack is empty, so nothing pops. Push it. The stack is `+`.
- Character two, `b`. Operand, so the output is `ab`.
- Character three, `*`. The top is `+`, which is looser, so nothing pops. Push it. The stack is `+ *`, with the `*` on top.
- Character four, `c`. Operand, so the output is `abc`.
- The input ends, so the stack drains: the `*` goes out, then the `+`.

## What the ledger shows

- Five reads, one per character.
- Two pushes, one per operator, and no brackets to push.
- Two pops, both in the final drain, because no operator on the stack was ever looser than the one arriving.
- Nothing waiting at the end, because the drain empties the stack.
- The answer `abc*+`, which is the lesson's postfix form.

## The character worth noticing

The `*` is the only character that could have caused a pop and did not, and the reason is that the operator below it is looser. Had the expression been `a*b+c`, the `+` would have popped the `*` instead, and the answer would be `ab*c+`.

## Where the counts come from

The reads are the length. The pushes are the operators plus the opening brackets. The pops equal the pushes, because every operator is written exactly once and every bracket is thrown away exactly once. The waiting count is the difference between the two, which is zero only after the drain.

![Diagram: Five characters, two waits, two drains](../diagrams/pf-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Five characters"]
 A --> B["Two waits"]
 B --> C["Two drains"]
 C --> D["Gives abc*+"]
```

</details>

