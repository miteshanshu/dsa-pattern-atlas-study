[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 409. Longest Palindrome

Easy. The length of the longest palindrome that can be built from the letters of a text, where the letters may be placed in any order. Upper case and lower case count as different letters.

## The solution

A palindrome reads the same both ways, so every letter that is used twice, once on each side, is free of charge, and at most one letter may sit in the middle. That gives the answer in two passes: count the letters, then add the even part of every count and one more if any count is odd.

For the published example abccccdd the counts are four c, two d, one a and one b. The even parts give four plus two, and the single a gives one more, so the answer is seven, which is the palindrome dccaccd.

## What it costs

One pass over the text to count, one pass over the counters, so the work is linear in the length of the text and the memory is one array of counters. The published limit is two thousand letters, and the array of one hundred and twenty eight entries covers every upper case and lower case letter.

## How it relates to the row

This is the row's palindrome test with the walk taken out. A piece of the row is fixed in place, so it has to be read from both ends; here the letters may be rearranged, so only how many of each letter there are matters. The honest reading is that the row's cut has no work to do on this problem.

![Diagram: Longest palindrome](../diagrams/palindrome-partition-solution-409.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count every letter"] --> B["Keep the even part"]
 B --> C["Note an odd count"]
 C --> D["Add one for the middle"]
```

</details>

## The accepted source

```java
class Solution {
    public int longestPalindrome(String s) {
        int[] counts = new int[128];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i)]++;
        }
        int total = 0;
        boolean odd = false;
        for (int count : counts) {
            total += count - (count % 2);
            if (count % 2 == 1) {
                odd = true;
            }
        }
        return total + (odd ? 1 : 0);
    }
}
```
