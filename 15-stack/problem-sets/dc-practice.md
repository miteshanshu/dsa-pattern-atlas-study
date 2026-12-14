[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the decode string row

## What the row already holds

The row's own question is the decoded string, and both routes for it are complete here, so no practice slot is spent on the plain version. The two picks parse two other inputs left to right with the same frame idea, one a printed directory tree and one a snippet of tags.

## Pick one: 388 Longest Absolute File Path, Medium

A printed directory tree, with tabs for depth and newlines between entries, and the answer is the length of the longest absolute path of a file. The official examples are the tree with dir, subdir1, subdir2 and a file.ext answering twenty, the larger tree with two levels and two files answering thirty two, and a single letter answering zero. The official statement is at https://leetcode.com/problems/longest-absolute-file-path/ and the method name lengthLongestPath follows the official template.

The lesson is the row's frame idea with the frames reduced to lengths. Each line's depth says how many frames to keep, and the length of the path to that entry is the parent's length plus the name plus one slash, so the stack holds one number per depth instead of a count and a string.

## Pick two: 591 Tag Validator, Hard

A snippet of tags and CDATA, and the answer is whether it is one valid closed tag. The official examples are a DIV holding text and a CDATA block answering true, a DIV holding text with brackets and a CDATA block answering true, and two tags that cross answering false. The official statement is at https://leetcode.com/problems/tag-validator/ and the method name isValid follows the official template.

The lesson is the row's stack of open brackets with names attached. A start tag pushes its name, an end tag must match the name on top, and the CDATA block is the one place where a bracket is text rather than structure.

## How the two fit the row

- 388 reads a depth per line and keeps a running length, which is the row's frame with only the number kept.
- 591 pushes and pops names instead of counts, which is the row's stack with the repetition removed and a match added.
- Neither is the row's own question, and each page says plainly which part of the row it uses.

## What to do

1. Walk 388 on the second official example and write the path length kept for each depth.
2. Say why only an entry with a dot in its name can be the answer.
3. Walk 591 on the third official example and write the stack after each tag.
4. Say why a CDATA block has to be skipped as text before the brackets inside it are read.

![Diagram: Two parsers](../diagrams/dc-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["388 counts a depth"]
 A --> B["591 checks a tag"]
 B --> C["Both parse in order"]
```

</details>

