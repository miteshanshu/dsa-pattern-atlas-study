# Tail Recursion

[Recursion](../README.md) | [Repository root](../../README.md)

## A call that ends with a call

Some recursions wait for the smaller call and then do more work with its answer. Others do all the work first and end with the call. The PDF row is Tail Recursion and names one technique, Accumulator Passing. A call is a tail call when it is the last thing the function does and its value is returned as it is. A function is tail recursive when its recursive calls are tail calls.

The usual way to get there is an extra argument that carries the answer so far, called the accumulator. The plain sum of 1 to `n` waits: `n + sum(n - 1)` adds after the smaller call returns. The accumulator form is `go(n, acc)`. When `n` is 0 it returns `acc`. Otherwise it returns `go(n - 1, acc + n)`. The answer is built on the way down, and when the base case is reached the answer is ready and only has to be returned.

![Diagram: Tail Recursion](../diagrams/17-tail-recursion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Plain call waits for the smaller call"] --> B
 B["Add an argument: the answer so far"] --> C
 C["Do the work before the call"] --> D
 D["The call is the last action"] --> E
 E["Base case returns the answer so far"] --> F
 F["Same function as a loop"]
```

</details>

## What Java does with a tail call

The language rules for Java do not require that a tail call reuse the frame of the caller, and the Java 17 build used here does not do it. A tail recursive function in Java uses as many frames as the plain one. The lesson measures it. The sum of 1 to 5 makes 6 calls and has 6 calls waiting at the deepest point, in the plain form and in the accumulator form. In one probe on the build machine with the default stack, the accumulator sum ran at 32000 and overflowed at 64000, and the plain sum ran at 8000 and overflowed at 16000. Those limits depend on the machine and the run, so the lesson claims only that both forms are limited by the stack and neither is safe for a large `n`.

What the accumulator form buys is a shape that a loop can copy. Turn the arguments into variables, and the call into assignments followed by a jump back to the top. The loop form `sumLoop` does exactly that and does not depend on the stack. The tests run the recursion at 200000 on a thread with a larger stack and run the loop at 100000000 on the ordinary stack.

## The state of a call

A call owns a position and an accumulator. The promise is: given the accumulator `acc`, return `acc` combined with everything that is left. For the sum the promise is `acc + (1 + ... + n)`. The first call starts the accumulator at the identity of the combining step, which is 0 for a sum, 1 for a product and 0 for a number built from digits.

The accumulator has to be the right kind of value. A sum and a product can be combined in any grouping, so passing the accumulator down gives the same answer. A subtraction cannot be regrouped like that, so the step has to be chosen with the order in mind. In the lessons below the order is always from the start to the end, and the step takes the accumulator first.

## What the lesson shows

The class `AccumulatorPassing` has the sum in three forms, the factorial and the digits of a number in reverse. The factorial passes the product so far. The reversal passes the reversed number so far: `go(n / 10, acc * 10 + n % 10)`. The reversal of 1200 is 21, since the zeros that end the number come first and then disappear. The class also runs the sum by recursion and counts its calls and its waiting depth.

## What the task asks

The PDF row names one technique, Accumulator Passing. Three questions guide this lesson.

1. What does the accumulator hold, and what is its first value?
2. Is the recursive call really the last action, and what does the function return at the base case?
3. How deep is the recursion, and what happens when the input is large?

## Where the accumulator is used

In problem 1290 the accumulator is the value of the bits read so far, doubled and added with each bit. This is the true case: the recursive call is the last action. In problem 129 the accumulator is the number that the digits above a node make. It is passed down, but a node with two children adds the answers of two calls, so the call is not a tail call and the accumulator form is not turned into a loop in the same way. In problem 726 the accumulator is a map of atom counts that is passed down and filled. Each call ends by calling for the next token, but a group in parentheses needs a call whose answer is used, so only some calls are tail calls. The practice page says this plainly.

## Mistakes worth naming

- Calling the function tail recursive when an operation still waits after the call, such as `n + go(...)`.
- Starting the accumulator at the wrong value, such as 1 for a sum.
- Combining in the wrong order, so a subtraction or a division gives a different answer.
- Expecting Java to remove the frames, and then being surprised by a stack overflow.
- Forgetting that the accumulator is shared when it is a list or a map, so a call below changes the call above.

## Habits that keep it correct

- Write down what the accumulator means in one sentence before writing the code.
- Run the base case, one step and two steps by hand.
- Check the function against a loop and against a formula or an independent method.
- Test a large input on a thread with a larger stack, or use the loop.

## Questions to answer before moving on

- What are the arguments of each call of `go` when the sum of 1 to 4 is computed?
- Why does the reversal of 1200 give 21 and not 0021?
