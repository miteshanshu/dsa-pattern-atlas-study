# Direction as part of movement state

## Central idea

Store orientation along with position. A turn updates orientation, while a forward move applies the vector associated with the current orientation.

## Why it works

Numbering directions cyclically makes turns modular updates. The displacement vector then follows directly from the current direction. Position alone cannot determine the next forward transition.

## Recognition clues

Robot movement, grid walkers, rotations and instruction strings using turns and forward steps.

## Preconditions

Define the coordinate convention and direction order. Here 0=N, 1=E, 2=S, 3=W, with north increasing y.

## Typical problem types

One-block robot movement and the foundation for reasoning about repeated movement blocks.

## Template implementation

```java
  public static Position walk(String commands) {
    Objects.requireNonNull(commands, "commands");
    int x = 0, y = 0, direction = 0;
    int[][] delta = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
    for (int i = 0; i < commands.length(); i++) {
      switch (commands.charAt(i)) {
        case 'L' -> direction = (direction + 3) % 4;
        case 'R' -> direction = (direction + 1) % 4;
        case 'G' -> {
          x += delta[direction][0];
          y += delta[direction][1];
        }
        default -> throw new IllegalArgumentException("Expected G, L or R");
      }
    }
    return new Position(x, y, direction);
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/SimulationPatterns.java). This class provides `SimulationPatterns.walk`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

GL moves from (0,0,N) to (0,1,N), then turns to (0,1,W).

## Step-by-step dry run

G adds vector (0,1). L changes direction from 0 to 3 using addition by 3 modulo 4. It does not alter x or y.

## Pattern-specific diagram

![Diagram: direction simulation](diagrams/direction-simulation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["(0,0), North"] -->|G| B["(0,1), North"]
 B -->|L| C["(0,1), West"]
 C --> D["Orientation changes; position stays"]
```

</details>

[Editable source](diagrams/direction-simulation.mmd).

## Complexity

O(n) time for n commands and O(1) auxiliary state. A returned position record has fixed size.

## Common variants

Clockwise or anticlockwise direction numbering, absolute movement commands and composing an entire block as a rotation plus displacement.

## Common mistakes

Moving during a turn, choosing inconsistent axis signs or forgetting that the final direction matters for the next repeated block.

## Failure conditions

One-block final position alone does not establish boundedness of an infinitely repeated process. Obstacles or orientation-dependent costs may require additional state.

## Alternative patterns

Use graph search for choosing a path; direct simulation follows a path that is already specified.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/robot-bounded.md). 

## Related patterns

[Step-by-step state simulation](state-simulation.md) | [Ordered event processing](event-processing.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
