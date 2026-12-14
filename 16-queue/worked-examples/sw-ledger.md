[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Eight Values, Six Maxima

## The script

The array `1 3 -1 -3 5 3 6 7` is swept with a window of three, and the line is written down after every step. The scanning oracle runs beside it and the two answers are compared at the end.

## Call by call

- Index `0`, value `1`. The line holds `0` and the window is not full yet.
- Index `1`, value `3`. The value behind is smaller, so `0` is dropped and the line holds `1`.
- Index `2`, value `-1`. Nothing is dropped, the line holds `1 2`, the window is full and the answer is `3`.
- Index `3`, value `-3`. The line holds `1 2 3` and the answer is still `3`.
- Index `4`, value `5`. Three values are dropped, the line holds `4` alone, and the answer is `5`.
- Index `5`, value `3`. The line holds `4 5` and the answer is `5` again.
- Index `6`, value `6`. Two values are dropped, the line holds `6`, and the answer is `6`.
- Index `7`, value `7`. One value is dropped, the line holds `7`, and the answer is `7`.

## What the counters say

- Eight offers, one per value.
- Seven drops from the back, which is one for each value except the first.
- No expiry from the front, because the front was always the newest index and never left the window.
- Six answers, which is eight values minus a width of three plus one, and a peak of three indexes.

## The second sweep

The array `5 4 3 2 1` with a window of two goes the other way.

- Nothing is dropped, because every value is smaller than the one before it, so the line grows to three indexes at its widest.
- The front expires three times, once per window, and the answers are `5 4 3 2`.

## The two problems, traced

The car problem asks how many groups arrive at the target together.

- With the five cars of the first example, the two front cars meet at the target, the car from mile zero arrives alone, and the last two meet at mile six, so there are three groups.
- With one car there is one group, and with the three cars of the third example the rear car is the slowest of all, so they arrive together as one.

The erasure problem asks for the largest sum of a stretch with no repeated value.

- For `4 2 4 5 6` the best stretch is `2 4 5 6`, which sums to seventeen.
- For `5 2 1 2 5 2 1 2 5` the best stretches are `5 2 1` and `1 2 5`, which both sum to eight.


![Diagram: eight values, six maxima](../diagrams/sw-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Eight values, width three"]
 A --> B["Six maxima come out"]
 B --> C["Seven drops behind"]
```

</details>
