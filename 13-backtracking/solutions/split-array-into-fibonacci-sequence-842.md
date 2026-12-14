[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 842. Split Array into Fibonacci Sequence

Medium. A string of digits is given and it has to be cut into at least three pieces, where each piece is a number with no leading zero unless the piece is the zero itself, and each number after the second is the sum of the two before it. The split is returned, or an empty list when there is none.

## The examples

```text
num = "1101111"   ->  [11, 0, 11, 11]
num = "112358130" ->  []
num = "0123"      ->  []
```

The first example has a second accepted answer, 110, 1 and 111, and the statement allows it. The third example fails because a piece may not start with a zero, so 01 is not a number here.

## The solution

The first two pieces are chosen by trying every cut, and after that the split is forced: the next number must be the sum of the last two, so the search either finds those digits at the current position or gives up on that pair of pieces. A piece that would start with a zero is refused, and a piece above the int range is refused, because the statement keeps every number inside the int range.

This is the row's shape with the graph taken out. A choice is tested before it is committed, a branch that cannot finish is undone, and the first branch that consumes the whole string is the answer.

## What it costs

The two outer cuts are at most two hundred positions each, so the pairs of pieces are bounded by the length of the string, and each pair is followed by one forced extension. The work is bounded by the square of the length in the worst case, and the recursion goes as deep as the number of pieces, which is at most the length of the string and is why the published limit of two hundred digits stays safe.

## How it relates to the row

The row refuses a colour because a neighbour holds it. This refuses a piece because it starts with a zero, runs past the int range, or does not match the digits the sum demands. The rule reads the two pieces already fixed, which is the row's reading of the part of the answer that exists.

![Diagram: Split into a growing sequence](../diagrams/graph-backtracking-solution-842.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Fix the first two pieces"] --> B["Next piece is their sum"]
 B --> C["Digits do not match: undo"]
 C --> D["All digits used: answer"]

```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

Only the first two pieces are free. Once they are fixed, every later piece is the sum of the two before it, so there is nothing to choose.

</details>

<details>
<summary>Hint 2</summary>

A piece may not start with a zero unless the piece is a single zero, so a cut that would produce 01 is refused before it is tried further.

</details>

<details>
<summary>Hint 3</summary>

Keep the running sum in a long while you build it. A sum that passes the int range can never be a piece, and stopping there saves the rest of the branch.

</details>

## The accepted source

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> splitIntoFibonacci(String num) {
        List<Integer> pieces = new ArrayList<>();
        return extend(num, 0, pieces) ? pieces : new ArrayList<>();
    }

    private boolean extend(String num, int from, List<Integer> pieces) {
        if (from == num.length()) {
            return pieces.size() >= 3;
        }
        if (pieces.size() < 2) {
            for (int end = from + 1; end <= num.length() && end - from <= 10; end++) {
                if (num.charAt(from) == '0' && end > from + 1) {
                    break;
                }
                long value = Long.parseLong(num.substring(from, end));
                if (value > Integer.MAX_VALUE) {
                    break;
                }
                pieces.add((int) value);
                if (extend(num, end, pieces)) {
                    return true;
                }
                pieces.remove(pieces.size() - 1);
            }
            return false;
        }
        long wanted = (long) pieces.get(pieces.size() - 1) + pieces.get(pieces.size() - 2);
        if (wanted > Integer.MAX_VALUE) {
            return false;
        }
        String text = Long.toString(wanted);
        if (!num.startsWith(text, from)) {
            return false;
        }
        pieces.add((int) wanted);
        if (extend(num, from + text.length(), pieces)) {
            return true;
        }
        pieces.remove(pieces.size() - 1);
        return false;
    }
}
```

The same class is kept in the chapter at [native/split-array-into-fibonacci-sequence/FibSplit.java](../native/split-array-into-fibonacci-sequence/FibSplit.java) with a short demo, and the judge adapter is [judge/split-array-into-fibonacci-sequence/Solution.java](../judge/split-array-into-fibonacci-sequence/Solution.java).
