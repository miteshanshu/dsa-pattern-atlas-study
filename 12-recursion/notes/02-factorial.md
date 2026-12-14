# Factorial

[Recursion](../README.md) | [Repository root](../../README.md)

## Start with one product

The factorial of 5 is `5 * 4 * 3 * 2 * 1 = 120`. Say it as a definition that refers to itself: the factorial of 5 is 5 times the factorial of 4. The factorial of 4 is 4 times the factorial of 3, and so on down to the factorial of 0, which is defined as 1. As a method, `factorial(n)` has a base case `if (n == 0) return 1;` and a recursive case `return n * factorial(n - 1);`.

This is linear recursion. Each call makes exactly one recursive call, so the calls form a single chain, with no branches. The chain goes down from `n` to `0`, then the answers come back up. In `n * factorial(n - 1)` the multiplication waits for the inner call, so the work happens on the way back up, after the return. That is also why the answer is built from the smallest case outward: `factorial(0) = 1`, then `1 * 1 = 1`, then `2 * 1 = 2`, then `3 * 2 = 6`.

Trace `factorial(3)`. The calls go down: `factorial(3)`, `factorial(2)`, `factorial(1)`, `factorial(0)`, and at that point four calls are waiting. The base case answers `1`. Then `factorial(1)` returns `1 * 1 = 1`, `factorial(2)` returns `2 * 1 = 2`, and `factorial(3)` returns `3 * 2 = 6`. The [worked ledger](../worked-examples/factorial-ledger.md) lists every event, and the demo prints the same trace.

## What the task asks

The PDF row is Factorial, and it names the technique Linear Recursion. This row adds its own tested template at [Linear Recursion](../../patterns/linear-recursion.md). The previous lesson, [Basic Recursion](01-basic-recursion.md), covered the base case and the smaller call. This lesson looks at the chain that results when every call makes one smaller call, and at what it costs. Three questions decide every problem here:

1. How long is the chain? It is the number of steps from the input to the base case.
2. What is done on the way back up? That is the combining step, here a multiplication.
3. Can a number overflow? Factorials grow fast, so the type and the modulus matter.

The three practice problems:

- Problem 1175 counts permutations that put primes on prime places. The answer is `p! * (n - p)!` modulo `10^9 + 7`, where `p` counts the primes up to `n`, and each factorial is a linear recursion that reduces after every product.
- Problem 1359 counts pickup and delivery sequences. The answer for `n` orders is the answer for `n - 1` orders times `n * (2n - 1)`, which is a linear recursion with a different factor in place of `n`.
- Problem 172 counts the trailing zeros of `n!`. The zeros come from factors of 5, and the count is `n / 5` plus the same count for `n / 5`. The recursion is still a single chain, but the input shrinks by a factor of 5 at each call, so the chain is short.

![Diagram: Factorial](../diagrams/02-factorial.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Base case: factorial(0) is 1"] --> B
 B["Call factorial(n - 1)"] --> C
 C["Wait: one chain, one call per level"] --> D
 D["Multiply n by the returned value"] --> E
 E["Answers come back up to n"]
```

</details>


## Cost

A chain of `n + 1` calls takes `n + 1` stack frames and `n` multiplications, so the time is O(n) and the stack is O(n). The class limits `factorial` to `n` from 0 to 20, because 20! is `2432902008176640000` and 21! no longer fits in a `long`. For the modular version the values never pass the modulus, and the class limits `n` to 5000 to protect the stack. The [comparison page](../comparisons/factorial-versus-loop.md) sets the recursion next to a loop and an exact big integer.

## Mistakes worth naming

- Overflow. `int` factorial fails after 12!, and `long` after 20!. The answer silently wraps and is wrong, with no error.
- Reducing only at the end. With a modulus, multiply and reduce at each step. A product of two reduced values below `2^31` still fits in a `long`, so the cast to `long` before the multiplication is needed.
- Reducing the wrong way. `(a * b) % m` equals `((a % m) * (b % m)) % m`, but `a % m * b` is not reduced and can overflow.
- A base case at 1 only. Then `factorial(0)` calls `factorial(-1)` and never stops. The base case at 0 returns 1, which is also the empty product.
- Treating the chain as free. A linear chain of 100000 calls overflows the Java stack even though each call does one multiplication.
- Thinking a linear chain always has `n` steps. In problem 172 the call is made on `n / 5`, so the chain is about `log5 n` calls long.
- Counting a prime wrongly in problem 1175. The number 1 is not prime, so it sits with the non-primes.

## Recognizing it in a problem

The clue is an answer that multiplies, adds or counts one term per step along a chain: a product of a range, a count that grows by a fixed factor with each new item, or a count over a quantity that is divided at each step. If you can write `answer(n)` from `answer(n - 1)` or `answer(n / k)` with one step of work, it is linear recursion.

## Habits that keep it correct

Write the base case and what it returns, including the empty product of 1. State the length of the chain. Say what the combining step is and whether it happens before or after the call. Check the largest input for overflow before choosing the type, and decide where the modulus is applied. Trace the smallest two or three inputs by hand.

## Questions to answer before moving on

1. In `factorial(3)`, how many calls are waiting at the deepest point, and when is the first multiplication done?
2. Why does the base case return 1 rather than 0?
3. In problem 1359, why does adding an order multiply the count by `n * (2n - 1)`?
4. In problem 172, why is the chain for `n = 10000` only six calls long?

## Where to go next

The [proof](../explanations/factorial-proof.md) shows why the chain is correct, how many calls it makes, and why the three recurrences count what they claim. The [contract](../explanations/factorial-contract.md) states what the class accepts and returns. The [ledger](../worked-examples/factorial-ledger.md) works the sample and the three problems by hand. Practice is [1175, 172 and 1359](../problem-sets/linear-recursion-practice.md), and the reusable template is [Linear Recursion](../../patterns/linear-recursion.md). The previous lesson is [Basic Recursion](01-basic-recursion.md). The [chapter README](../README.md) lists the order of the rows.
