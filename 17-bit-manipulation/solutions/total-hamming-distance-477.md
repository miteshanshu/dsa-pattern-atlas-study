[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 477. Total Hamming Distance

## What the problem asks

An array is given, and the question is the sum of the Hamming distances between every pair of its numbers.

The official contract is at https://leetcode.com/problems/total-hamming-distance/ and its examples answer `6` and `4`.

## Three hints, in order

- For each of the thirty-two positions, count how many numbers have that bit.
- The numbers without the bit are the rest, and every pair of one with one of the rest differs at that position.
- Add the product for each position, which is the total distance.

## The solution

```java
    public static int totalHammingDistance(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("an array is required");
        }
        if (nums.length < 1) {
            return 0;
        }
        int total = 0;
        for (int position = 0; position < 32; position++) {
            int ones = 0;
            for (int value : nums) {
                if ((value & (1 << position)) != 0) {
                    ones++;
                }
            }
            total += ones * (nums.length - ones);
        }
        return total;
    }
```

The pairs are never compared. Each position is counted once, and the ones there pair with the zeros there, so the answer is a sum of thirty-two products rather than a comparison of every pair.

## What it costs

- Thirty-two passes over the array, which is constant per number.
- Two numbers of memory, one for the ones at a position and one for the total.
- Linear in the array and constant in space, which the pairs themselves would not be.

## What the tests check

- Both official examples, which answer 6 and 4.
- One number, two numbers, a single zero, and four numbers whose positions each hold one one.
- A missing array, refused.
- The agreement with every pair compared on five hundred random arrays.

![Diagram: each position, ones times zeros](../diagrams/ct-solution-477.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each position in turn"]
 A --> B["Count the ones there"]
 B --> C["Multiply by the zeros"]
 C --> D["Sum over the positions"]
```

</details>
