# Print Numbers Recursively

[Recursion](../README.md) | [Repository root](../../README.md)

## One recursion, two orders

A recursive method does some work and makes a call on a smaller input. The only choice is which comes first. Work done before the call is pre-order work. Work done after the call returns is post-order work. The same recursion prints in opposite orders depending on that choice.

Take `n = 5` and print the number. If the method prints `n` and then calls itself on `n - 1`, the output is `5, 4, 3, 2, 1`. If it calls itself on `n - 1` first and prints `n` after the call returns, the output is `1, 2, 3, 4, 5`. The two methods differ by one line moved across the call:

- pre-order: `out.add(n); down(n - 1, out);`
- post-order: `up(n - 1, out); out.add(n);`

The reason is the stack from the [previous lessons](03-fibonacci.md). The pre-order method prints on the way down, as each call starts. The post-order method prints on the way back up, as each call finishes, and the last call to start is the first to finish. So post-order output is the reverse of the order in which the calls began.

A method can do both. `bothOrders(3)` records `pre k` before the call on `k - 1` and `post k` after it. Its events are `pre 3, pre 2, pre 1, post 1, post 2, post 3`. The `pre` events run down the stack, the `post` events run back up, and the two halves are mirror images. The [worked ledger](../worked-examples/print-order-ledger.md) lists every event with the number of calls waiting.

## What the task asks

The PDF row is Print Numbers Recursively, and it names one technique: Pre-Order and Post-Order Execution. This row adds one tested template, at [Pre-Order and Post-Order Execution](../../patterns/pre-order-post-order-execution.md). Three questions guide the lesson.

1. Which work runs on the way down, and which on the way back up?
2. Which order does each choice produce?
3. What does each call remember while it waits? It remembers its own number, which is what lets the post-order version print it later.

![Diagram: Print numbers recursively](../diagrams/04-print-numbers-recursively.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A call has its number n"] --> B
 B["Pre-order: print n, then call on n-1"] --> C
 C["Post-order: call on n-1, then print n"] --> D
 D["Pre-order prints n down to 1"] --> E
 E["Post-order prints 1 up to n"]
```

</details>

## Digits in both orders

The same idea reads the digits of a number. The last digit is `n % 10` and the rest is `n / 10`. If the method calls on `n / 10` first and prints `n % 10` after, the digits come out from left to right, so `4096` gives `4, 0, 9, 6`. If it prints `n % 10` first and then calls on `n / 10`, they come out from right to left, `6, 9, 0, 4`. Post-order is the way to print the most significant digit first without turning the number into a string.

## Cost

Each version makes `n + 1` calls and does one step of work per call, so time is O(n). Each call waits while the next one runs, so the stack is `n + 1` calls deep at its deepest, and the class stops at `5000`. The digit versions make one call per digit, so a number of up to ten digits makes at most ten calls.

## Mistakes worth naming

- Putting the work on the wrong side of the call and getting the reverse order. Decide first whether the output should follow the order the calls start or the order they finish.
- Expecting post-order work to see a value that only exists after the call. A call can use only what it knew before it made the call, plus what the call returned.
- Printing a value that was changed by the call. In a post-order step the parameter is still the call's own `n`, because each call has its own copy.
- Forgetting the base case. Without `if (n == 0) return;` the calls never stop and the stack overflows.
- Using a long chain for a large input. Each call waits on the stack, so a very large `n` needs a loop.

## Recognizing it in a problem

Look for an output that must come in an order opposite to the order of the natural walk, or one that must be built after a smaller part is finished. Printing from the largest unit to the smallest, linking a node after the rest of the list is linked, and writing a leading part of an answer before its tail all point to it. If the answer is produced while going down, it is pre-order. If it is produced while coming back, it is post-order.

## Habits that keep it correct

- Write the base case first.
- Decide which side of the call each piece of work goes on, and say so in a comment or a name.
- Test the order with a small `n` by hand, like `3`, before running a large one.
- Check the number of events: `2n` for both orders, with `n` waiting at the deepest point.
- Keep the working data in the parameters, so each call has its own copy.

## Questions to answer before moving on

- Which line of the post-order method runs last for `n = 5`?
- Why is the output of the post-order method the reverse of the pre-order one?
- How many calls are waiting when `pre 1` happens for `n = 3`?
- How does post-order print the digits of `4096` from the left without a string?
- What does a call know when its post-order step runs?

## Where to go next

Read [why the orders are mirror images](../explanations/print-order-proof.md), the [contract of the classes](../explanations/print-order-contract.md), and the [comparison with a loop](../comparisons/print-order-versus-loop.md). Then follow the [worked ledger](../worked-examples/print-order-ledger.md) and solve the [practice set](../problem-sets/print-order-practice.md): 168, 24 and 273. The guide [Pre-Order and Post-Order Execution](../../patterns/pre-order-post-order-execution.md) holds the tested template.
