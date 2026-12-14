# Build the exact count from each start

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Recognition and baseline

Before moving two boundaries together, fix one start and extend the end. A map stores frequencies for that one growing range. Add one when support equals K. Once support exceeds K, stop extending that start, since extension cannot erase a distinct value. Reset the map for the next start. This is the quadratic method in the [tested core](../src/main/java/atlas/window/ExactDistinctWindow.java).

For [1, 2, 1] and K 2, start 0 contributes ends 1 and 2. Start 1 contributes end 2. Start 2 contributes nothing. Three qualifying ranges exist even though two can have the same length. K 0 returns zero immediately under the nonempty contract.

## Why it works

Each nonempty range has exactly one start and end. The nested loops visit it once unless an earlier end already exceeded K. In that case, the skipped extension still contains all those excess types, so it cannot qualify. Equal copies leave support unchanged but still create different positional ranges.

## Cost and limits

With all values equal and K 1, no early break happens. There are n(n+1)/2 extensions, each with expected constant hash work. Expected time is O(n squared), auxiliary map space O(min(n, K+1)) before breaking for positive K. The output is one long, not a list of every range. An independent oracle used in tests recounts equality by pairs instead of sharing this map implementation.

## Optimization and failures

Nearby starts repeat most frequency work. The [two-pass partition](exact-distinct-subtraction.md) reuses moving windows and replaces explicit enumeration with suffix counts. Do not stop after finding the first exact end: later repeated values can preserve K. For [1, 2, 2], start 0 contributes both [1, 2] and [1, 2, 2]. Do not sum only one per start.

## Revision and practice

Trace all ranges of [5, 5, 5] for K 1 and K 2. Explain why an early break at support greater than K is safe but a break at equality loses answers. Then attempt [992](../problem-sets/exact-distinct-practice.md) before the optimized solutions.

## Visual explanation

![Diagram: Build the exact count from each start](../diagrams/exact-distinct-baseline.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose start 0"] --> B["Extend end with fresh frequency map"]
 B --> C{"Support versus K"}
 C -->|less| B
 C -->|equal| D["Count this positional range"]
 D --> B
 C -->|greater| E["All later ends stay invalid"]
 E --> F["Advance start and clear map"]
```

</details>
