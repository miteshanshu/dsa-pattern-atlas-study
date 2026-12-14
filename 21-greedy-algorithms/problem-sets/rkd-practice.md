# Practice

The row's own problem is Remove K Digits, which the row teaches through its own class and demo. The practice below is the same stack with the greedy pop on two problems where the pop rule changes slightly.

## 1081 Smallest Subsequence of Distinct Characters

Return the smallest subsequence of a string that contains every distinct character exactly once.

1. Record the last occurrence of every character, the previous row's table.
2. Keep a stack of chosen characters and a used table, so no character appears twice.
3. Pop the top while it is larger than the character being read and comes again later, then push the character.

This is the row's pop rule with a different condition: a digit could always be dropped when a smaller one followed, but a character can only be dropped if another copy of it comes later, or the answer would lose it.

[Hints and the solution](../solutions/smallest-subsequence-of-distinct-characters-1081.md)

## 1047 Remove All Adjacent Duplicates In String

Repeatedly remove adjacent equal characters until none are left.

1. Keep a stack of the result built so far.
2. A character equal to the top cancels it.
3. The stack is the string that survives every round.

This is the stack reading with the pop condition reduced to equality, and it shows that the structure is the stack rather than the comparison.

[Hints and the solution](../solutions/remove-all-adjacent-duplicates-in-string-1047.md)

## What the two add

Both are one pass with a stack and a rule for when to pop. Both are checked against a second reading: an exhaustive search over every subsequence for the first, and a rewrite-until-stable loop for the second.

![Diagram: the practice route](../diagrams/rkd-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One pass with a stack] --> B[1081 pops what comes again later]
    B --> C[1047 pops an equal neighbour]
    C --> D[Both checked by a second reading]
```

</details>
