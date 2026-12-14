# The contract of the PrintOrder class and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

## What PrintOrder promises

`PrintOrder.countDown(n)` returns the numbers `n` down to `1` as a list, by a call that adds `n` and then calls on `n - 1`, for `n` from 0 to `5000`. `PrintOrder.countUp(n)` returns `1` up to `n` by a call that calls on `n - 1` and then adds `n`, for the same range. Both throw an `IllegalArgumentException` for anything else, and both return an empty list for `0`.

`PrintOrder.bothOrders(n)` returns the strings `pre k` and `post k` in the order they happen, for the same range. `PrintOrder.maxWaiting(events)` finds the most calls waiting at once in such a list.

`PrintOrder.digitsLeftToRight(n)` and `PrintOrder.digitsRightToLeft(n)` return the decimal digits of a non-negative `int` as numbers, in the order their names say. They throw an `IllegalArgumentException` for a negative `n`, and return `[0]` for `0`.

## What the problem classes promise

- `ExcelTitle.convertToTitle(columnNumber)` returns the Excel column title, for `1 <= columnNumber <= 2^31 - 1`. The call on `(columnNumber - 1) / 26` runs first and the letter is added after it. The result for `columnNumber = 2^31 - 1` is `FXSHRXW`, which the tests check.
- `SwapPairs.swapPairs(head)` swaps every two adjacent nodes by changing links, not values, for a list of `0` to `100` nodes, and returns the new head. The call on the list after the first pair runs before the pair is linked.
- `IntegerWords.numberToWords(num)` returns the English words for `0 <= num <= 2^31 - 1`, with a single space between words and no trailing space, written from the largest group to the smallest.

The three standalone classes do not call the module classes. `SwapPairs` uses a node class with `val` and `next`, which the judge provides, and the module has its own copy for the tests.

![Diagram: the contract](../diagrams/print-order-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reject n below 0 or above the limit"] --> B
 B["Base case: n is 0"] --> C
 C["Pre-order step before the call"] --> D
 D["Call on the smaller input"] --> E
 E["Post-order step after the call"]
```

</details>

## What the classes do not promise

- They do not make a deep chain safe. A chain of tens of thousands of calls would overflow the stack, so `PrintOrder` stops at `5000`.
- They do not print to the screen. The methods return lists and strings, because that is what the tests and the judges compare. The methods are named for the order, and the output is the list.
- They do not handle negative digits. A negative number is rejected.
- `IntegerWords` returns a string, so its pre-order step is the order of the pieces in the string and not a print.
- The trace is a list of strings for teaching. It is not a fast way to count calls.
