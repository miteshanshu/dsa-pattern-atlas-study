# A discarded match can remain the saved answer

[Main note](../06-searching-algorithms/notes/07-first-and-last-occurrence.md) · [Repository](../README.md)

Use `[1,3,3,3,8,12]` with target three. All ranges below are half-open and all saved answers are absolute indices. The unknown interval and saved answer are separate pieces of state.


![Diagram: A discarded match can remain the saved answer](diagrams/first-last-equality-and-saved-candidates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Target 3 in values 1,3,3,3,8,12"] --> B["First: middle 3 matches, save 3"]
 B --> C["First: middle 1 matches, save 1"]
 C --> D["Middle 0 smaller: close interval at 1"]
 D --> E["Last from 1: middle 3 matches, save 3"]
 E --> F["Middle 5 then 4 larger: close at 4"]
 F --> G["Saved endpoints 1 and 3, count 3"]
```

</details>

## First endpoint

| Unknown interval and middle | Evidence and next state |
|---|---|
| [0,6), middle 3 contains 3 | Save 3, continue [0,3) |
| [0,3), middle 1 contains 3 | Save 1, continue [0,1) |
| [0,1), middle 0 contains 1 | Smaller, continue [1,1) |

The last step does not erase saved one. The unknown interval is empty, meaning no earlier equal remains possible. Index one is the answer even though it is no longer in the interval.

## Last endpoint

Start from the known first index one. Every earlier position is irrelevant to maximizing the answer.

| Unknown interval and middle | Evidence and next state |
|---|---|
| [1,6), middle 3 contains 3 | Save 3, continue [4,6) |
| [4,6), middle 5 contains 12 | Larger, continue [4,5) |
| [4,5), middle 4 contains 8 | Larger, continue [4,4) |

Saved three survives the rejected suffix. The endpoints are [1,3] and count is three. The immutable trace records state before the bound update, with saved already reflecting the current equality. Replaying the comparison gives the next row.

## Absence is not an insertion position

For target four, the first search visits middle three(value three), middle five(twelve) and middle four(eight). No equality is saved, so the answer is absence. Insertion boundary four is useful information but not a matching element.

For an empty selected range, the loop performs no reads and saved stays minus one. For one matching element, the first search saves it and makes the interval empty. The last search does the same while moving right. For all equal values, every equality still shortens the interval. None of these cases needs a special array read outside the half-open range.

## What independent validation checks

The test oracle scans the full selected range and records exact first/last matches. It does not call either boundary helper. Exhaustive sorted arrays over five values, every selected subrange and surrounding targets compare the direct search, boundary pair, checked version and baseline. Extreme long targets, int endpoints, full 100000 item blocks, malformed bounds and unchanged inputs are separate checks. Trace tests verify strict shrinkage in each search phase and immutable snapshots. Local agreement is not an online acceptance claim.
