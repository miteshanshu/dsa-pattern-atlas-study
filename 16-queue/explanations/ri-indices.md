[Queue](../README.md) | [Repository root](../../README.md)

# The Three Index Moves

## The shape

`RingIndex` is three static methods and no state: the next cell, a step of `k` cells, and the distance from one cell to another. They are the whole arithmetic a ring needs, and every queue in this chapter is written with them.

## The next cell

```java
    public static int next(int index, int length) {
        return (index + 1) % length;
    }
```

Adding one and taking the remainder is the ring in one line. At the last index the sum equals the length, the remainder is zero, and the move lands on the first cell.

## A step of k

```java
    public static int step(int index, int k, int length) {
        return (index + k) % length;
    }
```

The same move taken `k` times at once. It is what a rotation uses: moving a value `k` places forward is one modulo rather than `k` separate additions.

## The distance

```java
    public static int distance(int from, int to, int length) {
        return (to - from + length) % length;
    }
```

The distance going forward, which is the one that catches people. From index two to index one in a block of four the answer is three, because the walk goes two, three, zero, one. Subtracting the two indices gives minus one, and adding the length once turns that into the forward distance.

## Counting the wraps

A wrap is not a state, it is a moment: the tail passing from the last cell to zero. The count is how many times `index + steps` reached or passed the length, which is integer division of the sum by the length.

- Three steps from index zero in a block of four never reaches four, so there is no wrap.
- Five steps from index three reaches eight, which is two lengths, so there are two wraps.

## Why it is worth a class

The three moves appear in every ring in this chapter, and writing them once means the queue's own code reads as head and tail moves rather than as arithmetic. It also gives the tests one place to check the edge cases: zero steps, a step of exactly the length, and a distance between a cell and itself.

## Where it goes wrong

- Using the remainder of a negative number, which in some languages is negative and gives a negative index.
- Subtracting indices for a forward distance, which gives a negative answer whenever the walk has to wrap.
- Counting a wrap at every move, which reports one wrap per offer.
- Stepping by `k` without the remainder, which walks off the block whenever `k` is larger than the length.
- Treating a step of exactly the length as a move, when it lands back on the same cell.


![Diagram: the three moves](../diagrams/ri-indices.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Next is index plus one"]
 A --> B["A step adds k first"]
 B --> C["The distance is measured forward"]
```

</details>
