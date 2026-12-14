[Patterns](../README.md) | [Repository root](../README.md)

# Queue Simulation

## Central idea and why it works

A simulation replays time in fixed steps over a line of waiting work. Each item in the line holds its own state, one pass of the line advances the item at the front by one step, and an item that is not finished goes to the back. Because the line gives out the oldest item first, the replay is fair in the only sense a simulation needs: everything waiting gets a turn before anything gets a second one.

The rules:

- Keep the state of every item outside the line, and let the line hold only the label that finds it.
- Take one item per pass and advance it by the step size, never by its whole remaining work.
- Send an unfinished item to the back, and record it as a requeue rather than as a new arrival.
- Stop when the line is empty, and read the clock from the work done rather than from the number of passes.

## Complexity and when to choose it

Each pass costs one dequeue, one advance and at most one enqueue, so a schedule costs one pass per slice of work. A job of `b` ticks under a quantum of `q` takes `ceil(b / q)` passes, and the whole schedule takes at most `n` passes plus the slices the work needs.

Choose it when the order of service is part of the question, when the answer is a finish order, a finish time or a count of turns, and when the work is small enough that a replay is cheaper than a formula. Choose a formula when the line never changes, as in a walk that turns at the ends, because then the replay is only a way of checking the formula.

## Template implementation

The row's engine: one pass of the line, which advances the front by a slice and sends the rest of the work to the back.

```java
        while (!line.isEmpty()) {
            int index = line.poll();
            stats.recordPoll();
            int slice = Math.min(quantum, remaining[index]);
            remaining[index] -= slice;
            ticks += slice;
            stats.recordTicks(slice);
            if (remaining[index] == 0) {
                order[done] = jobs[index].id();
                finish[done] = ticks;
                done++;
                stats.recordCompletion();
            } else {
                line.offer(index);
                stats.recordOffer(line.size());
                stats.recordRequeue();
            }
        }
```

## Where it goes wrong

- Advancing the item by its whole remaining work, which turns the simulation into a first-in first-out queue with no turns.
- Requeuing the item before recording its finish, so a finished job is served again.
- Counting the passes as the clock, which is only true when every slice is a whole quantum.
- Losing the remaining work of a requeued item, which finishes it early.
- Adding a new arrival to the front, which is the opposite of a line.


![Diagram: a line that replays the clock](diagrams/queue-simulation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Work waits in a line"]
 A --> B["One pass is one slice"]
 B --> C["The counters record it"]
```

</details>
