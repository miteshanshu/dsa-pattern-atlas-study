[Stack](../README.md) | [Repository root](../../README.md)

# 2030 Smallest K-Length Subsequence With Occurrences of a Letter

## What the problem asks

A string, a length k, a letter and a repetition count, and the answer is the smallest subsequence of exactly k characters in which the letter appears at least that many times. The official statement is at https://leetcode.com/problems/smallest-k-length-subsequence-with-occurrences-of-a-letter/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The row's stack still works, but the budget is no longer only the length. Evicting a character also has to leave enough characters behind to reach k, and enough copies of the letter behind to reach the repetition.

</details>

<details>
<summary>Hint two</summary>

So count the letter first, and keep two running counts: how many characters are still unread and how many of them are the letter. A pop is allowed only while the length left can still fill k and the letters left can still fill the repetition.

</details>

<details>
<summary>Hint three</summary>

After the pass, take the first k characters of the stack, then walk from the right and raise characters to the letter wherever the repetition is still short, which never makes the answer larger than it has to be.

</details>

## The solution

One pass with two budgets, then a top up from the right.

```java
    public static String smallestSubsequence(String s, int k, char letter, int repetition) {
        int n = s.length();
        int[] left = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            left[i] = left[i + 1] + (s.charAt(i) == letter ? 1 : 0);
        }
        StringBuilder stack = new StringBuilder();
        int inStack = 0;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            while (stack.length() > 0 && stack.charAt(stack.length() - 1) > c
                    && stack.length() - 1 + (n - i) >= k
                    && (stack.charAt(stack.length() - 1) != letter || inStack - 1 + left[i] >= repetition)) {
                if (stack.charAt(stack.length() - 1) == letter) {
                    inStack--;
                }
                stack.deleteCharAt(stack.length() - 1);
            }
            if (stack.length() < k) {
                stack.append(c);
                if (c == letter) {
                    inStack++;
                }
            }
        }
        String built = stack.toString();
        int have = 0;
        for (int i = 0; i < built.length(); i++) {
            if (built.charAt(i) == letter) {
                have++;
            }
        }
        if (have < repetition) {
            char[] chars = built.toCharArray();
            for (int i = chars.length - 1; i >= 0 && have < repetition; i--) {
                if (chars[i] != letter) {
                    chars[i] = letter;
                    have++;
                }
            }
            built = new String(chars);
        }
        return built;
    }
```

The top up runs from the right because the last places are the cheapest to raise, and it stops as soon as the count is met.

## Complexity

One pass to count the letter, one pass to build the stack and one pass to top up, so the time is linear in the string and the space is the stack, which is at most the length.

## Where it goes wrong

- Evicting on the length budget alone, which can leave too few letters behind to reach the repetition.
- Counting the letter inside the eviction loop instead of ahead of it, which double counts the current character.
- Topping up from the left, which raises earlier places and makes the answer larger than it has to be.
- Forgetting the trim to k, which returns a longer subsequence.
- Comparing with the letter case sensitively when the input is uppercase.

![Diagram: Count ahead, then pop](../diagrams/kd-solution-2030.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count the letter ahead"]
 A --> B["Pop while it is safe"]
 B --> C["Top up from the right"]
```

</details>

