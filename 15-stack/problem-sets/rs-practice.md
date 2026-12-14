[Stack](../README.md) | [Repository root](../../README.md)

# Practice: Two Problems That Only Reach the Top

## How these were chosen

Both problems are free on LeetCode, neither had been used in either repository, and both depend on the same limitation this row works around: a stack can see its top and nothing else, so a removal is always of the most recent thing kept.

Neither problem needs recursion. They are here because they exercise the top-only habit on strings, which is where the row's technique shows up in interviews.

## 3174. Clear Digits

A string is scanned and every digit removes the closest letter to its left, which is the most recent letter kept. A stack of letters answers it directly: a letter is pushed, a digit pops.

- The official examples answer `abc` for a string with no digits, and the empty string for `cb34`.
- The answer is built by reading the stack from the bottom, which is the order the letters were pushed.

Read the solution: [3174. Clear Digits](../solutions/clear-digits-3174.md).

## 1910. Remove All Occurrences of a Substring

A part is removed from a string repeatedly, leftmost first, until it no longer appears. Keeping the letters on a stack and cutting the part off whenever it sits at the top gives the same answer in one pass.

- The official examples answer `dab` for `daabcbaabcbc` with part `abc`, and `ab` for `axxxxyyyyb` with part `xy`.
- The cut is at the top of the stack, which is why one pass is enough: a removal can only create a new occurrence that ends at the same place.

Read the solution: [1910. Remove All Occurrences of a Substring](../solutions/remove-all-occurrences-of-a-substring-1910.md).

## How to work them

- Write the stack contents after every character before writing any code.
- For 3174, decide what happens to a digit that arrives with nothing on the stack.
- For 1910, check the case where the part is longer than what is kept so far.
- Run both official examples and one case where the removal cascades, such as `aabbaa` with part `aa`.

![Diagram: what each problem practises](../diagrams/rs-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["3174 a digit removes a letter"]
 A --> B["1910 a part is cut from the top"]
 B --> C["Both keep a stack"]
```

</details>
