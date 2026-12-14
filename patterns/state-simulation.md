# Step-by-step state simulation

## Central idea

Represent everything needed to determine the next action, then apply the stated transition in order. Start with the rules before searching for a shortcut.

## Why it works

The state after k actions matches the specification after its first k actions. Applying the next specified transition preserves that invariant. Consuming an action index supplies a simple termination measure.

## Recognition clues

Commands, games, counters, machines and a process whose next state is determined by current state and current action.

## Preconditions

State must be sufficient. Define invalid commands, initial state and arithmetic policy. Update order matters when actions do not commute.

## Typical problem types

Energy counters, command processors and a baseline for deriving faster mathematical transformations.

## Template implementation

```java
  public static long energyAfter(String commands, long initial) {
    Objects.requireNonNull(commands, "commands");
    long energy = initial;
    for (int i = 0; i < commands.length(); i++) {
      char c = commands.charAt(i);
      if (c == '+') energy = Math.addExact(energy, 1);
      else if (c == '-') energy = Math.subtractExact(energy, 1);
      else throw new IllegalArgumentException("Expected + or -");
    }
    return energy;
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/SimulationPatterns.java). This class provides `SimulationPatterns.energyAfter`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

Energy 10 becomes 11, then 12, then 11 after the three commands.

## Step-by-step dry run

Read command 0 and apply its checked increment. Repeat for command 1. Apply the decrement for command 2. Return the final state.

## Pattern-specific diagram

![Diagram: state simulation](diagrams/state-simulation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["energy 10"] -->|plus| B["energy 11"]
 B -->|plus| C["energy 12"]
 C -->|minus| D["energy 11"]
```

</details>

[Editable source](diagrams/state-simulation.mmd).

## Complexity

O(n) time for n commands and O(1) auxiliary state in the counter example. Richer simulations may need a data structure whose storage grows.

## Common variants

Finite-state machines, cycle detection, direct formulas and event-driven updates.

## Common mistakes

Omitting a relevant state field, batching updates with different intermediate-overflow behaviour or simulating many cycles and claiming that proves an infinite property.

## Failure conditions

A state that forgets information needed by a later action is not sufficient. Very long repeated sequences may need a proven cycle or transformation shortcut.

## Alternative patterns

Derive a formula or cycle representation only after showing it preserves the required outcome and preconditions.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/add-digits.md). 

## Related patterns

[Direction as part of movement state](direction-simulation.md) | [Ordered event processing](event-processing.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
