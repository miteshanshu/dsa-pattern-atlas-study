[Queue](../README.md) | [Repository root](../../README.md)

# The Tank That Moves the Start

## What the pass holds

The pass holds two numbers and nothing else: the tank, which is the net of the stops since the current candidate start, and the start itself. Every stop is visited once, in ring order, and nothing is stored.

## Why a dry tank moves the start

- Suppose the tank runs dry at stop `i` while the candidate start is `s`. Then the sum of the nets from `s` to `i` is below zero.
- Any start between `s` and `i` has the same problem: it drops the stops from `s` to that start, which only makes the remaining sum smaller.
- So no start from `s` to `i` can close the ring, and the next candidate is `i + 1`.
- Starting the tank at zero again is honest, because the stops before `i + 1` are no longer part of the tour being tested.

## Why the total decides first

- If the net of the whole ring is negative, the ring cannot pay for itself from any start, and the answer is none.
- If it is zero or more, a start exists, and the greedy pass will find it, because the only starts it skips are the ones it has proved impossible.
- That is why the pass reads the total before it walks, and why the walk needs no second pass to verify.

## What the counters show

- One start per candidate the pass tries, which is one more than the number of resets.
- One step per stop, so the steps equal the stops.
- One reset per stop where the tank went below zero.

## What the numbers say

On the lesson the tank goes to minus two at stop `0`, so the start moves to `1` and the tank goes back to zero. From there the tank runs one, five and four, and the ring closes at stop `0` with two to spare. The counters read two starts, four steps and one reset.

## Where it goes wrong

- Testing whether the tank is negative after adding the last stop, which skips the reset that a dry first stop needs.
- Keeping the old tank after a reset, which carries a deficit into a tour that has already started elsewhere.
- Starting the search at the stop after the reset instead of walking the ring once, which skips stops that still have to be added to the tank.
- Answering the last start tried rather than the start that survived, which reports a stop the pass had already ruled out.
- Forgetting the total, so a ring that cannot pay for itself reports a start that runs dry before it closes.

![Diagram: add the stop, reset on a dry tank](../diagrams/ct-greedy.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add the stop to the tank"]
 A --> B["A dry tank moves the start"]
 B --> C["One pass finds it"]
```

</details>
