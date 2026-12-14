[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: A Missing Letter and Every Pairing

## What the two problems ask

- 389, Find the Difference, gives two strings where the second is the first shuffled with one extra letter, and asks for that letter.
- 2425, Bitwise XOR of All Pairings, gives two arrays and asks for the XOR of every pairing of one value from each.

Both are answered by cancelling pairs with XOR, which is the operation this row flips with.

## Why they belong to this row

- In 389 every character of the shorter string appears in the longer one, so XOR-ing both strings cancels the pairs and leaves the extra letter.
- In 2425 a value that appears an even number of times cancels, so only the array with an odd length contributes.
- Neither needs a table of counts, and both are one pass with one running value.

## How to approach 389

- XOR every character of the shorter string into a running value.
- XOR every character of the longer string into the same value, which cancels the pairs.
- Answer the character that is left, and refuse a missing string or a length that is not one more.

## How to approach 2425

- A value from the first array appears once per value of the second, so it appears the second array's length times.
- An even number of appearances cancels, so the first array contributes only when the second has an odd length.
- The second array contributes only when the first has an odd length, and the answer is the XOR of the arrays that contribute.

## What the tests check

- Both official examples of 389, which answer e and y.
- A repeated letter, a doubled letter and the whole alphabet, which answer a, e and z.
- A missing string and two extra letters, refused.
- The agreement of 389 with a counted answer on five hundred random pairs.
- Both official examples of 2425, which answer 13 and 0.
- One value against one, two against one, one against two, and an empty first array.
- A missing array, refused.
- The agreement of 2425 with a written-out pairing on five hundred random arrays.

## What to say about the cost

- 389 costs one pass over each string and one number of memory.
- 2425 costs one pass over the array with the odd length, or none at all when both are even.
- Neither keeps a map, and neither sorts.

![Diagram: a letter, and pairs of arrays](../diagrams/tg-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A letter in a longer string"]
 A --> B["Every character xored"]
 B --> C["Pairs of two arrays"]
 C --> D["Both cancel by xor"]
```

</details>
