[Stack](../README.md) | [Repository root](../../README.md)

# The lesson string, character by character

## The eight characters

The lesson is open round, open square, open curly, close curly, close square, close round, open round, close round. Every step below is the output of the demo.

![Diagram: Eight characters](../diagrams/sm-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Eight characters"]
 A --> B["Four pushes, four pops"]
 B --> C["Depth three at the middle"]
 C --> D["Four pairs, innermost first"]
```

</details>

## One character at a time

- Index zero, open round. Pushed, so the stack holds zero and the depth is one.
- Index one, open square. Pushed, depth two.
- Index two, open curly. Pushed, depth three.
- Index three, close curly. The top is the curly at index two, so it matches, pops, and the pair is recorded as two and three.
- Index four, close square. The top is the square at index one, so it matches, pops, and the pair is one and four.
- Index five, close round. The top is the round at index zero, so it matches, pops, and the pair is zero and five.
- Index six, open round. Pushed, depth one again, because the stack was emptied by the previous three closers.
- Index seven, close round. Matches the top at index six, pops, and the pair is six and seven.

The stack is empty at the end, so the string balances. There were four pushes and four pops, the depth reached three at the middle, and the pairs are two and three, one and four, zero and five, six and seven, in the order the closers arrived.

## What the same pass does on a broken string

- Open round, open square, close round, close square. The first three characters push two openers, and the close round at index two finds the square on top, so the pass stops with the verdict wrong type, the position two and two openers left.
- Open round, open round, close round. Two pushes and one pop leave one opener on the stack, so the pass ends with the verdict openers left open and the count one.
- A single close round. The stack is empty, so the pass stops at index zero with the verdict closer with nothing open.

## Depth on two strings of the same length

- Three nested pairs, six characters, depth three, because every opener is still open when the next one arrives.
- Three pairs in a row, six characters, depth one, because each pair is closed before the next one opens.
- Both balance, both make three pushes and three pops, and only the depth tells them apart.

## What the numbers say

The pass is one read per character, one push per opener and one pop per closer, so its cost is the length of the string and its memory is the deepest nesting. Nothing in it depends on the number of bracket types, which is why the same code answers for two types, three types or thirty.
