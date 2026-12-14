# HashMap Character Counts

[Strings](../05-strings/README.md) | [Character Frequency](../05-strings/notes/07-character-frequency.md) | [Repository root](../README.md)

## Central idea and recognition

A map creates a counter only after a value appears. For a broad alphabet or a small observed subset, this avoids allocating every possible slot. Keys identify the equality unit; values are positive occurrence counts. If repeated occurrences matter but their positions do not, this is a useful state representation.

HashMap does not make a text contract Unicode-aware by itself. Character keys count UTF-16 units. Integer keys can represent either units or decoded values. The caller must know which one the method uses.

## Template implementation and preconditions

The update is `counts.put(value, counts.getOrDefault(value, 0) + 1)`. The [compiled units and codePoints methods](../05-strings/src/main/java/atlas/strings/CharacterFrequencies.java) apply it to different traversals. Both reject null, accept empty text and return fresh mutable LinkedHashMap results. LinkedHashMap provides first-insertion order while retaining hash lookup behavior. That order is an output choice, not a condition for correct totals.

The decoded method reads codePointAt(i) and advances by Character.charCount(value). Unpaired surrogates remain separate numeric values. A plain i++ after a supplementary value would process one unit twice. Neither method normalizes composed and decomposed text.

![Diagram: character frequency map](../05-strings/diagrams/character-frequency-map.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read one chosen value"] --> B{"Key already seen?"}
 B -->|no| C["Insert count one at end"]
 B -->|yes| D["Replace old count with old plus one"]
 C --> E["First-seen key order retained"]
 D --> E
```

</details>

[Editable source](../05-strings/diagrams/character-frequency-map.mmd).

## Worked states and correctness

For zazz, insert z:1. Insert a:1 after it. Increase z to two, then three. Final iteration order is z,a, not alphabetic order. Updating z does not reinsert it at the end under the default insertion-ordered LinkedHashMap constructor used here.

The invariant says each key's value is exactly its count in the processed prefix, and keys are exactly values seen in that prefix. An unseen next value gets one, creating its first key. A seen next value gets its old total plus one. Other entries remain unchanged. Empty initialization and input exhaustion complete the proof. The traversal index strictly increases, including two-unit supplementary steps, so termination is separate and straightforward.

## Complexity

Let n be UTF-16 length and u distinct stored values. Expected counting time is O(n) assuming well-dispersed hashes. The map uses O(u) result storage, including entries, capacity and boxed numeric objects. The loop itself uses constant state. Hash-table operations are not an unconditional O(1) worst-case promise.

The decoded version processes at most n values without making a whole code-point array. Its u may differ from the unit version's u. A supplementary symbol repeated twice contributes four UTF-16 units but two decoded values. Summed map counts must match the traversal's value count, not an unrelated notion of visible character length.

## Variants and failure conditions

A TreeMap provides sorted keys with logarithmic updates. A HashMap gives no iteration-order guarantee. LinkedHashMap gives first-seen order here. Choose the required output ordering explicitly and include its cost; never depend on one JVM's incidental HashMap order.

A consume-count map is useful for supply checks, but zero removal and negative balances need a different invariant. A plain histogram contains only positive counts. A sliding-window frequency map also needs correct removal when the left boundary moves. Knowing this map template does not establish that a window rule is valid.

Forgetting a missing-key default causes null unboxing. Using String.length as a decoded-value total fails for supplementary symbols. Counting grapheme clusters needs segmentation and a policy for normalization. This guide makes no such promise. Returning a shared static map introduces aliasing between independent calls and is outside the contract.

## Alternatives, practice and related patterns

Choose the [counting array](character-counting-array.md) for a validated small dense alphabet. Sorting copied values can form runs but is unnecessary for counts alone. A presence set loses multiplicity. [Ransom Note](../problem-sets/character-frequency.md) practices an array budget; implementing its counts with a map is an extension once the alphabet is widened. Read [the representation comparison](../comparisons/character-count-array-vs-map.md), [worked states](../worked-examples/character-count-states.md) and [anagram counts](anagram-hashmap-counts.md). Explain why first-seen order is not lexicographical order and why decoding is not normalization.


## Template implementation

```java
    public static Map<Integer, Integer> units(String text) {
        Objects.requireNonNull(text, "text");
        Map<Integer, Integer> counts = new LinkedHashMap<>();
        for (int i = 0; i < text.length(); i++) add(counts, text.charAt(i));
        return counts;
    }
```

This excerpt is exact compiled source. The linked class supplies its imports and shared helpers.
