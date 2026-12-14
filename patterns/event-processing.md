# Ordered event processing

## Central idea

Process meaningful changes rather than every unit of clock time. Define event order, including ties, before applying updates.

## Why it works

If nothing changes between events, skipping those gaps preserves the state. Sorting events produces the required chronological sequence, then the usual processed-prefix invariant applies.

## Recognition clues

Timestamped changes, sparse activity over a huge timeline and schedules where only arrivals or departures change the result.

## Preconditions

State changes only at the represented events, or continuous changes are handled explicitly. Tie ordering must match the problem, especially for noncommuting or checked updates.

## Typical problem types

Balance changes, arrival/departure streams and later sweep-line algorithms.

## Template implementation

```java
  public static long balanceAfter(List<Event> events, long initial) {
    Objects.requireNonNull(events, "events");
    List<Event> ordered = new ArrayList<>(events);
    for (Event e : ordered) Objects.requireNonNull(e, "event");
    ordered.sort(Comparator.comparingLong(Event::time));
    long balance = initial;
    for (Event e : ordered) balance = Math.addExact(balance, e.delta());
    return balance;
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/SimulationPatterns.java). This class provides `SimulationPatterns.balanceAfter`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

Events at time 9 with delta -2 and time 1 with delta +5 become time order +5 then -2, taking balance 10 to 15 to 13.

## Step-by-step dry run

Copy the list, stable-sort by timestamp, then apply each delta with checked addition. Equal timestamps retain input order under this implementation's documented rule.

## Pattern-specific diagram

![Diagram: event processing](diagrams/event-processing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input order: time 9 -2, time 1 +5"] --> B["Stable sort by time"]
 B --> C["Initial balance 10"]
 C --> D["time 1: balance 15"]
 D --> E["time 9: balance 13"]
```

</details>

[Editable source](diagrams/event-processing.mmd).

## Complexity

O(E log E) worst-case time for E events and O(E) additional storage for the copy and sorting. A preordered stream could avoid sorting.

## Common variants

Priority queues for dynamically arriving events, batching simultaneous events and sweep-line active structures.

## Common mistakes

Inventing a tie rule, sorting the caller's list unexpectedly or iterating every timestamp when only a few events matter.

## Failure conditions

Skipping gaps is invalid when unmodelled changes happen between events. Regrouping deltas can also change checked intermediate-overflow behaviour.

## Alternative patterns

Use tick simulation for genuinely per-tick transitions, or a priority queue when future events are generated during processing.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/highest-altitude.md). 

## Related patterns

[Step-by-step state simulation](state-simulation.md) | [Arithmetic with an explicit overflow policy](checked-arithmetic.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
