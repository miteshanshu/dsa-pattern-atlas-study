[Queue](../README.md) | [Repository root](../../README.md)

# Practice: Two Problems That Try and Remember

## What the two problems ask

- 486, Predict the Winner, gives an array and two players who take from either end, and asks whether the first player finishes level or ahead when both play well.
- 91, Decode Ways, gives a string of digits and asks how many ways it can be read as letters, one digit or two at a time.

Neither is about a queue, and both are about the same habit the recursion way uses: answer a case from a smaller case, and remember the answers already found.

## Why they belong to this row

- In 486 the smaller case is the same array with one end removed, which is exactly a recursion on a range.
- In 91 the smaller case is the same string with one or two digits removed from the front, which is a recursion on an index.
- Both would be exponential as plain recursion, and both become linear or quadratic with a memo, which is the cost lesson this row's guide states.

## How to approach 486

- Define the best lead the player to move can get from a range: taking the left end gives that number minus the other player's best lead on the rest, and taking the right end gives the same with the other end.
- Take the larger of the two, and stop when the range is a single value, where the lead is that value.
- The first player wins when the lead from the whole range is zero or more.
- Remember each range, because the same range is reached from both ends.

## How to approach 91

- Define the number of readings from an index: one digit always leads to the next index, and two digits lead to the index after that when the pair is between 10 and 26.
- A zero at the index means no reading starts there, so the count is zero.
- The end of the string counts as one reading, which is the base case.
- Remember each index, because both digits reach the same later indexes.

## What the tests check

- All official examples of both problems.
- Random arrays against a plain recursion with no memo, and random digit strings against a plain count with no memo.
- Both reversals against each other on random lines.

## What to say about the cost

- 486 with a memo is quadratic in the number of values, because there are that many ranges.
- 91 with a memo is linear in the length of the string.
- Without the memo both are exponential, which the native harness shows by comparing them against the plain recursion.


![Diagram: two problems, one habit](../diagrams/rv-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["486 picks an end"]
 A --> B["91 reads one or two digits"]
 B --> C["Both try and remember"]
```

</details>
