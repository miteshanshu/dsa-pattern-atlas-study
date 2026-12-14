# Solution: Maximum Score After Splitting a String (1422)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1422: given a string `s` of zeros and ones, return the maximum score after splitting the string into two non-empty substrings, a left substring and a right substring. The score after splitting is the number of zeros in the left substring plus the number of ones in the right substring. Official limits: `2 <= s.length <= 500` and `s` consists of the characters 0 and 1 only.

![Diagram: Solution: Maximum Score After Splitting a String (1422)](../diagrams/suffix-sum-solution-1422.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count the ones in the whole string"] --> B
 B["Move the cut one step right"] --> C
 C["A zero joins the left, a one leaves the right"] --> D
 D["Keep the best score"]
```

</details>

[Editable diagram](../diagrams/suffix-sum-solution-1422.mmd).

## Approach

The ones in the right part are a suffix count of the flag "this character is 1", so `SuffixSum.maxSplitScore` builds those counts and walks the cut from the left with a running count of zeros. The standalone class below does not build the array. It counts the ones once, and each step of the cut either adds a zero to the left or removes a one from the right, so one variable holds the ones on the right. That is the total minus a running left count, which the [comparison page](../comparisons/suffix-sum-versus-prefix-sum.md) explains. The class shows the idea of the suffix cell, but the array is not in it.

## Native code

```java
/** Standalone solution: count the ones once, then walk the cut and update the zeros on the left and the ones on the right. */
public final class ScoreAfterSplit {
    public int maxScore(String s) {
        int onesRight = 0;
        for (int i = 0; i < s.length(); i++) if (s.charAt(i) == '1') onesRight++;
        int zerosLeft = 0, best = 0;
        for (int cut = 1; cut < s.length(); cut++) {
            char c = s.charAt(cut - 1);
            if (c == '0') zerosLeft++;
            else onesRight--;
            best = Math.max(best, zerosLeft + onesRight);
        }
        return best;
    }
}
```

## Complexity

Time O(n) with two passes. Space O(1) for the standalone class. The array form uses O(n) space for the counts. The scores are at most 500, so `int` is enough.

## What was tested

The native class returns 5 on the first official example. The main class returns 5, 5 and 3 on the three official examples. In `SuffixSumPracticeTest` the main class and the standalone class both match the loop oracle on 3000 random strings of length 2 to 15, and a string of length 1 is rejected. A separate harness compares the native class with its own direct loop on 30000 random cases (seed 1023) and printed `ok 30000 seed 1023`. The saved official data has no Java method template, so the method name is my own choice and the class was not run against an online judge.

## Mistakes to avoid

Allowing a cut before position 0 or after the last character, which leaves one part empty. Counting the ones of the whole string for every cut. Forgetting to remove a one from the right when the cut passes it. Counting zeros on the right instead of ones. Starting the best score at a value larger than any real score.

## A dry run on 011101

Official example 1 answers 5. The suffix counts of ones are 4, 4, 3, 2, 1, 1 and 0. The running count of zeros starts at 0.

- Cut before 1: the left is 0, so zeros are 1, and the ones on the right are 4. Score 5.
- Cut before 2: the left gains a 1, so zeros stay 1, and the right has 3 ones. Score 4.
- Cut before 3: zeros 1, ones 2. Score 3.
- Cut before 4: zeros 1, ones 1. Score 2.
- Cut before 5: the left gains a 0, so zeros are 2, and the right has 1 one. Score 3.

The best is 5. On `00111` the best cut is before 2 with 2 zeros and 3 ones, which is 5. On `1111` every cut has no zeros and the right part has 3, 2 or 1 ones, so the best is 3.

## Why a one leaves the right

When the cut moves one step to the right, the character it passes moves from the right part to the left part. If that character is a zero it adds one to the left score. If it is a one it no longer counts on the right, so the right score drops by one. The score of the next cut is the old score changed by exactly that step, and nothing else moves.
