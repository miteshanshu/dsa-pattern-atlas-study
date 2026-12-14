# At Most Difference Practice

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Three problems

These are my own ordered practice notes, not a record of attempts. The statements, examples and limits come from the official pages read for this lesson: [2062](https://leetcode.com/problems/count-vowel-substrings-of-a-string/) (Easy), [795](https://leetcode.com/problems/number-of-subarrays-with-bounded-maximum/) (Medium) and [3306](https://leetcode.com/problems/count-of-substrings-containing-every-vowel-and-k-consonants-ii/) (Medium). Solutions are in [2062](../solutions/vowel-substrings-2062.md), [795](../solutions/bounded-maximum-795.md) and [3306](../solutions/vowel-consonant-3306.md). Each page has complete native code that I tested against a direct oracle, not an online verdict.

None of the three asks for a sum. The binary-array form of this row is already solved in [Binary Subarrays With Sum 930](../solutions/binary-sum-930.md). These three use the same difference of two nested counts with other rules: a count of distinct vowels, a bound on the maximum and a count of consonants with all vowels present.

![Diagram: At Most Difference Practice](../diagrams/at-most-difference-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2062: all substrings minus at most 4 vowels"] --> B
 B["795: atMost right minus atMost left minus 1"] --> C
 C["3306: atLeast k minus atLeast k plus 1"] --> D
 D["One idea: subtract two nested counts"]
```

</details>

[Editable diagram](../diagrams/at-most-difference-practice.mmd).

## Easy

### 2062 Count Vowel Substrings of a String (Easy)

Official 2062: a vowel substring is a non-empty substring made only of the vowels `a`, `e`, `i`, `o`, `u` that contains all five of them. Return the number of vowel substrings of `word`. Official limits: `1 <= word.length <= 100` and `word` has only lowercase English letters.

<details>
<summary>Hint 1</summary>

A consonant can never be inside a vowel substring. Split the word at consonants first.
</details>

<details>
<summary>Hint 2</summary>

Inside a run every substring is made of vowels. Count all of them, then take away the ones that lack a vowel.
</details>

<details>
<summary>Hint 3</summary>

Use the window to count substrings with at most four distinct vowels, and subtract from `len(len+1)/2` for each run.
</details>

## Medium

### 795 Number of Subarrays with Bounded Maximum (Medium)

Official 795: given an integer array `nums` and two integers `left` and `right`, return the number of contiguous non-empty subarrays whose maximum element lies in `[left, right]`. The answer is guaranteed to fit in a 32-bit integer. Official limits: `1 <= nums.length <= 10^5`, `0 <= nums[i] <= 10^9` and `0 <= left <= right <= 10^9`.

<details>
<summary>Hint 1</summary>

The maximum of a subarray is at most `b` exactly when it holds no value above `b`.
</details>

<details>
<summary>Hint 2</summary>

Count the subarrays with maximum at most `right`, then take away those with maximum at most `left - 1`.
</details>

<details>
<summary>Hint 3</summary>

For each end, only the distance to the latest value above the bound matters. Keep the two counts in a `long`.
</details>

### 3306 Count of Substrings Containing Every Vowel and K Consonants II (Medium)

Official 3306: given a string `word` and a non-negative integer `k`, return the number of substrings of `word` that contain every vowel (`a`, `e`, `i`, `o`, `u`) at least once and exactly `k` consonants. Official limits: `5 <= word.length <= 2 * 10^5`, `word` has only lowercase English letters and `0 <= k <= word.length - 5`.

<details>
<summary>Hint 1</summary>

Both parts of the rule, the vowels and the consonant count, only grow as the window gets longer.
</details>

<details>
<summary>Hint 2</summary>

Count the substrings with all five vowels and at least `m` consonants, then subtract the count for `m + 1`.
</details>

<details>
<summary>Hint 3</summary>

When the window is valid, remove from the left until it is not, then add the number of starts that are valid.
</details>

## Hard

No Hard problem is selected in this lesson.

## Order

Do 2062 first, since the window only has to count substrings with at most four distinct vowels. Then 795, where the window collapses to one index because the rule is about a maximum. Do 3306 last, because it turns the inequality around and adds the number of valid starts.
