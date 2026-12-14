# Valid Anagram 242: Prove the Relation

[Hashing](../README.md) | [Repository root](../../README.md)

![Diagram: Valid Anagram 242: Prove the Relation](../diagrams/canonical-anagram-242.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check equal lengths"] --> B["For each index: add s letter, subtract t letter"]
 B --> C["Inspect all 26 balances"]
 C --> D["All zero iff every multiplicity agrees"]
```

</details>

## Current statement and reused implementation

[Valid Anagram 242](https://leetcode.com/problems/valid-anagram/) is Easy. Both strings contain lowercase English letters and have length 1 through 50000. Return whether they are anagrams. The exact native implementation below is reused unchanged from [the earlier frequency solution](count-anagram-242.md); its [compiled adapter](../src/main/java/atlas/hashing/adapters/countanagram/CountAnagram242.java) already belongs to this repository. The canonical grouping lesson needs the relation, not a second implementation with renamed variables.

## Baseline and balance invariant

A direct baseline matches every source character to one unused equal target character. It uses `O(L^2)` time and `O(L)` temporary marks for equal lengths. Sorting copies is another alternative with `O(L log(L+1))` time and `O(L)` copied storage.

The balance approach stores how many copies of each letter have appeared in s minus how many have appeared in t. After i iterations, coordinate c contains that exact prefix difference. It starts at zero, and the two updates add the next characters' contributions. At the end, all coordinates are zero iff every lowercase-letter multiplicity agrees. Unequal lengths cannot be anagrams and return false before the loop. The finite length bounds termination.

For anagram and nagaram, intermediate coordinates need not all stay zero. The final balances do. For rat and car, `t` has positive balance and `c` negative, so the result is false. This is an equality decision for one pair; no map or groups are needed.

## Cost, assumptions and edge cases

For equal length L, time is `O(L+26)` and auxiliary space is `O(26)`. For unequal lengths, this native method returns immediately. It assumes the judge's nonnull lowercase contract and does not validate arbitrary characters. The new `CanonicalBuckets` library has stricter validation; do not project that contract onto this unchanged judge class.

The official problem has no empty strings, but zero iterations and zero balances also return true for two empty strings. Do not describe this extension as an official constraint. Duplicate letters are required, not discarded. A presence mask would incorrectly equate aab and abb. A Unicode follow-up needs an explicit unit/decoded-value/normalization contract before selecting a counting structure.

The native class uses the judge's `Solution.isAnagram` signature. Local tests and independent oracles are distinct from online acceptance. [The grouping solution](canonical-groups-49.md) turns this equivalence into a partition. [The puzzle solution](puzzle-signatures-1178.md) uses a different presence relation.

## Compiled Java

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
