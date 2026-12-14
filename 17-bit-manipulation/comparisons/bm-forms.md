[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Three Ways to Read the Same Bits

## The table

- Four rows of two bits, and one column per operation, written out by hand.
- It costs nothing to compute and answers the rule rather than a value.
- It is what a reader checks an operator against when the operator surprises them.
- This is the form the lesson's page uses, and the one that makes the other two provable.

## The operator

- `&`, `|` and `^` applied to the whole value, and `~` with a mask.
- It costs one machine instruction per operation, whatever the width.
- It answers a value, not a rule, so it says nothing about why the answer is what it is.
- This is the form to submit, and the one every later row in this chapter builds on.

## The per-bit walk

- Read each position of both operands and decide that position from the table.
- It costs the width per operation, which is slower and exact.
- It answers the same value as the operator and shows the bits being decided one at a time.
- This is the form the tests use as the oracle, because it cannot borrow the operator's mistakes.

## Which is which

- The table answers what an operation means.
- The operator answers what it gives, in one instruction.
- The per-bit walk answers both, slowly, which is why it is a check rather than a solution.

## What all three keep

All three agree on every pair of bits and on every value the chapter uses. On the lesson the chain of four operations gives `12 8 11 14 1`, and the per-bit walk gives the same five results.

![Diagram: the table, the operator, the per-bit walk](../diagrams/bm-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Write the table"]
 A --> B["Apply the operator"]
 B --> C["Read the bits one by one"]
```

</details>
