# Practice exact witnesses, reporting and coverage

[Chapter](../README.md) | [Repository](../../README.md)

## Keep the output change visible

These are verified current problem contracts, not claims of online acceptance or personal solve history. All solutions here are original. The first problem is the direct existence decision. The second changes output to all starts. The third changes equality to containment and optimizes the width. That last distinction is why it is a Hard contrast rather than another name for this fixed window.

### Medium

Problem: [567. Permutation in String](https://leetcode.com/problems/permutation-in-string/).

Required concepts: Exact counts, fixed width, early witness.

Why it fits: Direct mapped problem.

### Medium

Problem: [438. Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/).

Required concepts: Exact-width quota proof, overlapping starts.

Why it fits: Same candidates, output every start.

### Hard

Problem: [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/).

Required concepts: Duplicate quotas, variable coverage, shrinking.

Why it fits: Shows why width cannot always be fixed.


No Easy item is inserted only to fill a difficulty label. These contracts form a focused progression. Each official statement and Java starter was checked on 28 November 2026. Native source files compile separately as Solution; packaged test adapters change only the class declaration and package context.

## Medium 567, existence

The native method is `boolean checkInclusion(String s1, String s2)`. Pattern comes first. Both strings are nonempty, lowercase English, with lengths up to 10,000. An earlier match is sufficient; all starts are not requested.

<details><summary>Hint 1, candidate shape</summary>

A permutation preserves length. Which widths can be discarded without even checking their letters?

</details>
<details><summary>Hint 2, preserve repeated copies</summary>

A set is insufficient for `aab` versus `abb`. Count occurrences in a width-m range instead.

</details>
<details><summary>Hint 3, reuse the overlap</summary>

After inserting the new right letter, expire the letter m positions behind. Compare all 26 bins only after both changes and once the range is full. Return at the first equality.

</details>

Read the [separate solution](../solutions/permutation-existence-567.md). Test the initial candidate, final candidate, longer pattern, equal entering/leaving letters and a duplicate mismatch.

## Medium 438, all starts

The native method is `List<Integer> findAnagrams(String s, String p)`, text first. Both lengths are 1 through 30,000 and both strings are lowercase. Any output order is allowed. The implementation returns increasing starts naturally. Overlaps are valid and duplicate substring values at different starts remain different answers.

<details><summary>Hint 1, separate predicate from output</summary>

The same width and frequency equality work. What must change when one matching range is no longer enough?

</details>
<details><summary>Hint 2, missing copies</summary>

Let balance be required minus live frequency. Only positive entries represent missing copies. Maintain the total number of missing copies, not merely the number of missing letter types.

</details>
<details><summary>Hint 3, why surplus need not be compared</summary>

At full width m, satisfying all m required copies leaves no spare position. Record the start when missing is zero, then keep moving by one.

</details>

Read the [separate solution](../solutions/permutation-reporting-438.md). Include `abab` and pattern `ab`, whose three starts expose overlap bugs. Output storage is O(z), not constant.

## Hard 76, smallest cover

The native method is `String minWindow(String s, String t)`. Text comes first. Both strings contain uppercase and lowercase English letters, have lengths up to 100,000, and the judge guarantees a unique answer. A cover includes every required copy but may include extras. Return an empty string when no cover exists.

<details><summary>Hint 1, reject the tempting fixed width</summary>

For `aXb` and target `ab`, the only cover has width three. What part of the direct permutation argument no longer holds?

</details>
<details><summary>Hint 2, keep a deficit</summary>

Positive deficit means missing copies. Adding a character decreases missing only when it fills a still-positive deficit. Negative entries represent surplus.

</details>
<details><summary>Hint 3, shrink while valid</summary>

When missing reaches zero, record the current range before removing its left letter. Keep shrinking until a required copy is lost. Each boundary moves only forward.

</details>

Read the [separate solution](../solutions/permutation-cover-76.md). Distinguish `a` from `A`, require two copies for target `aa`, and test no cover. This practice does not complete the later Minimum Window Substring source occurrence.

## Visual explanation

![Diagram: Practice exact witnesses, reporting and coverage](../diagrams/permutation-in-string-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["567: one exact-width witness"] --> B["438: continue and report overlaps"]
 B --> C["76: allow wider covers"]
 C --> D["Extras allowed changes validity"]
 D --> E["Shrink to optimize width"]
```

</details>

[Editable source](../diagrams/permutation-in-string-practice.mmd) | [SVG](../diagrams/permutation-in-string-practice.svg)
