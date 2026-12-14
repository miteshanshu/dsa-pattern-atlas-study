[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the prefix evaluation row

## What these two problems use from the row

This row evaluates a prefix string by walking it from the right with a stack of numbers. The two practice problems keep the same idea in different clothes: one walks a string from the left with a buffer where a key is filled in, and the other walks a string from both ends keeping a range of balances that are still reachable.

Neither problem asks for a prefix expression, so neither takes the row's own question as its practice slot. Each one is here because it uses the direction and the frame idea the row teaches.

## 1807. Evaluate the Bracket Pairs of a String

A string holds bracket pairs, each with a non empty key inside, and a list gives the value of some keys. Replace every key with its value, and every key with no value with a question mark. The pass is left to right with a buffer, and the answer is the rewritten string.

It is the mirror image of this row: a pass that collects a group and then writes one result, where the row collects values from the right and writes one number.

- The official examples give `bobistwoyearsold`, `hi?` and `yesyesyesaaa`.
- The edges are an empty string, a key whose value contains brackets, and text around a key with no value.
- The page is [Evaluate the Bracket Pairs of a String](../solutions/evaluate-the-bracket-pairs-of-a-string-1807.md).

## 2116. Check if a Parentheses String Can Be Valid

A bracket string is given with a lock string: a locked bracket cannot change, an unlocked one may become either bracket. Decide whether the string can be made valid. Two passes keep the lowest and highest balance still reachable, one from the left and one from the right, and the right to left pass is this row's direction of travel.

- The official examples answer `true`, `true`, `false` and `true` for the four pairs given on the page.
- The edges are an odd length, a single locked bracket, and a pair of unlocked brackets that can be closed either way.
- The page is [Check if a Parentheses String Can Be Valid](../solutions/check-if-a-parentheses-string-can-be-valid-2116.md).

![Diagram: what each practice problem keeps](../diagrams/pe-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1807 fills a key"]
 A --> B["2116 reads backwards"]
 B --> C["Both keep one balance"]
```

</details>

