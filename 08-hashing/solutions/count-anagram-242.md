# Valid Anagram

[Official problem](https://leetcode.com/problems/valid-anagram/) | [Hashing](../README.md) | [Practice](../problem-sets/frequency-counting-practice.md)

This is an original explanation and implementation against the verified official contract. No online acceptance or personal solve claim is made.

## Why balances prove multiset equality

Equal length is necessary but insufficient. At each index, add one to the first string's letter balance and subtract one from the second string's letter balance. After i positions each balance equals that letter's count in the first prefix minus its count in the second prefix. All final balances are zero exactly when multiplicities agree.

For `aab` and `aba`, the first a/a cancels. The next a/b leaves positive a and negative b. The last b/a cancels both. For `aab` and `abb`, those nonzero differences remain. Equal sets do not make them anagrams.

Sorting two copied character arrays is a straightforward O(n log n) comparison baseline. The 26-slot balance method takes O(n) time and O(26) auxiliary space under the official lowercase English contract. Unequal lengths return false immediately. Empty strings compare correctly as an explicit extension beyond the official nonempty constraints.

Java char indexing is valid for this stated alphabet. It is not a Unicode code-point or grapheme algorithm. The follow-up first needs an explicit text unit, then a matching map or indexing strategy. Normalization must not be silently assumed.

![Diagram: count-anagram-242-invariant](../diagrams/count-anagram-242-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Compare aab and aba<br/>Three letters each"] --> B["First a and a<br/>Balances stay zero"]
 B --> C["Then a and b<br/>a is +1, b is -1"]
 C --> D["Then b and a<br/>Both return to zero"]
 D --> E["All 26 balances zero<br/>Same multiplicities"]
```

</details>

## Native Java

The [standalone class](../native/count-anagram-242/Solution.java) uses the official Java signature. Its adapter changes only package and class identity for JUnit. Inputs outside the stated alphabet or k range are not a reusable validation promise.

```java
class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] balance = new int[26];
        for (int i = 0; i < s.length(); i++) {
            balance[s.charAt(i) - 'a']++;
            balance[t.charAt(i) - 'a']--;
        }
        for (int count : balance) if (count != 0) return false;
        return true;
    }
}
```

## Independent checks

Run `mvn -pl 08-hashing -am clean verify`. FrequencyPracticeTest contains official examples, randomized comparisons with a different oracle and long or endpoint cases. The original native class also compiles in isolation. Counting and the additional ranking or window invariant are checked separately.
