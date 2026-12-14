# The integer half

## The power without overflow

Raising a candidate to the degree is where the integer form breaks if it is written naively. A candidate near a thousand million squared is a quintillion, which passes what a long holds, and a cube of it passes it by far. So the power is never computed and then compared: it is built one multiplication at a time, and before each multiplication the code asks whether the product would pass the limit.

The test is a division rather than a comparison against a constant: the running product is compared with the limit divided by the base. If the product is already larger than that, one more multiplication would pass the limit, so the answer is no without ever forming the number.

## The walk

The walk keeps the last passing candidate. The middle is taken with the plus one inside the difference, so the walk moves up rather than down when only two candidates remain, which is what stops it from looping forever on a pair.

The comparison is strict about which side moves. A passing candidate is kept and the low end moves to it, a failing candidate pushes the high end below it, and when the two ends meet that value is the floor of the root.

## The shortcuts

Two cases are answered without a walk. A degree of one is the number itself, and a number below two has its own root: zero and one are their own roots at every degree. Both are worth writing, because a range whose two ends are equal never enters the loop and the walk would return the low end anyway, but the shortcut states the reason.

Impossible input is refused rather than walked. A negative degree and a negative number have no answer here, so the method returns minus one instead of a plausible number.

## Why the second problem keeps the same idea

The second practice problem is not a root, but its arithmetic is the same arithmetic. A candidate base is raised to a run of powers, the run is compared with a number up to a quintillion, and every product has to be checked before it is formed or the comparison is worthless. What the row teaches about the power is exactly what that problem needs.

![Diagram: the integer half](../diagrams/nr-integer.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One candidate] --> B[Build the power]
    B --> C{Would it pass the limit?}
    C -->|yes| D[Answer no]
    C -->|no| E[Multiply and continue]
    E --> F[Compare with the number]
    F --> G[Keep it or move down]
```

</details>

## Where to read next

- [Nth root](../notes/13-nth-root.md)
- [The real half](nr-real.md)
- [The ledger of candidates](../worked-examples/nr-ledger.md)
- [Chapter 23](../README.md)
