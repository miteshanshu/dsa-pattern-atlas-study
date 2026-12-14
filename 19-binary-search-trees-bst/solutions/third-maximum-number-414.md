[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 414. Third Maximum Number

## The statement

Given an array, return its third largest distinct value, or its largest value when there are fewer than three distinct values.

## Hints

1. Only three values can ever matter: the largest, the largest below it, and the largest below that.
2. Each of them is the predecessor of the one before, so keep three slots and shift them when a new value arrives.
3. A repeated value is not a new step, so a value equal to a slot is skipped.

## The solution

```java
public final class Q414 {

    private Q414() {
    }

    /**
     * The third distinct maximum, or the largest value when there are fewer than three.
     *
     * <p>Each of the three values is the predecessor of the one before it: the largest, then the
     * largest below it, then the largest below that. Keeping three slots and shifting them is the
     * array form of taking a predecessor twice.</p>
     */
    public static int thirdMax(int[] nums) {
        Long first = null;
        Long second = null;
        Long third = null;
        for (int value : nums) {
            long current = value;
            if ((first != null && current == first) || (second != null && current == second)
                    || (third != null && current == third)) {
                continue;
            }
            if (first == null || current > first) {
                third = second;
                second = first;
                first = current;
            } else if (second == null || current > second) {
                third = second;
                second = current;
            } else if (third == null || current > third) {
                third = current;
            }
        }
        if (third == null) {
            return (int) (long) first;
        }
        return (int) (long) third;
    }
}
```

## What it costs

One pass over the array with three slots, so the time is linear and the space is constant.

## On the official examples

- The values three, two and one give one, which is the third distinct maximum.
- The values one and two give two, because there is no third distinct value.
- The values two, two, three and one give one, because the repeated two is not a new step.

## What to watch

- Sorting the array, which costs a logarithm more than one pass for three values.
- Treating the third distinct value as the third element, which fails when values repeat.
- Returning zero or a sentinel when there are fewer than three values, instead of the largest.

![Diagram: the chain from the top](../diagrams/pd-solution-414.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep the largest value] --> B[Keep the largest below it]
  B --> C[Keep the largest below that]
  C --> D[A repeat is not a new step]
  D --> E[Fewer than three means the largest]
```

</details>

## Where to read next

[1475](final-prices-with-a-special-discount-in-a-shop-1475.md) asks the same relation along a sequence.
