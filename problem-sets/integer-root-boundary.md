# Practise the integer boundary, then change the question

[Searching note](../06-searching-algorithms/notes/14-square-root-of-number.md) | [Repository](../README.md)

![Diagram: Choose the result contract](diagrams/integer-root-practice-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["69 asks for a floor\nKeep the greatest feasible root"]
 B["367 asks for exact equality\nCheck the boundary and remainder"]
 C["633 asks for two components\nEnumerate one; search its residual"]
 D["Two-pointer alternative for 633\nDiscard an ordered pair frontier"]
 A --> B
 B --> C
 C --> D
```

</details>

These are verified official problems. The first asks for a floor, the second asks for equality, and the third uses an exact-square query inside a larger search. There are two Easy problems and one Medium. An unrelated Hard problem would add a label rather than teach this narrow source mapping.

## Easy, 69 Sqrt(x)

[Official problem](https://leetcode.com/problems/sqrtx/). Input x is an int in 0..2^31-1. Return a nonnegative integer floor. Do not use a built-in exponent function or operator. Prerequisites are integer division, monotone predicates and interval updates.

Start by asking which candidate integers satisfy `r*r`<=x. That gives a true prefix, so retaining the last passing value fits the question. First hint, write a candidate-by-candidate loop for 8. Second hint, compare a positive candidate with x/candidate instead of multiplying ints. Final hint, a passing midpoint must be saved while low moves right. Returning only on equality fails for 8.

Try 0, 1, 2, 4, 8, 2147395599, 2147395600 and 2147483647. The last value's floor is 46340. Explain why a too-large midpoint cannot be an answer, and why a too-small passing midpoint is not necessarily the final answer.

## Easy, 367 Valid Perfect Square

[Official problem](https://leetcode.com/problems/valid-perfect-square/). num is a positive int in 1..2^31-1. Return a boolean. No built-in function such as sqrt is allowed. A floor boundary helps, but quotient equality alone does not prove a square.

First hint, compare 9 and 10 at candidate 3. Second hint, the int domain permits multiplying two long candidates safely. Final hint, either binary-search exact long products or find the floor and check quotient plus remainder. Both preserve exact arithmetic; the standalone uses the product form with its narrower range proof.

Try 1, 14, 16, 2147395600 and 2147483647. Do not add a zero-input requirement to the official judge contract. The separately documented generic library does support 0.

## Medium, 633 Sum of Square Numbers

[Official problem](https://leetcode.com/problems/sum-of-square-numbers/). c is an int in 0..2^31-1. Decide whether `a*a`+`b*b`=c for integers a and b. Nonnegative representatives are sufficient because squaring removes signs, and zero is allowed.

First hint, fix a and move its square to the other side. Second hint, ask whether `c-a*a` is an exact square. Final hint, enumerate a only while its widened square does not exceed c, then binary-search b for the residual. A long product is safe because candidate b is at most an int-sized residual. The result is O(sqrt(c) log(c+1)+1), not O(log c) for the whole outer-plus-inner algorithm.

Then derive the faster two-pointer frontier. A sum too small moves the lower component up. A sum too large moves the upper component down. The [comparison](../comparisons/integer-root-floor-vs-square.md) proves the eliminated candidates and states the safe int domain.

Try 0, 1, 2, 3, 5 and 2147483647. The official examples are 5 true and 3 false. A test oracle should enumerate pairs independently for small inputs rather than calling the same root method again.

## Review before opening the solutions

Explain your bounds, the positive-divisor guarantee, the saved-answer invariant and every product's type. State the difference between the generic long contract and each official int stub. Work through one nonsquare rather than relying only on equality examples. [Separate solutions](../solutions/integer-root-boundary.md) contain exact runnable source files and complexity arguments.
