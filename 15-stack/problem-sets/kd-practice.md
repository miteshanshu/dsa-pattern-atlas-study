[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the remove k digits row

## What the row already holds

The row's own question is the smallest number after k removals, and the two routes for it are complete here, so no practice slot is spent on the plain version. The two picks spend the same budget with an extra constraint and walk digits until one descent settles everything.

## Pick one: 2030 Smallest K-Length Subsequence With Occurrences of a Letter, Hard

A string, a length k, a letter and a repetition count, and the answer is the smallest subsequence of length k in which the letter appears at least that many times. The official examples are the string lee with k three, the letter e and a repetition of one, answering eet, and the string leetcode with the same arguments answering ecde. The official statement is at https://leetcode.com/problems/smallest-k-length-subsequence-with-occurrences-of-a-letter/ and the method name smallestSubsequence follows the official template.

The lesson is the row's stack with two budgets instead of one. The first budget is the length, which limits how many digits may be evicted, and the second is the count of the required letter, which limits how many of that letter may be evicted. A pop is allowed only while both budgets can still be met from what is left, and the tail is topped up at the end so the count is reached.

## Pick two: 738 Monotone Increasing Digits, Medium

An integer, and the answer is the largest number no larger than it whose digits do not decrease from left to right. The official examples are ten answering nine, one two three four answering itself, and three three two answering two nine nine. The official statement is at https://leetcode.com/problems/monotone-increasing-digits/ and the method name monotoneIncreasingDigits follows the official template.

The lesson is the row's descent, read as a walk from the left. The first place where a digit is larger than the one after it is the only place that can shrink, and everything after it becomes a nine so the number stays as large as possible.

## How the two fit the row

- 2030 is the row's stack with the budget split between a length and a letter count, which is the same eviction rule under two limits.
- 738 is the row's first descent, found once and then finished from the right, which is the row's single decision without a stack.
- Neither is the row's own question, and each page says plainly which part of the row it uses.

## What to do

1. Walk 2030 on the second official example and write the stack and both budgets after each character.
2. Say why a pop has to leave enough characters behind to reach the length and enough letters behind to reach the count.
3. Walk 738 on the third official example and write the digit where the descent is found and the digits that become nines.
4. Say why the digits before the descent never change, and why they must be reduced by one when the descent is at the first pair.

![Diagram: Two picks, two budgets](../diagrams/kd-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2030 spends a budget"]
 A --> B["738 walks digits"]
 B --> C["Both choose greedily"]
```

</details>

