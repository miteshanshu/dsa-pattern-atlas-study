# Trie edges for segmentation

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

![Diagram: A terminal node can still have children](../05-strings/diagrams/segmentation-trie-edges.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Trie root"] -->|a| B["a: terminal"]
 B -->|b| C["ab: terminal"]
 A -->|c| D["c: not terminal"]
 D -->|d| E["cd: terminal"]
 B --> F["Record a, then keep walking"]
 C --> G["ab can reach cd in abcd"]
```

</details>

## Share character comparisons, not DP meaning

When many dictionary words begin with the same letters, scanning every word from a source boundary repeats those comparisons. A Trie stores shared prefixes once. Each edge consumes one lowercase ASCII letter. A terminal flag marks a complete dictionary word. A path without a terminal endpoint is only a prefix, not an accepted word.

At each reachable source start, reset the Trie cursor to its root. Read successive source characters. If no child exists, stop this walk because no dictionary word extends that prefix. Whenever a terminal is reached, mark the source endpoint reachable. Continue past that terminal because a longer word may still be useful.

The graph has not changed. It still has source boundaries as vertices and matching words as edges. The Trie is an edge generator. The predecessor array carries reachability. Mixing these roles leads to an algorithm that recognises a dictionary prefix but not a full segmentation.

## Follow a concrete walk

Insert `a`, `ab` and `cd`. Root child `a` is terminal. Its `b` child is terminal too. Root child `c` is not terminal, but its `d` child is. On source `abcd`, the walk from boundary zero marks one after `a`, then two after `ab`. It must not stop after the first mark. The walk starting from two follows `c`, then `d`, and marks four. No match starts at one, so that branch ends harmlessly.

If the dictionary were only `abc`, following `a`, then `b` would not make source `ab` segmentable. The path exists but neither consumed endpoint is terminal. A false positive here usually means the terminal condition is missing.

## Template context

This exact runnable helper receives a validated source and a built Trie. `-1` means unreachable. Entry zero stores zero as a special root marker, not a self-loop word.

## Template implementation

```java
    private static int[] predecessors(String s, Node root) {
        int[] previous = new int[s.length() + 1];
        Arrays.fill(previous, -1);
        previous[0] = 0;
        for (int from = 0; from < s.length(); from++) {
            if (previous[from] < 0) continue;
            Node node = root;
            for (int to = from; to < s.length(); to++) {
                node = node.next[s.charAt(to) - 'a'];
                if (node == null) break;
                // A terminal can also have children. Keep looking after recording it.
                if (node.terminal && previous[to + 1] < 0) previous[to + 1] = from;
            }
        }
        return previous;
    }
```

Every recorded predecessor comes from a reachable start and ends after a real terminal match. Following this chain therefore produces real dictionary words. The boundary strictly decreases on each reconstruction step, so it reaches zero in at most `n` steps. Slicing each selected span and reversing their order yields one valid segmentation. The combined copied character count is `n`, not `n` per selected word.

Keeping the first predecessor is enough for feasibility. It does not rank complete paths. The resulting list is not promised to have the fewest words, follow dictionary order or be lexicographically first. The library makes the list immutable and uses a separate Boolean flag so an empty valid split is distinguishable from failure.

## Cost and representation

Let `S` be total dictionary characters, `D` dictionary size, `L` maximum word length and `n` source length. The fixed 26-child nodes use `O(S+1)` storage because the alphabet size is constant. Inserting all words costs `O(S+D)`. At most `min(L,n-from)` characters are visited from a source start, so total traversal work is `O(n min(L,n)+n)`. Add dictionary construction and validation for the full bound `O(S+D+n min(L,n)+n)`.

DP/predecessors use `O(n)` space. The input snapshot uses `O(D)` references. Output words copy at most `n` characters. A sparse map per node can support a larger alphabet but changes memory constants and lookup assumptions. A full Unicode implementation must decide code units versus code points and how dictionary normalisation works. The provided API instead rejects anything outside `a..z`.

Duplicate words retrace the same path and terminal flag. They do not add new logical edges, though they still cost validation and insertion work. Empty words are rejected. Otherwise the root would become terminal, introducing a zero-length edge that is irrelevant for feasibility but troublesome for recursive or counting variants.

## Minimum extras uses the same Trie, different DP

For each suffix start, there is always a skip edge with cost one. Each terminal word adds a zero-cost edge to its ending suffix. Fill `best` right to left, starting with `best[n]=0`. The recurrence compares skipping one source character with each whole-word match. It must examine every suffix, not only starts reachable by complete words.

For `leetscode`, Trie matches `leet` from zero and `code` from five. The unmatched `s` costs one. The walk for `leetcode` from zero breaks on that `s`, but this only rejects that one long word. The shorter `leet` terminal remains a valid choice. [The worked trace](../worked-examples/segmentation-boundary-trace.md) follows the resulting costs.

## When to choose something else

For a tiny dictionary, [word-scanning DP](word-break-boundary-dp.md) is shorter and avoids Trie node overhead. For many source queries over the same dictionary, a reusable compiled Trie could avoid rebuilding, but the current API deliberately builds per call. Do not claim that optimisation exists here. For a changing dictionary, updates and lifetime management need a separate design.

The [comparison](../comparisons/segmentation-dp-vs-trie.md) covers hash lookup and greedy alternatives. [Practice](../problem-sets/string-segmentation-practice.md) uses verified 139 and 2707 contracts. Common mistakes to test are stopping at a terminal, accepting a nonterminal, forgetting to reset to root for each start, starting from an unreachable prefix, or storing Trie node depth as a source boundary.
