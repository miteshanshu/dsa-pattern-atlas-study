# 967 Numbers With Same Consecutive Differences

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

The input is a length and a difference. The answer is every number of that length whose neighbouring digits differ by exactly the difference, with no leading zero.

![Diagram: Extend one digit at a time](../diagrams/sudoku-solution-967.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["First digit one to nine"] --> B["Add the digit above"]
 B --> C["Add the digit below"]
 C --> D["Stop at the length"]
 D --> E["Every number once"]
```

</details>

## Approach

The walk builds the number one digit at a time. From a last digit there are at most two ways to go on: the digit above it and the digit below it, and a way that leaves the range from zero to nine is dropped. The first digit is taken from one to nine, which is what keeps a leading zero out of the answer.

That is the row's placement and undo read as a number instead of a grid. Nothing is undone, because a number is passed down the walk as a value rather than changed in a shared grid, which is the cheap version of the same tree.

When the difference is zero the two ways to go on are the same digit, so the second one is dropped rather than added twice.

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public int[] numsSameConsecDiff(int n, int k) {
        List<Integer> found = new ArrayList<>();
        for (int first = 1; first <= 9; first++) {
            extend(found, first, n - 1, k);
        }
        Collections.sort(found);
        int[] out = new int[found.size()];
        for (int index = 0; index < out.length; index++) {
            out[index] = found.get(index);
        }
        return out;
    }

    private void extend(List<Integer> found, long value, int left, int k) {
        if (left == 0) {
            found.add((int) value);
            return;
        }
        int last = (int) (value % 10);
        if (last + k <= 9) {
            extend(found, value * 10 + last + k, left - 1, k);
        }
        if (last - k >= 0 && k != 0) {
            extend(found, value * 10 + last - k, left - 1, k);
        }
    }
}
```

## Cost

The walk visits at most two branches per digit placed, so the work is proportional to the number of answers plus the branches that die, and the memory is the depth of the walk, which is at most nine. The answers are sorted before they are returned, which the problem allows in any order but the tests compare as a list.

## What the tests check

The official cases of length three with difference seven and length two with difference one, the difference of zero which gives the nine repeated digits, the single digit case, a rejected length of zero and a rejected difference of ten, and every pair of length from two to four and difference from zero to nine compared with a brute force walk over every number of that length. The practice page says the walk is the row's placement read as a number.
