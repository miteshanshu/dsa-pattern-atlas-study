# Counting Array for Characters

[Strings](../05-strings/README.md) | [Character Frequency](../05-strings/notes/07-character-frequency.md) | [Repository root](../README.md)

## Central idea and recognition

A known finite alphabet can be indexed directly. For lowercase English, the position of a letter is its numeric value minus 'a'. A 26-element array stores one counter per possible letter. I choose this when the input contract actually guarantees or validates that alphabet, not because sample inputs happen to contain only lowercase letters.

Multiplicity is the clue. Inventory usage, frequency distributions and multiset equality need how many, not merely whether. The array does not preserve input order. It records the same result for aab, aba and baa.

## Preconditions and implementation

The [compiled lowercase method](../05-strings/src/main/java/atlas/strings/CharacterFrequencies.java) validates each unit before indexing, creates a fresh array and returns it only after the complete scan. The [main note](../05-strings/notes/07-character-frequency.md#java-implementation) contains its exact source excerpt. Null rejects and empty text returns all zeros.

The template is allocate sigma zeros, then for each value compute its validated index and increment that slot. Returning the array exposes mutable result state, so the implementation must not reuse it across calls. There is no need to allocate one array per character.

![Diagram: character counting array](../05-strings/diagrams/character-counting-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read lowercase unit"] --> B{"Between a and z?"}
 B -->|no| C["Reject invalid alphabet"]
 B -->|yes| D["index = value minus a"]
 D --> E["counts at index increases by one"]
 E --> F["Other slots unchanged"]
```

</details>

[Editable source](../05-strings/diagrams/character-counting-array.mmd).

## Worked example and invariant

For cabca, slots a,b,c start at 0,0,0. Reading c gives 0,0,1. Reading a gives 1,0,1. Reading b gives 1,1,1. Reading c gives 1,1,2. The last a gives 2,1,2. All remaining slots stay zero.

Before each iteration, every slot equals that letter's frequency in the processed prefix. Initially this is true for the empty prefix. Only the next letter's count changes when it arrives, so increasing that slot preserves the statement. Once the input ends, the prefix is the full string. This proves each slot, not just the sum.

## Complexity and limits

For n values and an alphabet of sigma slots, allocation plus counting takes Theta(sigma+n) time. Returning all slots costs Theta(sigma) space even if the input contains only one distinct letter. Under this API sigma is 26, so it is constant with respect to n. A runtime-sized alphabet does not get constant storage merely because the code uses an array.

A count is at most n, so int works for one Java String. A long-lived stream or counts merged from many strings can exceed that bound. That version needs long counters and a defined overflow policy. A char counter would overflow much sooner and is the wrong numeric type.

## Variants, mistakes and failure conditions

ASCII-only code can use an explicitly validated ASCII table. A full UTF-16 unit table has 65536 slots, including surrogate units; it still does not count decoded supplementary values as one. A broad decoded-value domain is often better represented sparsely. A map avoids paying for absent values.

Boolean slots answer membership, not frequency. A negative balance belongs to a different contract, such as comparing two prefixes. This histogram only increments and has no negative counts. Never stop early after seeing an unexpected letter unless the API defines rejection; silently ignoring it changes the input.

If counts are used as map keys, a mutable int[] has identity-based equality and can change after insertion. The earlier [grouping guide](group-anagrams-frequency-keys.md) handles immutable structural keys. This result array by itself is not such a key.

## Alternatives, practice and revision

Use a [frequency map](character-frequency-map.md) for sparse or broader values. Use sorting when ordered runs are also needed. Use a set when duplicates do not matter. [Ransom Note](../problem-sets/character-frequency.md) uses an array as a supply budget. The [worked trace](../worked-examples/character-count-states.md) and [comparison](../comparisons/character-count-array-vs-map.md) connect the representations. Explain why alphabet validation and result ownership are part of correctness, not optional cleanup.


## Template implementation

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

This excerpt is exact compiled source. The linked class supplies its imports and shared helpers.
