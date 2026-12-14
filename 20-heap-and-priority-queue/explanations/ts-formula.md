[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Reading the answer off the counts

## The shape is decided by the largest count

Take the task that appears most often and call its count c. Between any two of its copies there must be n intervals of something else, so the copies alone force a block of c copies separated by n gaps, and the last copy needs no gap after it: (c - 1) times (n + 1) intervals, plus one for the final copy.

Every other task goes into those gaps, one per gap, and a task that has exactly c copies cannot go into a gap that already holds one, because it needs a gap of its own. So the number of tasks that share the largest count is added on at the end. That is the whole formula: (c - 1) times (n + 1) plus the number of tasks with count c.

## Why the task total is the floor

When the tasks are spread out enough, the gaps are not all used and the block is smaller than the number of tasks. Nothing can be finished in fewer intervals than there are tasks, so the answer is the larger of the block and the task total. The floor never binds when one task is heavy, and it always binds when the tasks are varied: five distinct tasks with a cooldown of a hundred need five intervals, not a block of a hundred and one.

## The lesson runs by hand

For AAABBB with a cooldown of two, the largest count is three and two tasks share it, so the block is two times three plus two, which is eight, and the six tasks do not raise it. For AAABBB with a cooldown of three the block is two times four plus two, ten. For AAAAA with a cooldown of two the largest count is five, one task shares it, so the block is four times three plus one, thirteen, while the task total is five and does not bind.

![Diagram: the block, the tasks that share it and the floor](../diagrams/ts-formula.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count the tasks] --> B[Find the largest count]
  B[Find the largest count] --> C[Block is that count minus one times n plus one]
  C[Block is that count minus one times n plus one] --> D[Add the tasks that share the largest count]
  D[Add the tasks that share the largest count] --> E[Never fewer than the task total]
```

</details>

## Where to read next

- [Why the cooldown queue replaces the hold](ts-queue.md)
- [Heap and queue, formula or a scan](../comparisons/ts-forms.md)
- [The row that teaches the reading](../notes/16-task-scheduler.md)
