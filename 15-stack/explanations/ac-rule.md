[Stack](../README.md) | [Repository root](../../README.md)

# The rule that settles a collision

## The invariant

The stack holds the asteroids that are still standing, in order, with the right movers that a later left mover could still reach. Nothing in the stack can collide with anything else in the stack, because every pair inside it is either two right movers or a left mover that has already settled.

## The loop

For each asteroid:

- Read it.
- While it is negative, the stack is not empty and the top is positive, compare the two.
- If the top is smaller in size, pop it and keep going.
- If the two are equal, pop the top and stop, because the arrival dies too.
- If the top is larger, stop, because the arrival dies and the stack stays as it was.
- If the arrival is still alive, push it.

The comparison is only entered for a negative arrival, which is the whole reason the pass is linear: a positive never looks at the stack at all.

## Why the newest right mover is the right one to compare

A left mover travels left, so it meets the right movers in the reverse of their order. The newest right mover is the closest, so it is the first to be met, and the stack's top is exactly that one. Nothing deeper in the stack can be reached before the top is settled.

## Why a bigger right mover ends the arrival

If the top is larger than the arrival, the arrival is destroyed and never reaches the asteroids behind it. There is nothing left to compare, so the pass stops, and the stack is exactly what it was before the arrival.

## Why an equal pair removes both

Neither survives a collision of equal size, so the top is popped and the arrival is not pushed. That is the one case where a pop and a destroyed count of two happen together.

## Why a survivor is pushed even when it is negative

A left mover that outlives every right mover in front of it has nothing left to fear: everything behind it either moves the same way or moves away. Pushing it keeps the stack equal to the survivors so far, which is what the answer asks for.

## What the rule cannot do

It gives the final state, not the order of the collisions. A question that asks how many collisions happened, or which asteroids met first, needs the pairs recorded as they are settled.

![Diagram: Compare the sizes](../diagrams/ac-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Only one pair can meet"]
 A --> B["Compare the sizes"]
 B --> C["Pop the smaller right mover"]
```

</details>

