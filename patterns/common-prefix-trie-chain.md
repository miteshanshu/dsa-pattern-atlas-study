# Common Prefix as a Trie Chain

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## A branch or a word ending stops the shared path

A trie is a rooted tree of prefixes. Each edge holds one UTF-16 code unit. Following a word from the root creates missing edges, and a terminal flag records where that word ends. The path to a node spells its prefix. Shared beginnings reuse nodes, which makes the common path visible.

Insert every word. Then follow edges only while the current node is not terminal and has exactly one child. One child means every unfinished word continues through that edge. A branch means at least two words choose different units. A terminal means at least one whole word has already ended. Either event makes a longer prefix impossible.

![Diagram: Common Prefix as a Trie Chain](../05-strings/diagrams/common-prefix-trie-chain.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["root-f-l is shared"] --> B["fl has children i and o"]
 B --> C["Stop at branch; return fl"]
 C --> D["Separate input: flow, flower"]
 D --> E["flow is terminal, with child e"]
 E --> F["Stop at terminal; return flow"]
```

</details>

[Editable source](../05-strings/diagrams/common-prefix-trie-chain.mmd).

For `flower`, `flow`, `flight`, the root-to-f-to-l path has only one choice. At fl the children are o and i. Return `fl`. For `flow` and `flower`, the path has one choice even at flow, but flow is terminal. Continuing would incorrectly exclude the shorter input. An empty input word marks the root terminal, forcing an empty result. Repeated identical words reuse the same path and terminal flag.

The private node in [CommonPrefixes](../05-strings/src/main/java/atlas/strings/CommonPrefixes.java) owns a `Map<Character, Node>` and boolean terminal. A map keeps the code-unit alphabet unrestricted instead of assuming 26 lowercase slots.

## Template implementation

```java
    public static String trie(String[] words) {
        validate(words);
        if (words.length == 0) return "";
        Node root = new Node();
        for (String word : words) {
            Node current = root;
            for (int i = 0; i < word.length(); i++)
                current = current.children.computeIfAbsent(word.charAt(i), unit -> new Node());
            current.terminal = true;
        }
        StringBuilder prefix = new StringBuilder();
        Node current = root;
        while (!current.terminal && current.children.size() == 1) {
            Map.Entry<Character, Node> edge = current.children.entrySet().iterator().next();
            prefix.append(edge.getKey().charValue());
            current = edge.getValue();
        }
        return prefix.toString();
    }
```

After following p units, the invariant is that every inserted word starts with the built prefix and no inserted word has ended before its current node. A single outgoing edge at a nonterminal node extends this property. Stopping at the first branch or terminal proves maximality. With at least one inserted finite word, walking must eventually stop. Construction and traversal are iterative, so a long word does not consume one Java stack frame per unit.

For N words and S total units, insertion has expected O(N+S) time with hash-map child operations, and the walk adds O(p). Nodes and edges use O(S+1) storage; the result needs O(p). The expected qualifier matters. Hash-map lookup is not a promise of constant time in every possible bucket state. Each node and map also has an object overhead that asymptotic notation hides.

A trie is often useful for many prefix operations over a stored dictionary. This method builds and discards its tree for one common-prefix answer, so it does not implement an incremental index, deletion counts or concurrent updates. Those variants need their own invariants. A scan is simpler and smaller for one query.

Mistakes to check: forgetting terminals, walking while there is at least one child rather than exactly one, using a lowercase array with unrestricted inputs, and treating the trie as a suffix structure. Review [the trace](../worked-examples/common-prefix-three-approaches.md), [comparison](../comparisons/common-prefix-scan-sort-trie.md) and [verified practice](../problem-sets/longest-common-prefix-practice.md).
