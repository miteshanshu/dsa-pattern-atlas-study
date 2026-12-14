# Scan, Sort or Build a Trie

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Same answer, different work before the answer

All four methods accept the same library contract and return the same code-unit prefix. Their representations differ. Horizontal scanning retains a length into the first string. Vertical scanning accepts columns across every word. Sorting uses a global order. A trie builds a shared-path structure.

![Diagram: Scan, Sort or Build a Trie](../05-strings/diagrams/common-prefix-scan-sort-trie.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One common-prefix query"] --> B["Start with a direct scan"]
 B --> C["Need sorted words anyway?"]
 C --> D["Then sorted extremes may fit"]
 D --> E["Already maintain a trie?"]
 E --> F["Then walk its shared chain"]
 F --> G["Otherwise keep the scan"]
```

</details>

[Editable source](../05-strings/diagrams/common-prefix-scan-sort-trie.mmd).

| Method | Time | Extra space |
| --- | --- | --- |
| Scan | O(N+S) | O(1) |
| Sort | O(N+NL log N+L) | O(N) |
| Trie | Expected O(N+S) | O(S+1) |

Both scans use the same upper bound. Sorting counts code-unit reads as well as comparisons, for N >= 2. Trie storage counts nodes and edges. The returned result is separate from this table.

N counts words, S counts all code units, L is maximum word length, and p is output length. Include O(p) returned storage separately. Expected trie time assumes normal hash-map lookup behavior. Empty input is constant work after validation. A nonempty array of empty strings still costs O(N), which is why O(S) alone would be incomplete.

For `[a followed by a long suffix, b followed by a long suffix]`, scanning can find the first-column mismatch quickly after the O(N) validation pass. Trie construction still reads every unit and allocates the paths. Sorting may stop its comparisons quickly too, but it still has to order the references. For identical long words, scanning visits their shared units, sorting compares long equal strings repeatedly, and a trie reads them all while retaining a single path.

Horizontal scanning does not need to inspect the first word alone when it is the only input. Vertical scanning does. On larger inputs, the traversal order affects how soon a short word or mismatch is encountered. Neither scan needs a new data structure to get the shared beginning.

Sorting is attractive when the ordered copy serves another necessary task. A trie is attractive when a persistent dictionary already serves other prefix questions. Neither prerequisite exists in the one-shot method here. I would start with scanning and change it only when the surrounding workload supplies a reason.

All implementations validate every word before returning, so an empty word does not hide a later null. None changes caller order. The [sorted implementation](../patterns/common-prefix-sorted-extremes.md) pays for a clone specifically to keep that promise. [Trie terminals](../patterns/common-prefix-trie-chain.md) and [column stopping](../patterns/common-prefix-vertical-scanning.md) solve different correctness hazards. [Practice](../problem-sets/longest-common-prefix-practice.md) tests the same input against all four methods and a separate candidate-prefix oracle.

Interview check: Is finding only the lexical minimum and maximum enough without fully sorting? Yes, a separate linear extremes pass can supply the same proof and avoid the sort. That is an alternative extension, not the sorting implementation shown here. It still needs character-comparison costs and validation accounted for.
