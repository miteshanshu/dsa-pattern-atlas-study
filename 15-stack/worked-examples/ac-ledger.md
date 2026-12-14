[Stack](../README.md) | [Repository root](../../README.md)

# The lesson asteroids, one arrival at a time

## The script

Three asteroids: five right, ten right, five left. Each is read once, and the stack holds the asteroids still standing.

## One asteroid at a time

- Asteroid zero, five right. The stack is empty. Push. Standing: five right.
- Asteroid one, ten right. A positive never looks at the stack. Push. Standing: five right, ten right.
- Asteroid two, five left. The top is ten right and it is larger than five, so the arrival is destroyed and nothing is popped. The stack is untouched.

## What the ledger shows

- Four reads: one per asteroid, plus one comparison.
- Two pushes, one per right mover, and no push for the arrival that died.
- No pops, because nothing was bigger than the top.
- One destroyed asteroid, which is the left five.
- Two waiting at the end, which is the kept row.

## The arrival worth noticing

The third asteroid is the interesting one. It arrives, compares once, loses, and disappears, so the stack never changes. A reader who expects a pop for every collision will expect three pushes and one pop here, and the counts say otherwise: the pop only happens when the arrival wins.

## Where the counts come from

The reads are the length plus the comparisons, and a comparison only happens when a left mover arrives with a right mover on top. The pushes are the asteroids that entered the stack, which is the length minus the arrivals that died on the spot. The kept length is the pushes minus the pops.

![Diagram: Three asteroids](../diagrams/ac-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three asteroids"]
 A --> B["Two pushes"]
 B --> C["One destroyed"]
 C --> D["Keeps 5 10"]
```

</details>

