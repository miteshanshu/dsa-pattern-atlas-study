[Queue](../README.md) | [Repository root](../../README.md)

# Three Ways to Try a Ring

## Trying every start

- For each stop, walk the whole ring from it and stop the moment the tank goes below zero.
- The first start that closes the ring is the answer, and no start that fails has to be explained.
- It costs the square of the stops in the worst case, because each start can walk most of the ring before failing.
- This is the form to write first when the question is being understood, and the one the other two replace.

## One pass with a reset

- Keep one tank over the stops in order, and when it goes below zero move the start past that stop and set the tank back to zero.
- It costs one pass, because every stop is added once and no stop is replayed.
- It answers the start but says nothing about which stops were in the tour at any moment.
- This is the greedy form, and it is the shortest of the three to write.

## One pass with a window

- Keep the stops of the attempted tour in a queue and the tank as the sum of their nets, and drop the front while the tank is below zero.
- It costs one pass over at most two laps, and it shows the tour itself, which is what makes the drop visible.
- The queue is the state, so a reader can watch the window grow and shrink instead of inferring it from a tank.
- This is the queue-based form, and it is the one to reach for when the window is the thing being explained.

## Which is which

- The brute force answers whether a start exists at all, and it is the check the other two are measured against on small rings.
- The greedy pass answers the start in the least work, and it is the one to submit.
- The window answers the start and shows the tour, and it is the one to teach the drop with.

## What all three keep

All three refuse a ring whose total net is negative, and all three agree on the start when one exists. On the lesson the greedy pass reads two starts and the window offers five stops and drops one, and both answer start `1`.

![Diagram: every start, a reset, a window](../diagrams/ct-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Try every start"]
 A --> B["Reset on a dry tank"]
 B --> C["Keep a window instead"]
```

</details>
