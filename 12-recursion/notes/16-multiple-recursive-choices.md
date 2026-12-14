# Multiple Recursive Choices

[Recursion](../README.md) | [Repository root](../../README.md)

## A call for a position

Some answers are built one piece at a time, and each piece can be chosen in more than one way. The PDF row is Multiple Recursive Choices and names one technique, Decision Tree Exploration. The decisions form a tree. The root is the empty answer. Each call fills one position, and each choice that the rule allows leads to one child call for the next position. A leaf is a call that has filled every position.

The state of a call is the answer built so far, which here is a word, and the position to fill. The call does four things for each letter of the alphabet, in order. It checks the rule and skips a letter that is not allowed. It adds the letter to the word. It makes one call for the next position. Then it takes the letter off again. A call that finds the word full records a copy and returns. The last step, taking the letter off, is what lets one shared word serve every branch.

The lesson uses the alphabet `abc` and words of length 3 where no two neighbouring letters are equal. There are 12 such words, from `aba` to `cbc`, and the search makes 22 calls. Without the rule there are 27 words and 40 calls. Words of length 2 without the rule give 9 words and 13 calls. A length of 0 gives one empty word and 1 call.

![Diagram: Multiple Recursive Choices](../diagrams/16-multiple-recursive-choices.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A call fills one position"] --> B
 B["Try each letter in order"] --> C
 C["Skip a letter the rule forbids"] --> D
 D["Add the letter, call next position"] --> E
 E["Take the letter off again"] --> F
 F["Full word: record a copy"]
```

</details>

## What the rule does

The rule is checked before the call. A forbidden letter makes no call, so the whole branch below it is never visited. This is pruning. In the lesson the rule removes a third of the choices below the first letter. The calls at depth `d` are `3` at depth 1, then `3 * 2` at depth 2, then `3 * 2 * 2` at depth 3. Added with the root that is `1 + 3 + 6 + 12 = 22`.

## What a call owns

A call owns one position and the promise that it records every allowed completion of the word it was given, in alphabet order, and leaves the word as it found it. It does not own the word. The word is shared, and each call adds one letter and removes it.

## What the calls cost

With `k` letters and no rule, depth `d` has `k` to the power `d` calls, and a search for length `n` makes `1 + k + k^2 + ... + k^n` calls. For 3 letters and length 10 that is 88573 calls and 59049 words. The work is dominated by the number of leaves, since each leaf copies a word of length `n`. The calls waiting at one time are only `n + 1`, so the depth is small even when the answer is large.

## What the task asks

The PDF row names one technique, Decision Tree Exploration. Three questions guide this lesson.

1. What is the state of a call, and which choices does it try?
2. Why must a call take its choice back before it tries the next one?
3. How many calls does the search make, and how deep does it go?

## Where the choices come from

The choices can be letters of an alphabet, as here. In problem 17 they are the letters on one phone key. In problem 282 they are the length of the next number and one of three signs. In problem 257 they are the two children of a node. The shape is the same: loop over the choices, make one call for each, and undo.

## Mistakes worth naming

- Forgetting to take the choice back, so the next branch starts from a dirty word.
- Recording the word itself and not a copy, so every recorded word changes later.
- Checking the rule after the call, which does the work of the branch and then throws it away.
- Looping over the choices of the wrong position.
- Assuming the number of calls is the number of answers. The calls also count the inner nodes.
- Forgetting the empty answer when the length is 0.

## Habits that keep it correct

- Write the state, the choices and the stop rule before the code.
- Check the rule before the call, not inside it.
- Run a length of 0, a length of 1 and a case with no answer by hand.
- Count the calls and compare with the levels of the tree.
- Check the answers against a loop that counts through all words and filters them.

## Questions to answer before moving on

- How many calls does the search make for 2 letters and length 3 without a rule?
- Why does the search for `abc` with no equal neighbours make 22 calls and not 40?
- What happens to the recorded words if the word is not copied?
- Why is the depth only `n + 1` when there are `k^n` words?
- Which line makes the shared word safe for the next branch?

## Where to go next

Read [why the search is correct](../explanations/multiple-recursive-choices-proof.md), the [contract of the classes](../explanations/multiple-recursive-choices-contract.md), and the [comparison with counting and with a queue](../comparisons/multiple-recursive-choices-versus-loop.md). Then follow the [worked ledger](../worked-examples/multiple-recursive-choices-ledger.md) and solve the [practice set](../problem-sets/multiple-recursive-choices-practice.md): 257, 17 and 282. The guide is [Decision Tree Exploration](../../patterns/decision-tree-exploration.md). The previous lesson is [Grid Path Exploration](15-grid-path-exploration.md), where the choices were four directions and the marks stayed. The lessons [Generate Subsets](11-generate-subsets.md) and [Generate Permutations](12-generate-permutations.md) use the same loop with other rules.
