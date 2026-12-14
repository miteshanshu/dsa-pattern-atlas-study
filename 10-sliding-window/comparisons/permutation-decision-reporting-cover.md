# Existence, all starts, or the smallest cover

[Chapter](../README.md) | [Repository](../../README.md)

## Read the requested output first

The same pattern stock can support several questions, but they do not have one interchangeable stopping rule or validity condition. Pattern `ab` in text `aXb` is covered by the whole text. It is not a permutation of any width-two substring. The gap X cannot be ignored in a substring search, even though the letters a and b appear in order as a subsequence.

### Permutation exists

Candidate rule: Exactly pattern width.

Success condition: All frequencies equal.

What happens after success: Return true.

### Earliest permutation start

Candidate rule: Exactly pattern width.

Success condition: All frequencies equal.

What happens after success: Return current start in ascending scan.

### All permutation starts

Candidate rule: Exactly pattern width.

Success condition: All frequencies equal.

What happens after success: Append start and continue.

### Minimum cover

Candidate rule: Variable width.

Success condition: Every quota met, extras allowed.

What happens after success: Record candidate, then shrink.


## Equality and containment need different proofs

For exact-width equality, a surplus letter is a failure even if every target type appears. For a cover, surplus occurrences and unrelated letters are allowed. The cover condition becomes monotone when extending the range: once all required copies are present, adding letters cannot remove them. That lets a variable-window method shrink while valid. Exact equality is not monotone under extension, so blindly applying that rule to permutation matching changes the problem.

A fixed-width quota method can still work without explicitly comparing surplus bins. If all required copies are present in exactly m positions, and the total required copies is m, there is no space for an extra. That total-mass argument turns containment into equality. Without exact width, the implication fails. The [438 solution](../solutions/permutation-reporting-438.md) explains this narrower argument; the [76 solution](../solutions/permutation-cover-76.md) uses actual variable coverage.

## Cost and early exit

All fixed-alphabet optimized scans use O(n+m) worst-case time. A boolean decision uses O(1) output. A first start also uses O(1) output. Reporting z starts needs O(z) output in addition to working state. A minimum-cover solution can keep only the best start and length, then create one final substring. Its working counters remain constant for the verified English-letter domain, while its returned substring needs O(best length) storage.

The public validated decision cannot claim constant whole-call best-case time just because its first search candidate matches. It validates the entire input first. Native judge code can rely on the promised domain and stop earlier without violating that judge contract. These are different interfaces, not contradictory complexity claims.

## Nearby approaches that do not replace this one

Literal substring search preserves order, so searching only for `aab` misses `aba`. A subsequence matcher permits gaps. Sorting the entire text destroys contiguous position information. Hashing can be a useful filter, but hash equality alone needs a collision policy or exact verification. Prefix-frequency tables can answer many arbitrary range queries, but store O(n sigma) counts instead of the O(sigma) state needed for one forward scan.

Choose rolling histograms when candidates are fixed-length contiguous windows and only one pass is needed. Choose a variable cover when width is the objective and extras are allowed. Choose reporting only when every witness is requested. The [practice route](../problem-sets/permutation-in-string-practice.md) makes each output change explicit. This comparison does not complete any later source row merely because its technique appears as contrast practice.

## Visual explanation

![Diagram: Existence, all starts, or the smallest cover](../diagrams/permutation-decision-reporting-cover.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Exact permutation requires exact width"] --> N1
 N1["Existence stops at the first equality"] --> N2
 N2["Reporting records every equal window"] --> N3
 N3["Coverage is a different predicate"] --> N4
 N4["A cover may contain extras and be wider"] --> N5
 N5["For minimum cover, shrink while valid"]
```

</details>

[Editable source](../diagrams/permutation-decision-reporting-cover.mmd) | [SVG](../diagrams/permutation-decision-reporting-cover.svg)
