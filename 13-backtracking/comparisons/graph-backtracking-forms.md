[Backtracking](../README.md) | [Repository root](../../README.md)

# Four readings of one graph

The same graph and the same number of colours can be read in four ways. They answer different questions, and only some of them are exact for the colouring question.

## The decision walk

The walk decides one vertex per call, refuses a colour a neighbour holds, and stops at the first complete colouring. It answers yes or no and it can hand back the colouring it found. On the ring of four vertices with two colours it answers yes in five calls after four placements and two refusals.

This is the reading the row teaches. Its cost is exponential in the worst case, and a no is the expensive answer because the walk has to exhaust every legal prefix before it can refuse.

## The assignment filter

The filter writes every assignment of colours to the vertices as one number, walks the numbers from zero upwards, and keeps the assignments that no edge breaks. It answers how many colourings exist, and which ones, and it is exact.

It costs one pass over the edges for each of the colour assignments, so it grows faster than the decision walk and it is only usable on tiny graphs. Its value in this row is as a reference: the walk and the filter must agree on whether a colouring exists, and the row's tests compare them on the ring, the triangle, the complete graph and a path of five vertices at one to three colours.

## The colour scan

The scan asks the decision question once per number of colours, starting at one, and returns the first number that answers yes. That number is the chromatic number, and it is exact.

The scan costs as many searches as the answer, so it is only as cheap as the walk underneath it. On the lesson graphs the answer is two for the ring, three for the triangle and four for the complete graph on four vertices, and the reference agrees with the walk on all three.

## The greedy order bound

The greedy reading colours the vertices in some fixed order and gives each one the smallest colour that its already coloured neighbours do not hold. It always finishes, and it never uses more than one colour beyond the largest number of neighbours any vertex has.

That is an upper bound and not the number. A graph can be coloured with fewer colours than the greedy order uses, so the greedy reading answers a different question: how many colours this order needs, not how few the graph allows. The row does not implement it, and it is named here so that a reader does not mistake a greedy colouring for a minimum one.

## Which reading to pick

- For the row's question, whether M colours are enough, the decision walk is the reading.
- For a count, the filter is exact and only usable on tiny graphs.
- For the smallest number of colours, the scan is exact and costs one search per number tried.
- For a fast colouring of a large graph, the greedy order gives a colouring and a bound, and it does not give the minimum.

![Diagram: Four readings of one graph](../diagrams/graph-backtracking-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One graph, M colours"] --> B["Walk: yes or no"]
 B --> C["Filter counts colourings"]
 C --> D["Scan finds the fewest"]
 D --> E["Greedy gives a bound only"]
```

</details>

## What the four share

All four read the edges of the graph and nothing else. None of them needs the vertices to be in any particular order, and none of them changes when the graph is relabelled. That is why the row's lesson can use a ring, a triangle and a complete graph as its three cases: the shapes are small enough to check by hand, and the readings still differ on them.
