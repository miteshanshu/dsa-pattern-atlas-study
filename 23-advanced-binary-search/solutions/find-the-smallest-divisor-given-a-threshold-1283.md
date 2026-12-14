# 1283. Find the Smallest Divisor Given a Threshold

## The statement

A list of numbers and a budget. One positive divisor is chosen, every element is divided by it and rounded up, and the rounded quotients must add to at most the budget. Return the smallest divisor that stays within it. The official examples are the list one, two, five and nine with a budget of six, which answers five, and the list forty-four, twenty-two, thirty-three, eleven and one with a budget of five, which answers forty-four.

## Hints

At a fixed divisor the rounded-up sum is one pass over the list, and each term can only fall as the divisor rises, so the sum never rises. The divisors that fit therefore form a suffix of the range from one to the largest element, and the first of them is a search.

## The solution

Search the divisors from one to the largest element. Test a middle divisor by adding every element divided by it and rounded up, move down when the sum is within the budget and up when it is not, and stop on the smallest divisor that fits.

The range starts at one because the divisor has to be positive, and ends at the largest element, where every quotient is one and the sum is the length of the list, which is the smallest sum any divisor can reach. A budget below that length has no answer at all, which the row refuses before searching.

## The code

```java
    public static int smallestDivisor(int[] nums, int threshold) {
        if (nums == null || nums.length == 0 || threshold < nums.length) {
            return -1;
        }
        int low = 1;
        int high = 0;
        for (int value : nums) {
            if (value > high) {
                high = value;
            }
        }
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (sumAt(nums, mid) <= threshold) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
```

## What it costs

One test costs the length of the list, and the search runs a logarithmic number of tests over the range from one to the largest element, so the whole answer costs the length times the logarithm of the largest element. The sum is kept in a long.

## Why the sum answers the exact question

The test adds the ceilings the statement asks for, term by term, so a divisor passes exactly when its rounded sum is within the budget. The sum never rises as the divisor rises, so the passing divisors are a suffix and the smallest one is the first the walk accepts.

![Diagram: the divisor search](../diagrams/dv-solution-1283.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The divisor to test] --> B[Add the ceilings]
    B --> C{Sum within budget?}
    C -->|yes| D[Search lower]
    C -->|no| E[Search higher]
    D --> F[The smallest divisor]
    E --> F
```

</details>

## Where to read next

- [The practice route](../problem-sets/dv-practice.md)
- [1201. Ugly Number III](ugly-number-iii-1201.md)
- [Smallest divisor given a threshold](../notes/12-smallest-divisor-given-threshold.md)
- [Chapter 23](../README.md)
