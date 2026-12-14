[Queue](../README.md) | [Repository root](../../README.md)

# 1184. Distance Between Bus Stops

## What the problem asks

A bus runs round a ring of stops, and `distance[i]` is the length of the leg from stop `i` to stop `i + 1`, with the last leg closing the ring. Two stops are given, and the question is the shorter of the two ways round the ring between them.

The official contract is at https://leetcode.com/problems/distance-between-bus-stops/ and its examples answer `1`, `3` and `4`.

## Three hints, in order

- Walk the legs from the smaller stop up to the larger one, and add them: that is one of the two arcs.
- Add every leg for the total, because the other arc is the total less the first one.
- Answer the smaller of the two, and answer zero when the two stops are the same.

## The solution

```java
    public static int distanceBetweenBusStops(int[] distance, int start, int destination) {
        if (distance == null || distance.length == 0) {
            throw new IllegalArgumentException("a ring has at least one leg");
        }
        for (int leg : distance) {
            if (leg < 0) {
                throw new IllegalArgumentException("a leg is zero or more");
            }
        }
        int stops = distance.length;
        if (start < 0 || start >= stops || destination < 0 || destination >= stops) {
            throw new IllegalArgumentException("stop out of range");
        }
        if (start == destination) {
            return 0;
        }
        int low = Math.min(start, destination);
        int high = Math.max(start, destination);
        int arc = 0;
        int total = 0;
        for (int leg = 0; leg < stops; leg++) {
            total += distance[leg];
            if (leg >= low && leg < high) {
                arc += distance[leg];
            }
        }
        return Math.min(arc, total - arc);
    }
```

The walk adds the arc and the total in one pass, so the ring is read once. Taking the smaller of the arc and the total less the arc is the whole answer, and the same-stop case is answered before any leg is read.

## What it costs

- One pass over the legs, with one addition for the total and one for the arc.
- No container and no second pass.
- The answer is at most half the total, which is what makes the shorter arc the right one.

## What the tests check

- All three official examples, which answer 1, 3 and 4.
- A stop against itself, which answers 0, a wrapped pair, which answers 5, and a longer ring, which answers 17.
- An empty ring, a negative leg and a stop out of range, all refused.
- The agreement with walking the ring on a thousand random rings.

![Diagram: one arc, the other arc, the shorter](../diagrams/ct-solution-1184.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk one way round"]
 A --> B["Walk the other way"]
 B --> C["Take the shorter"]
```

</details>
