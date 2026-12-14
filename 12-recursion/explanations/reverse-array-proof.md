# Why the two ends can be swapped and the middle left to a call

[Recursion](../README.md) | [Repository root](../../README.md)

## Correctness by induction

The claim is that the call for the positions from `left` to `right` reverses exactly those positions and changes no other cell. Take a range of at most one cell, which means `left >= right`. A range of none or one cell is already its own reverse, and the call does nothing, so the claim holds.

Take a longer range and assume the claim for every shorter range. The call swaps the cells at `left` and `right`. After the swap the cell at `left` holds the value that belongs there in the reverse, and so does the cell at `right`. The call then runs on `left + 1` and `right - 1`, a shorter range. By the claim it reverses the cells between, and it changes nothing outside. So the whole range is reversed, and the cells outside it are untouched. Each call makes the range two cells shorter, so every chain reaches the base case.

## Counting the swaps and the calls

A range of `m` cells has `m / 2` pairs of cells, rounded down, and the middle cell of an odd range pairs with itself. Each call that swaps handles one pair, so there are `m / 2` swaps. One more call, with `left >= right`, stops. That is `m / 2 + 1` calls. The tests check this for every length from 0 to 200, and check the exact list of swaps: the call number `i` swaps positions `i` and `n - 1 - i`.

## Odd and even lengths

For `m = 5` the indices go `(0, 4)`, `(1, 3)`, `(2, 2)`. The last pair is a single cell, so it stops with `left == right`. For `m = 4` they go `(0, 3)`, `(1, 2)`, `(2, 1)`. The last pair has passed over, so it stops with `left > right`. Both end in a call with `left >= right`, which is why the stop test uses that comparison.

## Reversing twice

If a range is reversed twice, every swap is undone by the same swap, so the array returns to what it was. The tests check this for every length up to 300, and the check also compares the first reversal with a loop that reads from the last cell to the first.

## The three practice problems

Problem 832 flips each row of a grid and inverts each cell. The call swaps the two end cells and inverts both in the same step, then calls on the cells between. For a single middle cell the swap writes the inverted value back to the same cell, which is exactly its inversion. Problem 1190 reverses the text between each pair of brackets. It does not use two indices, so the fit is loose: a call reads the letters until its closing bracket, and each opening bracket starts a call whose text is reversed before it is added. Problem 546 keeps the range from `left` to `right` as two parameters of a recursion, plus a count of equal boxes waiting on the left, and the practice page says this is a weak fit.

![Diagram: the invariant](../diagrams/reverse-array-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A range of 0 or 1 cells is its own reverse"] --> B
 B["Assume the shorter range is reversed"] --> C
 C["Swap the ends: both are now correct"] --> D
 D["The call reverses the cells between"] --> E
 E["So the whole range is reversed"]
```

</details>

