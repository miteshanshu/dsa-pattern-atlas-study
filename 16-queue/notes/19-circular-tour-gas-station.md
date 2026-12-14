[Queue](../README.md) | [Repository root](../../README.md)

# Circular Tour / Gas Station

## The row and what it asks

Every row in this chapter so far has walked a line or a graph that ends. This row walks a ring: a set of stops where each one gives some petrol and the leg leaving it costs some petrol, and the question is which stop to start from so that the tank never runs dry before the ring is closed. There is at most one such stop, and there may be none.

The row teaches two answers. A single greedy pass carries one running tank and moves the candidate start forward whenever the tank goes below zero, because a prefix that runs dry cannot be part of a valid start. A queue holds the stops of the tour that is still being attempted, and when the tank goes dry the front of that queue is dropped and its net is taken back out of the tank, so the window slides instead of starting over.

## The guides this row maps

Its first technique, Greedy, already has a guide: [Greedy](../../patterns/stock-positive-rises-greedy.md). Its second, Queue-Based Simulation, had none, so this row creates [Queue-Based Simulation](../../patterns/queue-based-simulation.md) for the window, the running balance and the drop that slides it.

## The two forms and their rules

- The greedy form: keep one tank over the stops in order, and when it goes below zero set the start to the next stop and set the tank back to zero.
- The queue form: offer each stop to a queue and add its net to the tank, and while the tank is below zero drop the front stop and take its net back out.
- Both answer the same stop, because both are looking for the shortest window of stops whose every prefix stays above zero.

The greedy form answers with one pass and no container; the queue form answers with one pass and a container that shows which stops are still in the running tour.

## The lesson

Four stops in a ring, with petrol and cost per stop.

```
stop  petrol  cost  net
0        4      6    -2
1        6      5    +1
2        7      3    +4
3        4      5    -1
```

- The net of the whole ring is two, so a start exists.
- The greedy pass starts at stop `0`, goes two below zero on the first stop and moves the start to `1`.
- From `1` the tank runs one, five and four, so the answer is start `1`.
- The greedy pass reads two starts, four steps and one reset.
- The queue form offers five stops, drops one and peaks at a window of four, which is the whole ring.

The first stop is dropped in both forms, and that is the whole row: a prefix that runs dry cannot be part of the tour, so it leaves the window and never comes back.

## Three more rings, and what they show

- A ring of petrol `2 3 4` against cost `3 4 3` has a net of `-1 -1 +1`, which totals minus one, so neither form finds a start.
- A single stop with petrol one against cost one answers stop `0`, and a single stop with petrol zero against cost one answers none.
- A ring where every stop breaks even answers stop `0`, because the first candidate already closes the ring.

The first shows that the total decides whether an answer exists at all, and the third shows that a tank which never goes negative keeps the first start it tried.

## What the answer has to keep true

- If the net of the whole ring is negative, no start exists.
- A found start closes the ring with a tank that never goes below zero, which is what the tests walk by hand.
- Both forms report the same start on a thousand random rings.
- The greedy pass reads each stop once, and the queue form offers each stop at most twice.

## Where this goes next

The next row is the chapter's last: k sorted lists that have to be merged, where the queue is a heap and the choice is the smallest head at every step.

![Diagram: four stops, one start](../diagrams/19-circular-tour-gas-station.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Four stops in a ring"]
 A --> B["The tank decides the start"]
 B --> C["One start finishes the ring"]
```

</details>
