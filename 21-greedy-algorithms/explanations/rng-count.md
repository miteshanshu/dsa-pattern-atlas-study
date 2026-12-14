[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Why the furthest reach cannot count the jumps

## The question

The previous row answers whether the end can be reached, and it does so with one number: the furthest index reachable from anywhere the walk has read. The next question is how many jumps that takes, and the same number cannot answer it.

## What the reach loses

The furthest reach is a maximum over everything read so far. It does not say which indexes were reached in one jump and which in three, and the count is exactly that distinction. On 2, 3, 1, 1, 4 the reach after the first index is 2 and after the second is 4, but the reading has already spent two jumps at that point, and the number 4 says nothing about the two.

## What has to be kept instead

The end of the level the walk is in. The walk reads the indexes in order, so when it arrives at that end, every index of the level has been read and nothing outside it can be reached with fewer jumps. Closing the level there and moving the end to the furthest reach is what turns the walk into a count.

That is why the row's reading keeps two numbers rather than one: the furthest reach is what the next level will be, and the level's end is when to start counting it.

## The trap in one line

If the walk raises the reach and counts a jump whenever the reach grows, it counts the number of times the furthest reach improved, which is not the number of jumps. On 1, 2, 3, 4, 5 the reach grows at each of the first four indexes, so that reading counts four, while the fewest jumps is 3.

## The two questions together

The previous row and this one are the same walk asked different questions. The reach alone answers reachability. The reach plus the level end answers the fewest jumps. The level end plus the ranges answers which indexes are reached at each jump, which is what the printed levels show, and all three are one pass.

![Diagram: Keep the level end as well as the reach](../diagrams/rng-count.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The furthest reach knows how far] --> B[It does not know where a level ends]
  B[It does not know where a level ends] --> C[Keep the end of the current level]
  C[Keep the end of the current level] --> D[Close it when the walk arrives]
  D[Close it when the walk arrives] --> E[Count the levels]
```

</details>

## Where to read next

- [Why every level is a range](rng-levels.md)
- [The row that teaches the reading](../notes/08-jump-game-ii.md)
- [Jump Game II](../solutions/jump-game-ii-45.md)
- [Maximum Reach Tracking](../../patterns/maximum-reach-tracking.md)
