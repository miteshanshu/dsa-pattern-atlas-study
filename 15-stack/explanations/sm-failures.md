[Stack](../README.md) | [Repository root](../../README.md)

# The three ways a string fails

## Why the failures are separated

A matcher that answers only yes or no hides the useful part of the answer. The row reports which of three things went wrong and where, because the three have different fixes and because the next row counts them rather than reporting them.

![Diagram: Three ways to fail](../diagrams/sm-failures.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three ways to fail"]
 A --> B["Closer with nothing open"]
 B --> C["Closer of the wrong type"]
 C --> D["Openers left at the end"]
```

</details>

## A closer with nothing open

The stack is empty when a closer arrives, so there is no opener for it to close. The string has more closers than openers, and the first place that becomes visible is the position of the offending closer.

This is the failure that a single counter also catches, because the counter would go negative at the same character.

## A closer of the wrong type

The stack is not empty, but its top is not the partner of the closer. The openers were opened in an order the string cannot close, and the position of the closer and the number of openers left are both reported.

This is the failure that a counter cannot catch, and it is the reason the row exists. Open round, open square, close round fails here with two openers still on the stack, and a counter would have called it fine.

## Openers left at the end

The pass reaches the end of the string with openers still on the stack. The string has more openers than closers, and the number left is how many closers are missing.

The position reported is the length of the string, because there is no character that caused it. The count of openers left is the answer to how many would be needed, which is the question the next row asks directly.

## The fourth case

A balanced string is the case where none of the three happened: no closer met an empty stack, no closer met the wrong top, and nothing was left at the end. The compiled matcher reports it with the verdict balanced, an unmatched count of zero and the depth it reached.

## Why the order of the checks matters

The empty check has to come before the type check, because reading the top of an empty stack is the failure this row's previous lesson warned about. The compiled matcher checks the size first and returns before it touches the top.

The type check has to come before the pop, because a pop on a mismatch would throw away an opener that the string still needs, and the reported unmatched count would be wrong.

## What the tests check

- The lesson string reports balanced with nothing unmatched.
- Open round, open square, close round, close square reports a wrong type at index two with two openers left.
- Open round, open round, close round reports openers left at the end with one left.
- A single closer reports a closer with nothing open at index zero.
- Every reported position is a real index in the string, except the end of the string case.
