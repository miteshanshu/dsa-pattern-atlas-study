[Stack](../README.md) | [Repository root](../../README.md)

# 1963 Minimum Number of Swaps to Make the String Balanced

## What the problem asks

A string of square brackets with equal numbers of openers and closers, and the answer is the fewest swaps of two positions that balance it. The official statement is at https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-string-balanced/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A swap can move any opener to any position, so the totals never change and the only thing that matters is how many closers arrive with nothing open.

</details>

<details>
<summary>Hint two</summary>

One swap fixes two of those closers at once: the opener that moves to the front leaves its own place at the end for a closer.

</details>

<details>
<summary>Hint three</summary>

So the answer is the count of unmatched closers divided by two and rounded up.

</details>

## The solution

The pass keeps an open count. An opener adds one, a closer with an opener open takes one, and a closer with nothing open is counted as unmatched. The answer is that count halved upward.

```java
    public static int minSwaps(String s) {
        int open = 0;
        int unmatched = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '[') {
                open++;
            } else if (open > 0) {
                open--;
            } else {
                unmatched++;
            }
        }
        return (unmatched + 1) / 2;
    }
```

The rounding up is what the two character example shows: one unmatched closer still needs one swap, because a swap has to move an opener in front of it and the string has an opener to spare.

## Complexity

One pass and two integers, so the time is the length of the string and the space is constant.

## Where it goes wrong

- Counting every closer instead of the unmatched ones, which counts the matched ones too.
- Halving downward, which reports one swap too few when the count is odd.
- Simulating the swaps, which is quadratic and not needed for a count.
- Assuming the swap has to be between neighbours, which is a different and harder question.
- Adding a repair for the totals, which the statement has already guaranteed.

![Diagram: One swap fixes two](../diagrams/bc-solution-1963.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count unmatched closers"]
 A --> B["One swap fixes two"]
 B --> C["Half, rounded up"]
```

</details>
