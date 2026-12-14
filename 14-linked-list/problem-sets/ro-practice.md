[Linked List](../README.md) | [Repository root](../../README.md)

# Practice for interleaving and reversing

## The picks

- 1470 Shuffle the Array, Easy, free. Two halves of one array are interleaved by taking one from each in turn, which is the row's merge step with no chain to cut.
- 557 Reverse Words in a String III, Easy, free. Each word is reversed where it stands and the words keep their order, which is the row's reversal applied to one segment at a time.

Both are new to this repository and to the handbook, and both were read from their official statements before anything was written.

## Why these two and not 143

Problem 143 is the row itself, and this chapter already holds it: the recursion lesson solved it by unwinding to the last node and pairing on the way back, and its page points here for the iterative route. So the row's own problem is covered twice in the chapter, by two different mechanisms, and no practice slot is spent on it.

The honest statement of the fit is that neither pick cuts a chain. 1470 is the merge on an array, and 557 is the reverse on a string. The three steps together, with the middle walk and the cut, are covered by the row's own code and tests rather than by a practice problem.

## What 1470 asks of the merge

The array holds two halves of length n, and the answer takes the first element of the first half, then the first of the second, then the second of the first, and so on. The constraint is one to five hundred for n, with values up to a thousand.

The failure mode is writing into the input array while reading from it, which overwrites an element that has not been read yet. The route writes into a new array of the full length, so the reads are always of the original values.

## What 557 asks of the reversal

The sentence is printable ASCII of up to fifty thousand characters, with no leading or trailing spaces and single spaces between words. Each word is reversed and the spaces stay where they are.

The failure mode is reversing the whole string, which reverses the word order as well, or missing the last word because it has no space after it. The route walks one past the end of the string so the last word is closed by the same test as every other.

## How to check yourself

For 1470, two, five, one, three, four, seven with n equal to three must answer two, three, five, four, one, seven. For 557, Let's take LeetCode contest must answer s'teL ekat edoCteeL tsetnoc, and Mr Ding must answer rM gniD. Both official examples of each are in the tests, with two hundred random cases behind each.

![Diagram: What the two practice problems ask](../diagrams/ro-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1470 interleaves two halves"]
 A --> B["557 reverses each word"]
 B --> C["Both keep an order and a mirror"]
 C --> D["Neither cuts a chain"]
```

</details>

## Where to read the solutions

- [1470 Shuffle the Array](../solutions/shuffle-the-array-1470.md)
- [557 Reverse Words in a String III](../solutions/reverse-words-in-a-string-iii-557.md)
