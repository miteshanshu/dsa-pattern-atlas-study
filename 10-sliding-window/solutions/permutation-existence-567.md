# 567, decide whether one permutation exists

[Chapter](../README.md) | [Repository](../../README.md)

## Contract and recognition

The official problem is [Permutation in String](https://leetcode.com/problems/permutation-in-string/), Medium. Current Java signature is `boolean checkInclusion(String s1, String s2)`, with pattern first. Both strings are lowercase and nonempty, and each length is at most 10,000. The platform asks for a boolean, not a witness list. Native code relies on these constraints and does not advertise the general core's validation policy.

A fitting substring has the pattern's width. Two 26-bin arrays retain required and live frequencies. Insert the right letter, expire the letter width positions behind, and compare once full. If arrays agree, return true. Scanning every candidate is enough; generating permutations is unnecessary.

## Why the code works

After the updates at right, window is exactly the histogram of the suffix of length at most width. Once full, array equality is equivalent to permutation equality. Every legal start has one visited right endpoint. Returning on one equality proves existence; returning false after all endpoints proves absence. The order of s1 letters is not compared.

For s1 `ab` and s2 `eidbaooo`, the full candidates begin `ei`, `id`, `db`, `ba`. Only the fourth has one a and one b, so it returns true. For `eidboaoo`, those copies never share a width-two range. The letters existing somewhere in the full text is not enough.

## Cost, boundaries and source

Building target costs O(m). The scan costs O(n) updates and at most 26 comparisons per full window. Total is O(m+n), with O(26) working space and a constant-size boolean output. Pattern longer than text returns false before initialization. The final full window is checked. Same entering/leaving letters are safe because both updates finish before comparison.

[Native source](../native/permutation-existence-567/Solution.java) | [Direct test adapter](../src/main/java/atlas/window/adapters/PermutationExistence567.java). The code below is the complete native class. Judge-domain promises are not a claim of arbitrary Unicode or empty-pattern support.

```java
class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int width = s1.length();
        if (width > s2.length()) return false;
        int[] target = new int[26];
        int[] window = new int[26];
        for (int i = 0; i < width; i++) target[s1.charAt(i) - 'a']++;
        for (int right = 0; right < s2.length(); right++) {
            window[s2.charAt(right) - 'a']++;
            if (right >= width) window[s2.charAt(right - width) - 'a']--;
            if (right >= width - 1 && java.util.Arrays.equals(target, window)) return true;
        }
        return false;
    }
}
```

## Visual explanation

![Diagram: 567, decide whether one permutation exists](../diagrams/permutation-existence-567.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Count the target letters"] --> N1
 N1["Insert the new right letter"] --> N2
 N2["Expire the letter width places behind"] --> N3
 N3["Do not query a short warm-up prefix"] --> N4
 N4["At full width compare all 26 bins"] --> N5
 N5["Equality returns true immediately"] --> N6
 N6["Without equality continue through the end"] --> N7
 N7["No matching endpoint returns false"]
```

</details>

[Editable source](../diagrams/permutation-existence-567.mmd) | [SVG](../diagrams/permutation-existence-567.svg)
