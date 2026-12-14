# 2108: the first exact-palindrome word

[Practice](../problem-sets/filtered-mirrors-practice.md) | [Lesson](../notes/09-valid-palindrome.md) | [Root](../../README.md)

## Verified contract

[Find First Palindromic String in the Array](https://leetcode.com/problems/find-first-palindromic-string-in-the-array/) is Easy 2108. The current official statement and Java starter were read. There are 1..100 words, each 1..100 lowercase English letters. Return the first word in array order that reads identically backwards, or the empty string if none does. This is exact equality; no filtering, deletion, sorting or longest-word rule is present.

## Baseline and decision

A direct baseline can reverse each word into a temporary array and compare it with the original. Across the words it examines, it takes O(T) time and O(L) temporary storage for longest examined word length L. The optimized method compares word endpoints directly and stops at the first mismatch. Once a complete word passes, return that original String reference immediately. Returning racecar before ada would violate input order in the first official example.

![Diagram: 2108: the first exact-palindrome word](../diagrams/first-palindrome-2108.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Array order: abc, car, ada, racecar, cool"] --> B["abc: a differs from c"]
 B --> C["car: c differs from r"]
 C --> D["ada: a matches a; one center remains"]
 D --> E["Return original ada reference"]
 E --> F["Do not inspect later words"]
```

</details>

[Editable source](../diagrams/first-palindrome-2108.mmd).

## Original implementation and proof

The array loop visits candidates in encounter order. The inner loop retires equal outer pairs. A mismatch rejects only that word. If the boundaries meet or cross, every required pair in that word agrees, and all earlier words have already failed. Therefore returning it satisfies both palindrome and first-result requirements. If the outer loop ends, no candidate qualified.

```java
class Solution {
    public String firstPalindrome(String[] words) {
        for (String word : words) {
            int left = 0;
            int right = word.length() - 1;
            while (left < right && word.charAt(left) == word.charAt(right)) {
                left++;
                right--;
            }
            if (left >= right) return word;
        }
        return "";
    }
}
```

[Native source](../judge/first-2108/Solution.java), [exact packaged adapter](../src/main/java/atlas/twopointers/adapters/mirrors/FirstPalindrome2108.java) and [tests](../src/test/java/atlas/twopointers/FilteredMirrorAdaptersTest.java) use the official signature. They trust the official nonnull lowercase constraints. The library's checked ASCII filter is not invoked because it answers a different question.

## Dry run and all official examples

For [abc, car, ada, racecar, cool], abc fails at a/c and car at c/r. ada matches a/a and leaves d in the middle, so return ada without scanning racecar or cool. For [notapalindrome, racecar], only racecar succeeds. For [def, ghi], both fail and the result is empty. A one-letter word succeeds without an inner comparison.

## Cost, edges and revision

Time is O(T), where T is the total length of examined words. Worst case examines all words; a mismatch may stop each candidate early. Extra state is O(1), and returning an existing String does not copy it. The array and its Strings are never changed. Tests verify first-result identity and array preservation, not merely equal contents. Empty arrays and empty words are outside the judge promise and are not needed to justify it.

Why is no sorting allowed? Why does a later longer palindrome not replace the first? Why would the filtered check be wrong on a generalized word containing punctuation? Why does one middle letter need no partner? These questions connect this transfer to endpoint checking without changing its exact contract. Local validation does not claim an online verdict.
