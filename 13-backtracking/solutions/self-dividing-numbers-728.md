# 728 Self Dividing Numbers

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

A number is self dividing when each of its own digits divides it and none of the digits is zero. Given a range with both ends between 1 and ten thousand, return every self dividing number in it.

![Diagram: Self dividing numbers](../diagrams/combination-sum-iii-solution-728.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk the range"] --> B
 B["Take a digit"] --> C
 C["Zero or no divide"] --> D
 D["Drop the number"] --> E
 E["Otherwise keep it"]
```

</details>

## Approach

Walk every number in the range once. For each number, take its digits from the right with a remainder, and stop the number at the first digit that is zero or that does not divide the original value. The shrinking copy is only used to reach the next digit, so the division test always uses the original number.

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeSet;

/** Exact judge adapter for LeetCode 728. */
class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> out = new ArrayList<>();
        for (int value = left; value <= right; value++) {
            int rest = value;
            boolean ok = true;
            while (rest > 0) {
                int digit = rest % 10;
                if (digit == 0 || value % digit != 0) {
                    ok = false;
                    break;
                }
                rest /= 10;
            }
            if (ok) {
                out.add(value);
            }
        }
        return out;
    }

    public static void main(String[] args) {
        System.out.println(new Solution().selfDividingNumbers(1, 22));
    }
}
```

## Cost

The walk is the width of the range, at most ten thousand numbers, and each number costs its own number of digits, which is at most five. Nothing is stored except the answers.

## What the tests check

The two official examples, a range of one number, the two rejected ranges, and 200 random ranges against an independent loop over the digits. The practice page says that the range is walked once and that the stop inside a number is the bound this problem uses.
