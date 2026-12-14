[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 318. Maximum Product of Word Lengths

## What the problem asks

An array of words is given, and the question is the largest product of two lengths where the two words share no letter.

The official contract is at https://leetcode.com/problems/maximum-product-of-word-lengths/ and its examples answer `16`, `4` and `0`.

## Three hints, in order

- A word's letters are a set, and a set of twenty-six letters is a mask.
- Two words share no letter exactly when the and of their masks is zero.
- Compare every pair of masks and keep the largest product of lengths.

## The solution

```java
    public static int maxProduct(String[] words) {
        if (words == null) {
            throw new IllegalArgumentException("missing words");
        }
        if (words.length == 0) {
            throw new IllegalArgumentException("empty words");
        }
        int[] masks = new int[words.length];
        for (int i = 0; i < words.length; i++) {
            if (words[i] == null || words[i].isEmpty()) {
                throw new IllegalArgumentException("empty word at " + i);
            }
            int mask = 0;
            for (int j = 0; j < words[i].length(); j++) {
                char c = words[i].charAt(j);
                if (c < 'a' || c > 'z') {
                    throw new IllegalArgumentException("not a lower-case letter: " + c);
                }
                mask |= 1 << (c - 'a');
            }
            masks[i] = mask;
        }
        int best = 0;
        for (int i = 0; i < words.length; i++) {
            for (int j = i + 1; j < words.length; j++) {
                if ((masks[i] & masks[j]) == 0) {
                    best = Math.max(best, words[i].length() * words[j].length());
                }
            }
        }
        return best;
    }
```

Building the masks costs one pass over the letters. The pair loop then compares numbers instead of letters, which is why the masks are worth building: a shared-letter test becomes one and.

## What it costs

- One pass over the letters to build the masks, then every pair of words.
- One mask per word.
- Quadratic in the number of words, and constant per pair.

## What the tests check

- All three official examples, one word, two disjoint letters, and a repeated letter.
- The agreement with comparing every pair letter by letter on five hundred random word arrays.
- A missing array, an empty array, an empty word and an upper-case letter, all refused.

![Diagram: a mask per word, then disjoint pairs](../diagrams/mk-solution-318.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Words] --> B[A mask of letters per word]
  B --> C[Compare every pair of masks]
  C --> D[Keep the pair with no shared bit]
  D --> E[Largest product of lengths]
```

</details>
