# Anagram Checking practice

[Main lesson](../05-strings/notes/05-anagram-checking.md) | [Root](../README.md)

![Diagram: anagram practice](../05-strings/diagrams/anagram-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["242: lowercase English, two strings"] --> B["Validate the fixed alphabet"]
 B --> C["Compare frequencies, not positions"]
 C --> D["Unicode follow-up: choose units or decoded values"]
 D --> E["Map counts or sort equal-unit copies"]
 E --> F["Group Anagrams remains a separate source row"]
```

</details>

[Editable source](../05-strings/diagrams/anagram-practice.mmd).

## Easy

### 242. Valid Anagram

[Official statement](https://leetcode.com/problems/valid-anagram/). Current official metadata confirms Easy and not paid-only. Both strings are nonempty lowercase English letters, each at most 50000 units. The ordinary signature is `boolean isAnagram(String s, String t)`.

The required concept is multiset equality. Frequency arrays fit the fixed alphabet, while HashMap and sorting are valid alternatives under the same equality contract. This is not a positional comparison. Example anagram/nagaram returns true; rat/car returns false.

Hint 1: What information must remain the same after rearranging letters?

Hint 2: A presence set cannot distinguish aab from abb. Track each letter's multiplicity.

Hint 3: Increment for each first-input letter, decrement for each second-input letter, then require all 26 counts to be zero. A temporary negative prefix count is not final.

## Original solution and proof

After i paired positions, each count is the difference between that letter's occurrences in the two processed prefixes. Both updates preserve that equation. Equal lengths and zero final counts mean every occurrence can be paired with an equal occurrence. Any nonzero final count proves a shortage or surplus. The loop advances each iteration and the final array scan has 26 slots.

The standalone solution relies on the judge's lowercase promise. It does not add library validation or broader Unicode behavior. Time is O(n+26) for equal lengths and O(1) after an unequal-length shortcut. Auxiliary space is O(26), constant under the fixed alphabet. The separately tested library adapter validates both whole inputs and accepts empty strings as an extension.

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

The standalone source is [Solution.java](../05-strings/judge/valid-anagram/Solution.java). It is compiled independently of package classes and passes both current official examples locally. The [library adapter](../05-strings/src/main/java/atlas/strings/AnagramJudge.java) has the same ordinary signature. No online acceptance is claimed.

## Unicode follow-up

The official statement asks how Unicode input changes the approach. First choose equality: UTF-16 unit multiplicities or Java-decoded value multiplicities. Then use map counts or sorted copies of that chosen sequence. Neither choice automatically normalizes text or segments graphemes. The [contract comparison](../comparisons/anagram-contracts.md) and [surrogate trace](../worked-examples/anagram-balances.md) give a concrete disagreement.

## Medium and Hard

No unrelated problem is added to fill these headings. Grouping many anagrams and finding permutation substrings require different output/state contracts and have later source rows. They remain planned, not completed by this pair-check lesson.

## Independent checks

Ten new JUnit methods check 14641 lowercase pairs, 14641 surrogate-sensitive pairs, 2000 seeded full-range cases and their unit permutations, repeated counts, null/empty inputs, invalid alphabets hidden by unequal lengths, supplementary code-point permutations and 100001-unit stress inputs. The small oracle marks unused partner positions rather than counting or sorting, so it does not repeat the implementation's central method.
