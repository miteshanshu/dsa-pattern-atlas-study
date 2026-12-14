# 30. Substring with Concatenation of All Words

[Hashing](../README.md) | [Repository root](../../README.md)

## This is deliberately not a bijection problem

[Official problem](https://leetcode.com/problems/substring-with-concatenation-of-all-words/), Hard. Find every source start whose following blocks contain exactly the required words, in any order, including duplicate multiplicities. All words have equal nonzero length. Source length is at most 10000, word count at most 5000 and width at most 30. The native method uses these contracts.

![Diagram: 30. Substring with Concatenation of All Words](../diagrams/concatenation-30.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Required words foo,bar<br/>counts foo:1 bar:1"] --> B["Offset 0: bar then foo<br/>held 2, emit start 0"]
 B --> C["Next token the is unknown<br/>clear live counts"]
 C --> D["Later foo then bar<br/>held 2, emit start 9"]
 E["Repeated known token exceeds cap"] --> F["Remove whole left tokens<br/>until the new token fits"]
 D ~~~ E
```

</details>

[Editable source](../diagrams/concatenation-30.mmd).

Unlike [205](isomorphic-205.md), literal word identity matters and aligned word order may change. A bijection between new token names is not enough. Dictionary foo,bar cannot match baz,qux merely because both have two distinct words. A set is also insufficient when a word is required twice. Required counts define the contract.

## Baseline and aligned scans

A baseline tries every character start, takes exactly the required number of width-w blocks and matches them against an unused occurrence of each dictionary word. This independent test oracle is slow but simple: it can use O(m²w) character work per candidate for m required words. It does not share the optimized window state.

The optimized method scans w independent offsets. Within one offset, every token starts w characters after the previous one. This covers every possible start because each start has exactly one residue modulo w. The early total-length check uses long multiplication before comparing with source length; a request longer than the source returns an empty result.

## Window invariant

Before each token addition, all live words are known and their counts are within required caps. The window's held count is exactly its number of complete tokens. An unknown token resets counts and begins after that token, because no valid concatenation crossing it can exist on this alignment.

Adding a known token can violate only that token's cap. Remove whole tokens from the left until it fits. All other counts only decrease, so the invariant returns. When held equals the total required word count, every cap is met exactly: all counts are at most their requirements and their sums are equal. Emit left. The next step can retain this window and repair a new excess, so overlapping answers remain possible.

No candidate is lost by moving left. An unknown token invalidates all windows crossing it. When a token is over capacity, every earlier possible left boundary still includes the excess, until enough copies are removed. Each token enters once and leaves at most once on its alignment.

## Ordinary Java 17

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> answer = new ArrayList<>();
        int width = words[0].length(), count = words.length;
        if ((long) width * count > s.length()) return answer;
        Map<String, Integer> required = new HashMap<>();
        for (String word : words) required.merge(word, 1, Integer::sum);
        for (int offset = 0; offset < width; offset++) {
            Map<String, Integer> live = new HashMap<>();
            int left = offset, held = 0;
            for (int right = offset; right + width <= s.length(); right += width) {
                String token = s.substring(right, right + width);
                Integer cap = required.get(token);
                if (cap == null) {
                    live = new HashMap<>(); held = 0; left = right + width;
                    continue;
                }
                live.merge(token, 1, Integer::sum); held++;
                while (live.get(token) > cap) {
                    String gone = s.substring(left, left + width);
                    int remaining = live.get(gone) - 1;
                    if (remaining == 0) live.remove(gone); else live.put(gone, remaining);
                    left += width; held--;
                }
                if (held == count) answer.add(left);
            }
        }
        return answer;
    }
}
```

[Native source](../native/concatenation-30/Solution.java) and [compiled adapter](../src/main/java/atlas/hashing/Concatenation30.java) have identical bodies. Result order follows offset scan order, not globally sorted starts. The problem allows any order. Each start belongs to one offset and is emitted once. The input words array is unchanged. Removing zero live counts avoids stale vocabulary across repairs.

## Dry run and costs

For barfoothefoobarman with foo,bar, offset 0 reads bar,foo and emits 0. The token the clears that aligned window. Later foo,bar emits 9. For repeated words, cap checks matter: word,good,best,word requires word twice, so a window with extra good cannot substitute it. With source aaaaaa and words aa,aa, offsets 0 and 1 together find starts 0,1,2, including overlaps.

Let n be source characters, m word count and w word width. Across all offsets there are O(n) token entry/removal events, but Java substring copies and hashing cost O(w) character work per fresh token. Building required counts also processes O(mw) characters. Expected running time is O((n+m)w), not an unexplained O(n) in character cost. Hash dispersion assumptions apply. An unknown-token reset replaces the live map instead of clearing its retained table. Creating the empty map is constant work; the old map becomes unreachable. This avoids scanning a previously large HashMap table on repeated small resets. Garbage-collection work is not treated as a per-operation time guarantee.

Working map storage is O(dw) characters for up to d distinct required/live word keys, plus O(d) count entries, separate from inputs and O(r) output indices. Transient substring allocations across the run can total O(nw) characters even though they are not all live together. No claim is made about a particular garbage collector's retained heap.

## Tests and revision

Local checks compare 20000 random cases with the unused-word oracle, all three official examples, duplicate words, unknown-token resets and overlapping answers. Boundaries include 5000 one-letter words in a 10000-character source and a total requested width much larger than the source. No online verdict is claimed. This practice exercise does not complete a later dedicated window or dictionary source row.

Explain why word identity replaces bijection, why every offset is necessary, why only the new token can exceed a cap, why held==m proves exact multiplicities and where the factor w comes from in Java. Return to the [state comparison](../comparisons/isomorphic-maps-signatures-and-counts.md) if a map still feels like the whole algorithm.
