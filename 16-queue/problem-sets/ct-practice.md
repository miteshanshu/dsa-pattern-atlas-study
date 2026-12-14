[Queue](../README.md) | [Repository root](../../README.md)

# Practice: A Ring and a Garden

## What the two problems ask

- 1184, Distance Between Bus Stops, gives a ring of stops with the distance of each leg and two stops, and asks for the shorter of the two ways round the ring between them.
- 1326, Minimum Number of Taps to Open to Water a Garden, gives a garden of length `n` and a range per tap, and asks for the fewest taps that water every point from zero to `n`, or minus one when no choice does.

Both are answered by taking one greedy step at a time over a circular or forward reach, which is what this row teaches.

## Why they belong to this row

- In 1184 the ring is the row's own shape, and the answer is the shorter of the two arcs, so one walk forward and the total are all that is needed.
- In 1326 the reach only ever moves forward, and each tap is taken only when it covers a point nothing else has covered, which is the same reset rule the row's tank uses.
- Neither needs a queue, and knowing that is part of the lesson: the queue in this row shows the window, it does not make the answer cheaper.

## How to approach 1184

- Walk the legs from the smaller stop to the larger one and add them, which is one arc.
- Add every leg of the ring for the total, and the other arc is the total less the first.
- Answer the smaller of the two, and answer zero when the two stops are the same.
- Refuse an empty ring, a negative leg and a stop outside the ring.

## How to approach 1326

- Turn each tap into the furthest point it can water from its left edge, and keep the best reach per left point.
- Start covered at zero, and at each step take the furthest reach among the points already covered.
- If that reach does not pass the covered point, the garden cannot be watered and the answer is minus one.
- Otherwise count the tap, move covered to the reach, and stop when covered reaches `n`.

## What the tests check

- All three official examples of 1184, which answer 1, 3 and 4.
- A stop against itself, which answers 0, a wrapped pair, which answers 5, and a longer ring, which answers 17.
- An empty ring, a negative leg and a stop out of range, all refused.
- The agreement of 1184 with walking the ring on a thousand random rings.
- Both official examples of 1326, which answer 1 and minus one.
- A garden of one unit, a tap that covers it from either side, a garden of two units, and a reach over a gap, which answer 1, 1, 1 and 1.
- A longer garden, which answers 2, and a short range list, a garden of no length and a negative range, all refused.
- The agreement of 1326 with a slow reach on four hundred random gardens.

## What to say about the cost

- 1184 costs one pass over the ring, because the arc and the total are read together.
- 1326 costs one pass to build the reaches and one pass over the points, because the covered point only ever moves forward.
- Neither keeps a window, and neither tries a start twice.

![Diagram: 1184 walks, 1326 reaches](../diagrams/ct-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1184 walks a ring"]
 A --> B["1326 reaches forward"]
 B --> C["Both take a greedy step"]
```

</details>
