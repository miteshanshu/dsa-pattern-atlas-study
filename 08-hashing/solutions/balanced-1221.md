# 1221: cut balanced pieces, do not count all ranges

[Hashing](../README.md) | [Repository](../../README.md)

[Split a String in Balanced Strings](https://leetcode.com/problems/split-a-string-in-balanced-strings/) is Easy 1221. The official input is a balanced L/R string of length 2 through 1000. It asks for the maximum number of balanced substrings in a full split. It does not ask how many balanced substrings exist when overlaps are allowed.

A partition-search baseline tries every possible end of the first balanced piece, then repeats on the suffix. A direct search can explore exponentially many cuts and use O(n) recursive depth. Memoising the best answer at every suffix reduces the overlapping decisions; a quadratic boundary scan after prefix preparation gives O(n squared) time and O(n) storage. Neither is necessary because a safe greedy cut exists.


![Diagram: exact boundary-state reasoning](../diagrams/balanced-1221.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["RLRRLLRLRL
start balance 0"] --> B["RL: first return
cut piece 1"]
 B --> C["RRLL: next return
cut piece 2"]
 C --> D["RL then RL
pieces 3 and 4"]
 D --> E["Every piece covers the next
consecutive part of the input"]
```

</details>

[Editable diagram](../diagrams/balanced-1221.mmd).

## Why the earliest return is safe

Use +1 for R and -1 for L. A piece is balanced when its net change is zero. Start at balance 0. At every return to 0, cut immediately. Suppose another valid partition delays its first cut. The earliest return splits that partition's first balanced piece into two balanced parts, so using it cannot reduce the piece count. Repeating this argument proves the greedy rule. A globally balanced input guarantees the final remainder also ends at 0.

For RLRRLLRLRL, the balance sequence after each character is 1,0,1,2,1,0,1,0,1,0. Cuts finish at boundaries 2,6,8,10. The four pieces are RL,RRLL,RL,RL. For RLRRRLLRLL, the result is 2. For LLLLRRRR, it is 1. All three official examples are executed by both the packaged tests and the independent native harness.

## Contracts and costs

The implementation scans once, O(n) time and O(1) auxiliary space. It accepts empty input with 0 as a library extension, rejects null and non-L/R symbols, and rejects a nonzero final balance because a full balanced partition cannot cover an unbalanced input. Every call has local state. No table and no character-array copy is needed.

A frequency map would count overlapping equal-balance boundary pairs and answer a different question. On RLRL the greedy split has 2 pieces, while all balanced ranges are RL at each end and RLRL, giving 3. Do not move the cut merely because some balance repeated away from 0 while a current piece is still unfinished. The proof uses the current piece's starting balance, which remains 0 after every balanced cut.

The JUnit partition oracle tries all balanced next pieces for every balanced L/R string through length 12. A separately compiled native harness checks 30000 random balanced inputs against a dynamic-programming partition oracle. Local validation is not an online acceptance claim.


## Exact native Java class

[Standalone source](../judge/balanced-1221/Solution.java). Compile this separately from other Solution classes.

```java
import java.util.Objects;

class Solution {
    public int balancedStringSplit(String s) {
        Objects.requireNonNull(s, "s");
        int balance = 0, pieces = 0;
        for (int i = 0; i < s.length(); i++) {
            char symbol = s.charAt(i);
            if (symbol == 'L') balance--;
            else if (symbol == 'R') balance++;
            else throw new IllegalArgumentException("only L and R are allowed");
            if (balance == 0) pieces++;
        }
        if (balance != 0) throw new IllegalArgumentException("whole string must be balanced");
        return pieces;
    }
}
```


[Main lesson](../notes/19-count-equal-prefix-states.md) | [Practice route](../problem-sets/equal-state-practice.md)
