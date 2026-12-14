[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 167. Two Sum II - Input Array Is Sorted

## The statement

Given an array of values sorted in non-decreasing order and a target, return the two positions, counted from one, whose values add to the target. Exactly one answer exists.

## Hints

1. The array is sorted, so the smallest and the largest give the smallest and the largest sums.
2. A sum that is too small can only grow, so the left position moves up; a sum that is too large can only shrink, so the right position moves down.
3. The two positions meet after at most the length of the array in moves, and the answer is found before that.

## The solution

```java
/**
 * 167. Two Sum II - Input Array Is Sorted.
 *
 * <p>The array is sorted, so the smallest and the largest decide: a sum that is too small can only
 * grow by moving the left pointer up, and a sum that is too large can only shrink by moving the
 * right pointer down.</p>
 */
public final class Q167 {

    private Q167() {
    }

    /** The two positions, counted from one, whose values add to the target. */
    public static int[] twoSum(int[] numbers, int target) {
        int low = 0;
        int high = numbers.length - 1;
        while (low < high) {
            int sum = numbers[low] + numbers[high];
            if (sum == target) {
                return new int[] {low + 1, high + 1};
            }
            if (sum < target) {
                low++;
            } else {
                high--;
            }
        }
        return new int[0];
    }
}
```

## What it costs

One comparison per move, and at most the length of the array in moves. The space is two positions, because the array is given.

## On the official examples

- The values two, seven, eleven and fifteen with target nine answer positions one and two.
- The values two, three and four with target six answer positions one and three.
- The values minus one and zero with target minus one answer positions one and two.

## What to watch

- Counting from zero, when the judge counts from one.
- Moving the left position when the sum is too large, which skips the pair.
- Stopping when the positions cross instead of when they meet, which misses the middle pair.

## Where to read next

[1](../solutions/two-sum-1.md) asks the same question on an array with no order.

![Diagram: two pointers on a sorted array](../diagrams/ts-solution-167.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Start at the two ends] --> B[Too small: move the left up]
  B --> C[Too large: move the right down]
  C --> D[Equal: return both positions]
```

</details>
