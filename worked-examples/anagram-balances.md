# Anagram balances and missing counts

[Main lesson](../05-strings/notes/05-anagram-checking.md) | [Root](../README.md)

## Same length and same membership are insufficient

![Diagram: anagram trace](../05-strings/diagrams/anagram-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["aab versus abb; lengths agree"] --> B["Presence sets both contain a and b"]
 B --> C["Counts differ: first has two a, second has two b"]
 C --> D["Second b has no remaining count"]
 D --> E["False; presence alone lost required multiplicity"]
```

</details>

[Editable source](../05-strings/diagrams/anagram-trace.mmd).

For aab versus abb, first-input counts are a:2,b:1. Consume a: remaining a:1,b:1. Consume b: remaining a:1. The final b is missing. False is correct even though lengths and presence sets agree. The unconsumed a cannot substitute for b.

## Signed simultaneous prefixes

For ab versus ba, start a:0,b:0. The first iteration increments a and decrements b, producing +1,-1. Those prefixes do not match, but the complete strings can still match. The second iteration increments b and decrements a. Both balances reach zero. The frequency implementation inspects all counts only after both strings are fully processed.

In contrast, the map first counts the whole first string. It consumes the second only after all supply exists. An absent key is then a permanent shortage, not an unfinished-prefix artifact. Mixing these two invariants causes false rejections.

## Canonical sorted copies

Copy aab and aba as char arrays. Sorting gives aab in both copies. Each sorted run has the same value and multiplicity. Copy aab and abb instead: aab differs from abb at the second position. String objects remain unchanged; only new arrays are sorted.

## Surrogate boundary counterexample

Let first contain high surrogate D83D followed by low surrogate DE00. Java decodes one supplementary value. Let second contain DE00 followed by D83D. Its two unpaired surrogates decode separately. Raw unit multisets match, but decoded multisets do not. Tests build these strings from numeric char arrays so source-file encoding does not hide the boundary.

For a true decoded permutation, move complete supplementary code points, not individual halves. Two strings may still differ under normalization or grapheme policies, neither of which is in this contract.

## Validation before the shortcut

The lowercase pair a versus ab! must throw, not return false for unequal lengths. Both alphabets are validated before that shortcut. The general unit/decoded methods accept ! and do not share this restriction. This is a deliberate API difference, not inconsistent handling.

[Practice](../problem-sets/anagram-checking.md) applies the official lowercase promise. [Contract comparison](../comparisons/anagram-contracts.md) explains when another method answers a different question.
