# 438, keep every matching start

[Chapter](../README.md) | [Repository](../../README.md)

## Contract and the changed output

[Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/) is Medium. Current Java signature is `List<Integer> findAnagrams(String s, String p)`, text first. Both strings are nonempty lowercase with lengths at most 30,000. The answer may be in any order. This implementation emits increasing original starts, including overlaps.

Returning after the first match would solve the wrong output contract. Pattern width is still fixed. For `abab` and `ab`, windows `ab`, `ba`, `ab` start at 0, 1 and 2. All three belong in the output. Equal substring values at distinct starts are not duplicates to remove.

## A different exactness certificate

Balance is required frequency minus current-window frequency. Missing is the number of required copies not yet covered, the sum of positive balances. On insertion, a positive old balance means one missing copy is filled; decrement missing before decrementing that balance. On expiration, increment balance first. A newly positive balance means a required copy was lost, so increment missing.

At a full width-m range, missing zero means all m target copies are present. They occupy all m available positions, so there cannot be surplus copies or unrelated letters. This is why the test is exact without scanning negative balance bins. It would not prove permutation equality for an arbitrary longer range. The full-width condition supplies the total-mass argument.

For `cbaebabacd` and `abc`, `cba` at 0 and `bac` at 6 cover exactly the three required copies. Record both and continue. A transient insertion before expiration is not a query point.

## Complexity and failure cases

The scan and target build take O(n+m) time. One 26-bin array and a few scalars use O(1) working space for this domain. The returned list stores O(z) indices for z matches, and z may be n-m+1. A longer pattern yields an empty list. Do not confuse missing copies with distinct missing types, or forget to restore missing after an outgoing required copy.

[Native source](../native/permutation-reporting-438/Solution.java) | [Direct test adapter](../src/main/java/atlas/window/adapters/PermutationReporting438.java). The full native class follows. This contrast does not add another source-row completion.

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int width = p.length();
        List<Integer> starts = new ArrayList<>();
        if (width > s.length()) return starts;
        int[] balance = new int[26];
        for (int i = 0; i < width; i++) balance[p.charAt(i) - 'a']++;
        int missing = width;
        for (int right = 0; right < s.length(); right++) {
            int entering = s.charAt(right) - 'a';
            if (balance[entering] > 0) missing--;
            balance[entering]--;
            if (right >= width) {
                int leaving = s.charAt(right - width) - 'a';
                balance[leaving]++;
                if (balance[leaving] > 0) missing++;
            }
            if (right >= width - 1 && missing == 0) starts.add(right - width + 1);
        }
        return starts;
    }
}
```

## Visual explanation

![Diagram: 438, keep every matching start](../diagrams/permutation-reporting-438.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Missing starts at pattern length"] --> B["Insert: fill a missing copy if possible"]
 B --> C["Expire: restore missing if a quota is lost"]
 C --> D{"Full width and missing zero?"}
 D -->|Yes| E["Append current start"]
 D -->|No| F["Continue"]
 E --> F
 F --> G["Move one position, preserve overlap"]
```

</details>

[Editable source](../diagrams/permutation-reporting-438.mmd) | [SVG](../diagrams/permutation-reporting-438.svg)
