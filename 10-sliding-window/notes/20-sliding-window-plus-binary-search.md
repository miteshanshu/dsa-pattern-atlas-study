# Sliding Window + Binary Search

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Start with one array

Take the costs `2 1 3 1 1 2 4` and a budget of 5. The question is the length of the longest run of consecutive costs that adds up to at most 5. The run `1 3 1` costs 5, so length 3 works. No run of length 4 works, because the four-long sums are 7, 6, 7 and 8. So the answer is 3.

The earlier rows of this chapter moved a window with two edges. This row does something else. It treats "does a window of length `L` fit?" as a yes or no question, and it finds the best `L` by asking that question about a few lengths, not about all of them.

The PDF maps this row to one technique, Window Feasibility Checking.

## What the task asks

I get a rule that can be checked on a window, and I want the largest window size, or the largest value of some quantity, for which the rule can be met. Two forms appear in this lesson. In the first, the unknown is the window length, as above. In the second, the unknown is a value for the whole problem, such as the best minimum power of a city, and the scan that checks one value uses a window of nearby positions.

## The one idea

If a window of length `L` fits, then a window of length `L - 1` fits too. With costs that are never negative, drop one end of the fitting window and the cost cannot go up. So the answer to "does length `L` fit?" is yes for every length up to some edge and no for every length after it. A search for that edge needs only about `log2(n)` questions.

![Diagram: Sliding Window + Binary Search](../diagrams/20-sliding-window-plus-binary-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Guess a length L"] --> B
 B["Scan: does some window of L fit?"] --> C
 C["Yes: try longer. No: try shorter"] --> D
 D["Keep the largest length that fits"]
```

</details>

[Editable diagram](../diagrams/20-sliding-window-plus-binary-search.mmd).

The check for one length is a scan. With prefix sums, the cost of the window that starts at `s` is one subtraction, so one scan is O(n). The search asks at most `floor(log2(n)) + 1` questions, so the whole run is O(n log n). See [WindowFeasibility](../src/main/java/atlas/window/WindowFeasibility.java).

## When the unknown is a value

In the second form the search is over the answer, not over a length. Ask "can every city reach power `T` with at most `k` new stations?" If `T` can be reached, `T - 1` can too, because the same stations work. So again the answers are yes up to an edge and no after it. The scan that checks `T` walks the cities from left to right and keeps a running count of the new stations whose range covers the current city. That running count is a window of positions. Problem 2528 on the practice page works this way.

The helper `largestFeasible` in the class is the same loop for both forms. It takes an upper limit and a yes or no test, and it returns the largest value for which the test holds, starting from the safe value 0.

## A trace of the sample

The ledger on [its own page](../worked-examples/window-feasibility-ledger.md) shows each question. The short version for the costs above:

- Length 4 is asked first. The range is 0 to 7, and the first guess is `0 + (7 - 0 + 1) / 2 = 4`. Every window of length 4 costs more than 5, so the answer is no and the upper limit drops to 3.
- Length 2 is asked next. The window `2 1` costs 3, so the answer is yes and the lower limit rises to 2.
- Length 3 is asked last. The window `1 3 1` costs 5, so the answer is yes and the search ends with 3.

Three questions were asked, and the same run printed by the class is `best=3 probes=[4, 2, 3]`.

## Cost

Each question costs O(n) after one O(n) pass for the prefix sums. The number of questions is at most `floor(log2(n)) + 1`, which is 17 for 100000 lengths. So the time is O(n log n) and the extra space is O(n). A single pass with two moving edges answers the length question in O(n), and the [comparison page](../comparisons/window-feasibility-versus-two-pointers.md) says when each method is the better choice.

## Mistakes worth naming

- Searching when the answer is not monotone. If a longer window can fit while a shorter one does not, the search can skip the right answer. Negative costs break the rule, so the class rejects them.
- Taking the middle with `(lo + hi + 1) / 2` on large values. It can overflow. The class uses `lo + (hi - lo + 1) / 2`.
- Using `(lo + hi) / 2` in a loop that sets `lo = mid`. The loop then never moves. When the loop keeps the lower end, the middle must round up.
- Forgetting the safe value. Length 0 always fits, so the search starts from it and never asks about it.
- Scanning for one length with a nested loop. Prefix sums make each window a subtraction.
- Using `int` for sums. A window of 100000 costs can pass the `int` range, and the class adds with `Math.addExact` on `long`.

## Recognizing it in a problem

The cues are these. The statement asks for the largest or smallest size, or the best value, and a check for one size is easy to write as a scan. A budget, a limit on changes or a required minimum is present, and making the target easier keeps a solution valid. If the statement asks for a longest window with a sum limit and the values can be negative, the rule is not monotone and prefix sums with a different structure are needed.

## Habits that keep it correct

State the monotone rule in one sentence before writing the loop. Decide whether the search keeps the largest yes or the smallest yes, and write the middle to match. Test the check on its own, then test the search against a quadratic oracle on small arrays with ties and zeros. The tests in this lesson check 3000 random arrays of length 0 to 18.

## Questions to answer before moving on

1. Why is "a window of length L fits" monotone in L when costs are not negative?
2. Why must the middle round up when the loop sets `lo = mid`?
3. Why does the second form still need a monotone yes or no answer?
4. How many questions does the search ask for 100000 lengths?
5. When is a single pass with two edges simpler than the search?

## Where to go next

The [proof page](../explanations/window-feasibility-proof.md) turns these claims into an invariant. The [contract page](../explanations/window-feasibility-contract.md) fixes the input rules. The [comparison](../comparisons/window-feasibility-versus-two-pointers.md) sets the search next to two edges and to checking every window. The [worked ledger](../worked-examples/window-feasibility-ledger.md) follows the sample question by question. The [practice set](../problem-sets/window-feasibility-practice.md) lists three problems, and the solutions are [1208](../solutions/equal-substrings-1208.md), [1838](../solutions/most-frequent-1838.md) and [2528](../solutions/powered-city-2528.md). The reusable pattern is [Window Feasibility Checking](../../patterns/window-feasibility-checking.md).
