# Solution: Maximum Length of a Concatenated String with Unique Characters (1239)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1239](../diagrams/generate-subsets-solution-1239.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Make a letter mask for each word"] --> B
 B["Mark a word that repeats a letter"] --> C
 C["A call looks at one word"] --> D
 D["Include only if no letter is shared"] --> E
 E["Return the longer total"]
```

</details>

## Problem and contract

[Problem 1239](https://leetcode.com/problems/maximum-length-of-a-concatenated-string-with-unique-characters/) gives an array of strings `arr`. A string is formed by concatenating a subsequence of `arr` that has unique characters. Return the maximum possible length of such a string. Official examples: `["un","iq","ue"]` gives 4, `["cha","r","act","ers"]` gives 6, and a single word of the 26 letters gives 26. Official constraints: `1 <= arr.length <= 16`, `1 <= arr[i].length <= 26`, and lower case letters only.

## Approach

Each word becomes a mask with one bit for each letter it has. A word that repeats a letter is marked unusable, because no string with unique letters can contain it. A call looks at one word. Excluding it is the call for the next word with the same letters used. It may include the word only when the word is usable and its mask shares no bit with the letters used, which is one `AND`. Including adds the length of the word to the call for the next word, with the bits of the word added to the used letters. The call returns the longer of the two. The letters used are passed as a number, so nothing needs to be undone. The depth is at most 17.

## Native code

```java
import java.util.List;

/** Standalone solution: each word becomes a bit mask of its letters, or a mark that it repeats a letter and can never be used. One call looks at one word and either excludes it or includes it when none of its letters is used yet, and the call returns the longest total length from that word on. */
public final class ConcatLength {
    public int longestUnique(List<String> arr) {
        int[] masks = new int[arr.size()];
        for (int i = 0; i < masks.length; i++) {
            int mask = 0;
            for (char c : arr.get(i).toCharArray()) {
                int bit = 1 << (c - 'a');
                if ((mask & bit) != 0) mask = -1;
                if (mask < 0) break;
                mask |= bit;
            }
            masks[i] = mask;
        }
        return best(arr, masks, 0, 0);
    }

    private int best(List<String> arr, int[] masks, int index, int used) {
        if (index == masks.length) return 0;
        int skip = best(arr, masks, index + 1, used);
        if (masks[index] < 0 || (masks[index] & used) != 0) return skip;
        return Math.max(skip, arr.get(index).length() + best(arr, masks, index + 1, used | masks[index]));
    }
}
```

## Complexity

Time O(2^n) in the worst case, which is 131071 calls for 16 words of one different letter each, and fewer when words are refused. The official examples make 13, 22 and 3 calls. Space O(n) for the calls and the masks.

## What was tested

The official examples above, a word that repeats a letter, 16 words of one letter each, and 500 random lists of up to 16 words against a loop over masks of words, in the module tests, plus 10000 random cases from a separate harness (seed 1049). The mask loop shares the idea of choosing a subset of words with the solution, but it is a different method from the recursion, and it checks each subset from scratch.

## Mistakes to avoid

- Forgetting that a word with a repeated letter can never be used.
- Comparing letters with a set for each call, which is slow, when a mask does it in one step.
- Taking the longest word and not the best subset.
- Counting the length of the mask and not the length of the words.
