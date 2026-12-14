# Solution: Expression Add Operators (282)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 282](../diagrams/multiple-recursive-choices-solution-282.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at position 0"] --> B
 B["Pick the length of the next number"] --> C
 C["Skip a number with a leading zero"] --> D
 D["Try plus, minus and times"] --> E
 E["Carry the value and the last term"] --> F
 F["Past the last digit: compare to target"]
```

</details>

## Problem and contract

[Problem 282](https://leetcode.com/problems/expression-add-operators/) gives a string `num` of digits and an integer `target`, and asks for all the ways to insert the operators plus, minus and/or times between the digits so that the expression evaluates to the target. Numbers in the expressions must not have leading zeros, and a number can have several digits. Official examples: `123` with target 6 gives `["1*2*3","1+2+3"]`, `232` with target 8 gives `["2*3+2","2+3*2"]`, and `3456237490` with target 9191 gives `[]`. Official constraints: 1 to 10 digits, and a target from -2^31 to 2^31 - 1.

## Approach

A call is at a position in the digits and knows the text so far, the value so far and the last term. It tries every number that starts at its position, from one digit up to the end, and stops trying longer numbers when the first digit is zero, so `05` is never a number. For the first number there is no sign. For each later number it tries three signs. Plus adds the number to the value, and the number becomes the last term. Minus subtracts it, and the negative of the number becomes the last term. Times must happen before the earlier plus or minus, so it takes the last term out of the value and puts in the last term times the number, and that product becomes the new last term. A call past the last digit records the text if the value equals the target. Every text is built by adding a sign and a number and cut back afterwards, so one builder serves every branch. The values are long, because a product of digits can pass the range of an int. The only pruning is the leading zero, so the search makes about 350 thousand calls for 10 digits with no zero. The depth is at most 11.

## Native code

```java
import java.util.ArrayList;
import java.util.List;

/** Standalone solution: a call is at a position in the digits with the text so far, the value so far and the last term that a times sign can still grow. It tries every operand that starts here, from one digit up to the end, skips an operand with a leading zero, and for each tries plus, minus and times. Times replaces the last term with the last term times the operand. The values are long, so no step overflows. */
public final class ExpressionAddOperators {
    public List<String> addOperators(String num, int target) {
        List<String> found = new ArrayList<>();
        walk(num, target, 0, new StringBuilder(), 0L, 0L, found);
        return found;
    }

    private void walk(String num, long target, int pos, StringBuilder text, long value, long last, List<String> found) {
        if (pos == num.length()) {
            if (value == target) found.add(text.toString());
            return;
        }
        int mark = text.length();
        long operand = 0;
        for (int end = pos; end < num.length(); end++) {
            if (end > pos && num.charAt(pos) == '0') break;
            operand = operand * 10 + (num.charAt(end) - '0');
            String digits = num.substring(pos, end + 1);
            if (pos == 0) {
                text.append(digits);
                walk(num, target, end + 1, text, operand, operand, found);
                text.setLength(mark);
                continue;
            }
            text.append('+').append(digits);
            walk(num, target, end + 1, text, value + operand, operand, found);
            text.setLength(mark);
            text.append('-').append(digits);
            walk(num, target, end + 1, text, value - operand, -operand, found);
            text.setLength(mark);
            text.append('*').append(digits);
            walk(num, target, end + 1, text, value - last + last * operand, last * operand, found);
            text.setLength(mark);
        }
    }
}
```

## Complexity

Time O(4^n * n) in the worst case for `n` digits, since there are at most `4^(n-1)` complete expressions and each text is built and compared with the target. Space O(n) for the calls and the text, plus the answer.

## What was tested

The official examples above, the strings `105` and `00`, the largest int as a string, 400 random strings of up to 7 digits against a brute force over every gap, and four strings of 10 digits with five targets each, in the module tests, plus 6000 random strings from a separate harness (seed 1054) against the same kind of brute force. The brute force is a different method and evaluates each expression separately, but it uses the same rule about leading zeros, so it checks the search and not that rule. It is not a submission to an online judge.

## Mistakes to avoid

- Forgetting the last term, so times is applied to the whole value.
- Taking a number with a leading zero, such as `05`.
- Using int for the value, which can overflow.
- Giving the first number a sign.
- Making the last term of a minus the number and not its negative.
- Adding the text to the answer before the last digit is used.
