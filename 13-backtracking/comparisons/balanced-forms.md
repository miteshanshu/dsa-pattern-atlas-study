[Backtracking](../README.md) | [Repository root](../../README.md)

# Four uses of the same two numbers

## The forms

The row is one pair of counters read four ways.

- The walk builds only legal prefixes, so every string it holds could still be finished.
- The mask filter writes every string of two n brackets and keeps the ones whose running count never goes below zero and ends at zero.
- The depth scan keeps one counter and remembers its largest value, which is the deepest nesting.
- The repair scan keeps one counter and counts the closings that had nothing to close plus the openings left at the end.

![Diagram: Four uses of one pair](../diagrams/balanced-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One pair of counters"] --> B["Build only legal prefixes"]
 B --> C["Or filter every string"]
 C --> D["Or read the deepest value"]
 D --> E["Or read the repair cost"]
 E --> F["Four questions, two numbers"]
```

</details>

## Where they differ

The walk never holds an illegal prefix, so its work follows the legal prefixes. The mask filter holds every prefix there is, legal or not, so its work follows two to the power of two n: four thousand and ninety six strings at six pairs and sixty five thousand five hundred and thirty six at eight. That waste is the point of it. It shares no state with the walk, which is why the tests can use it as a reference.

The depth scan reads the same counter and keeps a maximum instead of a limit. It answers one number for a text that is already given, so it never builds anything. The repair scan reads the same counter and never decrements it past zero: a closing bracket with nothing open is added to the count instead of closing something, and whatever is left open at the end is added too.

## What each one costs

The walk costs one call per legal prefix, and the number of legal prefixes is bounded by the number of strings times two n. The mask filter costs two to the power of two n tests, which is fine for the sizes the tests use and hopeless for anything larger. The depth scan and the repair scan cost one pass over the text, so they are linear in its length and constant in memory.

## Which one to reach for

Reach for the walk when the answer is the set of strings. Reach for the mask filter when the answer has to be checked without trusting the walk. Reach for the depth scan when the question is how deep the brackets go, and for the repair scan when the question is what the text is missing. The three practice problems ask the last three questions, which is why they are the practice set for this row.

## What is not compared here

This page does not compare the walk with a table over the two counters, which can count the strings without listing any. That form belongs to the counting chapters, and the Catalan number is enough for this row.
