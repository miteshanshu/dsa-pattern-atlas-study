[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the trapping rain water row

## What the row already holds

The row's own question is the water between bars, and all three routes for it are complete here, so no practice slot is spent on the plain version. The two picks read two sides of a sequence, which is what the stack and the pointers do here.

## Pick one: 456 132 Pattern, Medium

An array of integers, and the answer is whether some three positions in order hold a smaller value, then a larger one, then a middle one between them. The official examples are one, two, three, four answering false, three, one, four, two answering true through the pattern one, four, two, and minus one, three, two, zero answering true three times over. The official statement is at https://leetcode.com/problems/132-pattern/ and the method name find132pattern follows the official template.

The lesson is the row's stack read from the right: walking backwards, the decreasing stack keeps the candidates for the middle value, and the largest value ever popped is the best third, so a later value below it completes the pattern. The depth that the row measures becomes the gap between the third and the middle.

## Pick two: 948 Bag of Tokens, Medium

A bag of tokens and a starting power, and the answer is the best score after playing any number of tokens face up for a score or face down for power. The official examples are a single token of one hundred with fifty power answering zero, and tokens of two hundred and one hundred with one hundred and fifty power answering one. The official statement is at https://leetcode.com/problems/bag-of-tokens/ and the method name bagOfTokensScore follows the official template.

The lesson is the row's two pointers: after sorting, the cheapest token is the one to spend face up and the dearest is the one to turn face down, so the two ends are the only moves worth making and the pointers walk toward each other.

## How the two fit the row

- 456 needs the middle value bounded on both sides, which is the row's floor bounded by two walls, with the walls on the other side of the read.
- 948 needs the two ends settled in order, which is the row's pointer walk with a score instead of water.
- Neither is the row's own question, and each page says plainly which part of the row it uses.

## What to do

1. Walk 456 on the third official example and write the stack after each step from the right.
2. Say why the largest popped value is the best third, and not the smallest.
3. Walk 948 on the second official example and write the power and score after each move.
4. Say why spending the cheapest token face up is never worse than spending a dearer one.

![Diagram: 456 finds a middle](../diagrams/tr-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["456 finds a middle"]
 A --> B["948 spends two ends"]
 B --> C["Both read two sides"]
```

</details>

