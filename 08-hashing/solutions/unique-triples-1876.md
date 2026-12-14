# Count every distinct triple, 1876

[Hashing](../README.md) | [Repository root](../../README.md)

## Width 3 makes the state small

[Substrings of Size Three with Distinct Characters](https://leetcode.com/problems/substrings-of-size-three-with-distinct-characters/) is Easy. The official input is a nonempty string of at most 100 lowercase English letters. I need the number of accepted positions, not the number of distinct accepted text values. In `aababcabc`, the two occurrences of ` abc`both count.

![Diagram: Count every distinct triple, 1876](../diagrams/unique-triples-1876.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["a a b a b c a b c<br/>scan every length-3 position"]
 A --> B["Reject aab, aba, bab<br/>each has a repeated token"]
 B --> C["Accept abc, bca, cab, abc<br/>four occurrences"]
 C --> D["Both abc positions count<br/>do not deduplicate output text"]
```

</details>

[Editable source](../diagrams/unique-triples-1876.mmd).

A general window could maintain frequencies and test whether three keys are live. Here the width is exactly 3, so three pair comparisons are clearer. For characters a, b, c, all three are different exactly when a!=b, b!=c and a!=c. Checking only adjacent pairs would wrongly accept ` aba`.

```java
/** LeetCode1876 lowercase English input; count positions, not distinct strings. */
class Solution {
    public int countGoodSubstrings(String s) {
        int answer = 0;
        for (int end = 2; end < s.length(); end++) {
            char a = s.charAt(end - 2), b = s.charAt(end - 1), c = s.charAt(end);
            if (a != b && b != c && a != c) answer++;
        }
        return answer;
    }
}
```

The [ordinary judge source](../native/unique-triples-1876/Solution.java) uses the verified ` countGoodSubstrings(String s)`signature. The [compiled adapter](../src/main/java/atlas/hashing/GoodTriples1876.java) contains the same body. Each ending index identifies one length 3 range, so no range is skipped or counted twice. Inputs of length 1 or 2 execute no loop and return 0.

For ` xyzzaz`, the ranges are xyz, yzz, zza, zaz. Only xyz passes, so the answer is 1. For ` aababcabc`, the first three ranges fail, then abc, bca, cab, abc pass, so the answer is 4. Testing a set of accepted substring strings would return 3 for the second input and solve the wrong problem.

There are max(0, n-2) ending positions and three comparisons per position. Time is O(n), extra space O(1), and no substring copies or input changes occur. A general width-k frequency window costs expected O(n) time and O(k) keys, but would add machinery here without improving this fixed case. A fresh three-entry frequency map is a useful independent test oracle rather than the selected production implementation.

Check all-equal text, no valid triples, overlapping valid triples, abcabc, and fewer than 3 positions. The official lowercase domain makes char comparisons suitable; this native contract is not a Unicode grapheme API. Compare [Medium 3](unique-longest-3.md), where width is not fixed, and the [practice hints](../problem-sets/unique-range-practice.md). No online acceptance or personal solve is claimed.
