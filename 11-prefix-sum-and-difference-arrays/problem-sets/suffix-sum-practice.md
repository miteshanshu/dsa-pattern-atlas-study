# Suffix Sum Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

These are my own ordered practice notes, not a record of attempts. The statements, examples and limits come from the official pages read for this lesson: [1422](https://leetcode.com/problems/maximum-score-after-splitting-a-string/) (Easy), [2483](https://leetcode.com/problems/minimum-penalty-for-a-shop/) (Medium) and [123](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/) (Hard). All three were free to read when I checked, and none of them was used in this repository before this row.

Be aware of two limits. First, 1422 and 2483 can also be solved with one running variable, and the standalone class for 1422 does that, so only the main class and the native class for 2483 hold the array. Second, 123 builds its right side with a maximum and not a sum. It is here because the habit of accumulating from the end is the same, and the pages say where it is not a sum.

![Diagram: Suffix Sum Practice](../diagrams/suffix-sum-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1422: ones from the right"] --> B
 B["2483: busy hours from the right"] --> C
 C["123: best trade from the right"] --> D
 D["One idea: accumulate from the end"]
```

</details>

[Editable diagram](../diagrams/suffix-sum-practice.mmd).

## Easy

### 1422 Maximum Score After Splitting a String (Easy)

Official 1422: given a string `s` of zeros and ones, return the maximum score after splitting the string into two non-empty substrings, a left substring and a right substring. The score after splitting is the number of zeros in the left substring plus the number of ones in the right substring. Official limits: `2 <= s.length <= 500` and `s` consists of the characters 0 and 1 only.

<details>
<summary>Hint 1</summary>

The score of one cut is a count of zeros on the left plus a count of ones on the right. Which of the two is a count of a tail?
</details>

<details>
<summary>Hint 2</summary>

Count the ones from the right once. Walk the cut from the left and keep the zeros on the left as a running count.
</details>

<details>
<summary>Hint 3</summary>

Do not cut before position 0 or after the last character, since both parts must be non-empty.
</details>

## Medium

### 2483 Minimum Penalty for a Shop (Medium)

Official 2483: given a 0-indexed string `customers` of the characters N and Y, where Y means customers come at that hour and N means none come. If the shop closes at hour `j`, with `0 <= j <= n`, the penalty grows by 1 for every hour the shop is open and no customers come, and by 1 for every hour the shop is closed and customers come. Return the earliest hour at which the shop must be closed to incur the minimum penalty. A shop that closes at hour `j` is closed at hour `j`. Official limits: `1 <= customers.length <= 10^5` and `customers` consists of Y and N only.

<details>
<summary>Hint 1</summary>

Closing at hour `j` costs the quiet hours before `j` plus the busy hours from `j` on. Which of these is a suffix count?
</details>

<details>
<summary>Hint 2</summary>

Build the suffix counts of busy hours, then walk `j` from 0 up to and including `n` with a running count of quiet hours.
</details>

<details>
<summary>Hint 3</summary>

Replace the answer only when the penalty is strictly smaller, so the earliest hour is kept.
</details>

## Hard

### 123 Best Time to Buy and Sell Stock III (Hard)

Official 123: given an array `prices` where `prices[i]` is the price of a stock on day `i`, find the maximum profit with at most two transactions. A new transaction cannot start before the previous one is sold. Official limits: `1 <= prices.length <= 10^5` and `0 <= prices[i] <= 10^5`.

<details>
<summary>Hint 1</summary>

Two trades that do not overlap are separated by a day. What can you say about the days on each side?
</details>

<details>
<summary>Hint 2</summary>

For each day, the best trade up to it comes from the left. The best trade from it on can be built from the right.
</details>

<details>
<summary>Hint 3</summary>

Walk the days and add the left value and the right value. The largest sum is the answer, and the right pass takes a maximum and not a sum.
</details>

## Order

Do 1422 first, where the right side is a count of ones and the cut moves one step at a time. Then 2483, where the same count is paired with a running count of quiet hours and a tie must keep the earliest hour. Do 123 last: the right side is a best trade, so it is built from the right with a maximum, and it is easy to call that a sum.
