[Stack](../README.md) | [Repository root](../../README.md)

# Balanced Parentheses

## The row and what it asks

This row is the first one that uses the stack for something other than itself. The question is whether a string of brackets is balanced, and the answer is a stack of the openers that have not been closed yet. The source maps the row to a single technique label, Stack Matching.

The rule the row teaches is one sentence long: a closer has to match the most recent opener that is still open. Everything else follows from it. The stack holds the openers, in the order they appeared, so its top is always the newest one, and a closer either matches that top or the string is broken.

What makes the rule worth a lesson is that it is not the same as counting. Counting openers against closers answers the question for a string of one bracket type and gives the wrong answer for three, because a string can have equal counts and still be wrong: the four characters open round, open square, close round, close square have two of each and no valid matching.

![Diagram: Every opener waits for its closer](../diagrams/03-balanced-parentheses.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Every opener waits"]
 A --> B["A closer takes the newest opener"]
 B --> C["The stack holds what is open"]
 C --> D["Empty stack at the end"]
 D --> E["The string is balanced"]
```

</details>

## What the stack holds

The compiled matcher keeps the index of every opener rather than the character. The character is enough to decide whether a closer matches, but the index is what makes the matched pairs available, and the pairs are what the rest of the chapter needs: a pair says which closer belongs to which opener, which is the nesting structure of the string.

A stack of characters would answer the balance question and nothing else. A stack of indices answers it and hands back the structure, at the cost of one int per open opener.

## The three ways a string fails

A pass over the string can stop for three different reasons, and the row keeps them apart because they are different mistakes.

- A closer arrives when the stack is empty. The string has more closers than openers, and the position of the offending closer is the answer to where it went wrong.
- A closer arrives and does not match the top. The openers were opened in the wrong order, which is the failure a counter cannot see.
- The pass ends with openers still on the stack. The string has more openers than closers, and the number left is how many are missing.

A balanced string is the fourth case: no closer arrived with an empty or mismatched stack, and nothing was left at the end.

## The lesson string

The lesson is eight characters: open round, open square, open curly, close curly, close square, close round, open round, close round.

- The three openers are pushed, so the stack holds three indices and the depth reaches three at the middle character.
- The first closer is a curly and the top is a curly, so it matches and pops. The next two closers match the square and the round the same way.
- The last two characters are a fresh pair, pushed and popped on their own.
- The pass ends with an empty stack, so the string is balanced, with four pushes and four pops.
- The pairs come out in closing order, which is innermost first: the curly pair, then the square, then the round, then the flat pair at the end.

That order is worth noticing. A stack hands back the pairs from the inside out, which is exactly the order a nested structure has to be built in.

## Depth is not length

The deepest nesting of a string is the largest number of openers the stack ever holds, and it is a different measurement from the length. Open round, close round, three times over is six characters with a depth of one. Three nested pairs is six characters with a depth of three.

The row measures the depth on the same pass, by taking the largest stack size it saw. A string that does not balance has no depth to report, which the compiled matcher returns as zero rather than as the largest size it reached before the failure.

## What the answer has to keep true

- The lesson balances with four pushes, four pops and a depth of three, and its pairs are innermost first.
- A closer with an empty stack, a closer of the wrong type and openers left at the end are reported as three different verdicts, each with its position.
- Random balanced strings over all three bracket types balance, and their pushes and pops are both half the length.
- Random strings over all six bracket characters agree with a parser that shares no code with the matcher, on three hundred cases.
- The matched pairs and the depth agree with that parser on two hundred random balanced strings each.
- A string with equal counts of openers and closers is not balanced when the order is wrong, which is the case a counter cannot decide.

## Where this goes next

The next row asks how many additions make a string balanced, which is this pass plus a count of what was missing. The rows after that keep the same stack and change the rule about when to pop, which is the shape the rest of the chapter takes.
