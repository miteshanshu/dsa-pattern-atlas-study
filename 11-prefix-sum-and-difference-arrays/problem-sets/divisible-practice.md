# Subarray Sum Divisible by K Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution and by the class of this row. Read the hints in order; each one gives away a little more. The statements, examples and constraints were read from the saved official GraphQL responses, all three problems are free, and no online verdict is claimed. The saved responses carry no Java method templates, so the method names are my own choice.

- [974 Subarray Sums Divisible by K](https://leetcode.com/problems/subarray-sums-divisible-by-k/) (Medium): the exact count of this row.
- [523 Continuous Subarray Sum](https://leetcode.com/problems/continuous-subarray-sum/) (Medium): existence, with a minimum length of two.
- [1590 Make Sum Divisible by P](https://leetcode.com/problems/make-sum-divisible-by-p/) (Medium): the shortest run to remove.

Honest edges. Subarray Sum Equals K (560), Binary Subarrays With Sum (930), Count Number of Nice Subarrays (1248) and Number of Submatrices That Sum to Target (1074) ask for counts with an exact sum, not a remainder, and already appear in earlier rows, so they are not repeated here. No Hard problem was selected: the three problems above cover the count, the existence form and the shortest-run form of the same idea.

![Diagram: the practice set](../diagrams/divisible-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One idea: equal remainders close a divisible run"] --> B
 B["974: count with a frequency map"] --> C
 C["523: earliest position proves length two"] --> D
 D["1590: latest position gives the shortest run"]
```

</details>

[Editable diagram](../diagrams/divisible-practice.mmd).

## Easy

No Easy problem is listed in this row. The count form of the idea is already Medium, and the earlier prefix rows carry the easier counting problems.

## Medium

### 974 Subarray Sums Divisible by K (Medium)

[Problem](https://leetcode.com/problems/subarray-sums-divisible-by-k/) | [Solution](../solutions/subarray-sums-974.md)

<details>
<summary>Hint 1</summary>

A run is divisible by k exactly when its two boundaries carry the same prefix remainder. What should the map store for each remainder when a count is wanted?

</details>

<details>
<summary>Hint 2</summary>

Fold every residue to the least non-negative one with ((x % k) + k) % k before it touches the map, and seed the map with remainder 0 seen once. Count before you record.

</details>

<details>
<summary>Hint 3</summary>

Walk the values once: prefix = fold(prefix + value); add the stored count of prefix; then merge one more sighting. Keep the prefix and the count in long.

</details>

### 523 Continuous Subarray Sum (Medium)

[Problem](https://leetcode.com/problems/continuous-subarray-sum/) | [Solution](../solutions/continuous-sum-523.md)

<details>
<summary>Hint 1</summary>

The run must have length at least two, so a count is not enough. What should the map store for each remainder when a length must be proved?

</details>

<details>
<summary>Hint 2</summary>

Store the earliest position of each remainder. When the same remainder returns at distance two or more, the run between is a good one. A later record of the same remainder must not overwrite the earliest position.

</details>

<details>
<summary>Hint 3</summary>

Seed remainder 0 at position -1, fold the prefix each step, and return true as soon as i - earliest >= 2. Zero is a multiple of every k, so two zeros in a row already answer yes.

</details>

### 1590 Make Sum Divisible by P (Medium)

[Problem](https://leetcode.com/problems/make-sum-divisible-by-p/) | [Solution](../solutions/min-removal-1590.md)

<details>
<summary>Hint 1</summary>

Removing a run leaves total - run, and that is divisible by p exactly when the run's remainder equals the total's remainder. What should the map store when the shortest run is wanted?

</details>

<details>
<summary>Hint 2</summary>

Store the latest position of each remainder. At each step the wanted earlier remainder is (prefix - need + p) % p, and i - latest is a candidate length. If the total's remainder is 0, the answer is 0 without any walk.

</details>

<details>
<summary>Hint 3</summary>

Removing the whole array is not allowed, so a best length equal to n means -1. Keep the total and the prefix in long; p can reach 10^9.

</details>

## Order

Do 974 first, exactly as the lesson walks it. Then 523, where the payload changes from a count to an earliest position. Then 1590, where the payload changes again to a latest position and the lookup gains the subtraction of the earlier rows, taken modulo p. The [ledger](../worked-examples/divisible-ledger.md) and the three solutions are there to check each step.
