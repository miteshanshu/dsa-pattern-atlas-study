[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 1404. Number of Steps to Reduce a Number in Binary Representation to One

## What the problem asks

A binary number is given as a string, and the question is how many steps reach one, where a step halves an even number and adds one to an odd one.

The official contract is at https://leetcode.com/problems/number-of-steps-to-reduce-a-number-in-binary-representation-to-one/ and its examples answer `6`, `1` and `0`.

## Three hints, in order

- Read the number from its low end, keeping a carry.
- An odd position costs two steps, because the number is made even and then halved.
- A zero position costs one step, and a carry left at the top costs one more.

## The solution

```java
    public static int numSteps(String s) {
        if (s == null || s.isEmpty()) {
            throw new IllegalArgumentException("a binary string is required");
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c != '0' && c != '1') {
                throw new IllegalArgumentException("the string is made of zeros and ones");
            }
        }
        int steps = 0;
        int carry = 0;
        int position = s.length() - 1;
        while (position > 0) {
            int bit = (s.charAt(position) - '0') + carry;
            if (bit == 1) {
                steps += 2;
                carry = 1;
            } else {
                steps += 1;
                carry = bit == 2 ? 1 : 0;
            }
            position--;
        }
        return steps + carry;
    }
```

Adding one to an odd number turns its low bit to zero and carries into the position above, which is why the walk keeps a carry rather than rebuilding the string. An even position is a plain halving, and the carry at the top is the last step of a number that was all ones.

## What it costs

- One pass over the string's characters, so at most five hundred steps for the contract's longest number.
- Two numbers of memory, one for the steps and one for the carry.
- No string is rebuilt, and no number is converted, which is what keeps a five-hundred-digit number inside an int.

## What the tests check

- All three official examples, which answer 6, 1 and 0.
- Two ones, one followed by two zeros, three ones, and one followed by three zeros.
- An empty string, a missing string and a string that is not binary, refused.
- The agreement with a simulated string on five hundred random numbers.

![Diagram: the low bit, an odd number adds one](../diagrams/st-solution-1404.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the low bit"]
 A --> B["An odd number adds one"]
 B --> C["Every step halves"]
```

</details>
