# 1898. Maximum Number of Removable Characters

![Diagram: the last k that still matches](../diagrams/ltf-solution-1898.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Mark the first k removable positions"] --> B["Walk the string and match the pattern"]
 B --> C["More removals only hurt"]
 C --> D["Take the last k that still matches"]
```

</details>

## The statement

Two strings s and p, where p is a subsequence of s, and a list of distinct indices of s. Removing the first k listed characters must still leave p as a subsequence of s. Return the largest k that works.

## Hints

1. Removing more characters cannot make the pattern easier to find, so the working k values are a prefix.
2. The candidates are the counts nought to the length of the list inclusive.
3. One test marks the first k positions, then walks the string once and matches the pattern greedily.

## The solution

```java
    public static int maximumRemovals(String s, String p, int[] removable) {
        return LastTrue.lastTrue(0, removable.length, k -> keeps(s, p, removable, k));
    }
```

The test marks a boolean for each removed position, then walks the string in order and advances in the pattern whenever the current character matches and was not removed. The pattern is still a subsequence exactly when every character of it was matched.

## What it costs

Each test costs the length of the string plus the number of removals to mark, and the walk runs the logarithm of the list length times. Marking into a fresh boolean array per test keeps the tests independent, which is what makes the predicate safe to call in any order.

## Why the sentinel matters here

If every removal still leaves the pattern, the answer is the whole list, which is the top of the range and a real answer. If no removal is possible, the answer is nought, which is the bottom. The last-true walk reports the top correctly because the candidate range includes the length of the list, and it would report the sentinel below the bottom only if the range started above nought.

## Where to read next

- [The practice route](../problem-sets/ltf-practice.md)
- [The mirror of the other row](../explanations/ltf-mirror.md)
- [Chapter 23](../README.md)
