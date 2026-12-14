# Swapping, the used array, and a loop that steps to the next permutation

[Recursion](../README.md) | [Repository root](../../README.md)

## Three ways to list every permutation

- Swapping: one array, a call swaps each free item into its position and back.
- The used array: a path, and a flag for each item the path holds.
- A loop of next-permutation steps: start from the sorted array, and repeatedly find the next larger ordering by finding the last place where the order rises, swapping in the next larger item after it, and reversing the tail.

The tests compare the used-array form with the loop exactly, in the same order, for every size from 0 to 8, and compare the swapping form with it as sets of lists. They compare both forms for repeated values with the loop, which makes each distinct ordering once, for 500 random lists of values from 0 to 3.

## Calls and orders

- 3 items: both recursive forms make 16 calls for 6 permutations. The orders differ after `2 3 1`.
- 8 items: both make 109601 calls for 40320 permutations.
- The items `1 1 2`: the plain forms list 6 permutations, and the forms for repeated values list 3 in 9 calls each.

## Where each wins

The swapping form needs no extra array of flags and no path list, since the array itself is the path. It fits when the array may be changed in place, or when a copy is cheap. The used-array form keeps the input in order and builds the path in the order of the positions, which is the natural order for a lesson and for problems that count sequences, as in problem 1079, where the path of each length counts. The next-permutation loop uses no stack and gives the lexicographic order, and it handles repeated values with no extra rule, but it cannot cut a branch, since it never builds a prefix. A recursion with a refusal test can skip every permutation that begins with a bad prefix, as problem 996 does.

## The cost

All three take time that grows as `n!`. A recursion makes up to the sum of `n! / (n - k)!` calls, and the loop makes about `n!` steps, each step costing a scan. A recursion with a refusal test can do far less. Problem 996 on the triangular numbers 0, 1, 3, 6, 10, 15, 21, 28, 36, 45, 55 and 66 makes 725 calls where the plain form would make over a billion.

![Diagram: the forms](../diagrams/generate-permutations-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Swapping: the array is the path"] --> B
 B["Used array: flags mark the path"] --> C
 C["Distinct: set or sort and skip"] --> D
 D["Refusal: cut a bad prefix"] --> E
 E["Next-permutation loop: no stack"]
```

</details>

## Measured against the tests

The practice classes are compared with other methods. Problem 2231 is compared with a sort of the digits by parity, which is a different method. Problem 1079 is compared with a table that adds one letter at a time with binomial counts in the separate harness, and with a set of the permutations of every mask of the tiles in the module tests. Problem 996 is compared with a table over masks of positions, which is a different method, and with a test of every distinct permutation in the module tests, which shares the permutation idea with the solution.
