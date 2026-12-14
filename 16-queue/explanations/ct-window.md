[Queue](../README.md) | [Repository root](../../README.md)

# The Window That Slides

## What the queue holds

The queue holds the stop indexes of the tour that is still being attempted, from the candidate start to the last stop that has been offered. The tank is the sum of the nets of exactly those stops, so the queue and the tank always agree, and that agreement is the point of the form.

## Why a dry tank drops the front

- When the tank goes below zero, the tour from the current front cannot close, so the front stop leaves the window.
- Taking its net back out of the tank restores the balance of the smaller window, which is the same as starting over from the next stop without replaying its stops.
- The drop repeats while the tank is still below zero, so a single long deficit can remove several stops at once.
- A window the size of the whole ring means every stop is inside it, which is a closed tour, and its front is the answer.

## Why the form is still one pass

- Each stop is offered once per lap, and the walk offers at most two laps, so the offers are at most twice the stops.
- Each stop is dropped at most once, so the polls are at most the stops.
- The tank is updated on both the offer and the drop, so no stop is ever replayed.

## What the counters show

- One offer per stop offered, including the stops of the second lap.
- One poll per stop dropped from the front.
- One reset per drop, and one start and one step when the window reaches the whole ring.
- The peak is the widest the window ever got, which is the longest tour that stayed solvent.

## What the numbers say

On the lesson the window takes stop `0`, the tank goes to minus two and the front is dropped, so the tank returns to zero. The window then takes `1`, `2` and `3` with a tank of one, five and four, and the offer of `0` again makes the window four wide, which is the whole ring. The counters read five offers, one poll, one reset and a peak of four.

## Where it goes wrong

- Offering a stop without adding its net to the tank, so the window and the balance disagree.
- Dropping the front without taking its net back out, which leaves the tank short by that stop.
- Stopping the walk after one lap, which cannot find a start whose tour wraps past the last stop.
- Testing the window's width before the drop, which reports a tour that is not yet solvent.
- Reading the start from the last stop offered rather than from the front of the window.

![Diagram: offer, drop the front, a full ring](../diagrams/ct-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Offer the next stop"]
 A --> B["A dry tank drops the front"]
 B --> C["A full ring is the answer"]
```

</details>
