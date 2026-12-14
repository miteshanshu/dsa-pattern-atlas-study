[Stack](../README.md) | [Repository root](../../README.md)

# The matching rule, one closer at a time

## The rule

A closer has to match the most recent opener that is still open. That is the whole rule, and the stack is what makes it a constant time decision: the most recent opener still open is the top.

Two things follow, and both are used by every row of the chapter that matches anything. The first is that a closer cannot be matched with an opener that came after it, because that opener is not on the stack yet. The second is that an opener cannot be closed by a closer that arrives before the openers above it are closed, because those openers are above it on the stack.

![Diagram: A closer must match the top](../diagrams/sm-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A closer must match the top"]
 A --> B["The top is the newest opener"]
 B --> C["Match it and pop"]
 C --> D["Nothing else is reachable"]
```

</details>

## Why counting is not enough

Counting openers and closers answers the question when there is one bracket type, because the only way to fail is to run out of openers or to end with some left. With one type, a string of length n that never goes negative and ends at zero is balanced, and the counter is a proof of it.

With three types the count says nothing about the order. Open round, open square, close round, close square has two openers and two closers, never goes negative, ends at zero, and is not balanced, because the round closer arrives while the square opener is on top.

The stack decides it because it remembers which openers are still open and in what order. That is the whole reason the technique is called matching rather than counting.

## The pass

- Read one character at a time.
- An opener is pushed with its index.
- A closer checks the stack. If the stack is empty, the string has too many closers and the pass stops. If the top is not its partner, the string is in the wrong order and the pass stops. Otherwise the top is popped and the pair is recorded.
- At the end the string is balanced exactly when the stack is empty.

Every character is read once, pushed at most once and popped at most once, so the pass is linear in the length of the string and the stack holds at most as many entries as there are openers.

## What the indices buy

Keeping the index rather than the character costs the same memory and answers more. With indices, the pass can report the matched pairs, and the pairs are the nesting structure: a pair whose indices are inside another pair is nested inside it, and a pair that comes after another pair has finished is beside it.

The compiled matcher records the pairs in the order it closes them, so the list reads from the inside out. Sorting the list by the opening index gives the order the openers appeared, which is the order a nested structure is usually written in.

## Where the rule stops applying

The rule is about brackets because brackets are the case where a closer has exactly one partner. The same shape works for any pair of markers that nest, which is why the same pass answers a document's tags, an expression's parentheses and a program's blocks.

It does not work where a closer has more than one possible partner, as with a wildcard that could be an opener or a closer. That case needs more than one stack or a count of the possible depths, and it is one of this row's practice problems.

## What the tests check

- The lesson balances with four pushes and four pops and its pairs are innermost first.
- A closer of the wrong type stops the pass at its index and reports how many openers were left open.
- A closer with an empty stack stops the pass at the first character.
- Random strings over all six bracket characters agree with a parser on three hundred cases.
- Random balanced strings always balance and always push and pop half the length.
