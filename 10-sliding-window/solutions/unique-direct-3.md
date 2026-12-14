# The direct substring task uses exact live membership

[Chapter](../README.md) | [Repository](../../README.md)

## Current official contract

Medium 3 accepts an empty string and currently bounds length by 100,000. English letters, digits, symbols and spaces are permitted. The Java starter is int lengthOfLongestSubstring(String s). All three official examples give 3 for abcabcbb, 1 for bbbbb and 3 for pwwkew. The answer is a substring length, not a subsequence length.

## Derive and prove

Use a HashSet of UTF-16 char units for this judge implementation. Before each read it equals the unique suffix [left, right). Expire original left units while incoming is present, then add it. Because the old range was unique, there is only one live incoming copy to remove. Every smaller start contains an already-seen repeated pair and cannot be valid. Thus the repaired suffix is the longest valid candidate ending at right, and the best over all endpoints is optimal.

For pwwkew, the second w removes p and then the old w. The range wke later reaches length three. The final w leaves kew, another length-three range. Only length is requested. The reusable scalar API has a different, explicit Unicode contract; changing the key type alone does not supply it.

## Cost and edge cases

Right advances once per unit and left expires each unit at most once. Expected time is O(n), storage O(L) live keys under hashing assumptions. Empty returns zero. Spaces and case are ordinary distinct units. An if instead of while leaves invalid ranges when a conflict lies deeper than the first position.

## Complete native Java 17 class

```java
import java.util.HashSet;
import java.util.Set;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> live = new HashSet<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            char incoming = s.charAt(right);
            while (live.contains(incoming)) live.remove(s.charAt(left++));
            live.add(incoming);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
```

[Native file](../native/unique-3/Solution.java) and [exact packaged adapter](../src/main/java/atlas/window/practice/uniquesubstring/Unique3.java) differ only in package/class declarations. The [practice tests](../src/test/java/atlas/window/UniqueSubstringPracticeTest.java) check current examples, independent references, numeric limits and unchanged input. Local execution is not an online judge verdict.


## Visual explanation

![Diagram: The direct substring task uses exact live membership](../diagrams/unique-direct-3.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Read p w] --> B[New w conflicts]
 B --> C[Remove p then old w]
 C --> D[Keep new w]
 D --> E[Grow through k e]
 E --> F[Best length 3]

```

</details>

[Editable diagram source](../diagrams/unique-direct-3.mmd).
