# Basic Recursion

[Recursion](../README.md) | [Repository root](../../README.md)

## Start with one sum

Ask for the sum `1 + 2 + 3 + 4`. You can add the four numbers one by one, or you can say: the answer for 4 is 4 plus the answer for 3. The answer for 3 is 3 plus the answer for 2, and so on down to the answer for 0, which is 0 because nothing is being added. That second way is recursion. A method solves a problem by calling itself on a smaller version of the same problem and then using the returned answer to finish its own.

Written as a method, `sumTo(n)` has two parts. The base case says `if (n == 0) return 0;`, and it stops the calls. The recursive case says `return n + sumTo(n - 1);`, and it calls the same method with an input that is one step closer to the base case. Every recursive method has these two parts. Without the base case the calls never stop. Without a smaller input the calls never reach the base case.

Trace `sumTo(3)`. The calls go down: `sumTo(3)` waits for `sumTo(2)`, which waits for `sumTo(1)`, which waits for `sumTo(0)`. The base case answers `0`. Then the answers come back up: `sumTo(1)` returns `1 + 0 = 1`, `sumTo(2)` returns `2 + 1 = 3`, and `sumTo(3)` returns `3 + 3 = 6`. At the deepest point four calls wait at once, one for each of 3, 2, 1 and 0. Each waiting call lives in its own stack frame, with its own copy of `n`. The [worked ledger](../worked-examples/basic-recursion-ledger.md) lists every call and return, and the demo prints the same trace.

## What the task asks

The PDF row is Basic Recursion, and it names the technique Base Case + Recursive Call. This row adds its own tested template at [Base Case + Recursive Call](../../patterns/base-case-recursive-call.md). Four questions decide every problem in this lesson:

1. What is the smallest input, and what is its answer? That is the base case.
2. What smaller input does one call hand to the next call? That is the recursive step.
3. How does the returned answer turn into this call's answer? That is the combining step.
4. How deep can the calls go? That is the stack cost.

The three practice problems use the same four questions:

- Problem 1837 sums the digits of `n` in base `k`. The last digit is `n % k`, the rest of the number is `n / k`, and the base case is `n == 0`.
- Problem 38 asks for the n-th row of the count-and-say sequence. Row `n` is the run-length encoding of row `n - 1`, and the base case is row 1, which is `"1"`.
- Problem 1545 asks for the k-th bit of a binary string `S(n)` that is built from `S(n - 1)`. The bit is found by asking the same question about `S(n - 1)`, without building the string. The base case is `n == 1`.

![Diagram: Basic Recursion](../diagrams/01-basic-recursion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Name the smallest input"] --> B
 B["Answer it directly: base case"] --> C
 C["Hand a smaller input to the next call"] --> D
 D["Combine the returned answer"] --> E
 E["Calls wait on the stack, then return"]
```

</details>


## Cost

A recursive call costs one stack frame while it waits. When each call makes one smaller call, the depth equals the number of steps to the base case: `sumTo(n)` is `n + 1` frames deep and takes O(n) time and O(n) stack. `digitSum(n)` is as deep as `n` has digits, so O(log n). The Java stack is limited, so the lesson class rejects `n` above 5000 in `sumTo`, instead of letting a `StackOverflowError` surface. The [comparison page](../comparisons/recursion-versus-loop.md) sets recursion next to a loop and a formula.

## Mistakes worth naming

- A missing base case. The calls never stop, and the program ends with a `StackOverflowError`.
- A base case that is never reached. If `sumTo` called `sumTo(n)` or `sumTo(n + 1)`, the input would not move toward 0.
- A base case at the wrong value. With the base case at `n == 1`, the call `sumTo(0)` would call `sumTo(-1)` and never stop.
- Forgetting to use the returned value. `sumTo(n - 1);` on its own line discards the answer.
- Mixing up the order of work. In `n + sumTo(n - 1)` the addition happens after the return, on the way back up. Work placed before the call happens on the way down. The two orders print or accumulate differently.
- Using recursion where the depth is large. A loop over `n = 100000` is fine, but 100000 nested calls are not.
- Changing shared data in the call and forgetting to undo it. This lesson uses no shared data.

## Recognizing it in a problem

The clue is a problem whose answer is built from the answer to a smaller copy of itself: a sum, a count, a length, a definition written in terms of the previous step ("row n is made from row n - 1"), or a structure that contains smaller copies of itself. If you can write the answer for the smallest input and the rule that turns the smaller answer into the bigger one, the method follows.

## Habits that keep it correct

Write the base case first. Say aloud what the call returns for the smallest input. Check that every path through the method either returns the base answer or calls with a strictly smaller input. Trace the smallest two or three inputs by hand before running. State the depth in the cost line. If the depth can reach tens of thousands, plan for a loop instead.

## Questions to answer before moving on

1. In `sumTo(3)`, how many calls are waiting at the deepest point, and what are they waiting for?
2. Why does `sumTo(n)` need a base case at 0 and not at 1?
3. In problem 1837, what are the base case and the smaller input?
4. In problem 1545, why can the answer be found without building the string?

## Where to go next

The [proof](../explanations/basic-recursion-proof.md) shows why the method is correct by induction and why it stops. The [contract](../explanations/basic-recursion-contract.md) states what the class accepts and returns. The [ledger](../worked-examples/basic-recursion-ledger.md) works the sample and all three problems by hand. Practice is [1837, 38 and 1545](../problem-sets/basic-recursion-practice.md), and the reusable template is [Base Case + Recursive Call](../../patterns/base-case-recursive-call.md). This is the first lesson of the chapter, so there is no earlier lesson to read first. The [chapter README](../README.md) lists the order of the rows.
