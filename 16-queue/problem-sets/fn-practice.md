[Queue](../README.md) | [Repository root](../../README.md)

# Practice: Count, Then Decide

## What the two problems ask

- 2351, First Letter to Appear Twice, gives a string of lowercase letters that is known to contain a repeat, and asks for the letter whose second occurrence comes first.
- 2287, Rearrange Characters to Make Target String, gives a source string and a target word, and asks how many copies of the target can be built from the source's letters.

Both are count problems with an order question hidden in one of them, which is why they sit beside a row about streams.

## Why they belong to this row

- In 2351 the answer is decided the moment a count reaches two, which is the same moment the row's trimming disqualifies a character.
- In 2287 the answer comes from comparing two count tables slot by slot, which is the same array the row keeps.
- Neither needs the input sorted, and both are one pass over the letters.

## How to approach 2351

- Keep one count array of twenty-six slots.
- Walk the string from the left, bumping the slot of each letter.
- The first letter whose count reaches two is the answer, because its second occurrence is by definition the earliest second occurrence so far.
- A string with no repeat has no answer, so refuse it rather than returning a made-up letter.

## How to approach 2287

- Count the letters of the source and the letters of the target in two arrays.
- For every letter the target needs, the number of complete copies that letter allows is the source's count divided by the target's count.
- The answer is the smallest of those shares, because the scarcest needed letter decides how many whole copies exist.
- A needed letter missing from the source gives a share of zero, which makes the whole answer zero.

## What the tests check

- All official examples of both problems.
- A two-letter string for 2351 and a refusal on a string with no repeat.
- A target letter missing from the source, a target longer than the source and an evenly divisible case for 2287.

## What to say about the cost

- 2351 is one pass over the string, so linear in its length, with a fixed array.
- 2287 is one pass over each string plus one pass over the alphabet, so linear in both lengths.
- Neither sorts anything, because the counts already answer the question.


![Diagram: one repeat, one share](../diagrams/fn-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2351 finds the first repeat"]
 A --> B["2287 counts copies"]
 B --> C["Both use a count table"]
```

</details>
