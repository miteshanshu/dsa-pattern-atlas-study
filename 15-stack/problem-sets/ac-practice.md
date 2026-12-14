[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the asteroid collision row

## What the row already holds

The row's own question is the surviving asteroids, and both routes for it are complete here, so no practice slot is spent on the plain version. The two picks simulate two smaller processes with a stack, one counting a run of letters and one counting a folder depth.

## Pick one: 1209 Remove All Adjacent Duplicates in String II, Medium

A string and a count k, and the answer is the string left after removing every run of k equal adjacent letters, repeating until no run of k is left. The official examples are the string abcd with k two answering abcd, the string deeedbbcccbdaa with k three answering aa, and the string pbbcggttciiippooaais with k two answering ps. The official statement is at https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string-ii/ and the method name removeDuplicates follows the official template.

The lesson is the row's stack with a run length attached. The stack holds the letters kept so far, and each entry remembers how long the run of that letter is, so a k run is cut in one step and the letters on either side become neighbours without a second pass.

## Pick two: 1598 Crawler Log Folder, Easy

A list of folder operations, and the answer is the depth the log ends at. The official examples are the log d1, d2, back, d21, stay answering two, the log d1, d2, stay, d3, back, d31 answering three, and the log d1, back, back, back answering zero. The official statement is at https://leetcode.com/problems/crawler-log-folder/ and the method name minOperations follows the official template.

The lesson is the row's stack reduced to a single number. Every operation is one step of a simulation, and the state is just the depth, because the names of the folders never matter to the answer, only how many are open.

## How the two fit the row

- 1209 simulates a process where the stack's entries carry a count, which is the row's stack with one extra field.
- 1598 simulates a process where the whole state fits in one integer, which is the row with the stack removed.
- Neither is the row's own question, and each page says plainly which part of the row it uses.

## What to do

1. Walk 1209 on the second official example and write the stack and the run lengths after each letter.
2. Say why a run of k can be cut in one step and why the letters on either side then merge.
3. Walk 1598 on the second official example and write the depth after each operation.
4. Say why the folder names never have to be stored.

![Diagram: Two simulations](../diagrams/ac-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1209 counts a run"]
 A --> B["1598 counts a depth"]
 B --> C["Both simulate"]
```

</details>

