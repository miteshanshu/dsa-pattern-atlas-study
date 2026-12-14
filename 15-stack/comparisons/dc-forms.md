[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to decode

## The three forms

- Expand the innermost bracket, rebuild the string and start again, which is what a person does by hand and what costs the most reads.
- One stack pass with a frame per open bracket, which reads the input once.
- A recursive descent, where the call stack replaces the explicit one and a closing bracket returns from the call.

## On the lesson

- The rescan route reads ten characters on nine, because it walks back to the bracket and forward to the closing one.
- The stack pass reads nine, one per character, and makes two pushes and two pops.
- The recursive route reads nine as well, and it keeps the same frames, only in the call stack instead of a deque.

## What separates them

The rescan route is the definition written out: find a bracket, expand it, and look again, so its cost grows with the number of brackets because each expansion rebuilds the whole string. The stack pass never rebuilds, because each part is appended once to the part that is waiting for it.

The recursive route is the same algorithm with the frames hidden. It is shorter to write and easier to read when the grammar is small, and it costs one call per open bracket, which is a real limit on a deeply nested input.

## When each is the answer

- A short encoding, or a proof of the definition, where the rescan route is easiest to trust.
- A long encoding, where the single pass is the only route that stays linear.
- A grammar with several kinds of bracket or with operators, where the recursion makes the grammar visible.
- A language where the input arrives in pieces, where the explicit stack can be paused between pieces and the recursion cannot.

![Diagram: Three routes](../diagrams/dc-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Expand the innermost again"]
 A --> B["One stack pass"]
 B --> C["Recursive descent"]
```

</details>

