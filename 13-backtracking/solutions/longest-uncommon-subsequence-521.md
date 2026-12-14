# 521 Longest Uncommon Subsequence I

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

An uncommon subsequence of two strings is a string that is a subsequence of exactly one of them. Given two strings of 1 to 100 lowercase letters, return the length of the longest uncommon subsequence, or minus one when there is none.

Example 1: aba and cdc give 3.
Example 2: aaa and bbb give 3.
Example 3: aaa and aaa give minus one.

![Diagram: 521 Longest Uncommon Subsequence I](../diagrams/generate-subsequences-solution-521.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take two strings"] --> B
 B["Are they equal?"] --> C
 C["Yes gives minus one"] --> D
 D["No gives the longer length"] --> E
 E["A text is its own subsequence"] --> F
 F["Nothing needs enumerating"]
```

</details>

## Hints

<details>
<summary>Hint 1</summary>

A string is a subsequence of itself, because deleting no characters is allowed.

</details>

<details>
<summary>Hint 2</summary>

So if the two strings differ, the longer one is a subsequence of itself and not of the other.

</details>

<details>
<summary>Hint 3</summary>

The length of the longer string is then the best possible answer, because no subsequence is longer than its own string.

</details>

<details>
<summary>Hint 4</summary>

If the two strings are equal, every subsequence of one is a subsequence of the other, so nothing is uncommon.

</details>

<details>
<summary>Hint 5</summary>

That makes the whole answer one comparison and one maximum.

</details>

<details>
<summary>Hint 6</summary>

The lengths are at most 100, so an int is enough.

</details>

<details>
<summary>Hint 7</summary>

The decision tree of the lesson explains the answer: the branch that takes every character gives the whole text.

</details>

<details>
<summary>Hint 8</summary>

The answer never needs a search over the subsequences, and this page says so plainly.

</details>

<details>
<summary>Hint 9</summary>

The empty string is a subsequence of both strings, so it is never uncommon.

</details>

## The solution

```java
/** Exact judge adapter for LeetCode 521. */
class Solution {
    public int findLUSlength(String a, String b) {
        if (a.equals(b)) {
            return -1;
        }
        return Math.max(a.length(), b.length());
    }
}
```

## Why it is correct

If the two strings differ, the longer one is a subsequence of itself and cannot be a subsequence of the shorter one, so it is uncommon and its length is the best possible. If they are equal, every subsequence of one is a subsequence of the other, because the strings hold the same characters in the same order, so no subsequence is uncommon.

## Cost

One comparison of the strings and one length comparison, so the time is the length of the longer string and the space is constant.

## The honest edges

This is the degenerate case of the lesson and a weak fit for generation: no subsequence is enumerated and the decision tree only explains why the whole text is the answer. The page says that plainly, and the test checks the class against a search over every subsequence of both strings on short pairs.
