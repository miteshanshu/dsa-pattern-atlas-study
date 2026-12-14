# The feasible prefix rule

## The rule

At each position, take the smallest letter that still leaves the rest of the string completable. Preference without a feasibility test produces a string that cannot be finished, and a feasibility test without a preference produces some string but not the smallest one.

For the row's problem the test is a window. Suppose r positions remain after the current one. Those positions can contribute as little as r, one per letter, and as much as twenty-six times r, since z is worth twenty-six. So a letter worth v is allowed exactly when the value still to be placed, minus v, lies between r and twenty-six times r.

## Why it gives the smallest string

Two answers that differ first at some position: the one with the smaller letter there is smaller, whatever follows. The rule takes the smallest letter that can still be completed, so no answer with a smaller letter at that position exists, and the rule's own choice can be completed. By induction over positions, the string the rule builds is the smallest completable one.

That argument needs the feasibility test to be exact. If the test accepted a letter that leads to a dead end, the rule would build an unfinished string; if it rejected a letter that could have been completed, the string would not be the smallest.

## Why the window is exact

The smallest sum r positions can hold is r, with every letter at a. The largest is twenty-six times r, with every letter at z. Every value in between is reachable, because one position can be raised from a to z one step at a time while the others stay at a, which walks the sum through every whole number in the range.

So the test is not an approximation: it accepts exactly the letters whose remainder is reachable, which is what the proof above needs.

## Where this rule shows up elsewhere

The same shape answers the other lexicographic construction in this chapter's practice: a smallest subsequence of distinct letters, where the feasibility test is whether the letter being dropped appears again later. The test changes with the problem; the rule does not.

## What the row checks

Every length up to three is compared with an enumeration of every string of that length and value, for every reachable value, and two hundred random longer cases are checked for length, sum and agreement with the right-to-left reading. The row's tests also confirm the built string is never larger than a randomly built feasible one.

![Diagram: the feasible prefix rule](../diagrams/lxc-feasible.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Count the positions still to fill] --> B[Their smallest possible sum]
    B --> C[Their largest possible sum]
    C --> D[A letter is allowed if the rest fits that window]
    D --> E[Take the smallest allowed letter]
```

</details>
