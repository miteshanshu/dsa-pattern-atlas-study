[Stack](../README.md) | [Repository root](../../README.md)

# 1673 Find the Most Competitive Subsequence

## What the problem asks

An array and a length k, and the answer is the subsequence of that length that is smallest in the first position where two differ. The official statement is at https://leetcode.com/problems/find-the-most-competitive-subsequence/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Comparing two subsequences from the left means an earlier value matters more than every later one, so a large value should be replaced by a smaller one that comes after it whenever the length allows.

</details>

<details>
<summary>Hint two</summary>

That is an increasing stack of chosen values, with a pop for every larger value that a smaller arrival can replace.

</details>

<details>
<summary>Hint three</summary>

The pop is allowed only while enough values remain to still fill k places, so the condition is the number chosen so far plus the values left, compared with k.

</details>

## The solution

The pass keeps the chosen values in a fixed size array with a size. It pops larger values while enough values remain to fill the subsequence, then appends the arrival if there is still room.

```java
    public static int[] mostCompetitive(int[] nums, int k) {
        int n = nums.length;
        int[] chosen = new int[k];
        int size = 0;
        for (int i = 0; i < n; i++) {
            while (size > 0 && chosen[size - 1] > nums[i] && size + (n - i) > k) {
                size--;
            }
            if (size < k) {
                chosen[size] = nums[i];
                size++;
            }
        }
        return chosen;
    }
```

The remaining-values condition is what keeps the answer exactly k long, and it is the only part of the code that this row's own pass does not need.

## Complexity

One push and at most one pop per position, so the time is the length of the array and the space is k.

## Where it goes wrong

- Popping without the remaining-values condition, which produces a subsequence shorter than k.
- Using greater than or equal, which pops an equal value and can change the answer for no gain.
- Appending after the size reaches k, which overwrites the answer.
- Comparing the whole array instead of the stack top, which is quadratic and unnecessary.
- Sorting the array and taking the smallest k, which loses the order the statement compares.

![Diagram: Keep a stack of choices](../diagrams/ns-solution-1673.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep a stack of choices"]
 A --> B["A smaller value replaces a larger"]
 B --> C["Only while enough remain"]
 C --> D["Stop at the asked length"]
```

</details>

