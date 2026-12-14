# Palindrome matched frontiers

[Palindrome Checking](../05-strings/notes/03-palindrome-checking.md) | [Existing Two Pointers guide](two-pointers-boundaries.md) | [Root](../README.md)

## Central idea and recognition clues

A full sequence must read identically in both directions. Each successful outer comparison removes a pair of symmetric positions. I keep a boundary at each unresolved end and a promise that all retired outer pairs match. This guide is supplemental to the existing Two Pointers mapping, not a replacement for its previous guide or completed rows.

## Preconditions and why it works

Equality must be fixed first: raw units, decoded values or a specified filtered view. Input order must stay meaningful. For exact equality, a mismatching outer pair disproves the whole sequence. Matching endpoints reduce the remaining obligation to the interior. The interval loses at least two values after each comparison, so progress is bounded.

![Diagram: palindrome frontiers](../05-strings/diagrams/palindrome-frontiers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Unresolved interval; all outside pairs equal"] --> B["Compare first and last unresolved values"]
 B --> C["Equal: retire both endpoints"]
 B --> D["Different: exact palindrome is false"]
 C --> E["Fewer than two values remain: true"]
```

</details>

[Editable source](../05-strings/diagrams/palindrome-frontiers.mmd).

## Template implementation

The exact compiled method is reproduced below. Its helper compares the closed range and is shown in the complete [Palindromes class](../05-strings/src/main/java/atlas/strings/Palindromes.java).

```java
    public static boolean exactUnits(String text) {
        Objects.requireNonNull(text, "text");
        return rangeUnits(text, 0, text.length() - 1);
    }

```

## Worked example and dry run

For abba, positions 0 and 3 hold a. Settle both and move to 1 and 2, which hold b. Settle them and the boundaries cross. No character copy or sorting is needed. For abca, the inner b and c differ after the a pair was settled; exact checking fails.

For a filtered view, skip endpoints that do not belong to the logical sequence before comparing. For decoded Java values use valid decoded boundaries, not arbitrary offsets into a surrogate pair. [Boundary traces](../worked-examples/palindrome-boundaries.md) show both and the one-deletion fork.

## Complexity and common failure modes

The exact scan is linear in the number of consumed units and constant in extra storage. Early mismatch can stop immediately. Full alphabet validation makes the checked filtered wrapper linear even before its comparison. A reverse copy has the same linear time but allocates linear storage. Frequency counts discard order. Sorting changes the question. Repeatedly granting one deletion at each mismatch silently changes the permitted edit count.

## When another pattern is needed

A full-input palindrome check does not locate a longest palindromic substring. It does not decide whether a multiset can be permuted into a palindrome. It does not implement normalization or grapheme segmentation. Those tasks need their own contracts and later source-row teaching.
