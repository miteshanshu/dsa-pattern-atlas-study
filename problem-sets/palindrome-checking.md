# Palindrome checking practice

[Palindrome Checking](../05-strings/notes/03-palindrome-checking.md) | [Root](../README.md)

Current official statements and metadata were checked on 24 November 2026. These explanations and implementations are original. Local examples pass; no online acceptance or personal solved claim is made.

## Easy 125 Valid Palindrome

[Official problem](https://leetcode.com/problems/valid-palindrome/description/). Current metadata says Easy and not paid-only. Input length is 1 through 200000, with printable ASCII only. Retain letters and digits, ignore other values, and compare without ASCII case differences. The ordinary Java signature is boolean isPalindrome(String s).

### Why the pattern fits

The filtered logical sequence must equal its reverse. Ignored endpoints can be retired without changing that sequence. Matching retained endpoints leave only the interior obligation. There is no deletion budget because ignored characters are excluded by definition, not counted as edits.

### Increasing hints

1. Build the filtered lowercase sequence as a correctness baseline.
2. Instead of storing it, can the first and last retained values be found in the original String?
3. Protect each skip with left < right, compare folded ASCII values, and keep validation separate.

### Original solution and checks

The [adapter](../05-strings/src/main/java/atlas/strings/PalindromeJudges.java) uses the [compiled method](../05-strings/src/main/java/atlas/strings/Palindromes.java). The [ordinary assembly](../05-strings/judge/valid-palindrome-125/Solution.java) compiles on its own. All three official examples pass: Panama phrase true, race a car false, and a single space true. The checked method runs in linear time and constant auxiliary storage. A filtered-copy baseline uses linear storage. Unicode-wide letter tests would change this explicit ASCII contract.

## Easy 680 Valid Palindrome II

[Official problem](https://leetcode.com/problems/valid-palindrome-ii/description/). Current metadata says Easy and not paid-only. Input length is 1 through 100000 with lowercase English letters only. Delete at most one character to make a palindrome. The ordinary signature is boolean validPalindrome(String s).

### Why the pattern fits

Keep matching outer pairs. At the first mismatch, one successful deletion must remove the left or right endpoint of the unresolved range. Each residual exact check consumes the remaining budget completely. No copy is required and no recursive second deletion is allowed.

### Increasing hints

1. Try deleting each position and checking the result to get a correct baseline.
2. Matched outer pairs do not need a deletion. Where is the first actual decision?
3. At that mismatch, check the two residual closed ranges. Do not pick only one without checking it.

### Original solution and checks

The [ordinary assembly](../05-strings/judge/valid-palindrome-ii-680/Solution.java) compiles independently. The [repository adapter](../05-strings/src/main/java/atlas/strings/PalindromeJudges.java) validates the lowercase promise and delegates to the same compiled one-deletion method. Official examples aba true, abca true and abc false all pass. Worst-case time is linear and storage constant. The brute-force deletion baseline is quadratic time with linear temporary storage.

## Complete compiled adapters

```java
package atlas.strings;

import java.util.Objects;

/** Ordinary signatures for the two official input promises. */
public final class PalindromeJudges {
    public boolean isPalindrome(String s) {
        return Palindromes.filteredAscii(s);
    }

    public boolean validPalindrome(String s) {
        Objects.requireNonNull(s, "s");
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) < 'a' || s.charAt(i) > 'z') {
                throw new IllegalArgumentException("expected lowercase English letters");
            }
        }
        return Palindromes.atMostOneUnitDeletion(s);
    }
}
```

## Contract visual

![Diagram: palindrome practice](../05-strings/diagrams/palindrome-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read exact problem promise"] --> B["125: printable ASCII, ignore punctuation and case"]
 B --> C["Validate, skip ignored endpoints, compare folded values"]
 C --> D["680: lowercase English, at most one deletion"]
 D --> E["At first mismatch test left skip or right skip once"]
 E --> F["Both are Easy; later longest-substring work stays separate"]
```

</details>

[Editable source](../05-strings/diagrams/palindrome-practice.mmd).

## Medium and Hard follow-up

Neither verified problem is Medium or Hard. No unrelated problem is added to fill those labels. Longest Palindromic Substring is the next source row and requires its own search patterns, implementations and checks. The two checks here do not complete it.

Use the [whole-sequence proofs](../05-strings/notes/03-palindrome-checking.md), [contract comparison](../comparisons/palindrome-contracts.md) and [branch traces](../worked-examples/palindrome-boundaries.md) before treating similar pointer shapes as interchangeable.
