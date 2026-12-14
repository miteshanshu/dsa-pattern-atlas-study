[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Three readings of the same circuit

## One question, three readings

| Reading | Holds | Work |
| --- | --- | --- |
| one balance | the tank and the candidate | the stations, once |
| a drive from every start | one tank per attempt | the stations, squared |
| a heap of fuel | the stations passed | the stations, times a logarithm |

The first two answer the circuit and the third answers the road. All three read the stations in one direction and none of them looks back.

## The single balance

Two numbers, the tank and the candidate start, and one restart rule. It is the reading to write for a circuit, and it is exact because the order is fixed and the only decision is where to begin.

## Driving from every start

It takes each start in turn and drives the whole circuit, which is the definition of the answer written out. It costs the stations squared and it is the check the row compares against, not the answer.

## The heap of fuel

It is not a circuit reading at all: it belongs to the road, where the car chooses which station to take fuel from. Its heap holds every station the car has passed, and the largest is taken when the car cannot go further. It costs a logarithm per station because the choice has to be made in order of fuel.

## Which one a problem needs

Ask whether the order is fixed. On the circuit it is, and the balance is enough. On the road it is not, and the reading has to keep the stations it passed so it can choose among them. The two readings agree on one thing: when the quantity runs out and nothing is left to take, the answer is none.

## What the row keeps apart

The row's own explanation of the total is the boundary between the two readings. The total decides whether a circuit can be closed at all, and the restart finds where; on the road there is no total to check, only the heap, and the emptiness of the heap is the failure.

![Diagram: Three readings and what each holds](../diagrams/gsn-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One balance and one restart] --> B[A drive from every start]
  B[A drive from every start] --> C[A heap of the fuel passed]
  C[A heap of the fuel passed] --> D[All of them answer the same question]
  D[All of them answer the same question] --> E[They differ in work and in what they assume]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/09-gas-station.md)
- [Why the restart is safe](../explanations/gsn-restart.md)
- [The total, and where the restart stops working](../explanations/gsn-total.md)
- [The ledger of this row](../worked-examples/gsn-ledger.md)
- [Running Balance + Greedy Restart](../../patterns/running-balance-restart.md)
