# Fibonacci

[Recursion](../README.md) | [Repository root](../../README.md)

## Start with two smaller questions

The Fibonacci numbers start `0, 1` and every later number is the sum of the two before it: `0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55`. Written as a definition that refers to itself, `fib(n)` is `fib(n - 1) + fib(n - 2)`, with `fib(0) = 0` and `fib(1) = 1` as the base cases. As a method it is two lines: `if (n < 2) return n;` and `return fib(n - 1) + fib(n - 2);`.

This is multiple recursion. Each call makes two recursive calls, so the calls form a tree instead of the single chain of the [previous lesson](02-factorial.md). Both calls are needed, because the answer depends on two smaller answers.

Look at the tree for `fib(4)`. It calls `fib(3)` and `fib(2)`. The call `fib(3)` calls `fib(2)` and `fib(1)`. So `fib(2)` is computed twice, once under each parent. The same small question is asked again and again, and the number of calls grows by about 1.6 times for each step of `n`. For `n = 10` the plain version makes 177 calls. For `n = 20` it makes 21891, and for `n = 30` it makes 2692537. The answer for `n = 30` is only `832040`.

Memoization fixes that. Keep a table of answers. Before computing `fib(n)`, look in the table. If the answer is there, return it. If not, compute it from the two smaller answers, store it, and return it. Every `fib(k)` is now worked out once, so a call for `n` makes `2n - 1` calls in all, which is `59` for `n = 30`. The [worked ledger](../worked-examples/fibonacci-ledger.md) lists every call of `fib(4)` with the stored answers and the one reuse.

## What the task asks

The PDF row is Fibonacci, and it names two techniques: Multiple Recursion and Memoization. This row adds a tested template for each, at [Multiple Recursion](../../patterns/multiple-recursion.md) and [Memoization](../../patterns/memoization.md). The two belong together here. Multiple recursion explains why the plain version is slow, and memoization explains why a table makes it fast. Three questions guide the lesson.

1. How many calls does the tree make, and why? That is the size of the tree.
2. Which calls repeat? Those are the repeated states, and they are what a table removes.
3. What does the table cost? It costs memory for the answers, and the stack is still as deep as before.

![Diagram: Fibonacci](../diagrams/03-fibonacci.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Base cases: fib(0) = 0, fib(1) = 1"] --> B
 B["Two calls: fib(n-1) and fib(n-2)"] --> C
 C["Add the two returned values"] --> D
 D["The same fib(k) appears many times"] --> E
 E["Store each answer on first use"] --> F
 F["Reuse it: 2n - 1 calls in all"]
```

</details>

## Cost

The plain version makes `2 * fib(n + 1) - 1` calls, which is about `1.6` times more for each step of `n`. Its stack never gets deeper than `n` calls, because the first call always goes down the left side to the base case before any other call starts. The memoized version makes `2n - 1` calls for `n` of 1 or more and keeps a table of `n + 1` answers, so its time and its memory are both `O(n)`. Its stack is also `n` calls deep at most.

## Mistakes worth naming

- Using the plain version for a large `n`. Each step of `n` makes it about 1.6 times more calls, and `n = 30` already makes 2692537. The class stops it at `30`.
- Storing the answer but never reading it. The table must be checked before the two calls, or nothing is saved.
- Using `0` as the mark for an empty entry when `0` is a real answer. `fib(0)` is `0`, so the Fibonacci tables here use `-1`.
- Overflowing a `long`. `fib(92)` is the last Fibonacci number that fits, and `fib(93)` does not. The class stops at `90`, and the modular version reduces after every sum.
- Memoizing something that has no repeats. A table adds memory and no speed if every call has a different input.

## Recognizing it in a problem

Look for a count or a choice that depends on two or more smaller versions of the same problem, where different branches reach the same smaller version. Phrases like "the number of ways to reach" or "can the first player win from here" point to it. If drawing the tree by hand shows the same node twice, a table will help. If every node is different, it is plain multiple recursion and the work cannot be shared.

## Habits that keep it correct

- Name the state. In `fib(n)` it is `n`. In problem 1155 it is the number of dice left and the sum still needed.
- Write the base cases first, for every state that has no smaller state.
- Check the table before any call, and store before returning.
- Choose a table entry that cannot be a real answer for the empty mark.
- Reduce after every addition or product when the problem asks for a modulus.

## Questions to answer before moving on

- Why does `fib(4)` compute `fib(2)` twice in the plain version?
- Why is the memoized call count `2n - 1` and not `n`?
- Which call in the trace of `fib(4)` is the one that finds a stored answer?
- Why is the stack still `n` deep with a table?
- What stops a table from helping a problem?

## Where to go next

Read [why the tree has the size it has](../explanations/fibonacci-proof.md), the [contract of the classes](../explanations/fibonacci-contract.md), and the [comparison with a loop](../comparisons/fibonacci-versus-loop.md). Then follow the [worked ledger](../worked-examples/fibonacci-ledger.md) and solve the [practice set](../problem-sets/multiple-recursion-practice.md): 1025, 1155 and 920. The two guides, [Multiple Recursion](../../patterns/multiple-recursion.md) and [Memoization](../../patterns/memoization.md), hold the tested templates.
