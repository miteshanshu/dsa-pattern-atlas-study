[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 306. Additive Number

Medium. A string of digits is an additive number when it splits into three or more numbers, no number has a leading zero, and every number after the first two is the sum of the two before it.

## The solution

Choose the first two numbers by their lengths, then let the rest follow. The sum of the first two spells a string, and that string has to stand at the front of what is left; if it does, the walk moves past it with the last two numbers shifted, and if it does not, the choice of the first two lengths is abandoned.

BigInteger carries the sums, because the published limit is thirty five digits and a long holds nineteen. The follow up question on the problem asks exactly this, so the code answers it rather than ignoring it.

## What it costs

The first number has at most half the digits and the second at most the rest, so there are quadratically many choices of the two lengths, and each choice matches the rest of the text once. The memory is the recursion, whose depth is the number of numbers found, and the two numbers being added.

## How it relates to the row

This is the row's cut with an arithmetic rule. The row validates each piece on its own; here a piece is validated against the two before it, so the rule reads the pieces already placed. The pattern still holds: cut, validate, recurse, and stop when the text runs out.

![Diagram: Additive number](../diagrams/ip-solution-306.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose the first two numbers"] --> B["Add them"]
 B --> C["Their sum must stand next"]
 C --> D["Shift and add again"]
 D --> E["Text runs out: it is additive"]
```

</details>

## The accepted source

```java
import java.math.BigInteger;

class Solution {
    public boolean isAdditiveNumber(String num) {
        int n = num.length();
        for (int first = 1; first <= n - 2; first++) {
            if (first > 1 && num.charAt(0) == '0') {
                break;
            }
            for (int second = first + 1; second <= n - 1; second++) {
                if (second - first > 1 && num.charAt(first) == '0') {
                    break;
                }
                BigInteger a = new BigInteger(num.substring(0, first));
                BigInteger b = new BigInteger(num.substring(first, second));
                if (matches(num, second, a, b)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean matches(String num, int start, BigInteger a, BigInteger b) {
        if (start == num.length()) {
            return true;
        }
        String spelled = a.add(b).toString();
        if (!num.startsWith(spelled, start)) {
            return false;
        }
        return matches(num, start + spelled.length(), b, a.add(b));
    }
}
```
