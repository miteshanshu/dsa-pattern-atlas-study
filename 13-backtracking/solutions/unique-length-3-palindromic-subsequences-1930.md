# 1930 Unique Length-3 Palindromic Subsequences

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

Given a string of 3 to 100000 lowercase letters, count the different palindromes of length three that are subsequences of it. The same palindrome is counted once, however many ways build it.

Example 1: aabca gives 3, which are aba, aaa and aca.
Example 2: adc gives 0.
Example 3: bbcbaba gives 4, which are bbb, bcb, bab and aba.

![Diagram: 1930 Unique Length-3 Palindromic Subsequences](../diagrams/generate-subsequences-solution-1930.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["First and last position"] --> B
 B["Same letter at both ends"] --> C
 C["Any letter between them"] --> D
 D["Each pair is one palindrome"] --> E
 E["Mark the letters between"] --> F
 F["Sum over the 26 letters"]
```

</details>

## Hints

<details>
<summary>Hint 1</summary>

A palindrome of length three is fixed by its first letter and its middle letter, because the last letter equals the first.

</details>

<details>
<summary>Hint 2</summary>

So a palindrome is a pair of letters, and the same pair must be counted once.

</details>

<details>
<summary>Hint 3</summary>

For the first and the last letter, take the first position where the letter appears and the last position where it appears.

</details>

<details>
<summary>Hint 4</summary>

Every letter that appears strictly between those two positions gives one palindrome with that outer letter.

</details>

<details>
<summary>Hint 5</summary>

Mark the letters between them in a table of 26 flags, and add the number of flags that are set.

</details>

<details>
<summary>Hint 6</summary>

Do that for each of the 26 outer letters, and the sum is the answer.

</details>

<details>
<summary>Hint 7</summary>

The inner letter can equal the outer letter, which is how aaa is counted.

</details>

<details>
<summary>Hint 8</summary>

A letter that appears fewer than three positions apart has no room for a middle letter, so it adds nothing.

</details>

<details>
<summary>Hint 9</summary>

The scan is two passes over the string, so 100000 characters are easy.

</details>

## The solution

```java
/** Exact judge adapter for LeetCode 1930. */
class Solution {
    public int countPalindromicSubsequence(String s) {
        int[] first = new int[26];
        int[] last = new int[26];
        for (int c = 0; c < 26; c++) {
            first[c] = -1;
            last[c] = -1;
        }
        for (int i = 0; i < s.length(); i++) {
            int letter = s.charAt(i) - 'a';
            if (first[letter] < 0) {
                first[letter] = i;
            }
            last[letter] = i;
        }
        int total = 0;
        for (int c = 0; c < 26; c++) {
            if (first[c] < 0 || last[c] - first[c] < 2) {
                continue;
            }
            boolean[] between = new boolean[26];
            for (int i = first[c] + 1; i < last[c]; i++) {
                between[s.charAt(i) - 'a'] = true;
            }
            for (int d = 0; d < 26; d++) {
                if (between[d]) {
                    total++;
                }
            }
        }
        return total;
    }
}
```

## Why it is correct

Every palindrome of length three has an outer letter and a middle letter, and its first and last copy of the outer letter can always be moved out to the first and the last position of that letter without changing the middle letter's position, so the palindrome is still a subsequence. So the palindromes with outer letter c are exactly the letters that appear between the first and the last position of c. Different pairs are different palindromes, and each pair is counted once by the flags, so the sum is the number of different palindromes.

## Cost

Two passes to find the first and the last position of each letter, then one scan of the inside of each outer letter, so the time is the length of the string and the space is 26 flags and 52 positions.

## The honest edges

The count of different answers is what makes this a rule on the decision tree and not the tree itself: the tree over 100000 characters would be far too large. The test checks the class against a search over every index triple on short strings, and the three official examples.
