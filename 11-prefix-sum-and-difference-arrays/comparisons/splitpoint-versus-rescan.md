# Prefix-suffix combination against rescanning every cut

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Two shapes for the same question

The direct way tries every cut and rescans both sides to find the best value of each: no setup, but O(n) per side at each of the n cuts, so O(n^2) overall, and trying every pair of runs is worse still. The combination pays O(n) for each array once and then reads two cells per cut, O(n) in all.

## Where each side wins

- One cut with a small array: the rescan is short and the arrays cost more to write. Rescanning wins.
- A cut that moves over the whole array: this is problem 2100 at its limit, where `n = 10^5` and each day would rescan up to `time` days on each side, on the order of `10^9` steps when `time` is a quarter of the array. The two run arrays take `2 * 10^5` steps. The arrays win.
- Two cuts: problem 1013 has up to `5 * 10^4` elements, so trying every pair of cuts is over `10^9` pairs even with prefix sums. One pass that takes the earliest first cut wins.
- A side that is a set of chosen elements: problem 2163 cannot take a plain running sum, because each side keeps the best `n` elements of a growing range. A heap on each side keeps that set, and the cost becomes O(n log n), still far below rescanning every cut.
- Sides that depend on each other: the arrays cannot answer them. Rescanning or a different method is needed.

## The space cost is small

Each array adds `n` cells, which for `long` sums at `n = 10^5` is `800 000` bytes. Problem 1013 keeps only a running sum and a flag, and problem 2163 keeps one array of left sums and then folds the right side into a running value.

![Diagram: the two methods](../diagrams/splitpoint-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One cut: rescan is short"] --> B
 B["Every cut: two arrays and one pass"] --> C
 C["Two cuts: scan prefix sums"] --> D
 D["Chosen sets: heap each side"] --> E
 E["Dependent sides: arrays do not apply"]
```

</details>


## Measured against the tests

Every claim here is checked by oracles, not clocks. The test classes compare each array with a rescan on random arrays, compare the best total with a search over every pair of runs and over every cut, run the three problem methods against a direct split search, a direct day check and a search over every set of removed elements, and run each problem at its limits once to show it completes.
