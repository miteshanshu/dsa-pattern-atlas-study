[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to write a pop

## The same call, three shapes

A pop removes the top and returns it, and there is nothing to decide about that. What has to be decided is what happens when the stack is empty, and the three shapes below are the three answers the chapter uses. They agree on every stack that holds something and differ only on the empty one.

![Diagram: Three ways to write it](../diagrams/ls-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three ways to write it"]
 A --> B["Throw on empty"]
 B --> C["Return a sentinel"]
 C --> D["Peek then pop"]
 D --> E["The guard is the difference"]
```

</details>

## Throw on empty

The compiled stack's pop throws when the size is zero. The caller is responsible for checking the size, and a pop on an empty stack is treated as a bug rather than as data.

- It costs nothing when the stack is not empty, because the check is one comparison.
- It makes the empty case impossible to ignore, since the exception ends the call.
- It is wrong for input that may legitimately ask for too much, because a stream of operations should not crash the program that reads it.

## Return a sentinel

The script replay checks the size and records a sentinel when there is nothing to answer. The caller can then compare against the sentinel and continue.

- It never throws, so a script with a pop too many is answered rather than refused.
- It needs a value that cannot be a real answer. The lesson uses the smallest int, and the printed form writes none so the sentinel is never mistaken for a value.
- It is wrong when the sentinel could be a real value, which is why the choice of sentinel has to be documented rather than guessed.

## Peek then pop

The third shape is two calls: check the size, peek at the top, then pop it. It is what a solution uses when it has to compare before deciding, and the comparison and the removal are separate steps.

- It reads the top twice, once in the peek and once in the pop, which is one extra read per removal.
- It is the only shape that lets a decision sit between the look and the removal.
- It is wrong if the peek and the pop are not on the same stack state, which happens if something else pushes in between.

## How to choose

- Use the throwing form in a class whose callers are code that can check the size first.
- Use the sentinel form where the operations are data, as in a script, a stream, or a test that replays a recorded sequence.
- Use the peek then pop shape where the value has to be inspected before it is removed, and keep the two calls adjacent.
- Never use a form that answers a value which was never pushed. That is what reading a slot past the size does, and it is the one failure that looks like a correct answer.
