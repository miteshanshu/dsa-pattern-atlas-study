# Anagram equality contracts

[Main lesson](../05-strings/notes/05-anagram-checking.md) | [Root](../README.md)

An anagram claim is incomplete until the compared unit is fixed. Two char values can combine into a decoded surrogate pair. Rearranging those same units can split the pair and change the decoded sequence. A char multiset and a decoded-value multiset can therefore disagree even when UTF-16 lengths agree.

![Diagram: anagram contracts](../05-strings/diagrams/anagram-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Same raw surrogate units in different orders"] --> B["Unit multiset can still match"]
 B --> C["One order forms a pair; the other does not"]
 C --> D["Decoded-value multisets now differ"]
 D --> E["Choose equality before choosing storage"]
```

</details>

[Editable source](../05-strings/diagrams/anagram-contracts.mmd).

## Choose equality before storage

The lowercase method uses a..z slots. Unit methods accept every char, including unpaired surrogates. Decoded methods visit well-formed pairs together and unpaired surrogates singly. None treats an accented composed letter as the same sequence as a base letter plus a combining mark. None folds uppercase or removes spaces.

A map can represent either units or decoded values. A sorted copy can also represent either. Choosing HashMap does not itself make an implementation Unicode-aware; the values inserted into it determine the contract. The library uses integer keys in both map variants so the difference is in iteration, not in a misleading type name.

## Choose storage after equality

For a fixed small alphabet, frequency arrays avoid boxed keys and hash overhead. For broad sparse values, maps allocate only encountered keys. Both count approaches visit each input once after any validation. Sorting accepts order loss and spends O(n log n) time plus copied storage to make equality visible position by position.

The fixed lowercase array is constant space because the alphabet is fixed at 26, not because counting is always constant space. Map storage is O(u). Sorting both copied sequences is O(n+m) space. Two approaches with the same boolean answer may have different validation and allocation costs.

## Non-solutions and adjacent questions

Presence sets lose repeated occurrences: aab and abb both yield {a,b}. Sums collide: ad and bc have equal sums. XOR can cancel pairs that should remain distinct. None proves multiset equality. Sorting is valid here because original order is deliberately irrelevant; it cannot replace the positional checks in a palindrome or subsequence question.

A pair check does not create a key for many strings or search for matching substrings. Those later tasks need their own output and state contracts. [The three approach guides](../05-strings/notes/05-anagram-checking.md#optimized-approaches-and-why-they-work) and [worked balances](../worked-examples/anagram-balances.md) keep those boundaries visible.
