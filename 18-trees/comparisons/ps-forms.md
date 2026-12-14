[Trees](../README.md) | [Repository root](../../README.md)

# Recursion, one stack, two stacks

## One order, three engines

All three answer the same list, and the differences are in the container and in what the walk has to remember.

| Question | Recursion | One stack | Two stacks |
| --- | --- | --- | --- |
| What it remembers | Frames and position | A node and an expanded flag | Two arrays |
| Pushes on the lesson | Six calls | Twelve | Six and six |
| Largest container | Depth three | Five entries | Two nodes |
| What breaks it | A long chain | A missing flag | A swapped push |

## Reading the table on the lesson tree

The six-node tree answers `4 5 2 6 3 1` three times. The recursion reaches a depth of three, the one-stack form pushes twelve times because every node is pushed twice, and the two-stack form pushes six on each stack but never holds more than two.

The counters show the trade. The one-stack form pays double pushes to keep one container. The two-stack form pays a second container to avoid the flag. The recursion pays nothing extra but is bounded by the call stack.

## Which one to write

Write the recursion unless the tree may be deep. Write the two-stack form when the code has to be short and obviously correct. Write the one-stack form when a second container is expensive or when the walk has to be bounded in memory.

## Where it goes wrong

- Comparing the three by order alone, which hides a walk that pushes a node twice and records it once by accident.
- Assuming the two-stack form is linear in pushes, when it is linear in nodes but with two arrays.
- Assuming the one-stack form is cheaper, when it pushes every node twice.

![Diagram: three engines, one order](../diagrams/ps-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One order, three engines] --> B[The recursion uses frames]
  B --> C[One stack marks a node expanded]
  C --> D[Two stacks reverse a walk]
  D --> E[All three record a node after its children]
```

</details>
