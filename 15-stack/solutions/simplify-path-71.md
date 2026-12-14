[Stack](../README.md) | [Repository root](../../README.md)

# 71 Simplify Path

## What the problem asks

An absolute Unix path, and the canonical path with single slashes, no trailing slash except at the root, and no periods that mean the current or parent directory. A single period means the current directory, a double period means the parent, and a run of three or more periods is an ordinary name. The official statement is at https://leetcode.com/problems/simplify-path/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Split the path on slashes and you have the segments, with empty ones where the path had doubled or trailing slashes.

</details>

<details>
<summary>Hint two</summary>

A real name is kept, a single period is dropped, and a double period removes the name before it, which is the last name kept.

</details>

<details>
<summary>Hint three</summary>

The last name kept is the top of a stack, so the whole problem is one pass with a stack of names and a join at the end.

</details>

## The solution

Split the path on slashes. An empty segment and a single period are skipped. A double period pops the stack if it is not empty, and does nothing at the root, which is what makes the parent of the root the root. Everything else is pushed.

Joining the stack from the bottom to the top with a slash in front of each name gives the canonical path, and an empty stack gives the root. The stack holds names rather than characters, which is why the answer cannot contain a doubled slash: the join puts exactly one slash between segments.

![Diagram: A stack of path segments](../diagrams/st-solution-71.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Split on slashes"]
 A --> B["A name is pushed"]
 B --> C["A double period pops"]
 C --> D["Join the stack back"]
```

</details>

## Complexity

One pass over the path and one push or pop per segment, so the time is the length of the path and the space is the number of segments kept. Splitting allocates the segments, which is linear in the path.

## Where it goes wrong

- Treating a run of three or more periods as a parent reference, when it is an ordinary name.
- Popping on a double period when the stack is empty, which fails at the root where the parent is the root itself.
- Keeping the empty segments from doubled slashes, which puts doubled slashes in the answer.
- Appending a trailing slash, which the canonical form forbids except at the root.
- Building the answer with string concatenation inside the loop, which is quadratic where a stack and one join is linear.
