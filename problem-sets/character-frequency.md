# Character Frequency Practice

[Strings](../05-strings/README.md) | [Character Frequency](../05-strings/notes/07-character-frequency.md) | [Repository root](../README.md)

## Easy: Ransom Note, 383

[Official problem](https://leetcode.com/problems/ransom-note/). The live official metadata identifies 383 as Easy and not paid-only. The statement uses nonempty lowercase English strings of length at most 100000. Every magazine occurrence can be used at most once. Return whether magazine supplies all letters needed by ransomNote.

The useful condition is not equal histograms. For each letter, supply must be at least demand. Extra supply is allowed. A presence set cannot enforce how many times a letter may be consumed. The library method also accepts empty strings and validates full alphabets; those are library extensions, not changes to the official problem constraints.

## Increasing hints

1. Ignore the original order because the statement allows selecting letters from anywhere in magazine.
2. Track how many available occurrences each letter has, not merely whether it exists.
3. Count magazine first. For each ransomNote letter, reject if its available count is zero; otherwise decrease it by one. Finishing all demand letters proves success.

![Diagram: character frequency](../05-strings/diagrams/character-frequency.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count available magazine letters"] --> B["Read next demanded letter"]
 B --> C{"Available count zero?"}
 C -->|yes| D["Cannot construct"]
 C -->|no| E["Consume one available occurrence"]
 E --> F{"Demand remains?"}
 F -->|yes| B
 F -->|no| G["Can construct; extra supply allowed"]
```

</details>

[Editable source](../05-strings/diagrams/character-frequency.mmd).

## Original solution and proof

Before processing demand position i, each available slot equals its magazine count minus the number of that letter already used by the first i demand positions. It starts correct after counting magazine. If the next count is zero, no unused matching occurrence remains, so false is necessary. Otherwise consuming one occurrence keeps the invariant true and never makes a count negative. If every demand position succeeds, each has a distinct supplied occurrence, proving true. Extra unused letters do not matter.

The code below is the ordinary standalone assembly. The project [adapter](../05-strings/src/main/java/atlas/strings/RansomNoteJudge.java) instead calls the validated reusable library, which counts both inputs and compares their totals. These are equivalent on official valid inputs, though their intermediate states differ.

```java
class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] available = new int[26];
        for (int i = 0; i < magazine.length(); i++) available[magazine.charAt(i) - 'a']++;
        for (int i = 0; i < ransomNote.length(); i++) {
            int index = ransomNote.charAt(i) - 'a';
            if (available[index] == 0) return false;
            available[index]--;
        }
        return true;
    }
}
```

For lengths r and m, counting supply and visiting demand take O(r+m+26) worst-case time and O(26) auxiliary space. An early missing letter can finish the demand pass sooner, but supply was already scanned. There is no substring search and no sorting.

## Official examples and local checks

For a/b, a has zero budget and returns false. For aa/ab, the first a consumes the only available a and the second fails. For aa/aab, both occurrences are available, so true. The standalone assembly is compiled separately and checked against these three examples. Project tests also compare all pairs of binary strings through length five against an independent unused-occurrence matcher.

No online submission or acceptance is claimed. No unrelated Medium or Hard problem is added simply to fill a difficulty heading. Later first-unique and window rows have their own source scope.

## Boundary checks and revision

For the reusable API, empty demand is true after both alphabets validate; nonempty demand and empty supply is false. Null rejects. Uppercase or punctuation rejects rather than being ignored. Official inputs do not require these extensions, which is why the small judge assembly can rely on lowercase indexing.

Read [the main note](../05-strings/notes/07-character-frequency.md), [counting-array guide](../patterns/character-counting-array.md), [map guide](../patterns/character-frequency-map.md), [comparison](../comparisons/character-count-array-vs-map.md) and [worked trace](../worked-examples/character-count-states.md). Explain why equal sets, equal lengths and equal character-code sums are each insufficient proofs of available multiplicity.
