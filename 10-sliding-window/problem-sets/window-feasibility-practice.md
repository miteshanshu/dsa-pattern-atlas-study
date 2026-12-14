# Window Feasibility Practice

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Three problems

These are my own ordered practice notes, not a record of attempts. The statements, examples and limits come from the official pages read for this lesson: [1208](https://leetcode.com/problems/get-equal-substrings-within-budget/) (Medium), [1838](https://leetcode.com/problems/frequency-of-the-most-frequent-element/) (Medium) and [2528](https://leetcode.com/problems/maximize-the-minimum-powered-city/) (Hard). Solutions are in [1208](../solutions/equal-substrings-1208.md), [1838](../solutions/most-frequent-1838.md) and [2528](../solutions/powered-city-2528.md). Each page has complete native code that I tested against a direct oracle, not an online verdict.

The earlier Atlas row that holds Maximum Number of Robots Within Budget, 2398, already uses a budget over a window, so it is not repeated here. The three problems below are the ones I could verify as free to read and not yet used in this repository.

Be aware of two limits. First, no Easy problem is selected here, so the set goes from Medium to Hard. Second, 1208 and 1838 can also be solved with two moving edges in O(n) once the values are sorted for 1838. The search form is used here because it is the lesson, and 2528 is the case where two edges do not apply.

![Diagram: Window Feasibility Practice](../diagrams/window-feasibility-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1208: search the length, prefix sums"] --> B
 B["1838: search the group size on sorted values"] --> C
 C["2528: search the answer, greedy scan"] --> D
 D["One idea: yes up to an edge, no after"]
```

</details>

[Editable diagram](../diagrams/window-feasibility-practice.mmd).

## Easy

No Easy problem is selected in this lesson.

## Medium

### 1208 Get Equal Substrings Within Budget (Medium)

Official 1208: given two strings `s` and `t` of the same length and an integer `maxCost`, changing the i-th character of `s` to the i-th character of `t` costs `|s[i] - t[i]|`, the absolute difference of the ASCII values. Return the maximum length of a substring of `s` that can be changed to the matching substring of `t` with a total cost of at most `maxCost`. If no substring can be changed, return 0. Official limits: `1 <= s.length <= 10^5`, `t.length == s.length`, `0 <= maxCost <= 10^6`, and both strings have only lowercase English letters.

<details>
<summary>Hint 1</summary>

A position that changes costs the gap between the two letters. Write the gaps as an array.
</details>

<details>
<summary>Hint 2</summary>

If a window of some length fits, a shorter window fits too. That lets you search over the length.
</details>

<details>
<summary>Hint 3</summary>

Use prefix sums so one window costs one subtraction, and scan every start for each guessed length.
</details>

### 1838 Frequency of the Most Frequent Element (Medium)

Official 1838: the frequency of an element is the number of times it occurs in an array. Given an integer array `nums` and an integer `k`, one operation chooses an index and increments that element by 1. Return the maximum possible frequency of an element after at most `k` operations. Official limits: `1 <= nums.length <= 10^5`, `1 <= nums[i] <= 10^5` and `1 <= k <= 10^5`.

<details>
<summary>Hint 1</summary>

The target of a group of equal values must be its largest value, because values only go up.
</details>

<details>
<summary>Hint 2</summary>

Sort a copy. For a given target, the cheapest group is the window just before it in sorted order.
</details>

<details>
<summary>Hint 3</summary>

Search over the group size. For one size, scan every end and compare the raise cost with k, using a long.
</details>

## Hard

### 2528 Maximize the Minimum Powered City (Hard)

Official 2528: given a 0-indexed integer array `stations` where `stations[i]` is the number of power stations in city `i`, a station in city `i` powers every city `j` with `|i - j| <= r`. The power of a city is the number of stations that power it. The government will build `k` more stations, each in any city and with the same range, and may build several in one city. Return the maximum possible minimum power of a city. Official limits: `1 <= n <= 10^5`, `0 <= stations[i] <= 10^5`, `0 <= r <= n - 1` and `0 <= k <= 10^9`.

<details>
<summary>Hint 1</summary>

If a minimum power can be reached, a smaller one can too. Search over the answer.
</details>

<details>
<summary>Hint 2</summary>

To check one target, walk from the left and fix each short city before moving on.
</details>

<details>
<summary>Hint 3</summary>

Place the missing stations at the farthest city that still covers the short one, and keep a running count of stations that stop covering.
</details>

## Order

Do 1208 first, where the cost of a window is a plain sum and the search is over the length. Then 1838, where the cost of a group depends on its largest value and the values must be sorted first. Do 2528 last: the unknown is a value for the whole input, and one check is a full left-to-right pass with a running count.
