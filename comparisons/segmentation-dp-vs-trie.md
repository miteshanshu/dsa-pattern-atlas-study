# Word-scanning DP, Trie edges and greedy cuts

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

![Diagram: Choose the objective before the edge generator](../05-strings/diagrams/segmentation-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose the objective first"] --> B["Full coverage: Boolean reachability"]
 A --> C["Uncovered count: minimum suffix cost"]
 B --> D["Then choose how to find word edges"]
 C --> D
 D --> E["Small dictionary: scan words"]
 D --> F["Shared prefixes: Trie walks"]
 F --> G["A Trie changes matches, not state meaning"]
```

</details>

## Separate two decisions

The DP state describes what an answer means. The data structure describes how matches are found. A Trie and DP are therefore not mutually exclusive choices in Word Break. The provided Trie method still runs DP over source boundaries. It replaces repeated dictionary scans with shared-prefix walks.

First decide whether the objective is complete coverage, one valid split, fewest words, number of splits or minimum uncovered characters. Then choose how to generate matching-word edges. Reusing one recurrence because the inputs look similar is a common source of plausible but wrong solutions.

| Approach | What it retains | Main tradeoff |
| --- | --- | --- |
| Exhaustive cut search | Current boundary on each call | Repeats suffix decisions |
| Word-scanning DP | Reachable boundaries | Tests each word at each reachable start |
| Trie plus DP | Reachability and shared dictionary prefixes | Builds fixed-alphabet nodes |
| Longest or shortest first | One chosen path | No general correctness proof |

Let `n` be source length, `D` dictionary entries, `L` maximum word length and `S` total dictionary characters. Word-scanning DP costs `O(n D L)` in the worst case, plus validation. It uses `O(n+D)` auxiliary space including its validated dictionary snapshot. Trie construction costs `O(S+D)` and walks cost `O(n min(L,n)+n)`, with `O(S+D+n)` auxiliary storage. Witness output adds up to `O(n)` copied characters.

## When the simple DP is enough

For `leet, code`, there is little prefix sharing. The word-scanning method is easy to inspect. `startsWith` compares against the original source and avoids allocating candidate strings. With a tiny dictionary, constructing a Trie can cost more memory than the comparisons it saves. Better asymptotic behaviour in one parameter is not proof that a representation is best for every small input.

A HashSet alternative stores dictionary words and tests candidate spans by their end boundaries. If Java substrings are created for every candidate, each candidate may copy characters and its hash must process them. With all possible endpoints, that character work can reach cubic scale in source length. Limiting candidates to `L` bounds the loop, but does not make string creation or hashing free. This lesson does not implement a rolling-hash variant or rely on expected hash lookup as an exact constant-time character comparison.

## When shared prefixes matter

A large dictionary containing many words beginning with the same sequence makes word-by-word scans repeat those initial checks. A Trie shares them. A missing child rejects all longer dictionary words with that prefix at once. With maximum word length `L`, no source start traverses farther than `L`, even if the source has much more text left.

The fixed `Node[26]` representation is honest about its alphabet and constants. Many sparse nodes can use more memory than a plain list of a few short words. It also cannot represent uppercase letters, punctuation or arbitrary scripts. The library rejects those inputs rather than silently mapping or dropping them.

A reusable prebuilt Trie would help multiple queries against one dictionary. The current methods build a fresh local Trie on each call. They do not retain mutable state between calls and do not modify the supplied dictionary. Any comparison must include that construction work.

## Greedy needs an additional property

Neither longest-first nor shortest-first is correct for an arbitrary dictionary. `abcd` with `abc, ab, cd` defeats longest-first. `abcd` with `a, ab, cd` defeats shortest-first. These are not implementation bugs. A valid local word gives no guarantee about the remaining suffix. DP preserves both choices until their consequences are known.

There may be special dictionaries with a property that makes parsing unique. That property would need to be stated and proved. It is not part of either official practice contract. Sorting dictionary words changes the order of trials, not the validity of a greedy argument.

## Full coverage and minimum extras are different

Word Break has a zero-cost word edge or no edge. It asks whether any complete path exists. Extra Characters adds one-character skip edges of cost one and asks for the cheapest path. Both graphs move forward, so DP fits. One uses Boolean OR; the other uses minimum addition. Setting unreachable states to zero in a minimisation table would falsely make failed suffixes free.

The suffix implementation sets each state to a feasible fallback, `1+best[i+1]`. It then compares all terminal-word choices. Since skip costs are nonnegative and at most one per source character, the result fits in `int` under the explicit source length bound. It does not count replaced characters or insert new ones. Edit Distance is a later source row with different operations and is not marked complete here.

## Practical selection

For one small lowercase dictionary query, begin with the word-scanning DP and prove the state. If matching checks repeat long shared prefixes, use Trie-generated edges while keeping that proof. If the prompt asks for one split, save predecessors. If it asks for a minimum or a count, change the stored values and update rule deliberately. For bounded-use words or grammar context, position alone may be insufficient.

The [main lesson](../05-strings/notes/23-string-segmentation.md) states exact contracts, [worked trace](../worked-examples/segmentation-boundary-trace.md) shows both greedy failures, and [practice](../problem-sets/string-segmentation-practice.md) gives verified original solutions. Revision should begin with what a state means, not with which data structure sounds faster.
