# 30, Substring with Concatenation of All Words

[Chapter](../README.md) | [Repository](../../README.md)

[Official problem](https://leetcode.com/problems/substring-with-concatenation-of-all-words/)

## Current native contract

The verified Hard problem gives lowercase text s, length 1..10,000, and 1..5,000 words. Every word has the same positive length, at most 30. Return `List<Integer>` from `findSubstring(String s, String[] words)`, listing starts of substrings containing every required word exactly once, with repeated required words respected. Any answer order is permitted.

The official examples are barfoothefoobarman with [foo, bar], giving [0, 9]; wordgoodgoodgoodbestword with [word, good, best, word], giving []; and barfoofoobarthefoobarman with [bar, foo, the], giving [6, 9, 12]. The second example needs word twice. Replacing the required multiset with a set would accept invalid windows.

## Keep tokens whole

A baseline tries each character start and removes consecutive fixed-length tokens from a fresh required-word multiset. It avoids permutation generation but rebuilds work. The optimized original solution interns distinct required words into IDs, stores multiplicities in an int array and scans one residue class modulo token width at a time. Within a residue class the window contains at most q consecutive whole tokens, where q is the number of required words.

Add the next incoming token. A known ID decrements its difference bin and updates nonzero by the before/after rule. An unknown token increments a separate unknown counter. If the window now contains q+1 tokens, remove its oldest token using the reverse operation. Only a complete q-token window with unknown 0 and nonzero 0 qualifies.

Every token in the current aligned window is represented either by a required ID count or by unknown. Induction over add/remove preserves this exact state. At complete width, zero differences and no unknowns mean precisely the required word multiset. Each character start has one residue modulo word width, so the outer offset loop covers it once. The output is grouped by offset rather than globally sorted, which the official contract allows.

For required ab and cd, candidate acdb has the correct letter counts but tokens ac and db are unknown. It must fail. Text aaaaa with words [aa, aa] qualifies at starts 0 and 1, requiring both residue classes. The algorithm leaves the caller's word array unchanged.

## Java cost is not one operation per arbitrary word

Let n be text length, w word width, q word count and d distinct required words. Creating/hashing each Java token costs O(w). Across offsets there are O(n) token starts, so expected scan cost O(n times w), map construction O(q times w), and cloning d bins per offset O(w times d). Hash-table operations are expected, not unconditional worst-case constant. Working storage holds the word-ID map and O(d) counters, with token strings/lookup allocations and O(z) returned starts. The product w times q is widened to long before a no-fit comparison.

## Complete original native Java

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> answer = new ArrayList<>();
        int tokenWidth = words[0].length();
        int tokenCount = words.length;
        long totalWidth = (long) tokenWidth * tokenCount;
        if (totalWidth > s.length()) return answer;
        Map<String, Integer> ids = new HashMap<>();
        for (String word : words) {
            if (!ids.containsKey(word)) ids.put(word, ids.size());
        }
        int[] needed = new int[ids.size()];
        for (String word : words) needed[ids.get(word)]++;
        for (int offset = 0; offset < tokenWidth; offset++) {
            int[] delta = needed.clone();
            int nonzero = delta.length;
            int unknown = 0;
            int tokens = 0;
            int left = offset;
            for (int right = offset; right <= s.length() - tokenWidth; right += tokenWidth) {
                Integer incoming = ids.get(s.substring(right, right + tokenWidth));
                if (incoming == null) unknown++;
                else nonzero = adjust(delta, incoming, -1, nonzero);
                tokens++;
                if (tokens > tokenCount) {
                    Integer outgoing = ids.get(s.substring(left, left + tokenWidth));
                    if (outgoing == null) unknown--;
                    else nonzero = adjust(delta, outgoing, 1, nonzero);
                    left += tokenWidth;
                    tokens--;
                }
                if (tokens == tokenCount && unknown == 0 && nonzero == 0) answer.add(left);
            }
        }
        return answer;
    }

    private static int adjust(int[] delta, int id, int amount, int nonzero) {
        if (delta[id] != 0) nonzero--;
        delta[id] += amount;
        if (delta[id] != 0) nonzero++;
        return nonzero;
    }
}
```

## Checks and revision

Every verified official example is tested. The packaged adapter changes only package and class naming. Independent native compilation and independent per-start sorting or token-multiset removal provide separate evidence. Local execution is not an online verdict. Explain the represented window and counter before reusing the code. Return to the [progressive hints](../problem-sets/count-anagrams-practice.md) when solving from scratch.

## Visual explanation

![Diagram: 30, Substring with Concatenation of All Words](../diagrams/word-concatenation-30.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Words ab and cd are atomic"] --> B
 B["Offsets zero and one define token grids"] --> C
 C["Unknown ac and db must reject"] --> D
 D["Known IDs retain duplicate counts"] --> E
 E["Complete q-token window: no unknown and zero differences"]
```

</details>

[Editable source](../diagrams/word-concatenation-30.mmd) | [SVG](../diagrams/word-concatenation-30.svg)
