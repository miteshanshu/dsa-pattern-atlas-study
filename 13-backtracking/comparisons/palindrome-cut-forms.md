[Backtracking](../README.md) | [Repository root](../../README.md)

# Four ways to answer one text

## The forms

The row is one walk asked several ways. The listing form keeps the cuts. The count form keeps how many there are. The fewest cuts form keeps the smallest number of cuts over the cuts found. The mask reference tries every set of cut positions as one integer and checks each piece with a two pointer read.

The first three share one tree: the same pieces, the same order, the same refusals. Only what is kept differs.

![Diagram: One walk, four answers](../diagrams/palindrome-partition-cut-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One walk over the text"] --> B["Keep the cuts"]
 B --> C["Keep the count"]
 C --> D["Keep the fewest cuts"]
 D --> E["Or try every cut mask"]
 E --> F["Same pieces, same order"]
```

</details>

## Where they differ

- The listing form copies a list for every cut, so its memory grows with the answers and not only with the text.
- The count form can drop the list entirely and add one number at each leaf, so it is the cheapest of the three.
- The fewest cuts form keeps one number and compares it at every leaf, so it does not need the cuts either.
- The mask reference reads the text from the outside, one mask per set of cut positions, so it never builds a partial cut and cannot agree with the walk by sharing its code.

## What the forms cost

The work of the walk is the number of pieces examined, which is decided by the text and not by what is kept. The reference costs one pass over every mask, so a text of n letters costs two to the n minus one masks and a check of the pieces of each. That is why the reference is kept to fourteen letters and the tests use short texts.

## Which one to reach for

Ask for the cuts when the pieces are the answer. Ask for the count when only the number matters, and ask for the fewest cuts when the answer is how finely the text has to be split. Use the mask when the text is short and the answer has to be checked without trusting the walk.

## What is not compared here

This page does not compare the walk with the table form of the change question, which asks how many characters must be changed so that the text splits into a given number of palindromes. That form is on the practice page, and it does not list cuts at all.
