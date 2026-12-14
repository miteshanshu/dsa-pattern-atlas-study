[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 2206. Divide Array Into Equal Pairs

Easy. A list of two times n numbers has to be split into n pairs, each pair holding two equal numbers. The question is whether such a split exists.

## The examples

- Three, two, three, two, two, two answers true: the pairs are two and two, three and three, and two and two.
- One, two, three, four answers false: no value repeats, so no pair can be made.

## The solution

Count how many times each value appears. A value can only be paired with itself, so a value that appears an odd number of times has one copy left over and the answer is false. If every value appears an even number of times, pair the copies of each value among themselves and the answer is true.

## What it costs

One pass over the list to count, and one pass over the values to check the counts. The values are bounded by five hundred, so the second pass is a fixed five hundred steps and the memory is a fixed array of five hundred counters.

## How it relates to the row

The row asks whether a list splits into k groups of equal sum. This problem asks whether it splits into pairs of equal value, which is the same question with the groups fixed at size two and the numbers forced to match. It is the smallest form of the pattern and it needs no bucket and no undo, which is why the practice page calls its fit weak.

![Diagram: Pairs by counting](../diagrams/bucket-assignment-solution-2206.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count each value"] --> B["Any count odd"]
 B --> C["Odd count: false"]
 C --> D["All even: no odd found"]
 D --> E["Answer true"]
```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

A pair holds two equal numbers, so a value can never be paired with a different value. Ask what that says about how often each value must appear.

</details>

<details>
<summary>Hint 2</summary>

Count the values before you decide anything. The list is short enough that a fixed array of counters is enough, and the values are at most five hundred.

</details>

<details>
<summary>Hint 3</summary>

One odd count is enough to answer false, and you do not need to build the pairs to answer true.

</details>

## The accepted source

The class is kept in the chapter at native/divide-array-into-equal-pairs/EqualPairs.java, and the judge adapter is judge/divide-array-into-equal-pairs/Solution.java.

```java
class Solution {
    public boolean divideArray(int[] nums) {
        int[] count = new int[501];
        for (int value : nums) {
            count[value]++;
        }
        for (int value = 1; value < count.length; value++) {
            if (count[value] % 2 != 0) {
                return false;
            }
        }
        return true;
    }
}
```
