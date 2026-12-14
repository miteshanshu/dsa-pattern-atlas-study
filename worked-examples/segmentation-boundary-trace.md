# Follow boundaries, then reconstruct words

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

![Diagram: The successful branch bypasses a greedy dead end](../05-strings/diagrams/segmentation-boundary-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Boundary 0"] -->|abc| B["Boundary 3: dead end"]
 A -->|ab| C["Boundary 2"]
 C -->|cd| D["Boundary 4"]
 D --> E["previous 4 is 2: collect cd"]
 E --> F["previous 2 is 0: collect ab"]
 F --> G["Reverse collected words: ab, cd"]
```

</details>

## A longer first word is not a proof

Use source `abcd` and dictionary `abc, ab, cd`. Boundaries are `0 a 1 b 2 c 3 d 4`. Dictionary matches give edges `0..3` for `abc`, `0..2` for `ab`, and `2..4` for `cd`. There are no matching words beginning at one or three.

A longest-word greedy choice takes `abc` and reaches three. The remaining `d` cannot be covered. If it returns false immediately, it has answered only whether its chosen branch works. It has not answered whether some branch works. DP keeps the other boundary two alive.

| Start processed | New marks | Reason |
| --- | --- | --- |
| 0 | 3 and 2 | Both `abc` and `ab` match |
| 1 | none | Prefix ending at 1 is unreachable |
| 2 | 4 | `cd` matches after valid prefix `ab` |
| 3 | none | No dictionary word matches `d` |

The true boundary set is `{0,2,3,4}`. Not every character position must be marked. The requirement is a path from zero to four, not a path that ends a word after every character.

## Recover a split without guessing

Suppose first discoveries store `previous[2]=0`, `previous[3]=0` and `previous[4]=2`. Begin at four. Its predecessor two selects `s[2..4)`, which is `cd`. At two, predecessor zero selects `s[0..2)`, which is `ab`. Reverse this collected list to get `ab, cd`.

The failed boundary three does not appear in the final witness. It remains correctly reachable as a prefix. Reachable does not mean extendable to the final boundary. This distinction explains why a forward DP can mark dead ends without being wrong.

Now add `a` and remove `abc`. A Trie walk from zero first sees terminal `a`, then terminal `ab`. If it stops at `a`, the split fails at the next `b`. Continuing the same walk retains `ab`, and `cd` still finishes. Terminal means that one word may end, not that the walk must stop.

## Impossible and empty cases

For `catsandog` with `cats, dog, sand, and, cat`, the first step reaches three through `cat` and four through `cats`. Those prefixes can reach seven through `sand` or `and`. The remaining source from seven is `og`, not `dog`. No transition reaches nine. Seeing the dictionary word `dog` somewhere in a list is irrelevant unless it matches at a reachable boundary.

For the empty source, boundary zero is also the target. The library returns a valid empty witness. For nonempty `a` and an empty dictionary, only boundary zero is reachable and the result is impossible. Official 139 excludes both empty inputs, so the adapter rejects them rather than pretending its contract equals the broader library contract.

## Change the objective to skipped characters

For `leetscode` with `leet, code, leetcode`, use suffix costs. The final boundary nine has cost zero. Starting at five, `code` matches and gives cost zero. At four, `s` has no matching word, so skipping it gives cost one. At zero, `leet` ends at four and inherits that one. The attempted longer word `leetcode` fails where the source contains the extra `s`.

| Suffix start | Best cost | Chosen reason |
| --- | --- | --- |
| 9 | 0 | Empty suffix |
| 5 | 0 | Consume `code` |
| 4 | 1 | Skip `s`, then consume `code` |
| 0 | 1 | Consume `leet`, then reuse suffix cost |

Other suffix starts are also evaluated, even if no complete-word path from zero reaches them. Skip edges make them relevant. A table that processes only Boolean-reachable starts cannot correctly express this minimum-extra problem.

The independent test oracle enumerates every possible partition. Pieces in the dictionary cost zero; any unmatched piece costs its length. This differs from the Trie recurrence and catches errors in endpoint handling or terminal flags. Its zero-cost cases must agree with both Boolean implementations and the exhaustive recursive reference. The reconstructed witness is checked separately for concatenation, dictionary membership and immutability.

See [the DP proof](../patterns/word-break-boundary-dp.md), [Trie edge generation](../patterns/segmentation-trie-edges.md) and [practice](../problem-sets/string-segmentation-practice.md). Try the trace before looking at the code. The useful question at each mark is which complete prefix proves that mark valid.
