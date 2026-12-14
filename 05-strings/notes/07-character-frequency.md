# Character Frequency

[Strings](../README.md) | [Repository root](../../README.md)

## Topic introduction

A frequency table answers how many times each value occurs. For `banana`, b occurs once, a three times and n twice. A set would retain the same three distinct letters but lose the counts. Position is not part of the result, so `banana` and `aaabnn` have identical tables.

Source row 05.07 maps Counting Array and HashMap. Both get dedicated guides below. Earlier anagram lessons use counts to compare or group strings. Here I build the count table itself, define its result contract and use a demand-versus-supply check as an application. First Non-Repeating Character is a later source row and remains separate.

## Why this concept exists

If I repeatedly ask how often a value appears, rescanning the string repeats the same character visits. A single pass can accumulate every answer together. The result is useful for checking inventory, comparing multiplicities, finding an alphabet distribution or deciding whether available letters cover a requested word. Counting deliberately forgets order. It cannot prove palindrome, substring or subsequence relationships.

## Prerequisites and exact contracts

Read [String Traversal](01-string-traversal.md), [Anagram Checking](05-anagram-checking.md), the [array guide](../../patterns/character-counting-array.md) and the [map guide](../../patterns/character-frequency-map.md). Java char positions are UTF-16 code units, not necessarily complete Unicode characters.

`lowercase(text)` accepts only a..z and returns a new mutable int[26]. Index zero means a. Absent letters have zero slots. An invalid value throws IllegalArgumentException; null throws NullPointerException. Empty text returns 26 zeros.

`units(text)` returns a fresh mutable Map<Integer,Integer> of exact UTF-16 units. `codePoints(text)` returns counts of Java-decoded values. Unpaired surrogate units remain individual numeric values under the latter contract. Both maps use first-seen order, omit absent keys and return an empty map for empty text. No method normalizes Unicode, folds case, removes spaces or segments grapheme clusters. Strings are immutable and unchanged. Mutating one returned result does not affect any later call.

`unitsByRescanning(text)` is an independent baseline with the same result contract as units. `canConstructLowercase(demand,supply)` checks whether every demanded letter is available often enough. It validates both complete inputs before comparing counts. Empty demand is true after validation, even though official practice 383 uses nonempty strings.

## Core explanation

After processing a prefix, counts describe exactly that prefix. Read the next value, choose its slot or map key and increase that count by one. Nothing else changes because no other value has arrived. Start from zeros or an empty map. After the final value, the prefix is the complete input.

For `baba!`, the unit map evolves from empty to b:1, then b:1/a:1, b:2/a:1, b:2/a:2 and finally b:2/a:2/!:1. The insertion order remains b,a,!. Incrementing an existing key does not move it. A plain HashMap would also compute correct counts, but would not promise this display order.

