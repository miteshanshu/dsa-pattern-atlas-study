# Minimum Window Practice

[Minimum Window Substring](../05-strings/notes/20-minimum-window-substring.md) | [Deficit pattern](../patterns/minimum-cover-deficit-window.md) | [Repository root](../README.md)

## Separate the counter from the range search

Official statements and primary question metadata were checked on 24 November 2026. Both tasks are free to read. Names, difficulty, examples, constraints and Java signatures come from those primary records. Explanations and Java solutions here are original; no online submission or acceptance is claimed.

![Diagram: Two exercises with different requirements](../05-strings/diagrams/minimum-window-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Do copies suffice
or must the range be minimal?"] --> B["383 Ransom Note
Easy: whole-source copies"]
 A --> C["76 Minimum Window Substring
Hard: shortest contiguous cover"]
 B --> D["Consume available counts
No pointer shrinking needed"]
 C --> E["Signed deficits
Expand and shrink valid covers"]
```

</details>

## Easy, Ransom Note 383

[Official problem](https://leetcode.com/problems/ransom-note/). Decide whether ransomNote can be constructed using magazine letters, each magazine occurrence at most once. Both lengths are 1 through 100000, with lowercase English letters only. Official examples are a from b giving false, aa from ab giving false, and aa from aab giving true.

This isolates multiplicity. Count magazine letters, consume one for each required note letter, and fail if that count is zero before consumption. Induction says the remaining counts describe exactly the unused magazine supply. If every note occurrence consumes available supply, construction is possible; a failed occurrence has no remaining copy to use.

First hint: a set cannot distinguish a from aa. Second hint: the arguments play different supply/demand roles. Third hint: decrement a frequency only after verifying positive supply. There is no shortest-range condition, so a sliding window would add work without answering a new requirement.

The separate [judge class](../05-strings/judge/minimum-window-ransom-note/Solution.java) uses a frequency map. Its expected work is O(m+n), and its state is O(k) distinct magazine units, at most 26 under the official alphabet. The wider library's covers(source,target) deliberately names supply first; the [checked adapter](../05-strings/src/main/java/atlas/strings/MinimumWindowJudge.java) reverses the official note/magazine arguments correctly.

## Hard, Minimum Window Substring 76

[Official problem](https://leetcode.com/problems/minimum-window-substring/). Return the shortest substring of s covering all t copies. Both lengths are 1 through 100000; letters are uppercase and lowercase English, with case significant. A missing answer is the empty string. Test cases guarantee a unique minimum. Official examples are ADOBECODEBANC/ABC giving BANC, a/a giving a, and a/aa giving the empty string.

First hint: decide what one missing copy means. Second hint: keep signed deficits so surplus does not need a second data structure. Third hint: when missing reaches zero, save the current range before repeatedly removing left. The [BANC trace](../worked-examples/minimum-window-banc.md) and [invariant proof](../patterns/minimum-cover-deficit-window.md) are the separate explanation.

The independent [judge class](../05-strings/judge/minimum-window-substring/Solution.java) follows the official valid-input contract. It assumes a nonempty target, as the official task does. The wider [library](../05-strings/src/main/java/atlas/strings/MinimumWindows.java) handles empty targets before entering the loop and offers Optional range results. Do not transplant the judge body into a wider empty-target API without that guard.

The optimized method uses expected O(m+n) map work and O(k) state for k distinct target units. The output string adds O(answer length) storage. The starting-point baseline restarts counts for every left boundary and has expected O(m squared+n) work after the longer-target guard. The proof needs covering monotonicity, not sorted input or target order.

## Exact implementation excerpt

This tested library method answers the prerequisite coverage question, not minimum length. It is an exact excerpt, with its requirements helper and imports in the linked file.

```java
    public static boolean covers(String source, String target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        Map<Character, Integer> available = requirements(source);
        for (int i = 0; i < target.length(); i++) {
            char unit = target.charAt(i);
            int count = available.getOrDefault(unit, 0);
            if (count == 0) return false;
            available.put(unit, count - 1);
        }
        return true;
    }
```

## Boundaries and evidence

Nine new JUnit methods compare both window methods with a structurally independent candidate-length-first oracle for every source over abc through length four and every target through length three. Another 800 seeded inputs include case differences, NUL, Greek units, surrogate halves and supplementary-pair components. Explicit checks cover repeated targets, surplus, earliest ties, empty inputs, missing characters, null rejection and invalid Range offsets.

Large checks use 100000-unit strings, including a late necessary b, all-equal full-length answers and an absent required character. Official adapters test both maximum lengths and reject wrong alphabets, empty inputs and lengths above the stated limit. Two isolated standard-library judges pass all six official examples and six additional boundaries. These are local execution checks, not platform acceptance claims.

No Medium exercise is invented to fill a difficulty slot. Before moving on, explain why one surplus B cannot replace a missing A, why the saved range differs from the final live range and why the same code-unit contract is unsuitable for normalized grapheme matching.
