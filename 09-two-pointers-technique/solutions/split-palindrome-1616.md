# 1616: one boundary joins two sources

[Practice](../problem-sets/filtered-mirrors-practice.md) | [Lesson](../notes/09-valid-palindrome.md) | [Root](../../README.md)

## Verified contract

[Split Two Strings to Make Palindrome](https://leetcode.com/problems/split-two-strings-to-make-palindrome/) is Medium 1616. The current official full statement and Java starter were read. a and b have equal length 1..100000 and lowercase English letters. Choose the same cut index in both. Either a prefix+b suffix or b prefix+a suffix must be a palindrome. An empty prefix or suffix is allowed, so cuts range from 0 through n inclusive. Characters cannot be arbitrarily interleaved.

## Brute force makes the decision visible

Try every cut for both orientations. Compare the resulting join with its reverse. This is O(n squared) worst-case time. Building each candidate costs O(n) temporary storage, whereas the library's virtual-join baseline compares each index from the appropriate source and keeps O(1) extra state. The baseline remains quadratic even without allocations. It is useful as an independent existence check on small inputs, not for the upper judge bound.

![Diagram: 1616: one boundary joins two sources](../diagrams/split-palindrome-1616.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Match cross-source outer shell"] --> B{"Next cross pair differs?"}
 B -->|no unresolved pair| C["A center cut works"]
 B -->|yes| D["Cut cannot lie inside that pair"]
 D --> E["Try whole prefix-source middle"]
 E --> F["Or whole suffix-source middle"]
 F --> G["Repeat with source roles exchanged"]
```

</details>

[Editable source](../diagrams/split-palindrome-1616.mmd).

## Why the first cross mismatch is enough

Fix prefix-source x and suffix-source y. Match x[left] with y[right] while equal. Every retired cross pair is now a valid outer shell. Suppose the next cross pair differs. A cut in (left, right] would keep those two unequal cross-source values as required partners, so that region cannot contain a valid cut. A cut at or before left puts the whole remaining middle in y. A cut after right puts the whole middle in x. Thus y[left..right] or x[left..right] must be an exact palindrome.

That condition also suffices. A palindromic y middle works with cut left. A palindromic x middle works with cut right+1. Both choices keep the already matched outer shell. If the boundaries already meet or cross, a center cut works directly. Then repeat the argument after exchanging a and b, since the other orientation is also allowed.

## Original complete Java

```java
class Solution {
    public boolean checkPalindromeFormation(String a, String b) {
        return canJoin(a, b) || canJoin(b, a);
    }

    private boolean canJoin(String prefix, String suffix) {
        int left = 0;
        int right = prefix.length() - 1;
        while (left < right && prefix.charAt(left) == suffix.charAt(right)) {
            left++;
            right--;
        }
        return middleMatches(prefix, left, right) || middleMatches(suffix, left, right);
    }

    private boolean middleMatches(String text, int left, int right) {
        while (left < right) {
            if (text.charAt(left++) != text.charAt(right--)) return false;
        }
        return true;
    }
}
```

[Native source](../judge/splice-1616/Solution.java) and [exact adapter](../src/main/java/atlas/twopointers/adapters/mirrors/SplicePalindrome1616.java) return the official boolean. [PalindromeSplice](../src/main/java/atlas/twopointers/PalindromeSplice.java) additionally returns any valid orientation/cut under its documented raw-unit library contract. Its witnesses are verified by constructing the actual joined String in independent tests, not by trusting the same shell algorithm.

## Official examples and boundaries

x/y returns true because either one-character string is palindromic and an empty prefix is allowed. xbdef/xecab returns false after both orientations and both possible middles fail. ulacfd/jizalu returns true: a prefix ula plus b suffix alu gives ulaalu at cut 3. The exchanged orientation must also be tested rather than assuming the original orientation always suffices.

Do not skip the mismatching letter as though this were 680. Do not compare only a's outer endpoints before trying the b suffix. Do not choose different cut indices in the two strings. Check the entire remaining middle, not only its next pair. Requiring a nonempty prefix would wrongly remove official solutions.

## Costs and revision

There are at most two cross-shell scans and at most four exact-middle scans, each bounded by n. A constant number of scans is O(n), not O(n squared). The native class uses only scalar indices and references, with O(1) auxiliary state and no substrings or copies. The input Strings are unchanged. The library validates null and equal lengths and permits empty/raw-unit inputs; that extension is separate from the judge lowercase promise.

Why does a cut inside the mismatching interval fail immediately? Which exact cut follows from a successful suffix middle? Why can all-cuts and matched-shell methods return different valid witnesses? Why does a one-character input succeed? Why are both orientations required? Local tests and independent oracles do not establish online acceptance.
