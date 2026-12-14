[Backtracking](../README.md) | [Repository root](../../README.md)

# Four ways to cut one text

## The forms

The row is one question asked several ways. The piece walk takes one piece at a time and validates it. The bounded piece walk adds the digit count at the top of every call. The three cut loops choose three cut positions directly and validate the four pieces they make. The two part split of the coordinate problem cuts the digits once and then writes each part as a number with or without a decimal point.

![Diagram: Four ways to cut one text](../diagrams/ip-partition-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One text of digits"] --> B["Take a piece and validate"]
 B --> C["Add the digit count"]
 C --> D["Or choose three cuts"]
 D --> E["Or split once and write numbers"]
```

</details>

## Where they differ

- The piece walk reads the rule once per piece, which is the shape a reader can carry to another problem.
- The bounded piece walk adds one comparison per call and removes whole branches, which is why the twelve digit limit is comfortable.
- The three cut loops never build a partial cut, so they cannot agree with the walk by sharing its state, which is what makes them a useful reference.
- The two part split validates numbers rather than pieces, and its rule is about zeros at the ends, so it keeps the shape and changes the rule.

## What the forms cost

The piece walk costs at most three pieces per call over a tree of depth four, so its work is bounded by the number of legal prefixes. The three cut loops cost a constant number of positions, which is why they are cheap for a text of twelve digits and would not be for a longer one. The two part split costs one pass per cut position times the ways to write each part.

## Which one to reach for

Ask for the pieces when the answer is the set of addresses. Ask for the bound when the text may be long. Use the cut loops when the answer has to be checked without trusting the walk. Use the two part split when the pieces are numbers with a decimal point rather than octets.

## What is not compared here

This page does not compare the walk with a table over prefixes, which can answer how many addresses a text has without listing any. That form belongs to the dynamic programming chapter, and this row keeps to the walk.
