# Practice: three problems on orders and steps

[Backtracking](../README.md) | [Repository root](../../README.md)

## How these were chosen

Each problem below is free on LeetCode and was not used anywhere else in either repository. The first asks for one order that follows a string of steps, the second asks for an order with a fixed number of different gaps, and the third counts the orders that follow a string of steps. The third is a count and not a list, so it is a different use of the same idea rather than a fourth way to write the same search.

![Diagram: From one order to a count](../diagrams/generate-permutations-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A string of I and D"] --> B["Build one order"]
 B --> C["942 by two pointers"]
 C --> D["Fix the gap count"]
 D --> E["667 by one zigzag"]
 E --> F["Count the orders"]
 F --> G["903 by ranks"]
```

</details>

## Easy: DI String Match, 942

The input is a string of at most one hundred thousand characters, each an I or a D. The answer is an arrangement of zero to n that goes up on every I and down on every D, and any valid arrangement is accepted.

The lesson's idea applies directly: the two ends of the free range answer every step. An I takes the smallest value that is left, a D takes the largest, and the last value is whatever remains. The work is one pass over the string, so the length limit is not a problem. The [solution](../solutions/di-string-match-942.md) page has the code and the argument.

## Medium: Beautiful Arrangement II, 667

The input is n and k with one at most k below n at most ten thousand. The answer is an arrangement of one to n whose neighbour gaps take exactly k different sizes, and again any valid arrangement is accepted.

This one is a construction rather than a search: a zigzag over one to k plus one gives the gaps k, k minus one and so on down to one, and the remaining numbers follow in order, which only repeats a gap of one. The [solution](../solutions/beautiful-arrangement-ii-667.md) page shows the construction and the check that it hits k every time.

## Hard: Valid Permutations for DI Sequence, 903

The input is a string of at most two hundred characters. The answer is how many arrangements of zero to n follow every step, modulo one billion and seven.

Generating the orders is impossible at this size, since two hundred steps allow more orders than there are atoms in reach. The count comes from a different question: for a prefix, only the rank of its last value among the values used so far matters, so the search becomes a table of ranks built one step at a time in n squared work. The [solution](../solutions/valid-permutations-for-di-sequence-903.md) page states the table and checks it against a slow count on short strings.

## What to notice

The easy and medium problems ask for one order and the hard one asks for a number. All three follow from the same reading of a string of steps, and the hard one shows why a count is a different problem from a list: the list is too large to write, and the count is small enough to keep in a table.
