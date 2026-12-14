[Backtracking](../README.md) | [Repository root](../../README.md)

# Practice set for Generate Parentheses

## The three problems

- LeetCode 1614, Maximum Nesting Depth of the Parentheses, easy. Read the text with one counter of open brackets, raise it on an opening bracket, lower it on a closing one, and answer the largest value it ever held. The other characters are ignored.
- LeetCode 921, Minimum Add to Make Parentheses Valid, medium. Read the text with one counter. A closing bracket with nothing open has to be added, and whatever is still open at the end has to be closed, so the answer is the sum of those two counts.
- LeetCode 1106, Parsing A Boolean Expression, hard. Read one value at a time. A letter is its own value, a not reads one inner value, and an and or an or reads the values inside its own brackets until the closing bracket. The bracket nesting is the only state the reader carries besides its position.

All three are free problems and none of them appears in either repository before this row.

## Why these three

The row's technique is two counters that decide what may be placed next. The depth problem reads the first counter as a maximum, the repair problem reads it as a cost, and the boolean problem reads the brackets as the shape of an expression that has to be evaluated. None of the three builds a string, and all three keep the same one number: how far inside the brackets the reader is.

![Diagram: Practice route](../diagrams/balanced-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1614 reads the deepest value"] --> B["921 reads the repair cost"]
 B --> C["1106 reads nested operators"]
 C --> D["Each keeps one nesting state"]
```

</details>

## What each solution keeps

The depth class keeps one counter and one maximum. The repair class keeps one counter and one count of what has to be added. The boolean class keeps its position in the text and reads a value per call, so the nesting is the recursion rather than an array.

## Honest limits

None of the three lists the strings of the row. The first two answer one number for a text that is given, and the third answers one value for an expression that is given. A reader who wants the walk that writes the strings has to read the lesson page and the ledger.

The hard pick fits weakly in one respect. The official limit for 1106 is twenty thousand characters, and an expression of nested nots of that length reaches a nesting depth of about six thousand six hundred, which is at the edge of a default Java stack. The recursive reader is kept because it mirrors the row, and a reader that keeps its own stack of brackets is the safe form at the full size. The tests use expressions of a few characters and never approach the limit.

Problem 301, Remove Invalid Parentheses, is the closest hard problem to this row and is not repeated here, because it is already the hard pick of the sixth lesson in this chapter. The other two are the picks that read the same counters as a measurement.
