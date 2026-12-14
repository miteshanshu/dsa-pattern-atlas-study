[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the infix to postfix row

## What the row already holds

The row's own question is the postfix string, and both routes for it are complete here, so no practice slot is spent on the plain version. The two picks keep the row's discipline of reading left to right and deciding an order, but neither is an expression tree, so each one exercises a different half of the row.

## Pick one: 1006 Clumsy Factorial, Medium

A factorial replaced by a fixed cycle of operations, applied to the numbers from n down to one, with multiplication and division before addition and subtraction. The official examples are four answering seven and ten answering twelve. The official statement is at https://leetcode.com/problems/clumsy-factorial/ and the method name clumsy follows the official template.

The lesson is the row's precedence rule without the brackets: the cycle always runs multiply, divide, plus, minus, so the tight operations are applied to the running product and the loose ones only to the accumulated total. The row's stack becomes a single term and a single running sum, which is what a precedence stack collapses to when the operator order is fixed.

## Pick two: 640 Solve the Equation, Medium

A linear equation written as text, and the answer is the value of x, or that there are infinitely many, or that there are none. The official examples are `x+5-3+x=6+x-2` answering `x=2`, `x=x` answering `Infinite solutions`, and `2x=x` answering `x=0`. The official statement is at https://leetcode.com/problems/solve-the-equation/ and the method name solveEquation follows the official template.

The lesson is the row's left to right read with a sign carried along: every term is a coefficient of x or a constant, and moving it across the equals sign flips its sign. There is no precedence table here, only a running coefficient and a running constant, which is the same discipline of keeping state as the input is read.

## How the two fit the row

- 1006 fixes the operator order, so the whole precedence table becomes a four step cycle.
- 640 removes the operators entirely and keeps only the signs, so the stack becomes two counters.
- Neither is the row's own question, and each page says plainly which part of the row it uses.

## What to do

1. Write the operation cycle for 1006 and mark where a term is added to the total.
2. Say why the division must be exact and why the cycle order makes it so.
3. Walk 640 on the first official example and write the coefficient and constant after each term.
4. Say what the coefficient must be for the answer to be infinite, and what it must be for there to be none.

![Diagram: Two ways to keep state while reading](../diagrams/pf-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1006 chains four ops"]
 A --> B["640 moves terms across"]
 B --> C["Both read left to right"]
```

</details>

