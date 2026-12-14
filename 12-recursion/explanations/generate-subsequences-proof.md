# Why pick or not pick reaches every subsequence once

[Recursion](../README.md) | [Repository root](../../README.md)

## The invariant

At a call for position `i`, the list holds exactly the items from positions 0 to `i - 1` that were kept, in order, and nothing else. At the first call `i` is 0 and the list is empty, so the claim holds. Suppose it holds for a call at position `i`. The first child adds the item at `i` and is called for `i + 1`, so its list is the kept items from 0 to `i`, with the item at `i` kept. The call removes the item when the first child returns, which is correct because the first child leaves the list as it found it, and the second child is called for `i + 1` with the item left out. So the claim holds for both children.

## Every subsequence once

A subsequence is fixed by a choice of keep or leave for each of the `n` positions. A path from the first call down to a call at position `n` makes one choice for each position, and two different paths differ in some choice, so they give different subsequences, as sets of positions. Every choice of `n` keeps and leaves is a path, because each call has both children. So the calls at position `n` are the subsequences of the positions, each once. With equal values, such as `[2, 2, 2]`, different sets of positions can read as the same values, and the method still lists each set of positions once.

## The number of calls and the depth

The calls form a tree where each call before position `n` has two children. Level `j` has `2^j` calls for `j` from 0 to `n`, so the total is `2^(n + 1) - 1`. The calls waiting on the stack at one time are the ones on one path, so at most `n + 1`, which is 17 for 16 items. The list has at most `n` items, and the records hold `2^n` copies, so the memory is dominated by the records.

## The proof for the pruned form

In `pickExactly`, a call is cut when the list has `k` items, after it records the list, or when fewer than `k - (items in the list)` positions are left. The first cut loses nothing, because adding more items would make the list longer than `k`. The second cut loses nothing, because even keeping every remaining item cannot reach `k`. Every subsequence with exactly `k` items is on a path where neither cut happens before it, so it is still found once, and the tests compare the result with a loop over masks, in the same order.

## The proof for the practice problems

Problem 2044: the OR of a subset is never smaller than the OR of any part of it, because OR never clears a bit. So the largest OR is the OR of all the items. The method counts the subsets whose OR equals it. The empty subset has OR 0, and every item is at least 1, so the empty subset is never counted and no special case is needed.

Problem 1255: a set of words is valid when no letter is used more times than it appears. A call for word `i` decides the word. It spends the letters of the word when it picks it, and it gives them back before it returns, so the second call sees the letters that the call was given. The call returns the best score over the words from `i` on, so the top call returns the best over all sets of words.

Problem 401: the watch has 10 LEDs, and a time is valid when the hour is at most 11 and the minute is at most 59. The method decides each LED, and a call with too many LEDs on stops, because the count only grows.

![Diagram: the invariant](../diagrams/generate-subsequences-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The list holds the kept items before i"] --> B
 B["Keep item i: add it"] --> C
 C["Call for i + 1"] --> D
 D["Remove item i again"] --> E
 E["Call for i + 1 with it left out"]
```

</details>

## What the method does not prove

It does not remove equal values: with `[2, 2, 2]` the 8 subsequences read as 4 different lists of values. A problem that asks for different lists needs a rule on top, such as sorting and skipping a value that repeats the one before it, and the guide does not include that rule.
