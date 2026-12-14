[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 744. Find Smallest Letter Greater Than Target

## The statement

Given a sorted array of letters and a target letter, return the smallest letter strictly greater than the target, wrapping to the first letter when there is none.

## Hints

1. The letters are sorted, so the answer is the first letter after the target, which is its successor.
2. A letter equal to the target does not count, so the search must pass every equal letter.
3. When the search runs off the end, the answer wraps to the first letter.

## The solution

```java
public final class Q744 {

    private Q744() {
    }

    /**
     * The smallest letter strictly greater than the target, wrapping to the first when there is none.
     *
     * <p>The letters are sorted, so the question is the successor of the target in the array: the
     * first letter after it. The wrap is the case the tree does not have, where the successor of
     * the largest value is the smallest.</p>
     */
    public static char nextGreatestLetter(char[] letters, char target) {
        int low = 0;
        int high = letters.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (letters[middle] <= target) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return letters[low % letters.length];
    }
}
```

## What it costs

One halving of the array, logarithmic in its length, with constant space.

## On the official examples

- With the letters c, f and j, the target a gives c, and the target c gives f, because a letter equal to the target is not greater.
- With the letters x, x, y and y, the target z wraps to x, because no letter is greater.

## What to watch

- Returning the letter at the position found rather than the letter after it, which answers the target itself.
- Forgetting the wrap, which returns nothing for a target at or above the largest letter.
- Using a linear scan, which costs the length where a halving costs its logarithm.

![Diagram: the successor with a wrap](../diagrams/sc-solution-744.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Halve the letters] --> B[Skip every letter not above the target]
  B --> C[The first letter after it is the answer]
  C --> D[Wrap to the first when there is none]
```

</details>

## Where to read next

[1315](sum-of-nodes-with-even-valued-grandparent-1315.md) uses the ancestors instead of the order.
