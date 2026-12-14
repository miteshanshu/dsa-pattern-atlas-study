[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: A Subsequence Under k and Every Pair's Distance

## What the two problems ask

- 2311, Longest Binary Subsequence Less Than or Equal to K, gives a binary string and a number, and asks for the longest subsequence whose value is at most that number.
- 477, Total Hamming Distance, gives an array and asks for the sum of the distances between every pair of its numbers.

Both are answered by counting ones at a position, which is what this row counts.

## Why they belong to this row

- In 2311 every zero in the string can be taken for free, and the ones are taken from the right while the value stays under the limit, which is a count of what fits.
- In 477 each position is counted once, and the ones there pair with the zeros there, so the answer is a sum of counts rather than a comparison of pairs.
- Neither compares every pair, and both are one pass over positions.

## How to approach 2311

- Count the zeros first, because a leading zero costs nothing and always fits.
- Walk the string from the right, doubling the place each step, and take a one while the value stays at or under the limit.
- Stop as soon as the place passes the limit, because every one to the left would be too big.

## How to approach 477

- For each of the thirty-two positions, count how many numbers have that bit.
- The numbers without the bit are the rest, and every pair of one with one of the rest differs at that position.
- Add the product for each position, which is the total distance.

## What the tests check

- Both official examples of 2311, which answer 5 and 6.
- An all-zero string, a single one, a trailing one, and a limit that takes everything.
- A missing string, an empty string, a string that is not binary and a negative limit, refused.
- The agreement of 2311 with every subsequence of a short string on five hundred random cases.
- Both official examples of 477, which answer 6 and 4.
- One number, two numbers, a single zero, and four numbers whose positions each hold one one.
- A missing array, refused.
- The agreement of 477 with every pair compared on five hundred random arrays.

## What to say about the cost

- 2311 costs one pass over the string and one number of memory.
- 477 costs thirty-two passes over the array, which is constant per number.
- Neither builds the pairs it is counting, which is what keeps the cost linear.

![Diagram: a binary string, and positions counted](../diagrams/ct-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A binary string"]
 A --> B["Count the zeros"]
 B --> C["Take the ones from the right"]
 C --> D["Stop at k"]
```

</details>
