[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 9. Gas Station

## The problem in one line

Keep the balance of gas taken on minus the cost of the roads driven, and when it turns negative at a station, restart at the next one, because no start between the current one and that station can work either.

## The readings

| Reading | What it holds | Work |
| --- | --- | --- |
| one balance | the tank and the candidate start | the stations, once |
| a drive from every start | one tank per attempt | the stations, squared |
| a heap of fuel | every station the car has passed | the stations, times a logarithm |

The first is the row's reading. It walks the stations once, adding each station's net to the balance, and when the balance goes negative it throws the current start away and begins again at the next station. At the end, the total decides: if the total gas is at least the total cost, the last start is the answer, and if it is not, there is no answer.

## On the lesson runs

| Case | Start | Restarts |
| --- | --- | --- |
| gas 1, 2, 3, 4, 5, cost 3, 4, 5, 1, 2 | 3 | 3 |
| gas 2, 3, 4, cost 3, 4, 3 | none | 2 |
| one station, gas 5, cost 4 | 0 | 0 |
| one station, gas 3, cost 4 | none | - |
| a thousand stations | 500 | 49 |

| Case | Steps |
| --- | --- |
| the lesson | 5 |
| no circuit | 3 |
| a thousand stations | 1000 |

The lesson's answer is station 3, and the balances from there are 3, 6, 4, 2 and 0: every one is at least zero and the last is exactly zero, because the total gas equals the total cost. The first three starts fail early, which is why the reading restarts three times before it finds the one that works.

The single station with gas 3 and cost 4 answers none straight away, because its balance is negative at the only station there is. The no-circuit case is the one where the restarts do not save it. The reading restarts twice, ends with a negative total, and answers none, which is the only case in which the total overrules the last start.

## Why the restart is not a guess

When the balance turns negative at a station, every start between the current one and that station would arrive at the same station with a balance no larger, because the stretch from that start to the failing station is a suffix of the stretch the current start had already driven without going negative. So they all fail there too, and the next station is the only candidate left.

## The code

```java
    /** Keeps the running balance and restarts at the next station whenever it goes negative. */
    public static Run start(int[] gas, int[] cost) {
        int balance = 0;
        int total = 0;
        int start = 0;
        int restarts = 0;
        int steps = 0;
        for (int at = 0; at < gas.length; at++) {
            steps++;
            int net = gas[at] - cost[at];
            balance += net;
            total += net;
            if (balance < 0) {
                restarts++;
                start = at + 1;
                balance = 0;
            }
        }
        return new Run(total >= 0 && gas.length > 0 ? start % gas.length : -1, restarts, steps);
    }
```

## What it costs

One pass and two counters, so the stations once and no extra space. Driving the circuit from every start costs the stations squared, which is the check rather than the answer, and the practice's second problem needs a heap because there the car chooses where to stop.

![Diagram: Keep the balance and restart at the next station](../diagrams/09-gas-station.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep the balance of gas minus cost] --> B[It turns negative at a station]
  B[It turns negative at a station] --> C[No start up to there can work]
  C[No start up to there can work] --> D[Restart at the next station]
  D[Restart at the next station] --> E[The total decides whether a start exists]
```

</details>

## Where to read next

- [Why the restart is safe](../explanations/gsn-restart.md)
- [The total, and where the restart stops working](../explanations/gsn-total.md)
- [Three readings of the same circuit](../comparisons/gsn-forms.md)
- [The ledger of this row](../worked-examples/gsn-ledger.md)
- [Practice route: a circuit and a route](../problem-sets/gsn-practice.md)
- [Running Balance + Greedy Restart](../../patterns/running-balance-restart.md)
