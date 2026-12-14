# Solution: Special Binary String (761)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 761](../diagrams/recursion-tree-solution-761.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read 1 as open, 0 as close"] --> B
 B["Cut where the balance is 0"] --> C
 C["Each part is 1, inside, 0"] --> D
 D["Make each inside largest"] --> E
 E["Sort the parts, largest first"] --> F
 F["Join them"]
```

</details>

## Problem and contract

[Problem 761](https://leetcode.com/problems/special-binary-string/) calls a binary string special when it has as many 0s as 1s and every prefix has at least as many 1s as 0s. A move chooses two consecutive non-empty special substrings and swaps them. The task is the lexicographically largest string after any number of moves. Official examples: 11011000 gives 11100100 and 10 gives 10. Official constraints: length 1 to 50, and the string is special.

## Approach

Read 1 as an opening bracket and 0 as a closing bracket. The balance returns to 0 at the end of each primitive part, and each primitive part is a 1, a special string and a 0. The call makes the inside of each part as large as possible by the same method, puts the 1 and the 0 back around it, sorts the parts from the largest to the smallest, and joins them. The depth is at most n / 2. Each level of the nesting splits strings whose total length is at most n and sorts the parts, so the sorting on a level costs at most about n log n for the comparisons of strings of total length n. This gives O(n squared log n) as a bound from the argument. The argument that the result is the largest is the known one for this problem, and the tests check it against a search for the lengths that the search can reach.

## Native code

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Standalone solution: a special string splits into primitive parts, each of the form 1, a special string and 0. A call makes the inside of each part as large as possible, wraps it again, sorts the parts from largest to smallest and joins them. */
public final class SpecialBinary {
    public String makeLargestSpecial(String s) {
        List<String> parts = new ArrayList<>();
        int balance = 0, start = 0;
        for (int i = 0; i < s.length(); i++) {
            balance += s.charAt(i) == '1' ? 1 : -1;
            if (balance == 0) {
                parts.add("1" + makeLargestSpecial(s.substring(start + 1, i)) + "0");
                start = i + 1;
            }
        }
        Collections.sort(parts, Collections.reverseOrder());
        return String.join("", parts);
    }
}
```

## Complexity

Time O(n squared log n) in the worst case for a string of length `n`, as a bound and not a measured time. Space O(n) for the strings that are kept on each level, and O(n) for the calls.

## What was tested

The official examples above, 1100 and 1010, 800 random special strings of 1 to 7 pairs against a search over every string that swaps can reach, and 300 random strings of length 50 and a string of 25 ones and 25 zeros for the properties of the result, in the module tests, plus 6000 random strings of up to 7 pairs from a separate harness (seed 1057) against the same kind of search. The limit of 50 is checked by properties and not by the search. No online verdict is claimed.

## Mistakes to avoid

- Sorting the parts from the smallest to the largest.
- Sorting before the inside of each part is made as large as possible.
- Cutting the string at the wrong balance, so that a part is not primitive.
- Dropping the 1 and the 0 around the inside.
- Believing that a swap of any two substrings is allowed, and not only of special neighbours.
