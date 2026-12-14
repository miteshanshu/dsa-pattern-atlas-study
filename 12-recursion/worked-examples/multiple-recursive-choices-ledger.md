# Ledger: the searches of the lesson and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below was computed by running the classes and checked by hand against the rules of the lesson. The demo output is saved in the review evidence of this row.

## The lesson words

- The alphabet `abc`, length 3, no equal neighbours: 12 words, `aba`, `abc`, `aca`, `acb`, `bab`, `bac`, `bca`, `bcb`, `cab`, `cac`, `cba`, `cbc`. The calls are 22, which is `1 + 3 + 6 + 12`.
- The alphabet `abc`, length 2, no rule: `aa`, `ab`, `ac`, `ba`, `bb`, `bc`, `ca`, `cb`, `cc`. The calls are 13, which is `1 + 3 + 9`.
- The alphabet `abc`, length 3, no rule: 27 words and 40 calls, which is `1 + 3 + 9 + 27`.
- The alphabet `ab`, length 0: one empty word and 1 call.
- The alphabet `abc`, length 10, no rule: 59049 words and 88573 calls. With no equal neighbours: 1536 words.

## Problem 257 Binary Tree Paths

The tree `1 2 3 null 5` has 4 nodes: the root 1 with children 2 and 3, and 2 has a right child 5. The leaves are 5 and 3. The search makes 5 calls. The first is for the root. The root makes 2 calls, for 2 and 3. The node 2 makes 2 calls, one for its missing left child, which returns at once, and one for 5. The leaves 5 and 3 make no call. The answer is `1->2->5` and `1->3`. The tree with one node `1` gives `1` and makes 1 call.

## Problem 17 Letter Combinations of a Phone Number

- The digits `23` give 3 letters for the first key and 3 for the second, so 9 words: `ad`, `ae`, `af`, `bd`, `be`, `bf`, `cd`, `ce`, `cf`. The calls are 13, which is `1 + 3 + 9`.
- The digit `2` gives `a`, `b`, `c` with 4 calls.
- The digits `79` have 4 letters on each key, so 16 words and 21 calls.
- The digits `7777` have 256 words and 341 calls, which is `1 + 4 + 16 + 64 + 256`.

## Problem 282 Expression Add Operators

- The string `123` with target 6 has 3 digits and 2 gaps. Each gap can hold nothing, plus, minus or times, so there are `4 * 4 = 16` expressions. The search makes 22 calls and reaches 16 complete expressions. Two reach 6: `1+2+3` and `1*2*3`.
- The string `232` with target 8 also has 16 expressions. Two reach 8: `2*3+2`, which is 6 + 2, and `2+3*2`, which is 2 + 6.
- The string `105` with target 5 has only 13 expressions, because the number `05` has a leading zero and is not tried. The search makes 19 calls. Two reach 5: `1*0+5` and `10-5`.
- The string `00` with target 0 has 3 expressions, `0+0`, `0-0` and `0*0`, since the number `00` is not allowed. The search makes 5 calls and all three reach 0.
- The string `12` with target 3 has 4 expressions and 6 calls, and only `1+2` reaches 3.
- How times works: for `2+3*2` the search has value 5 and last term 3 after `2+3`. Times takes the last term out and puts in the last term times the operand: `5 - 3 + 3 * 2 = 8`. The new last term is 6.
- A string of 10 digits that has no zero has `4^9 = 262144` complete expressions. The search makes 349526 calls for `1234567890`, and for a string of ten zeros it makes 29525 calls and reaches 19683 expressions, which is `3^9`, since each number is one digit.

![Diagram: the ledger](../diagrams/multiple-recursive-choices-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Lesson: 12 words, 22 calls"] --> B
 B["257: 4 nodes, 5 calls"] --> C
 C["17: 9 words, 13 calls"] --> D
 D["282: 16 expressions, 22 calls"]
```

</details>

