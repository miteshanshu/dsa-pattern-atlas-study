# Window Feasibility Versus Two Pointers

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Three ways to get the same length

The task is the longest run of costs that adds up to at most a budget. Three methods answer it, and all three exist as code in this repository. I did not time them. The costs below come from the loops.

![Diagram: Window Feasibility Versus Two Pointers](../diagrams/window-feasibility-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Longest window within a budget"] --> B
 B["Every window: O of n squared"] --> C
 C["Search the length: O of n log n"] --> D
 D["Two edges: O of n"]
```

</details>

[Editable diagram](../diagrams/window-feasibility-methods.mmd).

## Method 1: try every window

Start at each position and extend to the right, keeping a running sum. This is `WindowFeasibilityOracle`. It needs O(n squared) steps and O(1) extra space. For `n = 100000` that is billions of steps. For a dozen costs it is the clearest check, and it is the oracle in the tests.

## Method 2: search over the length

Ask whether a window of length `L` fits, for a few values of `L`, by binary search. Each question is one scan over prefix sums. This is `WindowFeasibility.longestWithinBudget`. The time is O(n log n) and the extra space is O(n) for the prefix sums.

## Method 3: two moving edges

Move the right edge one step at a time and move the left edge forward while the window is over budget. This is `longestWithinBudgetTwoPointers`. The time is O(n) and the extra space is O(1). It relies on the same rule as the search, that costs are not negative, so the left edge never has to move back.

## Side by side

| Method | Time | Space | Needs |
| --- | --- | --- | --- |
| Every window | O(n squared) | O(1) | Nothing |
| Search the length | O(n log n) | O(n) | Monotone in length |
| Two edges | O(n) | O(1) | Non-negative costs |

## Which one to use

When the budget rule is a plain sum, two edges are faster and shorter, and for problem 1208 they are a valid solution. I use the search form in this lesson because the same loop also covers questions where the check is not a sum that two edges can follow. In problem 2528 the unknown is a value for the whole input, and one check needs a full left-to-right pass with a running count, so there is no single window to slide. The search handles it without change. In problem 1838 the check for one group size is easy to write as a scan over the sorted values, and the search makes that scan the only part that needs thought.

## What the tests compare

`WindowFeasibilityTest` compares the search and the two-edge class with the oracle on 3000 random arrays of length 0 to 18, with costs drawn from 1, 2, 5 and 40 values, so zeros and ties are common. It checks the number of questions for every `n` up to 60, checks that a run of 100000 costs of 10^12 stays in `long` and asks at most 17 questions, and checks that the fit test is monotone on 500 random arrays. The standalone practice natives are compared with their own oracles in a separate harness.

## A note on the middle

All the searches round the middle up when they keep `lo = mid`. A search that rounds down loops forever on a gap of one. The form `lo + (hi - lo + 1) / 2` also avoids the sum `lo + hi`.
