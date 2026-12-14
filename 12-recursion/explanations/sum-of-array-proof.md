# Why the reduction is correct and where the calls go

[Recursion](../README.md) | [Repository root](../../README.md)

## Correctness by induction

The claim is that the call for `index` returns the sum of the items from `index` to the end. Take `index` equal to the length. There are no items, the sum is 0, and the call returns 0. Take a smaller `index` and assume the claim for every larger one. The items from `index` are the item at `index` and the items from `index + 1`. By the claim the call on `index + 1` returns the sum of the second group, so adding the item at `index` gives the sum of the whole group. Each call has a larger index than its caller, and the index is bounded by the length, so every chain stops.

## The halves reduction

The same argument works for two halves. A range of no items has the sum 0 and a range of one item has the sum of that item. A longer range is the left half and the right half, which are shorter ranges, so by the claim their calls return their sums, and the sum of the two is the sum of the range. The midpoint is `(from + to) / 2`, which gives two equal halves for an even number of items and a left half one item larger for an odd number, and both halves are smaller than the range, so the calls stop.

## Counting the calls

The one-item reduction makes one call for each item and one for the empty end, so `n + 1` calls, and all of them can be waiting at once. The halves reduction is a tree whose leaves are the `n` single items, and a tree with `n` leaves where every inner node has two children has `n - 1` inner nodes, so `2n - 1` calls. An empty array makes one call. The longest chain of waiting calls is one more than the chain for the larger half, so it is about `log n` deep: for 5 items it is 4, for 1024 items it is 11, and for 1025 items it is 12.

## Where the work happens

The additions happen after the calls return. The call for the last item returns first, and the call for the first item returns last. So the trace of returns lists the totals from the right end to the left end, each the sum of the items from its index on. For `[1, 2, 3]` it lists 3, then 5, then 6.

## The three practice problems

Problem 1945 reduces a number to the sum of its digits again and again, and each repeat is one call on a smaller number. Problem 2221 reduces an array to an array one item shorter in each call. Problem 1639 reduces a position in the target and a column in the words to two smaller pairs. The practice page says how well each of them fits.

![Diagram: the invariant](../diagrams/sum-of-array-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["An empty range has the sum 0"] --> B
 B["Take the item at index"] --> C
 C["Ask the same question about the rest"] --> D
 D["The rest is a shorter range"] --> E
 E["Adding the item gives the total"]
```

</details>

