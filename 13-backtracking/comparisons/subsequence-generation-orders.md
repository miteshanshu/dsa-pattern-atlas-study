# Three ways to reach the subsequences

[Backtracking](../README.md) | [Repository root](../../README.md)

## The same answers in three shapes

For aba the subsequences are 8 strings and 6 of them are different. Three methods reach them: the decision tree that keeps every answer, a count by the endings of each letter, and a set built from the answers.

![Diagram: the three ways to reach the subsequences](../diagrams/generate-subsequences-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Decision tree keeps answers"] --> B
 B["Two to the n strings"] --> C
 C["Count by endings"] --> D
 D["One pass over the text"] --> E
 E["Answer is the total"] --> F
 F["Set of answers is the check"]
```

</details>

## The decision tree

- One call per position, two branches, the answer kept at the leaf.
- The work is 2 to the n strings, so it is used when the answers are wanted.
- It shows the shape that the later rows of this chapter reuse with a rule at each decision.

## The count by endings

- For each letter, keep how many answers end with it.
- A new character replaces the endings of its own last use with the total plus one, and the total moves by the difference.
- The work is one pass over the text and 26 counters, so it is used when only the number is wanted.

## The set of answers

- Build every answer and put it in a set.
- The work is the same as the tree plus the cost of the set.
- It is the check on the other two, and it is what the oracle of this row uses for short texts.

## Which one to choose

- The answers themselves are needed: the decision tree.
- Only the number of different answers is needed: the count by endings.
- The text is short and the code must be obviously correct: the set.
- The answer must count each set of positions separately: the tree, and the count of 2 to the n.

## The numbers in the lesson

For ab the tree keeps 4 answers in 7 calls with a depth of 2, and for aba it keeps 8 answers in 15 calls with a depth of 3. The distinct count of aba is 6, and the set of answers has 6 non-empty strings.
