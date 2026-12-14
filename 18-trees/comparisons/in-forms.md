[Trees](../README.md) | [Repository root](../../README.md)

# Recursion, stack and threads

## One order, three engines

All three answer the same list. They differ in where the pending nodes live and in what they leave behind.

| Question | Recursion | Stack | Threads |
| --- | --- | --- | --- |
| Where pending nodes live | Call frames | One array | The tree's empty references |
| Extra space | The tree's height | The tree's height | Two references |
| What it changes | Nothing | Nothing | Two references, restored |
| What breaks it | A long chain | A missed descent | A thread left in place |

## Reading the table on the lesson tree

The six-node tree answers `4 2 5 1 3 6` three times. The recursion reaches a depth of three, the stack holds at most three nodes, and Morris makes two threads and removes both. The first two engines pay space proportional to the height; the third pays two references whatever the tree looks like.

The difference that matters is what each one leaves behind. The recursion and the stack leave the tree exactly as they found it. Morris changes the tree while it runs, so a walk that is interrupted leaves a thread, and a thread left in place turns a later walk into a loop. That is why the removal is written before the recording, not after.

## Which one to write

Write the recursion for the shortest code. Write the stack when the walk has to pause or hand out one value at a time, which is what an iterator needs. Write Morris when the space is the constraint and the walk can be finished in one go.

## Where it goes wrong

- Comparing the three by order alone and never checking that Morris left the tree unchanged.
- Assuming Morris is always better, when it is slower and riskier for a tree that has to stay untouched.
- Assuming the stack form is always safe, when its array is as long as the tree is tall.

![Diagram: three engines, one order](../diagrams/in-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One order, three engines] --> B[The recursion uses call frames]
  B --> C[The stack uses one array]
  C --> D[The threads borrow empty references]
  D --> E[Only the threads need no extra space]
```

</details>
