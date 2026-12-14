# Ledger: two texts and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every line below is worked by hand. The demo prints the same lines against the oracles, with no random input, because it uses fixed examples.

## abcba

| Call | left | right | Items | Action |
| --- | --- | --- | --- | --- |
| 1 | 0 | 4 | a, a | equal, call on 1 and 3 |
| 2 | 1 | 3 | b, b | equal, call on 2 and 2 |
| 3 | 2 | 2 | c | stop, true |

There are 2 comparisons and 3 calls, which is `5 / 2` and `5 / 2 + 1`. The answer is true.

## abca

| Call | left | right | Items | Action |
| --- | --- | --- | --- | --- |
| 1 | 0 | 3 | a, a | equal, call on 1 and 2 |
| 2 | 1 | 2 | b, c | differ, stop, false |

There are 2 comparisons and 2 calls. The answer is false, and `firstMismatch` says `mismatch 1 2`.

## Problem 1332, the texts ababa and abb

The text `ababa` reads the same from both ends, so one removal of the whole text is enough. The text `abb` does not. All the a letters form one palindromic subsequence and all the b letters form another, so two removals are enough. The answer is 1 for the first and 2 for the second.

## Problem 1328, the palindrome abccba

The length is 6, so the first half is `abc`. The first item is `a`, which is skipped. The second item is `b`, which is not `a`, so it is changed to `a`. The text becomes `aaccba`, which is not a palindrome. Its mirror position, 4, holds `b`, so the two ends of that pair differ. For `aba` the first half is `a`, with the middle item left out, so every item in it is `a`. The last item is changed to `b`, which gives `abb`.

## Problem 564, the number 123

The left half has two digits, `12`. The five candidates are 99, 1001, 111, 121 and 131. The distances from 123 are 24, 878, 12, 2 and 8. The closest is 121, which is the official example 1. For 1000 the candidates 999 and 1001 tie at distance 1, and the smaller one, 999, is returned.

![Diagram: the ledger](../diagrams/palindrome-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["abcba: compare 0 and 4"] --> B
 B["Compare 1 and 3"] --> C
 C["Call 2 and 2 stops, true"] --> D
 D["abca: compare 0 and 3"] --> E
 E["Compare 1 and 2 differ, false"]
```

</details>

## The same steps in the code

`OppositeEndComparison.compareTrace` records exactly these comparisons, and the tests compare the trace with the pairs worked here for lengths 0 to 200. The demo prints the traces of `abcba` and `abca` and the answers of the official examples of 1332, 1328 and 564.
