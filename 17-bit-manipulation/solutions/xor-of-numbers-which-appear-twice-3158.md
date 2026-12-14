[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 3158. Find the XOR of Numbers Which Appear Twice

## What the problem asks

An array is given where every value appears once or twice, and the question is the XOR of the values that appear twice.

The official contract is at https://leetcode.com/problems/find-the-xor-of-numbers-which-appear-twice/ and its examples answer `1`, `0` and `3`.

## Three hints, in order

- Count how often each value appears.
- Keep the values whose count is two.
- XOR those values together, which is zero when there are none.

## The solution

```java
    public static int duplicateNumbersXOR(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("missing values");
        }
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : nums) {
            counts.merge(value, 1, Integer::sum);
        }
        int running = 0;
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 2) {
                running ^= entry.getKey();
            }
        }
        return running;
    }
```

This is the previous problem's identity read backwards: there the pairs cancelled and the single survived, here the pairs are the ones wanted and the singles are the ones ignored.

## What it costs

- One pass to count and one pass over the distinct values.
- One entry per distinct value.
- Linear in the array, which the constraint of fifty values makes trivial.

## What the tests check

- All three official examples.
- One value, one pair, and two pairs whose XOR is not one of them.
- The agreement with a written-out expectation on five hundred random arrays.

![Diagram: keep the twice-seen values and XOR them](../diagrams/xr-solution-3158.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count values] --> B[Keep those seen twice]
  B --> C[XOR them]
  C --> D[Return the XOR]
```

</details>
