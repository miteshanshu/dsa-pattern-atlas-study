# 187. Repeated DNA Sequences

[Hashing](../README.md) | [Repository](../../README.md)

[Official problem](https://leetcode.com/problems/repeated-dna-sequences/), Medium. Return every distinct ten-letter sequence that appears more than once. Output order is unrestricted. The input contains only A,C,G,T and has length 1 through 100000. The Java method returns List<String> from findRepeatedDnaSequences(String s).

## Why this belongs in a rolling-hash ladder

The incremental window state is directly relevant, but this domain allows a stronger result than a lossy polynomial fingerprint. Ten positions over four letters have 4^10 possibilities, exactly 2^20. I can retain every two-bit digit instead of compressing them further. This is exact encoding, not an assumption that collisions are rare.

A straightforward baseline copies every ten-letter substring into a frequency map. Each copy and hash reads ten units. With fixed width 10 this is expected O(n) time, while its string keys and objects add storage overhead. It is a useful simple solution. The direct-key version replaces stored text keys with a table indexed by a complete 20 bit encoding.

![Diagram: 187. Repeated DNA Sequences](../diagrams/rolling-dna-187.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read A,C,G,T as two bits"] --> B["Shift key left by 2"]
 B --> C["Append digit; keep low 20 bits"]
 C --> D{"At least ten letters read?"}
 D -->|Yes| E["State 0: remember once"]
 E --> F["Next occurrence: emit and mark 2"]
 F --> G["Further occurrences: no duplicate output"]
```

</details>

[Editable source](../diagrams/rolling-dna-187.mmd).

## State and proof

Map A,C,G,T to 0,1,2,3. Shift the current key left by 2, append the incoming digit and mask to the lowest 20 bits. Once ten letters have been read, those bits encode exactly the last ten letters. Before that point, do not record a window.

A byte table stores three saturated states:0 unseen,1 seenonce,2 alreadyreported. On state 1, append the current substring once. Then increase the state only if below 2. Third and later occurrences never duplicate output.

The encoding is injective at fixed length because base 4 positional representation is unique over digits 0 through 3. Leading A letters have zero digits, but every recorded window has length 10. The mask drops only digits older than that window. Therefore equal keys mean equal ten-letter DNA windows without an extra text comparison.

## Ordinary judge class

The complete [native class](../judge/repeated-dna-187/Solution.java) uses standard Java collections and a direct byte table. The exact adapter supports JUnit checks. Invalid alphabet symbols are rejected even though the official domain excludes them. Null is rejected; an empty extension returns an empty list.

```java
class Solution {
    public java.util.List<String> findRepeatedDnaSequences(String s) {
        java.util.Objects.requireNonNull(s, "s");
        byte[] seen = new byte[1 << 20];
        java.util.ArrayList<String> result = new java.util.ArrayList<>();
        int key = 0, mask = (1 << 20) - 1;
        for (int i = 0; i < s.length(); i++) {
            int digit = switch (s.charAt(i)) {
                case 'A' -> 0;
                case 'C' -> 1;
                case 'G' -> 2;
                case 'T' -> 3;
                default -> throw new IllegalArgumentException("DNA alphabet");
            };
            key = ((key << 2) | digit) & mask;
            if (i >= 9) {
                if (seen[key] == 1) result.add(s.substring(i - 9, i + 1));
                if (seen[key] < 2) seen[key]++;
            }
        }
        return result;
    }
}
```

## Dry run

For `AAAAAAAAAAAAA`, the first nine letters do not form a recorded window. At index 9, the key is 0 and table[0] becomes 1. At index 10, the same key has state 1, so `AAAAAAAAAA` is appended and the state becomes 2. Indices 11 and 12 leave state 2 and do not append again.

For `AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT`, windows `AAAAACCCCC` and `CCCCCAAAAA` each appear twice and are emitted once. Distinct matching keys cannot describe a different ten-letter sequence under this alphabet. The local independent oracle counts actual substring keys and compares output as a set, while also checking no duplicate outputs exist.

## Cost and alternatives

For fixed width 10, the table contains 4^10 bytes of entry payload, plus array/object overhead. It is allocated and zero-initialized even for short input. Time is O(n+4^10+10 k), where k is output count; with this fixed domain it is linear in n plus a fixed table cost. Working storage is O(4^10), plus O(10 k) returned text and list references. Do not describe this as a tiny O(1) memory optimization without naming the million-entry table.

A sparse map uses fewer entries for very short input but adds object and hashing costs. For an unbounded width,2\*w bits might not fit an int, and the table 4^w is exponential in w. Modulo compression would reintroduce collisions. This method is specialized, not a general replacement for [polynomial fingerprints](../patterns/polynomial-prefix-fingerprints.md).

## Mistakes and revision

Do not record prefixes shorter than 10, forget the mask, let the byte counter wrap after many repeats or append on every state>=1. Fixed-width leading zeros are safe; variable-width equality with the same integer key is not.

Explain why output order need not match an oracle's map iteration order. Then compare this exact finite-domain key with [28's verified filter](rolling-first-28.md) and [1044's collision buckets](rolling-duplicate-1044.md). The [practice route](../problem-sets/rolling-hash-practice.md) keeps the hints progressive.
