[Queue](../README.md) | [Repository root](../../README.md)

# 1957. Delete Characters to Make Fancy String

## What the problem asks

A fancy string has no three equal letters in a row. Given a string, delete the fewest letters that make it fancy and return the result.

The official contract is at https://leetcode.com/problems/delete-characters-to-make-fancy-string/ and its examples answer `leetcode` for `leeetcode`, `aabaa` for `aaabaaaa`, and `aab` for `aab`.

## Three hints, in order

- Only a run of equal letters can break the rule, and a run is decided by the letters kept so far rather than by the whole string.
- Keep the survivors in one block, and look at its last two cells before appending the next letter.
- Refuse the letter exactly when both of those cells are equal to it, because that is the only way three in a row can appear.

## The solution

```java
    public String makeFancy(String s) {
        StringBuilder kept = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int size = kept.length();
            if (size >= 2 && kept.charAt(size - 1) == c && kept.charAt(size - 2) == c) {
                continue;
            }
            kept.append(c);
        }
        return kept.toString();
    }
```

One pass, one append per kept letter, and no second pass to clean up runs, because a refused letter never becomes part of the block that later letters are compared with.

## What it costs

- One pass over the string.
- Constant work per letter, so linear time.
- At most one character per input character in the block, so linear space.

## What the tests check

- All three official examples.
- An empty string and a single letter.
- Three hundred random strings of up to thirty letters, each compared against a slow loop that deletes the third of a run until none is left.


![Diagram: a block of survivors](../diagrams/rs-solution-1957.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Append the next character"]
 A --> B["Stop at three equal in a row"]
 B --> C["The block is the answer"]
```

</details>
