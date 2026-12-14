# Frequency Counting + Second Pass

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Central idea and recognition

A frequency table answers how often each value occurs. It does not by itself answer which eligible occurrence comes first. I separate those questions. First collect complete multiplicities, then revisit the original sequence in the order required by the output. For source row 05.08, eligibility means final frequency one and the output is the earliest original offset.

This pattern fits an offline immutable input whose value-level property depends on the whole sequence. Counting is useful because many candidate occurrences ask about the same value. The second pass needs access to the original order. An input stream that cannot be replayed needs retained positions or another data structure, so the offline storage claim does not transfer automatically.

## Preconditions and proof

Equality must be stable during both passes. The counting key and selection key must mean the same thing. Mixing code-point counts with charAt selection can produce missing lookups or select the wrong position. The input must not change between passes. Java String is immutable, so that requirement is straightforward here.

The first-pass invariant is that the table describes exactly the processed prefix. One update extends that prefix by one value. At the end it describes the full input. During the second pass, all earlier positions are known to fail eligibility. The first successful lookup therefore has the required multiplicity and no earlier successful position. This is an ordered search over final facts, not a guess based on partial counts.

![Diagram: Prefix count invariant becomes a global selection fact](../05-strings/diagrams/frequency-second-pass.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[After counting prefix P] --> B[Each count equals occurrences in P]
 B --> C[Process next value v]
 C --> D[Increase only count of v]
 D --> E[Full pass gives global counts]
 E --> F[First singleton in original order wins]
```

</details>

[Editable source](../05-strings/diagrams/frequency-second-pass.mmd).

The compiled unit version uses the earlier counting library and scans original positions. It returns a UTF-16 unit index. The decoded variant below it in the library advances by Character.charCount and returns an original UTF-16 offset for decoded equality.

## Template implementation

```java
    public static int unitIndex(String text) {
        Map<Integer, Integer> counts = CharacterFrequencies.units(text);
        for (int i = 0; i < text.length(); i++) {
            if (counts.get((int) text.charAt(i)) == 1) return i;
        }
        return -1;
    }
```

The template's count test can change for another well-defined task, such as the first value with exactly k occurrences. The proof must still use final counts and original order. This guide does not register a separate source row for every such possible variant.

## Worked example and trace

For `abac`, complete counts are a2, b1 and c1. At offset 0, a fails. At offset 1, b succeeds, so the answer is 1. The first pass cannot safely accept a at its first occurrence. The second pass does not need to compare b with all other values again, because the final table already certifies its multiplicity.

For `aaab`, a has count three, not one. A boolean toggled on each occurrence would leave a present after its third occurrence and could incorrectly choose it. Exact counts avoid confusing odd multiplicity with singleton multiplicity. For `aabb`, no position succeeds and the result is -1.

## Complexity and storage

A fixed alphabet array costs O(n + alphabetSize) time and O(alphabetSize) auxiliary storage. With 26 lowercase letters those bounds simplify to Theta(n) time and O(1) space. A map keeps d distinct entries and uses expected O(n) time under ordinary hashing assumptions, with O(d) retained storage. The second pass itself needs only an index and a lookup result. It does not allocate a second frequency map.

The direct rescanning baseline costs O(n^2) in the worst case and O(1) auxiliary state for units. The comparison is between reusing complete multiplicity facts and recomputing them per position. Two linear passes are still linear; multiplying their lengths would count work that is not nested.

## Variants and limits

A first-seen ordered map can retain counts and first offsets, then inspect entries in insertion order. That is a valid alternative when its ordering contract is explicit. An ordinary unordered map is not an interchangeable replacement. A count array is indexed by value, so scanning it answers smallest eligible value rather than earliest occurrence.

For a stream, a queue of candidates plus counts can report the current first singleton after each arrival. A value that becomes repeated invalidates any queued occurrence of it. That output is provisional relative to future arrivals. The offline final-answer method avoids that extra moving-candidate invariant.

Unit equality and decoded-value equality are separate variants. Case-insensitive equality, normalization and user-perceived character clusters require their own preprocessing and offset mapping. Do not quietly transform the input and then claim the resulting index is an original position.

## Common mistakes and failure conditions

Do not start selection before global counting is done. Do not select by key order. Do not remove counts while scanning unless the actual question concerns a suffix. Do not return a character when the contract asks for an index. Do not use -1 as a valid array subscript. Do not accept invalid lowercase input just because an early answer exists.

The pattern does not solve longest unique substrings by applying a global table, because a value may repeat globally while remaining unique within a chosen range. That later task needs local range state. It also does not remove duplicates while preserving order, because retaining one occurrence of a repeated value is a different eligibility rule.

## Practice and related patterns

[Easy 387](../problem-sets/first-unique-character.md) provides the direct lowercase exercise. The [main lesson](../05-strings/notes/08-first-non-repeating-character.md) details contracts, tests and the earliest-position proof. Compare [frequency tables](../05-strings/notes/07-character-frequency.md), [order versus multiplicity](../comparisons/unique-order-vs-frequency.md) and [the worked trace](../worked-examples/first-unique-trace.md).