![Diagram: 07 character frequency](../diagrams/07-character-frequency.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose unit and alphabet"] --> B["Start with zero counts"]
 B --> E{"Input remains?"}
 E -->|yes| C["Read next value"]
 C --> D["Increase exactly its count"]
 D --> E
 E -->|no| F["Return fresh table of complete counts"]
```

</details>

[Editable source](../diagrams/07-character-frequency.mmd).

The [worked trace](../../worked-examples/character-count-states.md) follows both representations. The [comparison](../../comparisons/character-count-array-vs-map.md) explains why alphabet and equality decisions come before storage choice.

## Brute-force approach

Scan left to right. If the current unit is not already a result key, scan the entire string and count all its matches. Store that total once. Repeated occurrences skip the rescan. Each stored total is correct because its inner scan visits every input position. Every input value eventually becomes a key, so no distinct value is missing.

For n units and u distinct units, there are n outer visits and u full rescans. Expected time is O(n + nu) with ordinary hash lookup assumptions. Since u <= n, O(n squared) is a valid upper bound, but n squared is not the exact cost on a one-letter input. The result stores u entries and the scan itself uses constant additional state. The finite UTF-16 domain also bounds u by 65536; keeping u explicit shows why repeated full scans are still wasteful.

## Optimized approaches

### Counting Array

For lowercase English, value minus 'a' is in [0,25]. A 26-slot array gives direct addressing without hashing or boxing. Incrementing its selected slot preserves the prefix-count invariant. Read the [dedicated guide](../../patterns/character-counting-array.md). Check the range before indexing. Subtracting 'a' from punctuation does not create a meaningful letter position.

### HashMap

A map stores only observed values. Read the old count, treating a missing key as zero, then write old+1. Keys must represent the chosen equality unit. Here Integer keys represent numeric units or decoded values. LinkedHashMap preserves insertion order and uses hash-table lookup; it is chosen for deterministic first-seen output, not because counting needs order. Read the [dedicated guide](../../patterns/character-frequency-map.md).

The decoded traversal advances by Character.charCount(value). A supplementary pair contributes one count, not two. Incrementing the index by one after decoding would count its low surrogate again. Conversely, charAt traversal intentionally counts both units. Neither behavior is universally right without the contract.

## Java implementation

The following method is copied exactly from the compiled CharacterFrequencies class. The [whole class](../src/main/java/atlas/strings/CharacterFrequencies.java) includes all representations and the independent rescan baseline.

```java
    public static int[] lowercase(String text) {
        Objects.requireNonNull(text, "text");
        int[] counts = new int[26];
        for (int i = 0; i < text.length(); i++) {
            char value = text.charAt(i);
            if (value < 'a' || value > 'z') {
                throw new IllegalArgumentException("Expected lowercase English letters");
            }
            counts[value - 'a']++;
        }
        return counts;
    }
```

From the root run `mvn -pl 05-strings -am test`. After compilation run `java -cp 05-strings/target/classes atlas.strings.CharacterFrequencyDemo`. It prints 3, then {98=2, 97=2, 33=1}, then {97=2, 128512=1}, then true on separate lines. These numeric map keys make the equality unit visible instead of relying on terminal glyph display.

## Detailed dry run and proof

For banana, start with every array slot zero. b changes slot1 from zero to one. a changes slot0 to one. n changes slot13 to one. a raises slot0 to two. n raises slot13 to two. The final a raises slot0 to three. The total of all slots is six, the number of units processed.

Initially each value occurs zero times in the empty prefix. Suppose the invariant holds before position i. The next value occurs once more in the extended prefix, and every other value occurs equally often as before. Updating exactly that key preserves the invariant. The index advances and is bounded by the input length, so the scan terminates. At termination the invariant describes the complete input. A total-count check is useful in testing, but does not replace per-key correctness: two incorrect tables can have the same total.

## Complexity and storage

The lowercase scan visits n positions and allocates/initializes 26 slots. Time is Theta(n+26), including the empty-input allocation. The returned table costs Theta(26) output space and the loop needs O(1) extra state. Calling this constant space is valid only because this API fixes the alphabet to 26 letters.

The unit-map scan makes n updates. Expected time is O(n) when hashes disperse properly, with O(u) returned entries, map capacity, nodes and boxed counts. This is not an unconditional worst-case constant-time lookup promise. LinkedHashMap iteration follows its entries, but this algorithm does not need a separate iteration to compute the result.

The decoded scan still traverses n UTF-16 units overall, with at most n updates. Let d be its number of distinct decoded values. Its returned map uses O(d) storage. It decodes incrementally instead of allocating a code-point array. Both map loops use O(1) additional traversal state beyond their returned maps. A count cannot exceed String.length(), which fits int; adding counts across many separate strings would need a new overflow policy, often long.

## Recognition, alternatives and failure conditions

Use counting when multiplicity matters and order may be discarded. A small dense validated alphabet suggests an array. Sparse or broad numeric values suggest a map. If only membership matters, a set or boolean array may suffice. If the question depends on neighboring positions, a frequency table alone loses required information. `ab` and `ba` have equal tables but different order.

Do not use a summed code value, XOR or a hash as an exact count table. Different inputs can collide. Sorting can place equal values together for run counting, but creates a copy and does more work when all counts are the only goal. Normalized-text equality must normalize under an explicit policy before counting; changing the container cannot supply that policy.

## Edge cases and common mistakes

Empty text has no map entries but still has 26 array slots. A single letter has one positive count. Spaces, case and punctuation remain distinct in unit and decoded maps. A supplementary symbol uses two unit keys but one decoded key. Combining marks are separate decoded values, not automatically part of a preceding letter.

Do not return a shared scratch array. Do not use a fixed 256-slot table while accepting arbitrary Java chars. Do not treat map.get on an absent key as an int without a default. Do not claim alphabetical order for first-seen results. Validate before indexing. Do not insert zero-count keys and then use map.size as a distinct-positive-value count.

## Verified practice, revision and interview questions

[Ransom Note, 383](../../problem-sets/character-frequency.md) is Easy. It compares demand counts against supply counts, so a presence set is insufficient. Its guide has increasing hints, an original proof and an ordinary standalone Java solution. No Medium or Hard problem is added merely to fill a difficulty bucket, and no online acceptance is claimed.

Revision: choose the unit, choose the alphabet contract, store exact multiplicities and state result ownership. Why is a set insufficient? What does empty output mean in each representation? Why can a complete histogram not answer a subsequence question? What changes for streaming totals beyond Integer.MAX_VALUE? How does first-seen order differ from sorted-key order?

## Related concepts

[Anagram Checking](05-anagram-checking.md) compares two histograms. [Group Anagrams](06-group-anagrams.md) makes immutable keys from them. [Array/map comparison](../../comparisons/character-count-array-vs-map.md), [trace](../../worked-examples/character-count-states.md) and [practice](../../problem-sets/character-frequency.md) develop this row. First Non-Repeating Character remains a later row rather than being claimed complete here.
