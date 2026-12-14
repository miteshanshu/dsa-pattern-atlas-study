# 28. Find the Index of the First Occurrence in a String

[Hashing](../README.md) | [Repository](../../README.md)

[Official problem](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/), Easy. Given haystack and needle, return the first matching start or-1. Official inputs are nonempty lowercase strings, each at most 10000 units. The Java entry point is strStr(String haystack,String needle).

## Recognise the pattern

The target width stays fixed. Adjacent text windows overlap in all but one unit, so [remove-shift-add](../patterns/remove-shift-add-hash.md) can maintain their fingerprints. The answer must be exact and earliest. A hash candidate therefore needs actual unit comparison before returning.

A direct baseline compares the pattern at every possible start. It uses O(1) working memory and can cost O(nm), for text length n and pattern length m. KMP is preferable when a deterministic linear worst-case bound is required. The rolling version here teaches filtering and verification, not a claim that KMP is obsolete.

![Diagram: 28. Find the Index of the First Occurrence in a String](../diagrams/rolling-first-28.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["At current start"] --> B{"Window hash equals target?"}
 B -->|No| E["Roll if another window exists"]
 B -->|Yes| C["Compare actual units"]
 C --> D{"All units equal?"}
 D -->|Yes| F["Return earliest start"]
 D -->|No| E
```

</details>

[Editable source](../diagrams/rolling-first-28.mmd).

## State and algorithm

Encode char c as c+1. The fixed base is 65537 and modulus 1000000007. Compute the target polynomial, the first text-window polynomial and B^(m-1). At each start, unequal fingerprints reject the window. Equal fingerprints trigger a left-to-right comparison of every pattern unit. Return only if all m units match.

If another window remains, remove the outgoing highest-power contribution, normalize, shift by B and add the incoming unit. Starts are visited in increasing order. The library extends the official domain by returning 0 for an empty pattern; the native class does the same. Null is rejected.

## Ordinary judge class

This complete [native source](../judge/first-occurrence-28/Solution.java) compiles independently. Its packaged adapter is mechanically identical apart from package and class name. Local checks are not an online verdict.

```java
class Solution {
    public int strStr(String haystack, String needle) {
        java.util.Objects.requireNonNull(haystack, "haystack");
        java.util.Objects.requireNonNull(needle, "needle");
        int n = haystack.length(), m = needle.length();
        if (m == 0) return 0;
        if (m > n) return -1;
        long base = 65_537L, mod = 1_000_000_007L, power = 1;
        for (int i = 1; i < m; i++) power = power * base % mod;
        long target = 0, window = 0;
        for (int i = 0; i < m; i++) {
            target = (target * base + needle.charAt(i) + 1L) % mod;
            window = (window * base + haystack.charAt(i) + 1L) % mod;
        }
        for (int start = 0; start <= n - m; start++) {
            if (window == target) {
                int matched = 0;
                while (matched < m && haystack.charAt(start + matched) == needle.charAt(matched)) matched++;
                if (matched == m) return start;
            }
            if (start < n - m) {
                window = (window - (haystack.charAt(start) + 1L) * power % mod + mod) % mod;
                window = (window * base + haystack.charAt(start + m) + 1L) % mod;
            }
        }
        return -1;
    }
}
```

## Dry run

In haystack `sadbutsad`, needle `sad`, the first window already has equal hash and equal units. It returns 0 and never needs the later match at 6. For `leetcode` and `leeto`, every possible start is rejected, either by hash or exact units, and the result is-1.

The parameterized library additionally forces a collision: base 1/modulus 2 makes `aa` and `cc` hash equally. Searching `aacc` for `cc` rejects starts 0 and 1 by actual comparison and returns 2. Searching `aa` for `cc` returns-1. A fingerprint-only implementation fails this test.

## Correctness

The polynomial invariant holds for the initial window by Horner evaluation and for each next window by outgoing removal, shift and append. A real match always shares the target fingerprint, so filtering cannot skip it. Every returned candidate passes actual unit comparison, so no false match is returned. Since starts are increasing, the first accepted candidate is the earliest actual occurrence. If none is accepted, no occurrence exists.

## Cost, boundaries and mistakes

Initial work is O(m). Rolling arithmetic is O(n). If c candidates have matching fingerprints, verification can add O(c\*m), for O(n+m+c\*m) total and O(nm) worst case. Working storage is O(1), with no prefix array or substring allocation. Early matches terminate sooner. The arithmetic uses long intermediates within the [main note's bounds](../notes/17-rolling-hash.md).

Do not return on hash equality alone, remove power m instead of m-1, scan starts in a non-earliest order or access the incoming unit after the final window. A longer pattern returns-1 before hashing. Width 1 works with power 1. The official lowercase domain is narrower than the UTF-16 library contract.

For revision, explain why verified rolling search can still have quadratic work and why a fixed modulus supplies no adversarial probability bound. Compare the [prefix template](../patterns/polynomial-prefix-fingerprints.md), [exactness choices](../comparisons/fingerprints-versus-exact-encoding.md) and [practice hints](../problem-sets/rolling-hash-practice.md).
