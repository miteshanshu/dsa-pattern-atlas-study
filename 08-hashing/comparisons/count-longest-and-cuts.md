# The question decides what to remember

[Hashing](../README.md) | [Repository](../../README.md)

The shared idea is a boundary state. The requested output changes the information I retain. These are separate choices, not stages of one algorithm.


![Diagram: exact boundary-state reasoning](../diagrams/count-longest-and-cuts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count all valid ranges
keep frequency of each state"]
 B["Longest valid range
keep earliest boundary of each state"]
 C["Maximum balanced partition
cut at each first return to zero"]
 A ~~~ B
 B ~~~ C
```

</details>

[Editable source](../diagrams/count-longest-and-cuts.mmd).


## Count all overlaps

For zero-sum ranges, each equal earlier state contributes one answer. Store a long frequency, seeded state 0 to 1. Query before insertion. HashMap time is expected O(n), auxiliary space O(n). TreeMap offers O(n log (n+1)) worst-case time. On [0,0,0], the result is 6, not 3. A set only answers whether some match exists.

## Maximise the length

For the longest binary balanced span, a fixed right boundary wants the smallest eligible left boundary. Store the first boundary, seeded 0 at 0. Never overwrite it. On [0,1,0,1], a later state 0 at boundary 4 must compare with 0, not 2. The answer is 4. Counting earlier matches returns a count, not a length, even when two examples happen to give the same integer. The [525 solution](../solutions/contiguous-525.md) uses expected O(n) time and O(n) space.

## Maximise disjoint pieces covering the whole input

For a globally balanced L/R string, every return to the starting balance can finish a piece. Cutting at the first return cannot hurt. Any later balanced cut can be split into that first balanced piece and the remaining balanced interval. Repeating gives as many pieces as possible. This is O(n) time and O(1) auxiliary space. It counts only the consecutive pieces in one full partition, not all overlapping balanced substrings. The [1221 solution](../solutions/balanced-1221.md) requires a globally balanced input and rejects an unbalanced string rather than claiming all input is covered.

## Relax exact equality with a small neighborhood

A digit multiset can be rearranged into a palindrome exactly when at most one digit has odd count. A ten-bit prefix parity mask gives substring parity by XOR. Matching the exact mask handles zero odd counts. Matching any of ten one-bit neighbors handles one odd count. Keep the earliest boundary for each of 1024 possible masks. The [1542 solution](../solutions/awesome-1542.md) takes O(10 n+1024) time and O(1024) auxiliary space. The alphabet is fixed to ASCII digits. Equality alone misses a one-character string. A parity mask is exact for parity, but intentionally loses counts and order. It cannot tell whether a substring is already a palindrome.

## When not to reuse the template

Prefix minima do not cancel. Sliding windows need their own monotonic rule. A mutable key can vanish from the expected lookup bucket. A rolling-hash collision can mimic equality without the required range property. Exact composite keys can still share hash codes safely because the map checks equals. The [main lesson](../notes/19-count-equal-prefix-states.md) gives the two-direction state proof. The [practice route](../problem-sets/equal-state-practice.md) asks the storage decision before code.
