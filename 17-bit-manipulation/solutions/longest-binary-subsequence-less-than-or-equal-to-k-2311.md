[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 2311. Longest Binary Subsequence Less Than or Equal to K

## What the problem asks

A binary string and a positive number are given, and the question is the length of the longest subsequence whose value is at most that number.

The official contract is at https://leetcode.com/problems/longest-binary-subsequence-less-than-or-equal-to-k/ and its examples answer `5` and `6`.

## Three hints, in order

- Count the zeros first, because a leading zero costs nothing and always fits.
- Walk the string from the right, doubling the place each step, and take a one while the value stays at or under the limit.
- Stop as soon as the place passes the limit, because every one to the left would be too big.

## The solution

```java
            }
        }
        if (k < 0) {
            throw new IllegalArgumentException("k is zero or more");
        }
        int zeros = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '0') {
                zeros++;
            }
        }
        int taken = zeros;
        long value = 0;
        long place = 1;
        for (int i = s.length() - 1; i >= 0 && place <= k; i--) {
            if (s.charAt(i) == '1') {
                if (value + place > k) {
                    break;
                }
                value += place;
                taken++;
            }
            place <<= 1;
        }
        return taken;
    }
```

The zeros are taken for free because a zero in front of a number does not change it. The ones are taken from the right because that is where the cheapest ones sit, and the walk stops when a single one would already be too big.

## What it costs

- One pass over the string to count the zeros and one walk from the right.
- One number of memory, and the place is a long so a thousand characters cannot overflow it.
- The subsequence is never built, only its length.

## What the tests check

- Both official examples, which answer 5 and 6.
- An all-zero string, a single one, a trailing one, and a limit that takes everything.
- A missing string, an empty string, a string that is not binary and a negative limit, refused.
- The agreement with every subsequence of a short string on five hundred random cases.

![Diagram: take the ones from the right, stop at k](../diagrams/ct-solution-2311.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take the ones from the right"]
 A --> B["Stop when the value passes k"]
 B --> C["Zeros always count"]
```

</details>
