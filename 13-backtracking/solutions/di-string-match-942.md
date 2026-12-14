# 942 DI String Match

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

The input is a string of I and D, at most one hundred thousand characters long. The answer is an arrangement of every number from zero to n where each step goes up on an I and down on a D. Any arrangement that follows the string is accepted.

![Diagram: The two ends answer every step](../diagrams/generate-permutations-solution-942.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Free range 0 to n"] --> B
 B["Read a step"] --> C
 C["I takes the smallest"] --> D
 D["D takes the largest"] --> E
 E["Range gets smaller"] --> F
 F["Last value is what is left"]
```

</details>

## Approach

Keep the free values as one range from the smallest to the largest that are not used yet. An I is answered by the smallest free value, because a smaller value leaves the most room for the next step to be larger. A D is answered by the largest free value, for the same reason in the other direction. After n steps one value is left, and it fills the last slot. No search and no undo are needed: the range shrinks by one on every step.

```java
class Solution { public int[] diStringMatch(String s) { int n = s.length(); int[] out = new int[n + 1]; int lo = 0, hi = n; for (int i = 0; i < n; i++) { out[i] = s.charAt(i) == 'I' ? lo++ : hi--; } out[n] = lo; return out; } }
```

## Cost

One pass over the string, so the work is linear in the length and the memory is the answer itself. At one hundred thousand steps the pass is trivial.

## What the tests check

The three official examples, the one-step cases, a rejected null and a rejected letter that is neither I nor D, and every string up to length twelve checked with the follower that the lesson class carries. The practice page states that the two ends of the free range are the whole method.
