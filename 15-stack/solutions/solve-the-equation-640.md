[Stack](../README.md) | [Repository root](../../README.md)

# 640 Solve the Equation

## What the problem asks

A linear equation given as a string, with x terms and constants on both sides of the equals sign, and the answer is the value of x as `x=` followed by an integer, or `Infinite solutions`, or `No solution`. The official statement is at https://leetcode.com/problems/solve-the-equation/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Read the string once and keep two numbers: the coefficient of x and the constant. A term is either a number followed by x, which adds to the coefficient, or a plain number, which adds to the constant.

</details>

<details>
<summary>Hint two</summary>

Every term on the right of the equals sign moves to the left, so its sign flips. Carry a sign that starts at plus, flips on a minus, and flips again when the equals sign is crossed.

</details>

<details>
<summary>Hint three</summary>

At the end the equation is one coefficient times x equals one constant. A zero coefficient with a zero constant is infinite, a zero coefficient with anything else is none, and otherwise divide.

</details>

## The solution

One pass with a sign, a coefficient and a constant.

```java
    public static String solveEquation(String equation) {
        int eq = equation.indexOf('=');
        int[] left = collect(equation.substring(0, eq));
        int[] right = collect(equation.substring(eq + 1));
        int a = left[0] - right[0];
        int b = right[1] - left[1];
        if (a == 0) {
            return b == 0 ? "Infinite solutions" : "No solution";
        }
        return "x=" + (b / a);
    }
```

A term is read as a number and then checked for the letter x, which is what makes `2x` and `2` two different contributions from the same digits.

## Complexity

One pass over the characters, so the time is the length of the equation and the space is constant.

## Where it goes wrong

- Treating a bare `x` as a coefficient of zero, when it is one.
- Forgetting that a term's sign flips when the equals sign is crossed.
- Deciding the infinite case before checking the constant, which reports infinite for `0=1`.
- Dividing when the coefficient is zero, which is the case the three answers exist to separate.
- Reading `-x` as a positive coefficient, which flips the answer's sign.

![Diagram: Terms move across the equals sign](../diagrams/pf-solution-640.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Collect x terms left"]
 A --> B["Collect numbers right"]
 B --> C["Divide, or report none"]
```

</details>

