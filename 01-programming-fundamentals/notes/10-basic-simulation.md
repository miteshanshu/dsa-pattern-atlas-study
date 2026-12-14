# Basic Simulation

Simulation follows the rules in the order they happen. The important design choice is the state, followed by the exact meaning of one transition.

## Why this concept exists

A direct simulator is often the best correctness baseline. Direction simulation adds orientation to position. Event processing jumps between meaningful changes rather than pretending that every clock tick needs an operation.

## Prerequisites

Understand conditions, loops and method contracts. Direction values use arithmetic modulo four.

## Mapped techniques and recognition

### Step-by-Step State Updates

Store the minimum state that makes the next action unambiguous. For energy commands, one long is enough. Apply one checked increment or decrement per command. See the [step-by-step state updates guide](../../patterns/state-simulation.md).

### Direction Simulation

A robot needs x, y and orientation. Turning changes only orientation. Moving uses the current direction's vector. `walk` returns one block's final state; it does not by itself answer an infinite-motion question. See the [direction simulation guide](../../patterns/direction-simulation.md).

### Event Processing

Order timestamped events, define how ties are handled, then apply the event transition. `balanceAfter` copies and stably sorts events, preserving input order for equal timestamps. That tie rule matters for checked intermediate arithmetic. See the [event processing guide](../../patterns/event-processing.md).

## Visual explanation

![Diagram: 10 basic simulation](../diagrams/10-basic-simulation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["start (0, 0), direction North"] --> B["G: add vector (0, 1)"]
 B --> C["state (0, 1), North"]
 C --> D["L: rotate direction, no movement"]
 D --> E["state (0, 1), West"]
 E --> F["Return one-block state only"]
```

</details>

[Editable diagram](../diagrams/10-basic-simulation.mmd).

## Step-by-step dry run

For `GL`, the robot starts at (0,0,N), moves to (0,1,N), then turns to (0,1,W). For initial balance 10 and events (time 9, delta -2) and (time 1, delta +5), processing in timestamp order gives 15 and then 13.

## Baseline, optimisation and alternatives

A clock-tick simulation visits every time unit and checks whether something happens. Sorting E events and applying only those events is preferable when the timeline is large and state changes only at known events. It is not valid if unmodelled continuous changes occur between events. A formula can replace repeated steps only when it preserves the required state and intermediate semantics.

## Why it works

After processing k commands, the stored state equals the state obtained from the first k specified actions. The next transition applies exactly the next rule. For events, the same invariant is defined over the sorted event prefix, including the documented tie order.

## Java implementation

[SimulationPatterns.java](../src/main/java/atlas/basics/SimulationPatterns.java) contains energy updates, one-block walking and ordered events. It copies the event list so sorting does not reorder the caller's data.

Build and test from the repository root with `mvn -pl 01-programming-fundamentals test`. The classes are independent of the notes; JUnit examples provide executable input and expected output.

## Complexity

One-block walking and energy simulation are O(n) time and O(1) auxiliary state. Sorting E events takes O(E log E) time; the copied list and sort workspace use O(E) additional storage. A tick-based simulation instead depends on the length of the simulated timeline.

## Edge cases

Check no commands, four turns, only movement, invalid commands and arithmetic overflow. Check events already sorted, reverse-sorted and tied. With a maximum initial long, applying +1 then -1 throws even though a regrouped final expression might fit.

## Common mistakes and failure conditions

Do not omit orientation from robot state. Do not move during a turn. Do not invent a tie-break rule after seeing a convenient answer. Do not claim a finite simulation proves bounded motion for infinitely repeated commands without a cycle or transformation argument.

## Practice

[Robot Bounded In Circle](../../problem-sets/robot-bounded.md) uses a four-block argument. [Add Digits](../../problem-sets/add-digits.md) starts with simulation and derives a shortcut.

Each linked problem has increasing hints and a separate original solution explanation. The topic README groups the verified references by difficulty.

## Revision notes

Keep every state field needed by the next transition. Define event and tie order. A finite simulation needs a proof before it answers an infinite-process question.

## Interview questions

1. Which state fields are necessary to determine the next transition?
2. When can event processing replace every-tick simulation safely?

## Related concepts

[Nested Loops](09-nested-loops.md)

[Parent topic](../README.md) | [Repository root](../../README.md)
