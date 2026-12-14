[Queue](../README.md) | [Repository root](../../README.md)

# Task Scheduling

## The row and what it asks

Every row in this chapter so far has put work into a line and taken it out. This row asks a different question about the same line: given a set of jobs and a clock, in what order do they finish, and when does each one end. The line is still the engine, but the answer is a schedule rather than a value.

The row teaches the two ways a scheduler chooses what runs next. A plain line with a quantum serves the oldest waiting job for a fixed number of ticks and sends the rest of its work to the back, which is fair and easy to explain. A priority queue serves the most urgent job first, whatever its arrival order was, which needs a key and a container that finds the smallest key cheaply.

## The guides this row creates

Neither technique had a guide, so this row creates two: [Queue Simulation](../../patterns/queue-simulation.md) for the line that replays the clock one slice at a time, and [Priority Queue](../../patterns/priority-queue.md) for an order that is a key rather than an arrival.

## The two forms and their rules

- The line form: keep each job's remaining work outside the line, take the oldest job, run it for one quantum, and send what is left to the back.
- The priority form: keep the jobs in a heap keyed by priority, take the smallest key, and break a tie by the label so equal keys leave in a known order.
- Both count the clock in ticks of work rather than in passes, so the total is the same however the work is split.

The two forms answer different questions about the same jobs: the line answers who waited least, and the priority order answers who mattered most.

## The lesson

Four jobs, all ready at time zero, run with a quantum of two ticks.

```
job  burst  priority
J0     5       3
J1     3       1
J2     1       2
J3     2       4
```

- The line finishes them in the order J2, J3, J1, J0, at ticks 5, 7, 10 and 11.
- The priority queue finishes them in the order J1, J2, J0, J3, at ticks 3, 4, 9 and 11.
- Both end at tick 11, which is the eleven ticks of work the four jobs hold between them.
- The line reads seven offers, seven polls, three requeues, four completions and a peak line of four.
- The priority queue reads four offers, four polls, no requeues, four completions and a peak of four.

The first job to finish is the shortest one in both schedules, and the last one differs: the line ends on the longest job because it keeps returning to it, and the priority order ends on the least urgent job because it saves it for last.

## Three more schedules, and what they show

- A quantum longer than every burst gives the line the order J0, J1, J2, J3 at ticks 5, 8, 9 and 11, which is a plain first-in first-out run with no turns at all.
- A quantum of one over two jobs of two ticks each gives four passes, and the finish times agree with the replay done on a plain list.
- Three jobs with the same priority leave in label order, which shows that a tie has to be decided by something fixed rather than by the heap's own arrangement.

The first shows that the quantum is the whole difference between a fair schedule and a queue, and the third shows that a priority queue needs a second key to be predictable.

## What the answer has to keep true

- Every job finishes once, and the ticks in the schedule equal the total burst of the jobs, whatever the order.
- A finish time is never smaller than the burst of the job that finished, and never larger than the makespan.
- The line's offers are the jobs plus the requeues, and its polls are the completions plus the requeues.
- The priority order agrees with a scan that finds the smallest key by hand, and the line agrees with a replay on a plain list, on a hundred and fifty random sets of jobs.

## Where this goes next

The next row keeps the queue and adds a weight of zero or one to each road, so the same walk has to decide whether a step is free before it decides where the step goes.

![Diagram: four jobs, two orders, one total](../diagrams/17-task-scheduling.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Four jobs wait in a line"]
 A --> B["Each one takes a turn"]
 B --> C["The order changes the finish"]
```

</details>
