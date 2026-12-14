# The contract of the subset classes and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

## What IncludeExclude promises

In `IncludeExclude`, `all(items)` returns every subset as a list of lists, `2^n` of them, with the include side first. It accepts at most 16 items, which is `MAX_ITEMS`, and throws `IllegalArgumentException` for a missing array or more items. Each returned list is its own copy, and the array is not changed.

The method `recordEveryCall(items)` returns the same `2^n` subsets in the order of the loop form, where a subset comes before the subsets that extend it. The method `loopCalls(n)` returns the calls of that form for `n` items, counted by running it, and throws for `n` outside 0 to 16.

The method `distinct(items)` returns every distinct subset of items that may repeat, as sorted lists, and does not change the array. The method `distinctCallCount(items)` returns its calls, counted by running it.

The method `withSum(items, target)` returns the subsets of positive items whose sum is exactly the target, and `withSumCalls(items, target)` returns its calls. Both throw for an item below 1 or a negative target. With equal items in the array, `withSum` lists subsets of positions, so equal lists of values can appear more than once.

The method `text(subsets)` writes each subset as items separated by one space, and the empty one as `-`.

## What the problem classes promise

- In `BuyChocolates`, `buyTwo(prices, money)` returns the money left after the cheapest two chocolates, or the money when two cannot be bought, for 2 to 50 prices of 1 to 100 and money of 1 to 100 by the official limits. It does not change the array.
- In `ConcatLength`, `longestUnique(arr)` returns the longest total length of words, taken in any subset of the list, whose letters are all different, for 1 to 16 words by the official limits.
- In `TransferRequests`, `maxRequests(n, requests)` returns the most requests that leave every building at net change zero, for 1 to 20 buildings and 1 to 16 requests by the official limits. It does not change the array.

The three standalone classes do not call the module class. Each carries its own recursion, so each can be pasted into a judge on its own. The template class in the guide has the methods `all`, `distinct` and `withSum`.

![Diagram: the contract](../diagrams/generate-subsets-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check the number of items"] --> B
 B["Is the include side allowed?"] --> C
 C["Include, call, take out"] --> D
 D["Exclude, call"] --> E
 E["Record a copy at the end"]
```

</details>

## What the classes do not promise

- They do not accept more than 16 items in the module class.
- The loop form and the plain form list the same subsets in different orders.
- The text lines are for teaching and not a fast way to list subsets.
- The time is up to `2^n` calls, and that is the point of the method and not a defect.
