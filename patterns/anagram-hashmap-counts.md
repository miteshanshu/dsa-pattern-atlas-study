# HashMap Counts for Anagram Equality

[Anagram lesson](../05-strings/notes/05-anagram-checking.md) | [Root](../README.md)

## Central idea and recognition

Sparse or broad exact values can be counted without allocating one slot for every possible value. The question asks whether two complete sequences contain the same values equally often, with no positional requirement.

## Preconditions and proof

After building the first sequence, each key stores its unconsumed multiplicity. Consuming one second-input occurrence reduces exactly its matching count. Missing keys prove an impossible match. Exhausted keys are removed. Empty state proves complete matching.

![Diagram: anagram map](../05-strings/diagrams/anagram-map.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["aab builds a:2 and b:1"] --> B["Read aba: a becomes 1"]
 B --> C["b reaches zero: remove b"]
 C --> D["a reaches zero: remove a"]
 D --> E["Empty map proves no unmatched multiplicity"]
```

</details>

[Editable source](../05-strings/diagrams/anagram-map.mmd).

## Runnable template and dry run

Use `Anagrams.codePointMap` in [the compiled class](../05-strings/src/main/java/atlas/strings/Anagrams.java). Its full source and run commands are in the main lesson, not a disconnected pseudocode variant. Null rejects; empty/empty returns true. Neither input String changes.

For aab and aba: Build a:2,b:1. Consume a to leave a:1,b:1, then remove b, then remove a. The empty map is the final witness.

## Exact implementation excerpt

The following method is copied exactly from the separately compiled class. Its helper methods are in that linked class; this excerpt is not a standalone file. The main lesson shows the complete runnable class.

```java
    public static boolean codePointMap(String first, String second) {
        requireBoth(first, second);
        if (first.length() != second.length()) return false;
        Map<Integer, Integer> balance = new HashMap<>();
        for (int i = 0; i < first.length();) {
            int value = first.codePointAt(i);
            add(balance, value);
            i += Character.charCount(value);
        }
        for (int i = 0; i < second.length();) {
            int value = second.codePointAt(i);
            if (!consume(balance, value)) return false;
            i += Character.charCount(value);
        }
        return balance.isEmpty();
    }
```

## Cost, variants and alternatives

Expected O(n+m) time and O(u) auxiliary space, including keys, boxed counts and hash-table storage. Basic map lookup depends on hash dispersion. Use a fixed array for a known small alphabet. Decode values consistently on both inputs. Unpaired surrogates are individual values; normalization requires a separate contract.

## Common mistakes and failure conditions

Do not iterate two HashMaps in parallel or compare their unspecified iteration order. Do not use a set when repeats matter. Equality unit and preprocessing policy must be fixed before applying the template. A matching fingerprint is not a proof unless it preserves all multiplicities without collisions.

## Practice and related patterns

[242 practice](../problem-sets/anagram-checking.md) supplies hints, an original ordinary solution and the Unicode follow-up. Compare [frequency arrays](anagram-frequency-array.md), [map counts](anagram-hashmap-counts.md) and [sorted copies](anagram-sorted-copies.md). [Worked states](../worked-examples/anagram-balances.md) separate temporary signed differences from final missing counts.
