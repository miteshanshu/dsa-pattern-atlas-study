# Stack Simulation

[Stack](../15-stack/README.md) | [Main lesson](../15-stack/notes/15-asteroid-collision.md) | [Root](../README.md)

## Central idea and why it works

A simulation walks a process forward one step at a time and keeps the state that the next step needs. When the process has a most-recent-first structure, that state is a stack: the thing that happened last is the thing the next event acts on, so the top of the stack is the only part of the state the step has to read.

What makes a simulation safe to write with a stack is an invariant that survives every step: the stack always holds exactly the objects still in play, in the order the process will reach them. In the asteroid row the stack holds the asteroids still standing, and the top is the nearest right mover a left arrival can meet. In the folder row the same idea collapses to one integer, because the state is only a depth.

The pattern is different from the monotonic stack rows. There the comparison was between values and the stack was kept in an order that made a pop inevitable. Here the pop is the process itself: an object leaves the state because the event destroyed it, and the order of the pops is the order in which the process settles its accounts.

![Diagram: The stack holds the state](diagrams/stack-simulation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A process arrives in order"]
 A --> B["The stack holds the state"]
 B --> C["Each step updates it"]
 C --> D["The final state is read off"]
```

</details>

## Complexity and when to choose it

One read per event and at most one push and one pop per object, so the time is the number of events and the space is the largest state the process ever holds.

Choose it when the next step only ever touches the most recent thing: a collision, a match, a run to cut, a folder to leave. Choose a plain counter when the state has no order to it, as in the folder depth, and choose a queue when the process settles the oldest thing first rather than the newest.

## Template implementation

The row's engine: one pass, one comparison with the top, one push.

```java
    public static CollisionResult stack(int[] asteroids) {
        int[] st = new int[asteroids.length];
        int top = 0;
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        int destroyed = 0;
        for (int a : asteroids) {
            reads++;
            boolean alive = true;
            while (alive && a < 0 && top > 0 && st[top - 1] > 0) {
                reads++;
                int left = st[top - 1];
                if (left < -a) {
                    top--;
                    pops++;
                    destroyed++;
                } else if (left == -a) {
                    top--;
                    pops++;
                    destroyed += 2;
                    alive = false;
                } else {
                    destroyed++;
                    alive = false;
                }
            }
            if (alive) {
                st[top++] = a;
                pushes++;
            }
        }
        return new CollisionResult(Arrays.copyOf(st, top), reads, pushes, pops, destroyed);
    }
```

## Where it goes wrong

- Comparing an arrival with the whole stack instead of its top, which is quadratic and wrong.
- Popping when the arrival loses, which removes an object the process did not destroy.
- Forgetting to push an arrival that survives, which loses it from every later step.
- Letting a pop happen on an empty stack, which the empty check prevents.
- Restarting the scan after each settlement instead of keeping the state, which turns a linear pass into a quadratic one.

