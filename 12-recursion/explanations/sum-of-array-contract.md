# The contract of the RecursiveReduction class and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

## What RecursiveReduction promises

In `RecursiveReduction`, `sum(values)` returns the sum of the items as a `long`, for a length from 0 to `2000`. The sum of no items is 0. The input is not changed. It throws an `IllegalArgumentException` for a longer array.

Also there, `sumByHalves(values)` returns the same sum by two halves, with the same limit.

Also there, `sumRange(values, from, to)` returns the sum of the items from `from` to `to`, both included. It throws an `IllegalArgumentException` unless `0 <= from`, `to < length` and `from <= to + 1`. An empty range, where `to` is `from - 1`, returns 0.

Also there, `returnTrace(values)` returns the returns of the one-item reduction as `return i total`, from the last item to the first, where `total` is the sum from `i` on. The method `callCount(length)` returns `length + 1`. The method `halvesCallCount(length)` returns `2 * length - 1`, and 1 for no items. The method `halvesDepth(length)` returns the most calls waiting in the halves reduction. All of them reject a length below 0 or above `2000`.

## What the problem classes promise

- In `ConvertedDigitSum`, `getLucky(s, k)` converts each letter to its position in the alphabet, adds the digits of those positions, and sums the digits of the result again until the sum has been taken `k` times in all. The text has 1 to 100 lowercase letters and `k` is from 1 to 10 by the official limits.
- In `TriangularSum`, `triangularSum(nums)` returns the last item left after the array is replaced by sums of neighbors modulo 10 until one item remains. The array has 1 to 1000 digits by the official limit. The input array is not changed.
- In `TargetStringWays`, `numWays(words, target)` returns the number of ways to form the target from the columns of the words, modulo `10^9 + 7`. There are 1 to 1000 words of the same length, up to 1000 letters, and the target has up to 1000 letters by the official limits.

The three standalone classes do not call the module class. Each carries its own recursion, so each can be pasted into a judge on its own.

![Diagram: the contract](../diagrams/sum-of-array-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reject lengths above the limit"] --> B
 B["Stop with 0 at the end"] --> C
 C["Ask for the rest"] --> D
 D["Add one item"] --> E
 E["Return a long"]
```

</details>

## What the classes do not promise

- They do not make a long array safe. A chain of tens of thousands of calls would overflow the stack, so the module class stops at `2000` items.
- They do not return an `int`. The sum of 2000 large items needs a `long`.
- They do not copy the array. The one-item reduction passes an index.
- The trace is a list of strings for teaching. It is not a fast way to compute a sum.
