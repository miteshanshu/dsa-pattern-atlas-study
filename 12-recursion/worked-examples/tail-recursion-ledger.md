# Ledger: the accumulators of the lesson and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below was computed by running the classes and checked by hand against the rules of the lesson. The demo output is saved in the review evidence of this row.

## The lesson sums

- The sum of 1 to 5 is 15 in the plain form, the accumulator form and the loop. The plain form and the accumulator form each make 6 calls and have 6 calls waiting at the deepest point. The sum for 0 makes 1 call.
- The accumulator form for 4 goes through the pairs `(n, acc)`: `(4, 0)`, `(3, 4)`, `(2, 7)`, `(1, 9)`, `(0, 10)`. The last call returns 10. The plain form for 4 waits as `4 + (3 + (2 + (1 + 0)))`, and the additions happen while the calls return.
- The factorial of 5 goes through `(5, 1)`, `(4, 5)`, `(3, 20)`, `(2, 60)`, `(1, 120)`, `(0, 120)` and returns 120. The factorial of 20 is 2432902008176640000, the largest that fits in a long.
- The reversal of 1200 goes through `(1200, 0)`, `(120, 0)`, `(12, 0)`, `(1, 2)`, `(0, 21)` and returns 21. The reversal of 907 is 709.

## Problem 1290 Convert Binary Number in a Linked List to Integer

The list `1 0 1` goes through the accumulator values 0, 1, 2 and 5. The first node doubles 0 and adds 1, the second doubles 1 and adds 0, and the third doubles 2 and adds 1. The search makes 4 calls, one for each node and one for the end of the list, and has 4 waiting at the deepest point. The list `0` gives 0. The longest list of the official limits is 30 ones, which gives 1073741823, which is `2^30 - 1`, with 31 calls.

## Problem 129 Sum Root to Leaf Numbers

- The tree `1 2 3` has two paths, `12` and `13`, and the sum is 25. The search makes 3 calls and has 2 waiting at the deepest point.
- The tree `4 9 0 5 1` has three paths. The path 4, 9, 5 passes the numbers 4, 49 and 495. The path 4, 9, 1 gives 491, and the path 4, 0 gives 40. The sum is 1026. The search makes 5 calls and has 3 waiting at the deepest point.
- A chain of ten nodes that all hold 1 makes the number 1111111111, which is the largest depth that the official limits allow, and the answer fits in an int.
- A root that holds 0 and has the single child 5 gives 5, since the path makes the number 05.

## Problem 726 Number of Atoms

- The formula `H2O` has 3 tokens and the search makes 3 calls, the last one at the end of the string. The answer is `H2O`.
- The formula `Mg(OH)2` makes 6 calls and has 5 waiting at the deepest point. The group `OH` gets its own map with O 1 and H 1, which is multiplied by 2 and added to the outer map that holds Mg 1. The answer is `H2MgO2`.
- The formula `K4(ON(SO3)2)2` makes 10 calls and has 8 waiting. The inner group `SO3` gives S 1 and O 3, which is multiplied by 2 to S 2 and O 6. The outer group adds O 1 and N 1, which gives O 7, N 1 and S 2, and that is multiplied by 2 to O 14, N 2 and S 4. With K 4 the answer is `K4N2O14S4`.
- A formula of 1000 letters `H` has 1000 tokens, makes 1001 calls and has 1001 waiting. The answer is `H1000`. The formula of 499 opening parentheses, an `H` and 499 closing parentheses has 999 characters, makes 1000 calls and has 501 waiting, and the answer is `H`.

![Diagram: the ledger](../diagrams/tail-recursion-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Lesson: sum 5 is 15, 6 calls"] --> B
 B["1290: 1 0 1 is 5, 4 calls"] --> C
 C["129: 4 9 0 5 1 is 1026"] --> D
 D["726: K4(ON(SO3)2)2, 10 calls"]
```

</details>

