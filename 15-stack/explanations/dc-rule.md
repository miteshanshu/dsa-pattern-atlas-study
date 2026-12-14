[Stack](../README.md) | [Repository root](../../README.md)

# The rule that repeats a frame

## The invariant

The stack holds one frame per open bracket, and each frame is the count that bracket carries and the part of the answer that was read before the bracket opened. The text read inside the bracket is never mixed with the text outside it, because the outside part is waiting on the stack.

## The loop

For each character:

- A digit extends the running count, ten times the old value plus the digit.
- An opening bracket pushes the count with the part read so far, clears both, and counts a push.
- A closing bracket pops the frame, appends the inside repeated that many times to the waiting part, and counts a pop.
- Anything else is literal text and is appended to the inside.

## Why the count has to be saved, not consumed

The count belongs to the bracket that follows it, and the bracket's contents have their own counts. Saving the count with the part is what lets a nested bracket work: the outer count waits on the stack while the inner one is applied.

## Why the part is saved as well

The inside of a bracket has to be a separate string, because it is the unit that gets repeated. Saving the outer part on the stack means the inner text can be built from nothing, repeated once, and then appended to the outer text exactly once.

## Why the closing bracket is the only place work happens

Everything before the closing bracket is either a count or text. The repetition is the one operation that needs both the count and the inside, and the closing bracket is the first moment both exist.

## Why the work is linear

Every character is read once and appended at most once to the part it belongs to, and each frame is pushed and popped once. A naive route that rebuilds the string for every innermost bracket copies the text again for each bracket, which is why its reads grow with the number of brackets.

## What the rule cannot do

It does not validate the encoding. An unmatched bracket, a count without a bracket or a bracket without a count all decode to something here, and a question that needs to reject them has to check the shape before repeating anything.

![Diagram: Three steps per frame](../diagrams/dc-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read a digit, build the count"]
 A --> B["A bracket saves the part"]
 B --> C["A closing repeats and returns"]
```

</details>

