# Choose minimum cover, valid counts or a replacement quota

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Same boundaries do not imply the same answer

The [source lesson](../notes/11-minimum-window-substring.md) asks for one shortest contiguous multiset cover. [At-most distinct](../notes/09-longest-substring-with-at-most-k-distinct.md) asks for a longest range under an upper budget. [Exactly distinct counting](../notes/10-exactly-k-distinct-elements.md) asks for the number of ranges in a band of starts. Those are different objectives even when each uses a frequency map.

For target AB and source AAB, shrinking while invalid at the initial A would throw away a future necessary copy before B appears. Minimum cover must wait until valid, record and remove only then. Conversely, keeping every valid at-most range only until it becomes invalid is suited to a longest-valid objective, not to finding a minimum covering range.

## Choose the statistic and the recorded quantity

For Hard 76, formed==required means a cover exists and each valid candidate may improve the best length. For Medium 1358, the final left boundary after shrinking until invalid equals the number of valid starts for this right endpoint. For Medium 1234, the target is not the original string's full multiset. It is only the global excess over each quota. Covering those copies is exactly what makes the untouched outside replaceable.

The [practice route](../problem-sets/cover-counter-practice.md) derives each separately. A result from one is not a drop-in answer to another. The same minimum window may contain several valid substrings ending at the same index. Counting only each best update would lose most of them.

## Formed types versus missing copies

formed increments when a required type reaches its needed frequency. missing decrements for each still-needed copy. For target AABC, formed targets three and missing begins at four. Either can test the same cover predicate in O(1), but their initialization and crossing rules differ. The [counter guide](../patterns/cover-validity-counter.md) and [deficit guide](../patterns/cover-copy-deficits.md) trace that difference.

A set of seen types is enough only when every required type has multiplicity one. It is not enough merely because target length happens to be small. Do not make a generic helper claim to support duplicates after replacing its frequency map with a set.

## Filtered positions and character units

A filtered variant stores only source positions whose tokens occur in the target. It still scans the entire source to build that list. It may reduce later window work when irrelevant tokens dominate, but its worst time remains expected O(m+n) and its position storage can be O(m). Window lengths must use original positions, not filtered-list width. Our primary implementation does not need that extra list.

The reusable core minimizes code-point length and returns matching UTF-16 offsets. The official 76 native solution can minimize char length because English letters occupy one UTF-16 unit each. The earlier Strings occurrence uses a wider arbitrary-UTF 16-unit contract. Neither contract is silently substituted for the other.

## When frequency coverage does not answer the request

A subsequence must retain target order. Source CBA covers multiset ABC but does not contain ABC as a subsequence. A frequency map cannot distinguish those orders. A shortest subsequence window needs order-aware state even though containment under extension still has a useful monotonic property. Do not claim that every related monotone predicate automatically has this exact O(1) update.

An exact frequency condition is also different from at-least coverage. Extra copies can break exactness, so extension need not preserve validity. Signed sums can fall after extension, invalidating the usual nonnegative-sum discard proof. A palindrome needs its own state and proof.

For revision, identify the required predicate, unit of length, valid-start geometry and output before choosing the loop. Explain why a filtered list does not permit measuring the answer in filtered positions.

## Visual explanation

![Diagram: Choose minimum cover, valid counts or a replacement quota](../diagrams/minimum-cover-objectives.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[State the requested output] --> B[One shortest cover needs best indices]
 B --> C[Counting needs number of valid starts]
 C --> D[Replacement needs excess copy targets]
 D --> E[Each objective has its own recording rule]
 E --> F[State length unit and tie rule]
```

</details>

[Diagram source](../diagrams/minimum-cover-objectives.mmd) | [Sliding Window](../README.md) | [Repository root](../../README.md)
