# Contract: Subarray XOR Equals K

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

This page fixes the input rules the [lesson](../notes/11-subarray-xor-equals-k.md) and the code rely on.

## The row itself

- The count of subarrays of an `int` array with XOR `k`: any array, any `int` target. An empty array answers `0`. The count is a `long`.
- Problem 1915: `1 <= word.length <= 10^5`, and the word consists of the first ten lowercase letters, per the saved official statement. The answer is a `long`.
- Problem 1371: `1 <= s.length <= 5 * 10^5`, lowercase letters, per the saved official statement. Consonants flip nothing; only the five vowels move the mask.
- Problem 1829: the array is sorted ascending, `1 <= n <= 10^5`, `1 <= maximumBit <= 20` and every value is below `2^maximumBit`, per the saved official statement.

## Errors the code raises

The class [SubarrayXorK](../src/main/java/atlas/xorequalsk/SubarrayXorK.java) rejects null arrays, words and strings on every method, and `maxXorQueries` also rejects a `maximumBit` outside `1..20` and values outside `0..2^maximumBit - 1` with `IllegalArgumentException`. The standalone solutions assume the official constraints above and do not re-check them.

![Diagram: Prefix XOR map contract](../diagrams/xork-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["null array, word or string rejected"] --> B
 B["Empty input answers 0"] --> C
 C["k is any int, the prefix stays in int"] --> D
 D["Counts accumulate in long"]
```

</details>


## Boundary behaviour

- Empty array, empty word or empty string: the count methods answer `0`, the longest method answers `0`, and `maxXorQueries` answers an empty array after the checks pass.
- The parity methods assume the official alphabets: `word` uses letters `a` to `j`, and the vowel method treats every non-vowel as a consonant.
- Counts accumulate in `long`; masks and prefix values stay in `int`.
