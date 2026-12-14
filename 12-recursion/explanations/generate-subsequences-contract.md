# The contract of the subsequence classes and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

## What PickNotPick promises

In `PickNotPick`, `all(items)` returns every subsequence of the items as a list of lists, `2^n` of them, in the order the calls reach them, with the kept item first. It accepts at most 16 items, which is `MAX_ITEMS`, and throws `IllegalArgumentException` for a missing array or more items. Each returned list is its own copy.

The method `pickExactly(items, k)` returns the subsequences with exactly `k` items, in the same order as `all` would list them, and throws for a negative `k`. A `k` above the number of items returns an empty list. The method `pickExactlyCalls(itemCount, k)` returns the number of calls that `pickExactly` makes, counted by running it.

The method `trace(items)` writes each subsequence as text, with the items separated by one space and the empty one as `-`. The methods `count(n)` and `callCount(n)` return `2^n` and `2^(n + 1) - 1`, for `n` from 0 to 16, and throw outside that range.

## What the problem classes promise

- In `BinaryWatch`, `readBinaryWatch(turnedOn)` returns every time the watch can show with exactly that many LEDs on, for 0 to 10 by the official limits. The order of the list is not promised, as the statement allows any order.
- In `MaxOrSubsets`, `countMaxOrSubsets(nums)` returns the number of non-empty subsets whose OR is the largest, for 1 to 16 items of 1 to `10^5` by the official limits. It does not change the array.
- In `WordScore`, `maxScoreWords(words, letters, score)` returns the best score of a set of words that the letters can spell, with each letter used once, for up to 14 words by the official limits. It does not change the arrays.

The three standalone classes do not call the module class. Each carries its own recursion, so each can be pasted into a judge on its own. The template class in the guide has the first two methods of `PickNotPick`.

![Diagram: the contract](../diagrams/generate-subsequences-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check the number of items"] --> B
 B["Past the end: record a copy"] --> C
 C["Keep the item, call"] --> D
 D["Remove the item"] --> E
 E["Leave it out, call"]
```

</details>

## What the classes do not promise

- They do not remove equal values, so equal items give repeated lists of values.
- They do not accept more than 16 items in the module class.
- The traces are text for teaching and not a fast way to list subsequences.
- The time is `2^n` calls, and that is the point of the method and not a defect.
