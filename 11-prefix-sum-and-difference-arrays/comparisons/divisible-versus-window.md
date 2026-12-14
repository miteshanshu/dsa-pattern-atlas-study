# Divisible counting: remainder map versus a loop over all runs

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

Two honest ways to answer the row's question, and why the lesson keeps one of them.

## The direct loop

Walk every start `i`, extend an end `j`, keep a running sum, and count one when the sum folds to remainder 0. That is O(n^2) time and O(1) extra space. It is simple, obviously correct, and it is exactly what the oracle in this row does, which is why the tests trust it as the referee on small arrays. At the largest size of problem 974 it would inspect about 450 million runs, which is slow, and at the 10^5 values of problems 523 and 1590 it is not an option.

## The remainder map

Walk the values once, fold the prefix modulo `k`, count the earlier boundaries with the same remainder, record the remainder. O(n) expected time and O(k) space, since only `k` remainders exist. This is the walk the lesson teaches.

## Why not a window with two edges

A window with two moving edges works when the sum only grows as the right edge moves, because then each edge has a reason to move. This row allows negative values, so the sum can go down as the window grows and no edge rule exists. The [Count Zero-Sum Subarrays comparison](zero-sum-versus-window.md) makes the same point for a fixed target of 0.

## Side by side

| Method | Time | Extra space | Negative values | Needs |
| --- | --- | --- | --- | --- |
| Loop over all runs | O(n^2) | O(1) | fine | nothing |
| Remainder frequency map | O(n) expected | O(k) | fine | the `((x % k) + k) % k` fold |

The map pays space and a hash lookup per value to turn the pair search into one pass. The direct loop pays nothing but time. For checking, the loop is the better tool; for the answer, the map is.

![Diagram: the two methods](../diagrams/divisible-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Question: runs with sum divisible by k"] --> B
 B["Loop: every start, every end"] --> C
 C["O(n^2) time, O(1) space"] --> D
 D["Map: fold prefix, count equal remainders"] --> E
 E["O(n) time, O(k) space"]
```

</details>

[Editable diagram](../diagrams/divisible-methods.mmd).

## Where the two meet

The tests in this row run both. On 3000 random arrays per method the map is required to agree with the loop, on arrays short enough that the loop stays cheap and messy enough that negative values and zeros appear in every round.
