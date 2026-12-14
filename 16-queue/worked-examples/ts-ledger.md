[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Four Jobs, Eleven Ticks

## The script

Four jobs are ready at time zero, and the quantum is two ticks.

```
job  burst  priority
J0     5       3
J1     3       1
J2     1       2
J3     2       4
```

Both schedules are written down pass by pass, the counters are read from the run itself, and a replay that uses neither a line nor a heap runs beside them.

## The line, pass by pass

- Pass one takes J0 for two ticks, leaving three, so J0 goes to the back. The clock is at 2.
- Pass two takes J1 for two ticks, leaving one, so J1 goes to the back. The clock is at 4.
- Pass three takes J2 for one tick, which is all it needs, so J2 finishes at 5.
- Pass four takes J3 for two ticks, which is all it needs, so J3 finishes at 7.
- Pass five takes J0 for two ticks, leaving one, so J0 goes to the back again. The clock is at 9.
- Pass six takes J1 for one tick, which is all it needs, so J1 finishes at 10.
- Pass seven takes J0 for one tick, so J0 finishes at 11 and the line is empty.

The order is J2, J3, J1, J0 at ticks 5, 7, 10 and 11.

## The priority queue, job by job

- J1 has the smallest priority, so it runs from 0 to 3 and finishes at 3.
- J2 is next, so it runs from 3 to 4 and finishes at 4.
- J0 is next, so it runs from 4 to 9 and finishes at 9.
- J3 is last, so it runs from 9 to 11 and finishes at 11.

The order is J1, J2, J0, J3 at ticks 3, 4, 9 and 11.

## What the counters say

- The line reads eleven ticks, seven offers, seven polls, three requeues, four completions and a peak of four.
- The priority queue reads eleven ticks, four offers, four polls, no requeues, four completions and a peak of four.
- The offers of the line are its four jobs plus its three requeues, and its polls are its four completions plus the same three requeues.
- Both replays agree with the run on every finish time.

## The waiting times

- The line's jobs wait six, seven, four and five ticks, twenty-two in total.
- The priority order's jobs wait four, none, three and nine ticks, sixteen in total.
- Both schedules finish the last job at eleven, because the work is the same eleven ticks either way.

The line spreads the waiting out and the priority order concentrates it, which is the whole difference between fairness and urgency.

## The two problems, traced

The first problem passes a pillow along a line and turns at the ends.

- On a line of four people the pillow is at the second person after five seconds, having walked to the fourth and one step back.
- On a line of three the pillow is at the third person after two seconds, having walked straight to the end.

The second problem runs tasks on a single-threaded CPU that always takes the shortest available task.

- On the first official tasks the CPU takes task 0, then task 2 because it is shorter than task 1, then task 3, then task 1, so the order is 0, 2, 3, 1.
- On the second the five tasks all arrive at once and are taken by cost, so the order is 4, 3, 2, 0, 1.

![Diagram: four jobs, eleven ticks, two orders](../diagrams/ts-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Bursts five three one two"]
 A --> B["Round robin ends at eleven"]
 B --> C["Priority ends at eleven"]
```

</details>
