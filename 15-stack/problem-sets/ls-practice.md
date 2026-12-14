[Stack](../README.md) | [Repository root](../../README.md)

# Practice for push, pop and peek

## What the row already holds

The row's own subject is the three calls, so no practice slot goes to a problem that only demonstrates them. Both picks below need a stack whose top is the only thing they look at, and both are solved with a single left to right pass that decides between a push and a pop.

## Pick one: 2390 Removing Stars From a String, Medium

A string of lowercase letters and stars. A star removes the closest letter to its left along with itself, and the answer is the string after every star has been used. The input is promised to make every star possible.

The official examples are leet followed by two stars, cod, a star and e, which gives lecoe, and erase followed by five stars, which gives the empty string.

The lesson is that the closest letter to the left is the top of a stack of the letters kept so far. A letter is pushed, and a star pops. The letters that are still on the stack at the end are the answer, in the order they were pushed.

The official statement is at https://leetcode.com/problems/removing-stars-from-a-string/ and the method name removeStars follows the official template.

## Pick two: 1544 Make The String Great, Easy

A string of lower and upper case letters. Two neighbours that are the same letter in different cases make the string bad, and they are removed, which can bring two new neighbours together and remove them too. The answer is what is left when nothing more can be removed.

The official examples are leEeetcode, which gives leetcode, abBAcC, which gives the empty string, and s, which gives s.

The lesson is the same stack with a different rule for the pop: compare the arriving letter with the top, and pop instead of pushing when the two are the same letter in different cases. The comparison is one peek, and the removal is one pop, which is exactly the pair this row is about.

The official statement is at https://leetcode.com/problems/make-the-string-great/ and the method name makeGood follows the official template.

![Diagram: Two problems that use the three calls](../diagrams/ls-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2390 stars remove a letter"]
 A --> B["1544 neighbours cancel"]
 B --> C["Both keep a stack of what survives"]
```

</details>

## How the two fit the row

Neither problem builds a stack, and both are a loop over the input with a push and a pop. 2390 pops on every star and pushes on every letter. 1544 peeks at the top before deciding whether the arriving letter is pushed or the top is popped.

That is the shape every later row of the chapter takes: one pass, one stack, and a rule about when the pop happens. The rule changes from row to row, and the three calls do not.

## What to do

1. Write 2390 with a stack of characters and check both official examples by hand before running anything.
2. Write 1544 with a peek, a comparison of the two letters' distance, and a pop, then check the three official examples.
3. Change 1544 to pop without the peek, by comparing with the last character of the answer as it is built, and say which version reads the top twice.
4. Feed both a string that empties the stack and say what the answer is and why the pop is safe there.
