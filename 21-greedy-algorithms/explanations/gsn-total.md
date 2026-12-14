[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The total, and where the restart stops working

## The question

The reading answers a circuit with one balance and one restart. The practice's second problem has a car on a road with stations it may or may not stop at, and the same reading is not enough there. What changes is not the balance; it is who chooses.

## On the circuit, nothing is chosen

On the circuit the car must stop at every station, so the order of the stations is fixed and the only decision is where to begin. The balance through a fixed order is a prefix sum, and a prefix sum can be read in one pass. That is why one number and one restart settle the circuit.

## On the road, the car chooses

On the road the car may pass a station without stopping, and stopping is the only thing that changes the fuel. So the reading has to decide, at the moment it runs out, which of the stations it has already passed to take fuel from, and the answer is the one with the most fuel, because the car's position is the same whichever it takes and more fuel is never worse.

## Why a balance cannot make that choice

A running balance says how much fuel is left, not which stations were passed and how much each holds. The choice needs a record of the stations in reach, ordered by fuel, and that is a heap. The heap holds every station the car has driven past without stopping, and when the car cannot go further it takes the largest and counts one stop.

## What the two problems share

Both are about a quantity that runs down and is topped up, and both read the stations in one pass. The difference is whether the top-up is forced. When it is forced, the balance is enough. When it is chosen, the balance still says whether the car can move at all, and the heap says where the fuel comes from.

## The failure case in both

The circuit fails when the total gas is less than the total cost, and the road fails when the car runs out with nothing left to take. Both are the moment the reading has nothing left to spend, and both are answered by the same emptiness rather than by a different rule.

![Diagram: The total decides, and the choice needs a heap](../diagrams/gsn-total.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The total gas decides whether any start works] --> B[The restart finds the start when one exists]
  B[The restart finds the start when one exists] --> C[Where the car may choose a station, the balance is not enough]
  C[Where the car may choose a station, the balance is not enough] --> D[The choice needs the largest fuel to hand]
  D[The choice needs the largest fuel to hand] --> E[A heap answers that choice]
```

</details>

## Where to read next

- [Why the restart is safe](gsn-restart.md)
- [Minimum Number of Refueling Stops](../solutions/minimum-number-of-refueling-stops-871.md)
- [The row that teaches the reading](../notes/09-gas-station.md)
- [Running Balance + Greedy Restart](../../patterns/running-balance-restart.md)
