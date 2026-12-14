# Why the forms reach every permutation once

[Recursion](../README.md) | [Repository root](../../README.md)

## The invariant of the swapping form

At a call for index `i`, positions 0 to `i - 1` hold the items chosen so far, and positions `i` to the end hold the items not chosen, in some order. This is true at the first call, with `i` equal to 0. The loop swaps the item at position `j`, for `j` from `i` to the end, into position `i`. Now positions 0 to `i` hold the chosen items, and the rest hold the others, so the claim holds for the call with `i + 1`. When that call returns, it has swapped back whatever it swapped, so the array is as it was when the call for `i + 1` began. The swap of `i` and `j` is undone by swapping them again. So the next `j` starts from the same array the call received.

## Every permutation once

The call at index `i` makes one child for each free position, which is `n - i` children, and each child puts a different position's item at index `i`. With distinct items, two children differ in the item at index `i`. A path from the top to the end makes one choice for each index, and two different paths differ at their first different choice, so they end in different arrays. There are `n` times `n - 1` times down to 1 leaves, which is `n!`. Every permutation is reached, because from any target ordering the choice at index `i` is the position now holding the target item for that index.

## The invariant of the used array

At a call, the path holds `k` items, and `used[i]` is true for exactly the items in the path. The call tries each item with `used[i]` false, so each child extends the path by an item it does not hold. It sets the flag before the call and clears it after, so the call for the child sees the flag set and the next sibling sees it clear. A path of `n` items is a permutation. Two paths differ at their first different choice. The number of children at depth `k` is `n - k`, so the leaves are `n!`.

## Counting the calls

Depth `k` has `n! / (n - k)!` calls, because each call at depth `k - 1` makes `n - k + 1` children. So the total is the sum of `n! / (n - k)!` for `k` from 0 to `n`. For 3 items: 1, 3, 6, 6, which is 16. The test checks the formula against the counted calls for every `n` from 0 to 8, for both forms.

![Diagram: the invariant](../diagrams/generate-permutations-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Positions before i hold the chosen"] --> B
 B["Positions from i hold the free items"] --> C
 C["Swap item j into position i"] --> D
 D["Call for i + 1"] --> E
 E["Swap back, then try j + 1"]
```

</details>

## Repeated values in the swapping form

At a call, the free positions hold a multiset of values. The loop swaps in each position, but a value that was swapped in already for this call gives the same child, so the call skips it. This keeps one child for each distinct value among the free items. By the same argument as before, two children differ in the value at index `i`, so the leaves are the distinct permutations, once each.

## Repeated values in the used-array form

After sorting, equal values sit next to each other. The rule skips item `i` when it equals item `i - 1` and item `i - 1` is not used. So among equal copies, a copy can go into the path only when the copy before it is already there. The copies enter the path in left to right order, so a path holds a prefix of each run of equal copies at any time. Two index paths that give the same value sequence differ only by which copy was used, and the rule keeps only the one that uses the copies in order. Every distinct value sequence has such a path, so it is reached once. For `1 1 2` that gives 3 permutations in 9 calls.

## Why the refusal is safe

Problem 996 refuses an item when its sum with the item placed before it is not a perfect square. Any permutation that places the two next to each other is not squareful, so nothing is lost by refusing. Problem 2231 swaps only digits of the same parity. A digit of a different parity can never end in that position by allowed swaps, because a swap of two digits of the same parity leaves the parity of the digit at every position unchanged. The call for index `i` can choose any later digit of the parity of the digit now at `i`, so it reaches every number that the allowed swaps can make.

## What the forms do not prove

The proof says nothing about speed beyond the count of calls. It does not say the order of the two forms is the same, and it is not. It does not say which refusal tests are right, which the comparison with other methods checks.
