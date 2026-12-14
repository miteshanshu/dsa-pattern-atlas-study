[Stack](../README.md) | [Repository root](../../README.md)

# 388 Longest Absolute File Path

## What the problem asks

A printed directory tree, with each entry on its own line and tabs counting the depth, and the answer is the length of the longest absolute path that ends in a file. The official statement is at https://leetcode.com/problems/longest-absolute-file-path/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The tabs are the depth, so the path length of an entry depends only on the entry one level up, and that one on its parent. A stack indexed by depth holds each level's path length.

</details>

<details>
<summary>Hint two</summary>

The length of an entry's path is its parent's length plus one for the slash plus the length of its own name, and the root has no slash in front of it.

</details>

<details>
<summary>Hint three</summary>

Only an entry whose name contains a dot is a file, so only those update the answer, and the deepest file's path length is the largest of them.

</details>

## The solution

One pass over the lines, one length per depth.

```java
    public static int lengthLongestPath(String input) {
        String[] lines = input.split("\n", -1);
        int[] path = new int[lines.length + 1];
        int best = 0;
        for (String line : lines) {
            int depth = 0;
            while (depth < line.length() && line.charAt(depth) == '\t') {
                depth++;
            }
            String name = line.substring(depth);
            path[depth + 1] = path[depth] + name.length() + (depth > 0 ? 1 : 0);
            if (name.indexOf('.') >= 0) {
                best = Math.max(best, path[depth + 1]);
            }
        }
        return best;
    }
```

The array is indexed by depth plus one, so the entry at depth d reads the length of the entry at depth d minus one, which is its parent.

## Complexity

One pass over the characters of the input, so the time is the input length and the space is one integer per level.

## Where it goes wrong

- Adding the slash for a root entry, which overcounts every path by one.
- Counting a directory as a candidate, which reports a path that ends in no file.
- Recomputing the parent's length by walking back through the string, which is quadratic.
- Using the line's own length including its tabs, which adds the indentation to the path.
- Resetting the whole stack when the depth drops, which loses the levels that are still open.

![Diagram: A length per depth](../diagrams/dc-solution-388.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count the tabs"]
 A --> B["Keep a path length"]
 B --> C["Only files count"]
```

</details>

