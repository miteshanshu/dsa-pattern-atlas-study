# Window Feasibility Contract

[Sliding Window](../README.md) | [Repository root](../../README.md)

## What the classes promise

The class `WindowFeasibility` has four entry points. Its `longestWithinBudget` method takes the costs and a budget and returns the length of the longest run of consecutive costs whose sum is at most the budget. Its `trace` method returns the same length and the list of lengths the search asked about, in order. Its two-pointer method returns the same length with two moving edges. The class `WindowFeasibilityOracle` tries every window and is the reference in the tests. The helper `largestFeasible` is the bare search over the range 0 to `n`.

![Diagram: Window Feasibility Contract](../diagrams/window-feasibility-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check cost is not null"] --> B
 B["Check budget and costs are not negative"] --> C
 C["Build prefix sums with exact adds"] --> D
 D["Search the length, return it"]
```

</details>

[Editable diagram](../diagrams/window-feasibility-contract.mmd).

## Inputs

- A null array throws `NullPointerException`. A null test passed to `largestFeasible` does too.
- A negative budget throws `IllegalArgumentException`. A negative cost does too, because the search needs the rule of the proof page.
- A negative `n` passed to `largestFeasible` throws `IllegalArgumentException`.
- A sum that does not fit in a `long` throws `ArithmeticException`, from `Math.addExact`. It is never wrapped silently.
- An empty array returns 0.
- A budget of 0 is allowed. Zero costs then form windows that fit.
- The array is never changed.

## The result

The result is a length from 0 to `cost.length`. It is 0 when every single cost is above the budget. It is `cost.length` when the whole array fits. Equal lengths at different positions are not told apart, since only the length is asked for. The class does not return where the window is.

## The test that `largestFeasible` receives

The test is called with lengths from 1 up to `n`, never with 0. It must be monotone: if it is true for a length, it must be true for every shorter length. The class cannot check this. If the test is not monotone, the result is some value where the test was true and the next value was false, which may not be the largest.

## The trace

The trace holds the best length and a copy of the list of lengths asked about. A caller cannot change the list afterward. The constructor rejects a negative best length. For the sample `2 1 3 1 1 2 4` with budget 5 the list is `4, 2, 3` and the best is 3.

## A short list of cases

- `2 1 3 1 1 2 4`, budget 5: 3.
- `0 0 5 0`, budget 0: 2.
- `5 6`, budget 4: 0.
- `5 6`, budget 11: 2.
- empty array, budget 7: 0.

## What the caller must do

Pass costs that are not negative and a budget that is not negative, and keep the array unchanged while the call runs. Read the result as a length. If the position matters, scan once more for a start whose window cost is at most the budget.

## The practice classes

`EqualSubstringsBudget`, `MostFrequentWindow` and `PoweredCityWindow` are standalone classes whose method names follow the problem titles. They were not run against an online judge. They do not use the classes above. The first two search over a window length with prefix sums, and the third searches over an answer value with a greedy scan that tracks the stations added in range.
