[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 1. Two Sum

## The statement

Given an array of values and a target, return the two indices whose values add to the target. Exactly one answer exists, and one value may not be used twice.

## Hints

1. Without an order there is no side to move, so the answer has to be remembered rather than searched for.
2. Each value asks whether the value that would complete the pair has already been read.
3. A map from value to index answers that question in one lookup, and the index is what the judge wants.

## The solution

```java
/**
 * 1. Two Sum.
 *
 * <p>The array is not sorted, so the order cannot be used. Each value asks whether the value that
 * would complete the pair has already been read, which a map of the values seen answers in one
 * lookup.</p>
 */
public final class Q1 {

    private Q1() {
    }

    /** The two positions, counted from zero, whose values add to the target. */
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer other = seen.get(target - nums[i]);
            if (other != null) {
                return new int[] {other, i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }
}
```

## What it costs

One lookup and at most one store per value, so the time is the length of the array and the space is the values read.

## On the official examples

- The values two, seven, eleven and fifteen with target nine answer indices zero and one.
- The values three, two and four with target six answer indices one and two.
- The values three and three with target six answer indices zero and one.

## What to watch

- Storing the value before asking, which pairs a value with itself.
- Returning the values instead of their indices.
- Replacing the first index of a repeated value, which answers with the later pair.

## Where to read next

[167](../solutions/two-sum-ii-input-array-is-sorted-167.md) is the same question with an order that makes the search cheaper.

![Diagram: the map answers the complement](../diagrams/ts-solution-1.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read a value] --> B[Look for the target minus it]
  B --> C[Found: return both indices]
  C --> D[Not found: store the value and go on]
```

</details>
