# Solution: Different Ways to Add Parentheses (241)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 241](../diagrams/divide-and-conquer-solution-241.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A call takes an expression"] --> B
 B["Split at an operator"] --> C
 C["Solve the left text"] --> D
 D["Solve the right text"] --> E
 E["Combine each pair with the operator"] --> F
 F["No operator: it is a number"]
```

</details>

## Problem and contract

[Problem 241](https://leetcode.com/problems/different-ways-to-add-parentheses/) gives an expression of numbers and the operators plus, minus and times, and asks for the results of all the ways to group the numbers and operators, in any order. Official examples: 2-1-1 gives 0 and 2, and 2*3-4*5 gives -34, -14, -10, -10 and 10. Official constraints: length 1 to 20, numbers from 0 to 99, and the answers fit in 32 bits and the number of different results is at most 10000.

## Approach

A call is given an expression. For each operator in turn it treats that operator as the one applied last. It solves the text on the left and the text on the right by the same method, and combines every answer of the left with every answer of the right by that operator. If the text has no operator it is a number, and the answer is that number. Every grouping has exactly one operator that is applied last, and the two sides of that operator are groupings of the left text and the right text, so the call lists every grouping once. The answers are listed with repeats, as in the second example.

## Native code

```java
import java.util.ArrayList;
import java.util.List;

/** Standalone solution: a call is given an expression. A number is answered directly. Otherwise the call splits at every operator in turn, solves the left part and the right part by the same method, and combines every answer of the left with every answer of the right by that operator. */
public final class DifferentWays {
    public List<Integer> diffWaysToCompute(String expression) {
        List<Integer> results = new ArrayList<>();
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (c == '+' || c == '-' || c == '*') {
                List<Integer> left = diffWaysToCompute(expression.substring(0, i));
                List<Integer> right = diffWaysToCompute(expression.substring(i + 1));
                for (int a : left) {
                    for (int b : right) results.add(c == '+' ? a + b : c == '-' ? a - b : a * b);
                }
            }
        }
        if (results.isEmpty()) results.add(Integer.parseInt(expression));
        return results;
    }
}
```

## Complexity

Time is proportional to the number of answers times the number of operators, up to the repeated work on substrings, since there is no table. The number of answers for k operators is the Catalan number, which is 4862 for 9 operators. Space is the lists of answers and O(k) for the calls.

## What was tested

The official examples above, 800 random expressions of up to 6 operators against every order of applying the operators, for both the set of values and the Catalan count, and the limit cases with ten ones, ten twos and nine numbers joined by minus, in the module tests, plus 6000 random expressions from a separate harness (seed 1058) against the orders. No online verdict is claimed.

## Mistakes to avoid

- Splitting only at the first operator.
- Removing repeated answers, when the statement lists them with repeats.
- Reading a number of two digits one digit at a time.
- Forgetting the case with no operator.
- Applying the operator to the left answers only.
