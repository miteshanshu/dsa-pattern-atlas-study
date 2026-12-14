[Stack](../README.md) | [Repository root](../../README.md)

# Asteroid Collision

## The row and what it asks

The fourteenth row spent a budget on digits and chose what to keep. This row simulates a process instead: asteroids in a row, each with a size and a direction, positive moving right and negative moving left, all at the same speed. When two meet, the smaller one is destroyed and an equal pair destroys both, and the question is the state that survives.

The row's mapped technique is Stack Simulation, and that label had no guide before this row, so this row creates [Stack Simulation](../../patterns/stack-simulation.md) with its own diagram.

## Why only one kind of pair can ever meet

Two asteroids that both move right never meet, because the one behind is no faster. Two that both move left never meet either, for the same reason. A left mover in front of a right mover is moving away from it. The only pair that can ever collide is a right mover with a left mover somewhere behind it, which is why the whole problem is about one direction of travel.

That single fact is the invariant of the pass. A right mover waits, because only a later left mover can reach it, and a left mover that arrives has to settle accounts with the right movers standing in front of it, newest first.

## Why a stack holds the waiters

The right movers that are still standing form a stack, and the newest one is on top, which is exactly the one a left mover meets first. So the arriving left mover compares itself with the top and nothing else, and it repeats until the top is gone, the top is larger, or the stack runs out of right movers.

When the arriving asteroid is bigger, the top is destroyed and popped, and the arrival keeps going. When the two are equal, both go, and the arrival stops existing. When the top is bigger, only the arrival dies, and the stack is untouched. A left mover that outlives every right mover is pushed, and it then waits for nothing, because nothing behind it can ever catch it.

## What the row counts

- One read per asteroid, which is all the pass needs to see the array.
- One push per asteroid that enters the stack, whether it later survives or is popped.
- One pop per right mover destroyed by a bigger left mover.
- The destroyed count, which is two when the sizes are equal and one otherwise.

On the lesson the pops are zero, which is the part worth noticing: nothing was bigger than the ten, so the ten stayed and the left mover died without a pop.

## The lesson asteroids

Three asteroids: five right, ten right, five left.

- The five and the ten are both pushed, so two pushes and two reads by then.
- The left five meets the ten, which is bigger, so the arrival is destroyed and nothing is popped.
- The stack is five, ten, and the third read closes the pass.

Four reads, two pushes, no pops, one destroyed, two waiting, against six reads for the route that rescans pairs from the left. The equal case, eight right and eight left, keeps nothing at all, and the small case, one right and five left, keeps only the left mover.

## What the answer has to keep true

- Both routes agree on the lesson and on every random row.
- Two right movers, or two left movers, never destroy each other.
- Every asteroid is either kept or destroyed exactly once.
- The kept length equals the pushes minus the pops.

## Where this goes next

The next rows parse strings with a stack, where the stack holds what has been read so far rather than what is still waiting. The practice problems here count a run of letters and count a folder depth, and both are the same simulation with a smaller state.

![Diagram: The stack keeps the right movers](../diagrams/15-asteroid-collision.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A right mover waits"]
 A --> B["A left mover arrives"]
 B --> C["Sizes decide the pair"]
 C --> D["The stack keeps the rest"]
```

</details>

