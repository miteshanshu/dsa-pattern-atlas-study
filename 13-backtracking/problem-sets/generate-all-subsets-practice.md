# Practice route for Generate All Subsets

[Backtracking](../README.md) | [Repository root](../../README.md)

## One problem of each difficulty

- Easy 1534 Count Good Triplets. Choose three increasing indices and count the choices whose three gaps fit.
- Medium 784 Letter Case Permutation. Choose, for every letter, between its lowercase and its uppercase form.
- Hard 1994 The Number of Good Subsets. Count the subsets whose product is a product of distinct primes.

![Diagram: the practice route](../diagrams/generate-all-subsets-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Easy 1534 Count Good Triplets"] --> B
 B["Three increasing indices"] --> C
 C["Medium 784 Letter Case Permutation"] --> D
 D["Two forms per letter"] --> E
 E["Hard 1994 The Number of Good Subsets"] --> F
 F["Ten prime bits, masks over them"]
```

</details>

## The official contracts

- 1534 has 3 to 100 items with values from 0 to 1000, and the three gaps are from 0 to 1000. It asks for a count.
- 784 has a text of 1 to 12 characters, made of letters and digits. It asks for every string, in any order.
- 1994 has 1 to 100000 values from 1 to 30. It asks for a count modulo 1000000007.

All three are free and none of them was used in the Handbook or in the Atlas before this row.

## How each problem fits

- 1534 is the include or exclude loop with a fixed size of three and a start position. It is not a full subset enumeration, because the size is fixed, and the page says so plainly.
- 784 is the pick or not pick form with two branches for a letter and one branch for a digit.
- 1994 is a mask count over ten bits, one per prime up to 30. It is the shape of the lesson when the answer is a number and the items fit in bits.

## What is checked and what is not

- 1534 is checked against three nested loops on 200 random arrays, and against the two official examples.
- 784 is checked as a set against a mask over the letter positions on 200 random texts, and against the two official examples.
- 1994 is checked against a search over index subsets on 200 random arrays of up to 10 values. That search shares the prime factorization with the solution, and only the search itself is independent.
- 1994 at the full size of 100000 values is checked by one structured case whose answer can be written down, not by an oracle.
- No online judge verdict is claimed for any of the three, and the saved official data carries no Java method templates, so the method names follow the official problem names.

## The order of the work

1. Write the decision tree for 1, 2 and 3 by hand, and count 15 calls.
2. Run the trace of the lesson on 1 and 2 and compare it with the hand drawing.
3. Solve 1534 with the loop and a size of three, then check it against three loops.
4. Solve 784 with the two branches, then check it as a set against a mask.
5. Solve 1994 with ten bits, then check it against the index search on small arrays.
6. For 1994, say why a subset of only 1s is not good.

## The honest edges

- 1534 is a weak fit for a page about subsets, since the size is fixed. It is here because it is the same loop with a stop, and because a full subset problem at Easy that was free and unused did not exist.
- 784 has no table and no memoization, and its answer is the list itself.
- 1994 needs the factorization of every value from 1 to 30, and a value with a repeated prime can never be in a good subset.
- The depth is small in all three, so no thread with a larger stack is needed.
