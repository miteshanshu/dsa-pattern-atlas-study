# String Rotation Practice

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

## Keep the two contracts distinct

Both official tasks below were checked against full current statements, examples, constraints and Java signatures. Both are currently Easy and free. A Medium or Hard problem is not invented to fill a heading. The solutions and reasoning are original, and local checks are not online acceptance or a claim that I personally solved the tasks on the platform.

![Diagram: string rotation practice](../05-strings/diagrams/string-rotation-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["What is the question?"] --> B{"Two strings with cyclic order?"}
 B -->|Yes| C["Rotate String 796, Easy"]
 C --> D["Equal lengths then search rotation windows"]
 B -->|No| E["Repeated Substring Pattern 459, Easy"]
 E --> F["One string, nontrivial self-rotation only"]
 D --> G["Exact search and explicit endpoint proof"]
 F --> G
```

</details>

## Easy 796, Rotate String

[Official problem](https://leetcode.com/problems/rotate-string/)

Given source s and goal, decide whether repeatedly moving the first character of s to the end can produce goal. Both strings contain only lowercase English letters, and each length is from one through 100. The lengths need not already agree. The Java entry point is `boolean rotateString(String s, String goal)`.

The [standalone judge](../05-strings/judge/rotate-string/Solution.java) carries its own prefix function and virtual matcher, so it compiles without the teaching package. The [checked adapter](../05-strings/src/main/java/atlas/strings/StringRotationJudge.java) validates both official alphabets and length ranges. Unequal nonempty lengths are valid inputs that return false. Empty library equality is explicitly outside the official task.

<details><summary>Hint 1, identify what cannot change</summary>

A rotation preserves length and cyclic order. Reject unequal lengths before looking for an ordered match. Equal character counts alone are not enough.

</details>

<details><summary>Hint 2, expose every split</summary>

Split s into A B. Moving A to the end gives B A. Find B A as a length-n window in A B A B. Which starting offsets are distinct?

</details>

<details><summary>Hint 3, separate text from the matcher</summary>

Read virtual doubled units at position modulo n and use an exact prefix matcher. Scan [0,2n-1), including zero shifts but excluding the duplicate complete window beginning at n. Keep the doubled arithmetic in long.

</details>

The original solution first checks equal lengths. For each potential shift, the goal is exactly one full window of the doubled source. Conversely, each such window is a suffix followed by a prefix, so it is a valid left rotation. KMP detects an exact window using border fallback. The [main note](../05-strings/notes/19-string-rotation.md) gives the method excerpts and proof of linear work.

For abcde and cdeab, start two succeeds. For abcde and abced, no start succeeds, despite equal frequencies. Both official examples pass locally in the ordinary judge. Extra judge checks include unequal lengths and repeated units. Tests also compare every pair of binary strings through seven units against a separate physical-shift oracle.

Work is O(n) with the chosen prefix matcher and auxiliary space is O(n) for its table. The virtual text avoids concatenating two copies. An offset-by-offset baseline needs O(n squared) work and O(1) auxiliary space. These are different implementations of the same reduction, not different definitions of rotation.

## Easy 459, Repeated Substring Pattern

[Official problem](https://leetcode.com/problems/repeated-substring-pattern/)

Decide whether one nonempty string can be constructed from multiple copies of a nonempty substring. The official length is one through 10000 and all units are lowercase English letters. The Java signature is `boolean repeatedSubstringPattern(String s)`. A single copy of the entire string does not satisfy the task.

The [standalone judge](../05-strings/judge/repeated-substring-pattern/Solution.java) assumes valid official inputs. The checked adapter enforces the exact alphabet and length. The wider library returns false for empty input and singleton input; its general UTF-16 behavior is not an extra official constraint.

<details><summary>Hint 1, test the tempting shortcut</summary>

Every nonempty s occurs at both zero and n in s+s. Searching without restricting those starts would accept even a and aba. Which complete windows are nontrivial?

</details>

<details><summary>Hint 2, remove both trivial starts</summary>

Allow only starts one through n-1. That can be done by scanning conceptual doubled positions from one up to, but not including, 2n-1. Do not confuse a text endpoint with a permitted match start.

</details>

<details><summary>Hint 3, justify periodicity</summary>

If shifting by k leaves the string unchanged, positions connected by repeated k-steps modulo n carry equal units. Their residue classes are controlled by gcd(n,k). This yields a shorter repeating block. Conversely, shifting by a repeated block length preserves the string.

</details>

```java
    public static boolean repeatedBlock(String source) {
        Objects.requireNonNull(source, "source");
        if (source.length() < 2) return false;
        return virtualMatch(source, source, 1, 2L * source.length() - 1);
    }
```

This excerpt uses the same virtualMatch helper as the main note. It returns false before scanning inputs shorter than two. A full match inside the restricted range is a nontrivial self-rotation. Let d=gcd(n,k). Equality under the shift implies that the string consists of copies of its first d units. Because 0<k<n, d<n, so at least two copies exist. Conversely, a repeated block yields a self-match at its length. The [pattern guide](../patterns/rotation-concatenation-search.md) explains the residue classes in more detail.

All three official examples pass locally. abab is two copies of ab, aba is not repeated, and abcabcabcabc can use block abc or abcabc. The ordinary judge also checks singleton and long-prefix failure boundaries. The teaching tests compare against a divisor-and-String.repeat oracle, not the same doubled-window algorithm. Periodic and near-periodic length-10000 inputs exercise the long scan and fallback path.

Prefix preprocessing and virtual scanning cost O(n) work and O(n) auxiliary space. The method needs no guessed delimiter and no doubled String allocation. It still needs a prefix array. Unicode normalization, grapheme segmentation and orientation reversal are outside this exact code-unit task.

## Running the local work

Run `mvn -pl 05-strings -am clean verify` from the repository root. Run the demo with `java -cp 05-strings/target/classes atlas.strings.StringRotationDemo`. It prints true, false, true and false on separate lines. The two ordinary judge files are both named Solution, so compile each in its own output directory.

The new tests cover 65025 binary string pairs, 1500 seeded full UTF-16 cases with a chosen rotation for each, repeated-prefix counterexamples, surrogate code units, length mismatches, empty and null library contracts, exact official adapters and long periodic inputs. Both clean full-project builds passed before teaching registration. Current results are recorded separately from any eventual online judge submission.

Before leaving this row, explain why length equality comes before search, why anagrams can fail, why virtual text still has linear prefix-table space, and why repeated blocks exclude two trivial copies. The [trace](../worked-examples/string-rotation-windows.md) and [comparison](../comparisons/string-rotation-search-choices.md) answer those questions without treating a memorized contains expression as the whole proof.
