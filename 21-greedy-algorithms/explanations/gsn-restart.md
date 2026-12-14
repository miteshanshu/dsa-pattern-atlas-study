[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Why the restart is safe

## The question

The reading throws away every start it has tried the moment the balance goes negative, and it never comes back to them. That is only safe if the starts it throws away are known to fail, and the argument for that is the row's proof.

## The stretch that failed

Suppose the reading is trying a start and the balance goes negative at a station. Between that start and that station the balance never went negative, so every prefix of the stretch was affordable. Now take any other start inside the stretch. What it would have driven by the failing station is a suffix of what the first start drove, and a suffix of a stretch whose prefixes were all non-negative can still be negative at the end, but it cannot be more negative than the whole.

That is the comparison. The first start's balance at the failing station is negative, and any later start's balance there is the first one's minus a non-negative prefix, so it is at most as large, and therefore also negative.

## What that leaves

Every start in the failed stretch is out, so the only candidate left is the station after the failure. The reading starts there with an empty tank and carries on. Since each restart moves the candidate past a station the reading will never revisit, the whole pass is still one look per station.

## Why the total is a separate question

The restart finds the start when a start exists. Whether one exists at all is a different question, and the total answers it: the sum of the gas must be at least the sum of the costs, because a full circuit spends exactly the total cost and takes on exactly the total gas. When the total is negative, no start can work, whatever the restarts say.

## Why the answer is unique

The statement promises at most one answer. The restart argument shows why there can be no second one: two starts that both worked would each have to survive every stretch, and the argument above says any start inside a failed stretch fails. So the last restart is the only candidate that ever survived.

![Diagram: Every later start in the failed stretch fails too](../diagrams/gsn-restart.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A start fails at the station where the balance goes negative] --> B[Every later start in that stretch arrives with less]
  B[Every later start in that stretch arrives with less] --> C[So it fails there too]
  C[So it fails there too] --> D[The next station is the only candidate left]
  D[The next station is the only candidate left] --> E[One pass tests every start]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/09-gas-station.md)
- [The total, and where the restart stops working](gsn-total.md)
- [Running Balance + Greedy Restart](../../patterns/running-balance-restart.md)
- [The ledger of this row](../worked-examples/gsn-ledger.md)
