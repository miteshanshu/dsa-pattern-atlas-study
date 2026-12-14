# Solution: Find the Longest Substring Containing Vowels in Even Counts (1371)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1371](../diagrams/xork-solution-1371.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["mask over the five vowels"] --> B
 B["Keep the first position of each mask"] --> C
 C["Same mask later: even vowels between"] --> D
 D["Best = position - first position"]
```

</details>


## Problem and contract

[Problem 1371](https://leetcode.com/problems/find-the-longest-substring-containing-vowels-in-even-counts/) gives a lowercase string `s` and asks for the length of the longest substring in which every vowel appears an even number of times. Official examples: `eleetminicoworoep` gives 13, `leetcodeisgreat` gives 5, `bcbcbc` gives 6. Official constraints: `1 <= s.length <= 5 * 10^5`.

## Approach

A five-bit mask tracks vowel parity; consonants flip nothing. Every vowel even between two boundaries means the two boundaries carry the same mask, and the longest such run that ends at position `i` starts right after the earliest boundary with that mask. The map stores the first position of each mask, seeded with mask `0` at position `-1`, and a stored position is never overwritten, because a later position can only shorten runs. This is the row's idea with `k = 0` and a first-position map in place of the count.

## Native code

```java
import java.util.HashMap;
import java.util.Map;

/** Standalone solution: the length of the longest substring with every vowel at an even count, from a parity mask and a first-position map. */
public final class EvenVowelSubstring {
    public int findTheLongestSubstring(String s) {
        Map<Integer, Integer> earliest = new HashMap<>();
        earliest.put(0, -1);
        int mask = 0;
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            int bit = vowelBit(s.charAt(i));
            if (bit >= 0) mask ^= 1 << bit;
            Integer first = earliest.get(mask);
            if (first == null) earliest.put(mask, i);
            else best = Math.max(best, i - first);
        }
        return best;
    }

    private static int vowelBit(char ch) {
        switch (ch) {
            case 'a': return 0;
            case 'e': return 1;
            case 'i': return 2;
            case 'o': return 3;
            case 'u': return 4;
            default: return -1;
        }
    }
}
```

## Complexity

O(n) time, O(1) extra space beyond the bounded mask map.

## What was tested

The official examples above. Against a direct check of every substring on 3000 random strings over a small alphabet, on 30,000 independently checked cases from a separate harness, and on a full-length string of 500,000 letters against the main class.

## Mistakes to avoid

- Updating a stored position. The first write wins, because the earliest boundary gives the longest run.
- Seeding mask `0` at position `0` instead of `-1`, which drops runs that start at the start.
- Counting consonants into the mask; only the five vowels move it.

## A dry run on bcbcbc

No vowels appear, so the mask stays `0` at every boundary, the first position stays `-1`, and the best length grows to the full `6`. The official example.
