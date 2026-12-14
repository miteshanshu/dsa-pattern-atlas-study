# Minimum Cover or Longest Valid Window?

[Minimum Window Substring](../05-strings/notes/20-minimum-window-substring.md) | [Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

## The objective changes the direction of shrinking

Two-pointer code can look similar while the validity rule points in the opposite direction. For minimum multiset cover, expanding a valid range keeps it valid. Shrink while valid to remove waste, recording before each removal. For longest distinct substring, expanding can introduce a duplicate. Shrink while invalid to repair the range, then record after repair.

![Diagram: Choose shrink direction from the validity rule](../05-strings/diagrams/minimum-cover-vs-distinct-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["What makes a range valid?"] --> B["Contains all required copies
Expansion preserves validity"]
 A --> C["Contains no duplicates
Expansion may break validity"]
 B --> D["Minimum cover
Record, then shrink while valid"]
 C --> E["Longest distinct
Shrink while invalid, then record"]
```

</details>

## A coverage map is not a set

Target AAB requires two A copies. Window AB has both distinct letters but is not a cover. The deficit map detects the missing copy. A set cannot. Conversely, a longest-distinct window AB is valid and AAB is not; extra A has the opposite effect under that constraint.

For the coverage rule, once shrinking has made a range invalid at a fixed right endpoint, further shrinking cannot help. For the distinct rule, shrinking is exactly how duplicates disappear. Copying the while condition from one problem into the other can give a terminating program with the wrong answer.

## Fixed windows answer a different question

An anagram test compares equal-length frequency vectors. If target length is three, every candidate has length three and expansion/removal happen together. A minimum cover may need extra irrelevant characters, such as AXBXC covering ABC in length five. Fixing its width at the target length would miss the only cover.

Exact-count predicates are not expansion-monotone: AB exactly matches target AB, but ABA does not. That does not make them unsolvable with windows; it means the covering invariant and proof cannot simply be reused unchanged.

## Frequency and order are independent

Source CBA covers target ABC as a multiset, but ABC is not a subsequence of CBA. A frequency map has deliberately forgotten position order. If the request says the target must appear in order, use an ordered-matching state and prove its transitions separately.

This lesson minimizes a contiguous source range, not a chosen set of source positions. Ransom Note only asks whole-source availability and has no contiguity objective. Its counting logic is a useful prerequisite, not a reason to run a shrinking window unnecessarily.

## Cost is about movements and state

Both minimum cover and longest distinct can use expected O(m+n) map work under their respective contracts. The minimum cover map needs target keys only. A distinct-window map or set tracks source-window information. Similar big-O labels do not make their invariants interchangeable.

A restarting minimum-cover search has expected quadratic source work but a simpler independent start-by-start argument. Sorting the source is not an optimization: it destroys the contiguous ranges and original offsets. Prefix frequency arrays can answer individual coverage queries but do not remove the need to select a minimum range, and their storage scales with the chosen alphabet.

Before choosing a template, state the validity predicate, what expansion can do to it, the direction in which shrinking helps and when a real candidate should be saved. [The pattern guide](../patterns/minimum-cover-deficit-window.md) gives the exact signed-deficit updates; [practice](../problem-sets/minimum-window-practice.md) keeps official contracts separate.
