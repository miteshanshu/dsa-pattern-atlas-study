[Stack](../README.md) | [Repository root](../../README.md)

# The lesson expression, one character at a time

## The script

Five characters: `a`, `+`, `b`, `*`, `c`, read from the right. The working string is built in the order the operators are written, and one reversal at the end turns it into the answer.

## One character at a time

- Character four, `c`. It is an operand, so the working string is `c`. The stack is empty.
- Character three, `*`. The stack is empty, so nothing pops. Push it. The stack is `*`.
- Character two, `b`. Operand, so the working string is `c b`.
- Character one, `+`. The top is `*`, which is tighter, so it does not pop: the `+` is looser and belongs outside. Push it. The stack is `* +` with the `+` on top.
- Character zero, `a`. Operand, so the working string is `c b a`.
- The input ends, so the stack drains: the `+` goes out, then the `*`.

## What the ledger shows

- Five reads, one per character.
- Two pushes, one per operator, and no brackets to mark.
- Two pops, both in the final drain, because no operator on the stack was strictly tighter than the one arriving.
- Nothing waiting at the end, because the drain empties the stack.
- The working string `c b a + *` reversed into `+ a * b c`, which is the lesson's prefix form.

## The character worth noticing

The `+` is the character that decides the shape. It is looser than the `*` on top, so it waits above it instead of popping it. In `a-b-c` the equal minus does the same: the left minus sits above the right one without popping, which is why the answer is `--abc` and not `-a-bc`.

## Where the counts come from

The reads are the length. The pushes are the operators plus the closing brackets. The pops equal the pushes, because every operator is written exactly once and every marker is dropped exactly once. The waiting count is the difference between the two, which is zero only after the drain.

![Diagram: Five characters, two waits, two drains](../diagrams/ost-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Five characters"]
 A --> B["Two waits"]
 B --> C["Two drains"]
 C --> D["Gives +a*bc"]
```

</details>

