# Frequency Array for Anagram Equality

[Anagram lesson](../05-strings/notes/05-anagram-checking.md) | [Root](../README.md)

## Central idea and recognition

Known a..z input gives exactly 26 numeric slots. Counts preserve multiplicity without hash overhead. The question asks whether two complete sequences contain the same values equally often, with no positional requirement.

## Preconditions and proof

After i paired positions, balance[c] is count(first prefix,c) minus count(second prefix,c). Updating one first and one second value preserves that equation. At the end, zero in every slot is equivalent to equal full counts.

![Diagram: anagram frequency](../05-strings/diagrams/anagram-frequency.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Validate both lowercase alphabets"] --> B["If lengths differ: return false"]
 B --> C["Otherwise increment first letter and decrement second letter"]
 C --> D["After all positions, inspect all 26 counts"]
 D --> E["Every count zero: true; any nonzero count: false"]
```

</details>

[Editable source](../05-strings/diagrams/anagram-frequency.mmd).

## Runnable template and dry run

Use `Anagrams.lowercaseFrequency` in [the compiled class](../05-strings/src/main/java/atlas/strings/Anagrams.java). Its full source and run commands are in the main lesson, not a disconnected pseudocode variant. Null rejects; empty/empty returns true. Neither input String changes.

For ab and ba: After the first pair a is +1 and b is -1. After the second pair both are zero. Rejecting on the temporary -1 would be wrong.

## Exact implementation excerpt

The following method is copied exactly from the separately compiled class. Its helper methods are in that linked class; this excerpt is not a standalone file. The main lesson shows the complete runnable class.

```java
    public static boolean lowercaseFrequency(String first, String second) {
        requireBoth(first, second);
        validateLowercase(first);
        validateLowercase(second);
        if (first.length() != second.length()) return false;
        int[] balance = new int[26];
        for (int i = 0; i < first.length(); i++) {
            balance[first.charAt(i) - 'a']++;
            balance[second.charAt(i) - 'a']--;
        }
        for (int value : balance) if (value != 0) return false;
        return true;
    }
```

## Cost, variants and alternatives

O(n+m+26) time including validation; O(26) auxiliary space. Alphabet size is fixed here. Different alphabets need another mapping. ASCII case folding, punctuation removal and normalization are not implied. Never index before validating.

## Common mistakes and failure conditions

A boolean seen array proves membership, not multiplicity. Using char as an unchecked a..z index can leave the array bounds. Equality unit and preprocessing policy must be fixed before applying the template. A matching fingerprint is not a proof unless it preserves all multiplicities without collisions.

## Practice and related patterns

[242 practice](../problem-sets/anagram-checking.md) supplies hints, an original ordinary solution and the Unicode follow-up. Compare [frequency arrays](anagram-frequency-array.md), [map counts](anagram-hashmap-counts.md) and [sorted copies](anagram-sorted-copies.md). [Worked states](../worked-examples/anagram-balances.md) separate temporary signed differences from final missing counts.
