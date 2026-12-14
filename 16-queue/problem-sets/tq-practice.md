[Queue](../README.md) | [Repository root](../../README.md)

# Practice: Two Stack Reductions

## How these were chosen

Both problems are free on LeetCode and neither had been used in either repository. Both are answered by one stack that pushes every value once and pops at most once, which is the same accounting the row's transfer relies on: the cost of the worst step is not the cost of the whole run.

The canonical two-stack queue problem, 232, is already solved in this repository's own problem sets, so this row does not spend a slot on it. The row's own lesson is the two-stack queue; these two problems practise the amortised argument underneath it.

## 1003. Check If Word Is Valid After Substitutions

A string of `a`, `b` and `c` is valid when it can be reduced to nothing by removing `abc` wherever it appears. The question is whether the given string is valid.

- The official examples answer true for `aabcbc` and for `abcabcababcc`, and false for `abccba`.
- A stack holds the letters that survived. Every letter is pushed, and when the top three read `abc` they come off together.
- Each letter is pushed once and popped at most once, so the whole check is linear even though a removal takes three pops.

Read the solution: [1003. Check If Word Is Valid After Substitutions](../solutions/check-if-word-is-valid-after-substitutions-1003.md).

## 2696. Minimum String Length After Removing Substrings

The same idea with two pairs instead of one triple: remove `AB` or `CD` wherever it appears, and answer the length of what is left.

- The official examples answer `2` for `ABFCACDB` and `5` for `ACBBD`.
- The stack holds the letters that survived, and a new letter either pairs with the top or joins it.
- The answer is the stack's size at the end, so nothing has to be counted twice.

Read the solution: [2696. Minimum String Length After Removing Substrings](../solutions/minimum-string-length-after-removing-substrings-2696.md).

## How to work them

Write down what the stack holds after each letter before writing the loop, and say which letters pair. Then run the official examples before the random cases. For both problems, state the once-per-letter argument out loud: it is the same sentence the two-stack queue needs.


![Diagram: two reductions, one accounting](../diagrams/tq-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1003 removes abc from the top"]
 A --> B["2696 removes AB and CD"]
 B --> C["Both push and pop once"]
```

</details>
