[Queue](../README.md) | [Repository root](../../README.md)

# Practice: A Pillow and a CPU

## What the two problems ask

- 2582, Pass the Pillow, gives a line of `n` people and a number of seconds, and asks which person holds the pillow after that many passes, with the direction turning at both ends of the line.
- 1834, Single-Threaded CPU, gives tasks with an arrival time and a cost, and asks for the order a single-threaded CPU finishes them, taking the shortest available task at every moment it is free and breaking ties by the task's label.

Both are answered by replaying a clock over work, which is what this row teaches.

## Why they belong to this row

- In 2582 the replay has a fixed line, so the only state is the holder and the direction: the container the row teaches is not needed, and knowing why is the point.
- In 1834 the work arrives over time, so the choice has to be made again after every arrival, which is exactly where a priority queue earns its cost.
- Neither needs a sort of everything in hand, and neither can be answered by reading the input once, which is what makes them practice for a schedule rather than for a scan.

## How to approach 2582

- Start the holder at the first person and the direction at one.
- Before every step, test whether the next person is outside the line, and turn the direction if it is.
- Step once and count the second, until the seconds run out.
- Answer the holder, which is the person holding the pillow at the end.

## How to approach 1834

- Sort the task labels by arrival time, then by label, so the arrivals can be offered in order.
- Offer every task whose arrival has been reached, then take the smallest cost from the priority queue.
- Advance the clock by that task's cost and record its label, because a started task is never interrupted.
- When the priority queue is empty, jump the clock forward to the next arrival rather than ticking through the gap.

## What the tests check

- Both official examples of 2582, which answer 2 and 3.
- A line of two people in both directions, the end of a longer line, a turn at the end, and a line of a thousand people, which answer 2, 1, 5, 4 and 1.
- A line of one person and a time of zero, which are refused.
- Both official examples of 1834, which answer 0, 2, 3, 1 and 4, 3, 2, 0, 1.
- A tie on cost, tasks that arrive in order, a task that must not be interrupted, a short task that arrives first, and a long idle gap, which answer their orders.
- A null task list, an empty task list, a task of one number, a negative arrival, a cost of zero and a null task, all refused.

## What to say about the cost

- 2582 costs one step per second and holds two numbers, so it is linear in the time given.
- 1834 costs one logarithm step per offer and per poll, plus the sort of the labels by arrival.
- Neither reads the tasks twice, and neither keeps a table of every pair.

![Diagram: a pillow and a CPU, one clock](../diagrams/ts-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2582 passes a pillow"]
 A --> B["1834 picks the shortest"]
 B --> C["Both replay the clock"]
```

</details>
