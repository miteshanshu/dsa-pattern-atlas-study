# What the lesson code promises

[Backtracking](../README.md) | [Repository root](../../README.md)

## The methods

The lesson class holds six entry points. Two of them search: the scanning form and the tracking form. Two answer a smaller question from the same search: how many boards exist, and which board the search reaches first. One checks a placement on its own, and one draws a board as text so a reader can see it.

Each search returns a result record holding the boards it found, the number of calls it made, the most queens it placed at once, and a work count. The work count is the point of the pair: the scanning form adds one step for each placed queen it compares, and the tracking form adds three for each candidate it tests, so the two numbers say what each form spends rather than only that both are correct.

## The limits

The searches accept a board size from one to twelve, because the number of boards grows quickly and twelve already has fourteen thousand two hundred of them. A size of zero or less, or above twelve, is refused with an illegal argument error rather than answered slowly.

The boards themselves are arrays of n columns, one per row, and the search never returns the array it worked in: every board in the list is a copy, so a caller can keep the list after the search returns. The caller's own array is not part of the interface, because the search builds its own.

![Diagram: What a call promises](../diagrams/n-queens-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Call with n"] --> B["n from 1 to 12"]
 B --> C["Boards, calls, depth and work"]
 C --> D["Every board is a copy"]
 D --> E["Bad n is refused"]
```

</details>

## What is not promised

The sequence of the boards inside the list is not part of the promise. The two forms write the same set, and the tests compare them as sorted text for that reason. The order the search reaches the boards in depends on the order it tries the columns, which is the same in both forms here but is not a guarantee of the class.

The work count is a measure of the form's own steps and not a measure of time. Three lookups in the tracking form and one comparison in the scanning form are both counted as steps of their own kind, so the two numbers can be compared as the shape of the cost and not as a race between two machines.

## The practice classes

The three practice classes carry their own small promises. The colour class answers whether a named square of a chessboard is white and refuses anything that is not a file letter followed by a rank digit. The attack class returns the queens that can reach a king, at most one for each of the eight directions, and it reads the board as eight by eight. The twenty four class answers whether four cards can make twenty four and refuses a null array and any array that does not hold four cards.
