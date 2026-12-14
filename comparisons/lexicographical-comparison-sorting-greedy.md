# Comparison, sorting and greedy are different jobs

[Main guide](../05-strings/notes/21-lexicographical-problems.md)

## First ask what the input allows

A word-order question may only ask whether an existing sequence is sorted. Another may allow whole items to move. Another may permit deletion while preserving all remaining relative positions. The same phrase, lexicographically smallest or largest, does not erase those differences.

![Diagram: lexicographical tool choice](../05-strings/diagrams/lexicographical-tool-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Define alphabet and units"] --> B["Existing word order
Custom ranks and prefix rule"]
 B --> C["Whole-token rearrangement
Proven comparator and sort"]
 C --> D["Deletion with order kept
Last positions and stack"]
 D --> E["Same objective word
Different allowed operations"]
```

</details>

| Job | Decision | Extra condition |
| --- | --- | --- |
| Natural Java comparison | First different UTF-16 unit | Prefix length breaks an otherwise equal scan |
| Alien sortedness | First different custom rank | Alphabet is a permutation, all words validated |
| Largest concatenation | Compare ab against ba | Whole tokens may be rearranged |
| Smallest distinct subsequence | Replace a larger selected suffix | Removed letters must occur again |

## Sorting is not a repair for every string order

Sorting the words before checking sortedness changes the question. Sorting letters before constructing a subsequence changes the permitted operation. Sorting number tokens by their individual values changes the objective. In each case the program can return a plausible-looking answer while solving a different task.

For custom sortedness, an O(w squared) all-pairs check is unnecessary because adjacent comparisons under a total order imply global order. For concatenation, enumerating n! arrangements is a correct small-input baseline, but the proven pair order removes that search. For a distinct subsequence, the O(2^m m) subset baseline is replaced by a linear-time greedy scan because safe removals preserve all required future letters.

## Space and mutation are part of the contract

UTF-16 comparison uses O(1) extra space. Custom lowercase ranks use O(26). The distinct-letter stack uses at most 26 characters. Concatenation sorting stores copied token text, a sorting array and output, so its O(n d) text storage is a different bound. It does not sort the caller's int array in place.

The library deliberately permits some useful empty inputs; official adapters enforce the narrower problem statements. Neither variant normalizes case, changes locale, strips accents or repairs invalid text. If those transformations are needed, define them explicitly before choosing an ordering.
