# The recursion, the accumulator and the loop

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the methods](../diagrams/tail-recursion-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Plain recursion: work after the call"] --> B
 B["Accumulator: work before the call"] --> C
 C["Loop: arguments become variables"] --> D
 D["Same answer on every case"] --> E
 E["Only the loop skips the stack"]
```

</details>

## Three ways to sum

- Plain recursion. The addition waits, so each call holds a value until the smaller call returns.
- The accumulator form. Each call adds first and passes the sum on. Nothing waits, but Java keeps the frame.
- The loop. It keeps two variables and no frames.

The class `AccumulatorPassing` has all three as `sumPlain`, `sumTail` and `sumLoop`. `TailsOracle` has the formula.

## Same answers

The three forms and the formula give the same numbers for 800 random values of `n` up to 300, and the trace shows `n + 1` calls and `n + 1` waiting for both recursive forms. The factorial agrees with a loop for random `n` from 0 to 20, and the reversal agrees with reversing the text of the number. The text method does not share the idea of the recursion, since it never builds the answer one digit at a time.

## Where each wins

- The loop wins on the cost of the stack. It does not fail for a large `n`.
- The accumulator form wins when the recursion is the clearest way to say the problem and the depth is small, as in the three practice problems.
- The plain form wins when the work after the call is the idea, such as adding the answers of two calls.
- Only the recursion carries a structure like a tree or a nested formula. The loop needs a stack of its own for that.

## The cost

All three do `n` additions. The recursive forms use `n + 1` frames, so they need space `O(n)`. The loop needs `O(1)`. The lesson makes no claim about time, since the numbers depend on the machine. The deep tests show the difference: the recursion runs at 200000 on a thread with a 256 MB stack, and the loop runs at 100000000 on the ordinary stack.

## Measured against the tests

The tests compare the three forms with the formula, check the trace, check the factorial and the reversal against a loop and against text, and run the deep cases. The practice classes are compared with a text method for 1290, a stack of paths for 129 and a scan from the right for 726.
