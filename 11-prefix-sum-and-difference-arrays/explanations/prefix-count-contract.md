# The contract of the PrefixCount class

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## What the class promises

- `letterTable(s)` returns a table of `26` rows and `s.length() + 1` columns, where `table[c][i]` counts the letter `'a' + c` among the first `i` characters. It rejects a null string and any character outside `a` to `z` with `NullPointerException` or `IllegalArgumentException`.
- `letterCount(table, c, l, r)` returns the count of one letter in the inclusive range `[l, r]`. It rejects a null table, a row outside the table, a negative start, an inverted range and an end past the string.
- `oddLetters(table, l, r)` returns how many letters appear an odd number of times in the range, by asking every row.
- `categoryPrefix(s, mark)` returns one running count for the single character `mark`, with one leading zero. Any character may be a mark, not only a letter.
- `rangeCount(prefix, l, r)` returns the count of marked characters in the inclusive range. It rejects a null array, a negative start, an inverted range and an end past the string.
- Every count is an `int`, since a count never exceeds the string length.
- An empty list of queries gives an empty answer.

## What the problem methods promise

- `platesBetweenCandles(s, queries)` answers problem 2055: one plate prefix and two nearest-candle arrays, then one answer per query, zero when the candles do not enclose a range.
- `canMakePaliQueries(s, queries)` answers problem 1177: one `26`-row table, then one boolean per query using half of the odd letters.
- `numSmallerByFrequency(queries, words)` answers problem 1170: buckets by smallest-letter frequency and a running sum from the top. It rejects an empty word.

![Diagram: the contract](../diagrams/prefix-count-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reject null and bad ranges"] --> B
 B["Table filled before any question"] --> C
 C["Range count is two cells"] --> D
 D["Counts stay in int"] --> E
 E["Empty batch returns an empty answer"]
```

</details>


## What the class does not promise

No updates: the arrays describe the string as it was built, and changing a character means rebuilding. No timing claim: the tests check answers against direct walks and a brute-force palindrome search, not speed. No online verdict: the saved official records carry no Java method templates, so the method names are our own.
