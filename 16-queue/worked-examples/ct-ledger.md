[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Four Stops, One Start

## The ring

Four stops, each with the petrol it gives and the petrol the leg leaving it costs.

```
stop  petrol  cost  net
0        4      6    -2
1        6      5    +1
2        7      3    +4
3        4      5    -1
```

The net of the ring is two, so a start exists. Both forms are written out stop by stop, and the counters are read from the run itself.

## The greedy pass, stop by stop

- Stop `0` adds minus two, so the tank is minus two. It is below zero, so the start becomes `1` and the tank goes back to zero. That is the pass's one reset.
- Stop `1` adds one, so the tank is one.
- Stop `2` adds four, so the tank is five.
- Stop `3` adds minus one, so the tank is four.
- The ring closes with two to spare, and the answer is start `1`.

The counters read two starts, four steps and one reset, and no queue at all.

## The window, stop by stop

- Stop `0` is offered, the tank goes to minus two, so the front is dropped and the tank returns to zero. That is the one poll.
- Stops `1`, `2` and `3` are offered in turn, and the tank runs one, five and four. The window holds `1 2 3`.
- Stop `0` is offered again, which makes the window four wide, and the tank goes to two. A window the size of the ring is a closed tour, and its front is stop `1`.

The counters read five offers, one poll, one reset and a peak of four.

## Why both answer one

The tour from stop `0` fails on its very first leg, so it cannot be part of any answer. The tour from stop `1` pays for the three legs after it and then returns to stop `0` with two to spare, so it closes. Every other start has already been ruled out by the first one failing.

## A ring with no answer

Petrol `2 3 4` against cost `3 4 3` gives nets of minus one, minus one and plus one, which total minus one.

- The greedy pass sees a negative total and answers none before it walks.
- The window offers every stop of two laps, drops each one as the tank goes dry, and never reaches a window the size of the ring.
- Both forms answer none, and the tests walk every start by hand to confirm that none of them closes.

## The two problems, traced

The first problem asks for the shorter of the two ways round a ring between two stops.

- On `1 2 3 4` from stop `0` to stop `1` the way forward is one and the way back is nine, so the answer is one.
- From `0` to stop `2` the two ways are three and seven, so the answer is three.
- From `0` to stop `3` the two ways are six and four, so the answer is four.

The second problem asks for the fewest taps that water a whole garden.

- On a garden of five units with ranges `3 4 1 1 0 0` the tap at point `1` alone covers everything, so the answer is one.
- On a garden of three units with ranges `0 0 0 0` no tap reaches anything, so the answer is minus one.

![Diagram: petrol, cost, one start](../diagrams/ct-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Petrol four six seven four"]
 A --> B["Cost six five three five"]
 B --> C["Start one finishes it"]
```

</details>
