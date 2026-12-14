# Linear Recursion Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in this repository before this row. The saved records carry no Java method templates, so the method names are our own, and no online verdict is claimed.

- [1175 Prime Arrangements](https://leetcode.com/problems/prime-arrangements/) (Easy): count the arrangements as `p! * (n - p)!`, each factorial by linear recursion with a modulus.
- [172 Factorial Trailing Zeroes](https://leetcode.com/problems/factorial-trailing-zeroes/) (Medium): the zeros are the factors of 5, counted by one call on `n / 5`.
- [1359 Count All Valid Pickup and Delivery Options](https://leetcode.com/problems/count-all-valid-pickup-and-delivery-options/) (Hard): the count for `n` orders is the count for `n - 1` orders times `n * (2n - 1)`.

Honest edges. Problem 1359 is labeled Hard, but once the counting argument is seen, the solution is a single linear recurrence with no table or heap, and the difficulty is in finding the factor. Problem 1175 uses trial division to count primes, and only the factorial is recursive. Problem 172 has an official follow-up that asks for logarithmic time, and the recursion on `n / 5` meets it. The labels Easy, Medium and Hard are the official ones. The standalone solutions do not call the module class, so the class methods are exercised by the module tests rather than by the natives.

![Diagram: the practice set](../diagrams/factorial-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1175: two factorials, then multiply"] --> B
 B["172: one call on n divided by 5"] --> C
 C["1359: one new order per call"] --> D
 D["Hints below, solutions at the end"]
```

</details>


## Hints

### 1175 Prime Arrangements (Easy)

<details>
<summary>Hint 1</summary>
Where can the prime numbers go, and where can the other numbers go?
</details>

<details>
<summary>Hint 2</summary>
If there are p primes up to n, there are p prime places. How many ways are there to arrange p things in p places?
</details>

<details>
<summary>Hint 3</summary>
Multiply p factorial by the factorial of n minus p, reducing after every product. The number 1 is not prime.
</details>

### 172 Factorial Trailing Zeroes (Medium)

<details>
<summary>Hint 1</summary>
A trailing zero comes from a factor of 10. Which of its two prime factors is the scarcer one in a factorial?
</details>

<details>
<summary>Hint 2</summary>
Count the factors of 5. The multiples of 5 up to n give n divided by 5 of them. What is left after dividing each multiple of 5 by 5?
</details>

<details>
<summary>Hint 3</summary>
The answer is n divided by 5, plus the same answer for n divided by 5, with 0 below 5.
</details>

### 1359 Count All Valid Pickup and Delivery Options (Hard)

<details>
<summary>Hint 1</summary>
Start from a valid sequence for n minus 1 orders. In how many ways can the new pickup and delivery be added?
</details>

<details>
<summary>Hint 2</summary>
Choose two of the 2n places. The earlier one is the pickup and the later one is the delivery. The old sequence fills the rest in its old order.
</details>

<details>
<summary>Hint 3</summary>
The factor is 2n times 2n minus 1, divided by 2. Multiply it by the answer for n minus 1, with 1 for n equal to 1, and reduce after each product.
</details>

## Order

Do 1175 first to see a factorial with a modulus. Then 172 to see a linear chain whose input shrinks by a division, and then 1359 to see a recursion whose factor is not `n`. The [ledger](../worked-examples/factorial-ledger.md) works the three by hand, and the three solutions ([1175](../solutions/prime-arrangements-1175.md), [172](../solutions/trailing-zeroes-172.md), [1359](../solutions/pickup-delivery-1359.md)) embed the byte-for-byte sources each harness checks.
