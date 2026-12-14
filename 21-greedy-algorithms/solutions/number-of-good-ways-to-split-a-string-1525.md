# 1525. Number of Good Ways to Split a String

## The statement

Given a string, count the splits into a non-empty left part and a non-empty right part where both sides have the same number of distinct characters.

## Hints

1. Count the distinct characters on the right before any cut is made.
2. Move the cut one position at a time, adding the character to the left side and taking it out of the right side when it was its last one there.
3. Count the cuts where the two counts are equal.

## The solution

```java
    /** How many splits have equal distinct counts on both sides. */
    public static int numSplits(String s) {
        int[] right = new int[26];
        int rightCount = 0;
        for (int i = 0; i < s.length(); i++) {
            if (right[s.charAt(i) - 'a']++ == 0) {
                rightCount++;
            }
        }
        int[] left = new int[26];
        int leftCount = 0;
        int splits = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            int c = s.charAt(i) - 'a';
            if (left[c]++ == 0) {
                leftCount++;
            }
            if (--right[c] == 0) {
                rightCount--;
            }
            if (leftCount == rightCount) {
                splits++;
            }
        }
        return splits;
    }
```

## What it costs

Two passes and two tables of twenty-six counters, so the time is linear and the extra space is constant.

## On the official examples

- aacaba has two good splits.
- abcd has one, at the first position, where both sides have one distinct character.

## Why a character leaves the right side once

A character contributes to the right side until its last occurrence there has been passed, so the right count drops exactly once per character. That is the same last-occurrence bookkeeping the row uses to decide where a part must end.

![Diagram: counting good splits](../diagrams/plb-solution-1525.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Count distinct on the right] --> B[Move the cut one step]
    B --> C[Add the character to the left]
    C --> D[Drop it from the right when it was its last]
    D --> E[Count equal counts]
```

</details>
