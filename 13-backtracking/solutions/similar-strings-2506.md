# 2506 Count Pairs Of Similar Strings

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

Two words are similar when they hold exactly the same letters. Given 1 to 100 words of 1 to 100 lowercase letters, count the pairs of indices whose words are similar.

Example 1: aba, aabb, abcd, bac and aabc give 2 pairs.
Example 2: aabb, ab and ba give 3 pairs.
Example 3: nba, cba and dba give 0 pairs.

![Diagram: 2506 Count Pairs Of Similar Strings](../diagrams/subsets-with-duplicates-solution-2506.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take one word"] --> B
 B["Sort its letters"] --> C
 C["Drop the repeats"] --> D
 D["The key is its letter set"] --> E
 E["Count equal keys"] --> F
 F["Answer is the pair count"]
```

</details>

## Hints

<details>
<summary>Hint 1</summary>

What matters about a word is which letters it holds, and not how many times each appears.

</details>

<details>
<summary>Hint 2</summary>

A canonical key turns two similar words into the same text.

</details>

<details>
<summary>Hint 3</summary>

Sort the letters of a word: equal letters then sit next to each other.

</details>

<details>
<summary>Hint 4</summary>

While reading the sorted letters, append a letter only when it differs from the letter before it.

</details>

<details>
<summary>Hint 5</summary>

Two words are similar exactly when their keys are equal, because a key lists each letter that appears once.

</details>

<details>
<summary>Hint 6</summary>

Count the pairs with two loops over the keys, and not over the words.

</details>

<details>
<summary>Hint 7</summary>

The number of pairs is at most the number of pairs of 100 words, so a count in an int is enough.

</details>

<details>
<summary>Hint 8</summary>

A word of one letter has a key of one letter, so it is similar only to words with the same single letter.

</details>

<details>
<summary>Hint 9</summary>

The key needs no set and no map, because the sorted order already groups the equal letters.

</details>

## The solution

```java
import java.util.Arrays;

/** Exact judge adapter: sort the letters of every word, drop the repeats to make a key, and count the pairs of equal keys. */
class Solution {
    public int countPairs(String[] words) {
        String[] keys = new String[words.length];
        for (int i = 0; i < words.length; i++) keys[i] = key(words[i]);
        int total = 0;
        for (int i = 0; i < keys.length; i++) {
            for (int j = i + 1; j < keys.length; j++) if (keys[i].equals(keys[j])) total++;
        }
        return total;
    }

    private String key(String word) {
        char[] letters = word.toCharArray();
        Arrays.sort(letters);
        StringBuilder key = new StringBuilder();
        for (int i = 0; i < letters.length; i++) if (i == 0 || letters[i] != letters[i - 1]) key.append(letters[i]);
        return key.toString();
    }
}
```

## Why it is correct

The key of a word lists every letter that appears in it, once, in alphabetical order. Two words with the same key hold the same letters, and two words with different keys differ in some letter. So equal keys are exactly the similar pairs, and counting equal keys counts the similar pairs once each.

## Cost

Sorting a word of length L costs O(L log L) and the keys cost O(n L log L) for n words. The pair count is O(n squared). The space is the keys, which is the total length of the words.

## The honest edges

The technique of the row is here as the sorted key with the repeats dropped. No subset is built, and the answer is a count of pairs.
