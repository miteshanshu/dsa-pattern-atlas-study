# String segmentation practice

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

![Diagram: Two verified problems use different boundary recurrences](../05-strings/diagrams/segmentation-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["139 Word Break"] --> B["Only whole-word edges"]
 B --> C["OR over reachable boundaries"]
 D["2707 Extra Characters"] --> E["Word edges plus one-character skips"]
 E --> F["Minimum remaining uncovered cost"]
 C --> G["Cost zero must agree with full coverage"]
 F --> G
```

</details>

## Scope and references

The two selected problems are both Medium. There is no invented Easy or Hard label to fill a group. Both statements, difficulty labels, Java signatures and constraints were checked against their official pages and native problem metadata. The solutions below are original implementations. No personal solved claim is made.

Start with [the boundary lesson](../05-strings/notes/23-string-segmentation.md), then [the DP proof](../patterns/word-break-boundary-dp.md) and [Trie edge guide](../patterns/segmentation-trie-edges.md). Try the increasing hints before reading a complete solution.

## Medium, 139. Word Break

[Official problem](https://leetcode.com/problems/word-break/). Given a lowercase string and a dictionary of distinct lowercase words, decide whether the whole string is a concatenation of dictionary words. A dictionary word may be reused. The official source has length `1..300`; dictionary size is `1..1000` and each word length is `1..20`.

**Why these patterns fit.** A valid prefix can be summarised by its ending boundary. Future choices depend on that boundary and the unchanged dictionary, not on which earlier words reached it. This makes prefix DP valid. A Trie can generate matching edges, but the short word-scanning version below is enough under the official limits.

**Hint 1.** A match at the start is one possible next word, not necessarily the only choice. Test `abcd` with `abc, ab, cd` before trusting longest-first.

**Hint 2.** Store whether each prefix can be completely covered. The empty prefix must be true even though the official source is nonempty.

**Hint 3.** From every true boundary, test each dictionary word with `startsWith`. Mark its endpoint when it matches. Word reuse needs no removal from the dictionary.

### Separate solution explanation

Initially only boundary zero has a valid path. A match from a reachable start extends that path by one real word. Conversely, every valid segmentation ends with a word from an earlier reachable boundary. Induction therefore proves all and only valid endpoints are marked. The answer is the final boundary, not whether any match was found.

For `applepenapple`, words `apple` and `pen` mark boundaries five, eight and thirteen in that order. Reusing `apple` for the final edge is allowed. For `catsandog`, matching `cat` or `cats` never leads to the final boundary. Returning true when any prefix word exists would be wrong.

```java
import java.util.List;

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] reachable = new boolean[s.length() + 1];
        reachable[0] = true;
        for (int start = 0; start < s.length(); start++) {
            if (!reachable[start]) continue;
            for (String word : wordDict)
                if (s.startsWith(word, start)) reachable[start + word.length()] = true;
        }
        return reachable[s.length()];
    }
}
```

Worst-case matching time is `O(n D L)` because each of `n` starts can compare `D` words with up to `L` characters each. The reachable array is `O(n)` auxiliary space. The online-judge code relies on the official nonempty, distinct, lowercase input contract. The project adapter separately rejects violations; the general library has a broader empty-input contract.

## Medium, 2707. Extra Characters in a String

[Official problem](https://leetcode.com/problems/extra-characters-in-a-string/). Choose non-overlapping dictionary substrings and minimise the number of source characters not covered. The official source length is `1..50`; dictionary size is `1..50`; each distinct lowercase word has length `1..50`. The source also contains only lowercase English letters.

**Why these patterns fit.** The suffix after a chosen word is independent of the earlier choices. Every source index has a feasible skip option. DP stores minimum remaining uncovered cost, while a Trie shares matching-prefix work. This is not Boolean Word Break with a small adjustment to the return value.

**Hint 1.** If no word helps at the current position, skipping its one character is always allowed.

**Hint 2.** Let `best[i]` mean the fewest extra characters after position `i`, and set `best[n]=0`. Work right to left.

**Hint 3.** Start with `1+best[i+1]`. Walk the Trie from source index `i`. At every terminal ending at `j`, compare `best[j+1]` because taking that word leaves no uncovered character inside it.

### Separate solution explanation

Every optimal solution either leaves the first suffix character uncovered or covers it with a dictionary word starting at that index. These choices exhaust the possibilities, since chosen pieces cannot overlap and no earlier prefix is part of this suffix state. The recurrence compares each case with the already optimal remaining suffix. Induction from the empty suffix proves the minimum.

For `sayhelloworld` with `hello, world`, taking both words leaves only `say`, so the answer is three. A greedy scan that skips all characters before its first match can happen to work on this example, but it does not compare overlapping word choices in general. The DP compares every terminal match from every start.

```java
class Solution {
    private static final class Node {
        Node[] next = new Node[26];
        boolean terminal;
    }

    public int minExtraChar(String s, String[] dictionary) {
        Node root = new Node();
        for (String word : dictionary) {
            Node node = root;
            for (int i = 0; i < word.length(); i++) {
                int c = word.charAt(i) - 'a';
                if (node.next[c] == null) node.next[c] = new Node();
                node = node.next[c];
            }
            node.terminal = true;
        }
        int[] best = new int[s.length() + 1];
        for (int start = s.length() - 1; start >= 0; start--) {
            best[start] = 1 + best[start + 1];
            Node node = root;
            for (int end = start; end < s.length(); end++) {
                node = node.next[s.charAt(end) - 'a'];
                if (node == null) break;
                if (node.terminal) best[start] = Math.min(best[start], best[end + 1]);
            }
        }
        return best[0];
    }
}
```

With total dictionary length `S`, size `D`, maximum word length `L`, and source length `n`, construction and DP take `O(S+D+n min(L,n)+n)` time. The fixed 26-child Trie and suffix array use `O(S+n)` auxiliary storage. Every terminal can also have children, so the loop continues after updating the minimum. A missing edge safely stops only that one walk.

## Validation and self-check

The project runs both official example sets and maximum supported sizes. Exhaustive tests enumerate binary sources of lengths zero through seven against all subsets of the six words `a, b, aa, ab, ba, bb`. The independent partition oracle computes uncovered cost without a Trie and checks that cost zero agrees with all Boolean methods. Five hundred seeded three-letter random cases add longer words and duplicate dictionary entries. Separate witness checks verify concatenation, dictionary membership and immutable output.

Both online-judge files are compiled in isolation, without importing the library. Their verification uses a separate exhaustive harness and official examples. The project library tests also cover nulls, empty dictionaries, empty source, forbidden characters, invalid word lengths, duplicates, terminal nodes with children, exact input bounds and unchanged caller data. Run `mvn -pl 05-strings -am test` for the JUnit suite.

Before moving on, explain why boundary zero is true, why only reachable prefixes generate Boolean transitions, why a terminal is not a mandatory stopping point, and why minimum-extra DP evaluates every suffix. If those answers are clear, the two source mappings are doing useful work rather than being names beside the same code.
