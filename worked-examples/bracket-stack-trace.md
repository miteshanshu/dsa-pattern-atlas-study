# Bracket Validation: Trace the Pending State

[String chapter](../05-strings/README.md) | [Repository root](../README.md)

## State notation

Write the stack top first. For input `([]){}`, a state `] )` means `]` must arrive before `)`. A printed space separates entries, not an accepted input symbol. The input String never changes. Read the [pattern](../patterns/bracket-obligation-stack.md) if the meaning of top is unclear.

![Diagram: bracket state](../05-strings/diagrams/bracket-stack-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Input crossed pairs: round open then square open] --> B[Top requires square closer]
 B --> C[Current unit is round closer]
 C --> D[Current does not equal top]
 D --> E[Reject at index 2]
 E --> F[Later square closer cannot repair crossing]
```

</details>

## Accepted input, one position at a time

At index 0, `(` pushes `)`, giving `)`. At index 1, `[` pushes `]`, giving `] )`. At index 2, `]` equals the top, so pop and leave `)`. At index 3, `)` equals the top and leaves empty. At index 4, `{` pushes `}`. At index 5, `}` pops it. End of input plus empty pending state means true. Returning true just because the first primitive group ended would miss an invalid suffix such as `([])}.`. The dot is unsupported too, but the extra close already fails first.

In the array variant, sizes after each position are 1,2,1,0,1,0. At the second opening, slots 0 and 1 hold round and square expected closers. After the square pop, slot 1 may still contain `]`. It is outside `[0,size)`, so it has no semantic meaning. At the curly opening, slot 0 is reused. Clearing popped slots is unnecessary for primitive chars and does not change correctness.

## Crossed pairs expose lost information

For `([)]`, indices 0 and 1 again leave `] )`. At index 2, current `)` differs from required `]`. Return false immediately. If I only track total balance, its values are 1,2,1,0 and the input looks valid. If I keep one total per bracket type, each ends at zero too. The missing fact is that the square bracket was still open when the round bracket closed.

For `)(`, the first close sees empty state. A later opening cannot repair it. For `((`, no prefix fails, but end state still contains two obligations, so the final empty check is essential. An empty library input does no work and ends valid. The checked official adapter treats that empty input as outside its allowed domain.

## Compare with adjacent deletion

For `([]){}`, remove `[]` to get `(){}`, remove `()` to get `{}`, then remove `{}`. Empty remainder proves success. For `([)]`, no adjacent matched pair exists, so the first pass makes no change and the nonempty remainder proves failure. The baseline recognises the same language through reductions, while the stack records the needed reductions online.

Each deletion reduces the input by two, guaranteeing termination, but rescans and suffix shifts can cost quadratic time. Stack scanning touches each unit once. The [code](../05-strings/src/main/java/atlas/strings/BracketValidation.java) and [tests](../05-strings/src/test/java/atlas/strings/BracketValidationTest.java) compare all three implementations rather than treating these two examples as proof.

## A one-type primitive trace

For `(()())(())`, depths before the opening positions are 0,1,1,0,1. The two openings at depth 0 are the outside opens and are not emitted. On closing, first decrement depth. The closings that now leave depth 0 are the outside closes and are not emitted. The first primitive `(()())` yields `()()`. The second `(())` yields `()`. Together the answer is `()()()`.

Why is the test asymmetric? An opening belongs inside when its depth before entry is positive. A closing belongs inside when its depth after exit is positive. Testing both on the same side of the update creates an off-by-one error at every primitive boundary. The [practice implementation](../problem-sets/valid-parentheses-practice.md) keeps this ordering explicit.

Revision questions: what is expected before consuming index 2 of `([)]`? Square closer. What makes `((` fail? Unfinished final state. Why can `()` repeated many times need only shallow deque state? Each pair discharges its opening before the next pair starts. Why can the fixed array still use linear storage? It reserves the whole input length in advance.
